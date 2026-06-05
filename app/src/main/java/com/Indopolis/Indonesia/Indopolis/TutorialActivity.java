package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Build;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class TutorialActivity extends AppCompatActivity implements MediaPlayer.OnCompletionListener, View.OnKeyListener  {

    MediaPlayer mp;
    TextView textview;
    int index;
    DisplayMetrics metrics;
    RelativeLayout relativeLayout;
    String name;
    int height;
    EditText editText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onCreate(savedInstanceState);
        metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int width = metrics.widthPixels;
        height = metrics.heightPixels;
        relativeLayout = new RelativeLayout(this);
        textview = new TextView(this);
        editText = new EditText(this);
        getWindow().setLayout(width / 5 * 4, height / 5 * 4);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width, height / 8);
        params.topMargin = height / 4;
        textview.setText("Hello !! Welcome to Indopolis! \nMy name is Sam and I really like to eat, especially indonesian food!");
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.JELLY_BEAN_MR1) {
            textview.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        }
        textview.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 12);
        textview.setTextColor(Color.WHITE);
        textview.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/teen.ttf"));
        relativeLayout.addView(textview);
        relativeLayout.addView(editText, params);
        relativeLayout.setBackgroundResource(R.drawable.samh);
        editText.setVisibility(View.INVISIBLE);
        editText.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 12);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
        mp = MediaPlayer.create(this, R.raw.sam1);
        mp.start();
        index = 0;
        setContentView(relativeLayout);

    }

    @Override
    public void onBackPressed() {
        setResult(2);
        super.onBackPressed();

    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() == MotionEvent.ACTION_UP) {

            if (index == 1) {
                name = "" + editText.getText();
                if (name != "") {
                    index += 1;

                }

            } else {
                index += 1;

            }
            next(index);
            return true;

        } else {
            return false;
        }
    }

    public void next(int i) {
        if (mp != null) {
            if (mp.isPlaying() && i != 9) {

                mp.stop();
                mp.release();


            }
        }
        if (i == 1) {
            textview.setText("So, what is your name ? (Tap Anywhere to Continue)");
            editText.setVisibility(View.VISIBLE);
            editText.setTextColor(Color.BLACK);
            editText.setBackgroundColor(Color.WHITE);
            editText.setFocusableInTouchMode(true);
            editText.requestFocus();
            editText.setOnKeyListener(this);

            mp = MediaPlayer.create(this, R.raw.sam2);
            mp.start();

        }
        if (i == 2) {

            View view = this.getCurrentFocus();
            if (view != null) {
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            textview.setText("Hello " + name + "! Nice to meet you! Now, I'm gonna explain what Indopolis is.");

            editText.setVisibility(View.INVISIBLE);
            mp = MediaPlayer.create(this, R.raw.sam3);
            mp.start();

        }
        if (i == 3) {
            textview.setText("Indopolis is a game where you build Indonesian famous places using money that you have to earn by yourself" +
                    ". In this game, you will learn about blablablablabla....");
            textview.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 7);
            mp = MediaPlayer.create(this, R.raw.sam4);
            mp.setOnCompletionListener(this);
            mp.start();
        }
        if (i == 4) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.mutis);
            textview.setText("ENOUGH!!!");
            textview.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 30);
            mp = MediaPlayer.create(this, R.raw.muti1);
            mp.start();

        }
        if (i == 5) {

            textview.setText("You talk too much Sam!");
            textview.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 10);
            mp = MediaPlayer.create(this, R.raw.muti2);
            mp.start();
        }
        if (i == 6) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.mutih);
            textview.setText("Ohhh, i didn't see you there, what's you name cutey ?");
            textview.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 12);
            mp = MediaPlayer.create(this, R.raw.muti3);
            mp.start();

        }
        if (i == 7) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.samh);
            textview.setText("It's " + name);
            mp = MediaPlayer.create(this, R.raw.sam5);
            mp.start();
        }
        if (i == 8) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.mutis);
            textview.setText("I DIDN't ASK YOU! CAN YOU PLEASE BE QUIET!?");
            editText.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 15);
            mp = MediaPlayer.create(this, R.raw.sam6);
            mp.start();
        }
        if (i == 9) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.sams);
            textview.setText("...");
            editText.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 12);

        }
        if (i == 10) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.mutih);
            textview.setText("Sorry for the problem " + name + ". Let's just start playing now!");
            mp = MediaPlayer.create(this, R.raw.muti4);
            mp.start();
        }
        if (i == 11) {
            relativeLayout.setBackgroundResource(0);
            relativeLayout.setBackgroundResource(R.drawable.sams);
            textview.setText("(I hate her so much...)");


            mp = MediaPlayer.create(this, R.raw.sam7);
            mp.start();


        }
        if (i == 12) {


            finish();
        }
    }

    public void onCompletion(MediaPlayer mp) {
        if (mp != null) {
            if (mp.isPlaying()) {
                mp.stop();
                mp.release();
            }
        }
        index += 1;
        next(index);
    }

    public boolean onKey(View v, int keyCode, KeyEvent event) {
        // If the event is a key-down event on the "enter" button
        if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
                (event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
            name = "" + editText.getText();
            if (name != "") {

                index += 1;
                next(index);
            }
            return true;
        }
        return false;
    }

}
