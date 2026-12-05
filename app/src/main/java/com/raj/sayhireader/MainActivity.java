package com.raj.sayhireader;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(28, 32, 28, 28);
        layout.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(this);
        title.setText("SayHi Reader");
        title.setTextSize(26);
        title.setPadding(0, 0, 0, 18);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText(
            "IRAQI ARABIC CHAT ASSISTANT\n\n" +
            "1. Enable SayHi Reader in Accessibility settings.\n" +
            "2. Open SayHi and enter the group or private chat.\n" +
            "3. Tap the floating SR button. It appears only over SayHi.\n" +
            "4. Choose ChatGPT in the share sheet and send the prepared chat prompt.\n\n" +
            "ChatGPT will be asked to:\n" +
            "• Translate visible Arabic messages into Hindi, line by line.\n" +
            "• Explain Iraqi dialect, tone and implied meaning.\n" +
            "• Identify speakers and reply relationships when visible.\n" +
            "• Suggest a short, natural Iraqi Arabic response with Hindi meaning.\n\n" +
            "REPLY APPROVAL\n" +
            "Review ChatGPT's suggested reply, copy it, return to SayHi and send it yourself. " +
            "The app never sends messages automatically.\n\n" +
            "FREE / PRIVACY\n" +
            "No API key, paid API or local AI model. Text is collected only when you tap SR. " +
            "Only text exposed by SayHi's accessibility tree can be read; hidden, unloaded or image-only messages may be missed. " +
            "This is a first device-test build."
        );
        info.setTextSize(16);
        layout.addView(info);

        Button settings = new Button(this);
        settings.setText("Enable Accessibility");
        settings.setOnClickListener(v ->
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        );
        layout.addView(settings);
        setContentView(layout);
    }
}
