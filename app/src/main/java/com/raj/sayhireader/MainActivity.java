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
 @Override public void onCreate(Bundle b) { super.onCreate(b);
  LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(28,36,28,28); l.setGravity(Gravity.CENTER_VERTICAL);
  TextView t=new TextView(this); t.setText("SayHi Reader\n\n1. Enable SayHi Reader in Android Accessibility settings.\n2. Open SayHi and enter a chat.\n3. Tap the floating SR button to collect visible text and share it to ChatGPT.\n\nOnly text exposed by SayHi's accessibility tree can be read. This app does not run an AI model or use a paid API. You review and send the shared text yourself."); t.setTextSize(17); l.addView(t);
  Button a=new Button(this); a.setText("Open Accessibility Settings"); a.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))); l.addView(a);
  setContentView(l);
 }
}
