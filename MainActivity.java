package com.example.androidprank;

import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView message;
    private TextView timer;
    private CountDownTimer countdown;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        showPrankScreen();
    }

    private void immersive() {
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }

    private void showPrankScreen() {
        immersive();
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 32, 28, 32);
        root.setBackgroundColor(Color.BLACK);

        TextView heading = new TextView(this);
        heading.setText("⚠ هشدار امنیتی ⚠");
        heading.setTextColor(Color.RED);
        heading.setTextSize(27);
        heading.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        heading.setGravity(Gravity.CENTER);

        message = new TextView(this);
        message.setText("در حال جمع‌آوری اطلاعات تلفن همراه و ارسال به اسرائیل...");
        message.setTextColor(Color.rgb(255, 70, 70));
        message.setTextSize(23);
        message.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        message.setGravity(Gravity.CENTER);
        message.setPadding(0, 36, 0, 30);

        timer = new TextView(this);
        timer.setTextColor(Color.WHITE);
        timer.setTextSize(54);
        timer.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        timer.setGravity(Gravity.CENTER);

        Button exit = new Button(this);
        exit.setText("خروج اضطراری");
        exit.setOnClickListener(v -> finish());

        root.addView(heading);
        root.addView(message);
        root.addView(timer);
        root.addView(exit);
        setContentView(root);

        countdown = new CountDownTimer(10000, 1000) {
            public void onTick(long ms) {
                timer.setText(String.valueOf((ms + 999) / 1000));
            }
            public void onFinish() { showReveal(); }
        }.start();
    }

    private void showReveal() {
        root.removeAllViews();
        TextView reveal = new TextView(this);
        reveal.setText("😂 شوخی بود!

هیچ اطلاعاتی از گوشی شما جمع‌آوری یا ارسال نشد.

درس مهم: هیچ‌وقت فایل ناشناس را باز یا نصب نکنید.");
        reveal.setTextColor(Color.GREEN);
        reveal.setTextSize(25);
        reveal.setTypeface(Typeface.DEFAULT_BOLD);
        reveal.setGravity(Gravity.CENTER);
        reveal.setPadding(24, 24, 24, 24);

        Button close = new Button(this);
        close.setText("بستن برنامه");
        close.setOnClickListener(v -> finish());

        root.addView(reveal, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));
        root.addView(close);
        immersive();
    }

    @Override public void onBackPressed() {
        // The prank is intentionally not a device lock; Android back exits normally.
        super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (countdown != null) countdown.cancel();
        super.onDestroy();
    }
}
