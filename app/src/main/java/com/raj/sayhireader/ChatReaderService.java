package com.raj.sayhireader;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Toast;
import java.util.LinkedHashSet;
import java.util.Set;

public class ChatReaderService extends AccessibilityService {
 private WindowManager wm; private View bubble; private String lastPackage="";
 @Override public void onServiceConnected(){ super.onServiceConnected(); wm=(WindowManager)getSystemService(WINDOW_SERVICE); showBubble(); }
 private void showBubble(){ if(bubble!=null)return; Button b=new Button(this); b.setText("SR"); b.setAllCaps(false); b.setTextSize(14); b.setOnClickListener(v->shareVisibleText()); bubble=b;
  WindowManager.LayoutParams p=new WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,PixelFormat.TRANSLUCENT); p.gravity=Gravity.RIGHT|Gravity.CENTER_VERTICAL; p.x=12; wm.addView(b,p);
 }
 @Override public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent e){ if(e.getPackageName()!=null) lastPackage=e.getPackageName().toString(); }
 @Override public void onInterrupt(){}
 private void shareVisibleText(){ AccessibilityNodeInfo root=getRootInActiveWindow(); if(root==null){Toast.makeText(this,"Chat screen text is not accessible",Toast.LENGTH_LONG).show();return;}
  Set<String> lines=new LinkedHashSet<>(); collect(root,lines,0); root.recycle();
  StringBuilder out=new StringBuilder("Translate this SayHi chat into Hindi. Keep Iraqi Arabic dialect natural. Preserve speaker/reply context where visible. Then suggest a short Iraqi Arabic reply with Hindi meaning.\n\nVISIBLE CHAT TEXT:\n");
  int count=0; for(String s:lines){ if(count++>=100)break; out.append(s).append('\n'); }
  if(count==0){Toast.makeText(this,"No readable text found on this screen",Toast.LENGTH_LONG).show();return;}
  Intent i=new Intent(Intent.ACTION_SEND); i.setType("text/plain"); i.putExtra(Intent.EXTRA_TEXT,out.toString()); i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); startActivity(Intent.createChooser(i,"Send chat text to ChatGPT"));
 }
 private void collect(AccessibilityNodeInfo n,Set<String> out,int depth){ if(n==null||depth>30||out.size()>150)return; CharSequence t=n.getText(); if(n.isVisibleToUser()&&t!=null){String s=t.toString().trim(); if(!s.isEmpty()&&s.length()<1500)out.add(s);} for(int k=0;k<n.getChildCount();k++){AccessibilityNodeInfo c=n.getChild(k); if(c!=null){collect(c,out,depth+1);c.recycle();}} }
 @Override public void onDestroy(){ if(wm!=null&&bubble!=null)wm.removeView(bubble); super.onDestroy(); }
}
