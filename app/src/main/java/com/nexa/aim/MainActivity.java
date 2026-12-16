package com.nexa.aim;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    boolean enabled = false;

    int bg = Color.rgb(8,13,24);
    int cyan = Color.rgb(0,217,255);

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showHome();
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(17);
        t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    void showHome() {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(24,35,24,20);
        root.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);

        TextView logo = text("NEXA AIM",32,Color.WHITE);
        root.addView(logo,new LinearLayout.LayoutParams(-1,75));

        TextView sub = text("PRECISION CONTROL",12,cyan);
        root.addView(sub);

        TextView status = text(
            "●  "+(enabled ? "TRAINING ACTIVE" : "SYSTEM READY"),
            15,enabled ? Color.GREEN : cyan);
        status.setPadding(0,35,0,25);
        root.addView(status);

        TextView title = text("TRAINING MODE",21,Color.WHITE);
        root.addView(title);

        TextView description = text(
            "Тренируй реакцию и точность\nв безопасном тренировочном режиме.",
            14,Color.LTGRAY);
        description.setPadding(0,15,0,25);
        root.addView(description);

        Button toggle = new Button(this);
        toggle.setText(enabled ? "ВЫКЛЮЧИТЬ" : "ВКЛЮЧИТЬ ТРЕНИРОВКУ");
        toggle.setTextColor(Color.BLACK);
        toggle.setBackground(shape(cyan,25));
        root.addView(toggle,new LinearLayout.LayoutParams(-1,65));

        toggle.setOnClickListener(v -> {
            enabled = !enabled;
            showHome();
        });

        Button trainer = new Button(this);
        trainer.setText("ТРЕНАЖЁР ТОЧНОСТИ");
        trainer.setTextColor(Color.WHITE);
        trainer.setBackground(shape(Color.rgb(25,36,55),25));
        root.addView(trainer,new LinearLayout.LayoutParams(-1,60));

        trainer.setOnClickListener(v -> showTrainer());

        TextView game = text("FREE FIRE",20,cyan);
        game.setPadding(0,35,0,10);
        root.addView(game);

        TextView footer = text("NEXA AIM  •  VERSION 1.0",11,Color.GRAY);
        root.addView(footer);

        setContentView(scroll);
    }

    void showTrainer() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(24,40,24,20);
        layout.setBackgroundColor(bg);

        TextView title = text("AIM TRAINER",26,cyan);
        layout.addView(title);

        TextView info = text(
            "Тренируй реакцию на движущиеся цели.",
            15,Color.WHITE);
        layout.addView(info);

        Button start = new Button(this);
        start.setText("НАЧАТЬ ТРЕНИРОВКУ");
        layout.addView(start);

        start.setOnClickListener(v -> {
            Intent i = new Intent(this, TrainerActivity.class);
            startActivity(i);
        });

        Button back = new Button(this);
        back.setText("НАЗАД");
        layout.addView(back);
        back.setOnClickListener(v -> showHome());

        setContentView(layout);
    }
}
