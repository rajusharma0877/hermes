package com.raj.sayhireader;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Toast;
import java.util.LinkedHashSet;
import java.util.Set;

public class ChatReaderService extends AccessibilityService {
    private static final String SAYHI_PACKAGE = "com.unearby.sayhi";
    private WindowManager windowManager;
    private View bubble;
    private String activePackage = "";

    @Override public void onServiceConnected() {
        super.onServiceConnected();
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        showBubble();
        updateBubbleVisibility();
    }

    private void showBubble() {
        if (bubble != null) return;
        Button button = new Button(this);
        button.setText("SR");
        button.setAllCaps(false);
        button.setTextSize(14);
        button.setOnClickListener(v -> shareVisibleChat());
        bubble = button;

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        );
        params.gravity = Gravity.RIGHT | Gravity.CENTER_VERTICAL;
        params.x = 10;
        windowManager.addView(bubble, params);
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null || event.getPackageName() == null) return;
        activePackage = event.getPackageName().toString();
        updateBubbleVisibility();
    }

    private void updateBubbleVisibility() {
        if (bubble != null) {
            bubble.setVisibility(SAYHI_PACKAGE.equals(activePackage) ? View.VISIBLE : View.GONE);
        }
    }

    @Override public void onInterrupt() {}

    private void shareVisibleChat() {
        if (!SAYHI_PACKAGE.equals(activePackage)) {
            Toast.makeText(this, "Open a SayHi chat first", Toast.LENGTH_SHORT).show();
            return;
        }
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            Toast.makeText(this, "SayHi is not exposing chat text", Toast.LENGTH_LONG).show();
            return;
        }

        CharSequence packageName = root.getPackageName();
        if (packageName == null || !SAYHI_PACKAGE.equals(packageName.toString())) {
            root.recycle();
            Toast.makeText(this, "Open a SayHi chat first", Toast.LENGTH_SHORT).show();
            return;
        }

        Set<String> lines = new LinkedHashSet<>();
        collectVisibleText(root, lines, 0);
        root.recycle();

        if (lines.isEmpty()) {
            Toast.makeText(this, "No readable chat text found. SayHi may hide it from Accessibility.", Toast.LENGTH_LONG).show();
            return;
        }

        StringBuilder prompt = new StringBuilder();
        prompt.append("You are my Iraqi Arabic chat interpreter and reply assistant. I am an Indian man who understands Hindi, not Arabic.\n\n");
        prompt.append("TASK — analyse the visible SayHi conversation below.\n");
        prompt.append("1) Translate every Arabic message into natural Hindi, keeping the original Arabic beside it. Do not skip short replies, emojis or dialect words.\n");
        prompt.append("2) Identify each speaker if the screen exposes a name. Explain who appears to be replying to whom; do not guess when unclear.\n");
        prompt.append("3) Explain Iraqi dialect, tone, teasing, affection, sarcasm or ambiguity briefly. Mark uncertain readings.\n");
        prompt.append("4) Give a concise conversation summary so I can follow the group.\n");
        prompt.append("5) Suggest one short, natural Iraqi Arabic reply only if a reply is useful. Include its Hindi meaning and simple pronunciation. If no reply is needed, say so.\n");
        prompt.append("6) Never invent facts about me or disclose personal details. Keep replies friendly and low-profile.\n");
        prompt.append("Format clearly with message-by-message translations first, then context, then suggested reply.\n\n");
        prompt.append("VISIBLE SAYHI TEXT (screen capture by Accessibility; order may be imperfect):\n");

        int count = 0;
        for (String line : lines) {
            if (count >= 120 || prompt.length() > 14000) break;
            prompt.append(line).append('\n');
            count++;
        }
        prompt.append("\nNote: this is only the currently exposed screen content, not guaranteed full chat history.");

        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, prompt.toString());
        send.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(Intent.createChooser(send, "Analyse chat with ChatGPT"));
    }

    private void collectVisibleText(AccessibilityNodeInfo node, Set<String> output, int depth) {
        if (node == null || depth > 35 || output.size() >= 160) return;
        if (node.isVisibleToUser()) {
            CharSequence text = node.getText();
            if (text == null || text.length() == 0) text = node.getContentDescription();
            if (text != null) {
                String value = text.toString().trim();
                if (!value.isEmpty() && value.length() <= 1800) output.add(value);
            }
        }
        for (int i = 0; i < node.getChildCount(); i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                collectVisibleText(child, output, depth + 1);
                child.recycle();
            }
        }
    }

    @Override public void onDestroy() {
        if (windowManager != null && bubble != null) windowManager.removeView(bubble);
        bubble = null;
        super.onDestroy();
    }
}
