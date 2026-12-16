package com.nexa.aim;

import android.app.*;
import android.os.*;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class TrainerActivity extends Activity {

    public void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(new AimView());
    }

    class AimView extends View {

        Paint paint = new Paint(3);
        Random random = new Random();

        float x = 300, y = 400;
        int score = 0;
        int misses = 0;
        int time = 30;
        boolean running = false;

        Handler handler = new Handler();

        Runnable clock = new Runnable() {
            public void run() {
                if (!running) return;

                time--;

                if (time <= 0) {
                    running = false;
                    invalidate();
                    return;
                }

                invalidate();
                handler.postDelayed(this,1000);
            }
        };

        AimView() {
            super(TrainerActivity.this);
            setBackgroundColor(Color.rgb(8,13,24));
        }

        void newTarget() {
            x = 60 + random.nextInt(Math.max(1,getWidth()-120));
            y = 220 + random.nextInt(Math.max(1,getHeight()-350));
        }

        protected void onDraw(Canvas c) {
            super.onDraw(c);

            paint.setColor(Color.WHITE);
            paint.setTextSize(48);
            c.drawText("AIM TRAINER",40,75,paint);

            paint.setColor(Color.CYAN);
            paint.setTextSize(35);
            c.drawText("SCORE: "+score,40,140,paint);

            paint.setColor(Color.WHITE);
            c.drawText("TIME: "+time,40,190,paint);

            paint.setColor(Color.LTGRAY);
            c.drawText("MISSES: "+misses,40,240,paint);

            if (!running && time == 30) {
                paint.setColor(Color.CYAN);
                paint.setTextSize(35);
                c.drawText("TAP TO START",40,getHeight()/2,paint);
            }

            if (running) {
                paint.setColor(Color.CYAN);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(7);
                c.drawCircle(x,y,42,paint);

                paint.setStyle(Paint.Style.FILL);
                c.drawCircle(x,y,12,paint);
            }

            if (time == 0) {
                paint.setColor(Color.WHITE);
                paint.setTextSize(36);
                c.drawText("TRAINING FINISHED",40,getHeight()/2,paint);
                c.drawText("FINAL SCORE: "+score,40,getHeight()/2+60,paint);
            }
        }

        public boolean onTouchEvent(android.view.MotionEvent e) {
            if (e.getAction() != MotionEvent.ACTION_DOWN)
                return true;

            if (!running) {
                if (time == 30) {
                    running = true;
                    newTarget();
                    handler.post(clock);
                } else {
                    time = 30;
                    score = 0;
                    misses = 0;
                    invalidate();
                }
                return true;
            }

            float dx = e.getX()-x;
            float dy = e.getY()-y;

            if (dx*dx+dy*dy <= 42*42) {
                score++;
                newTarget();
            } else {
                misses++;
            }

            invalidate();
            return true;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
