package com.Indopolis.Indonesia.Indopolis;

import android.graphics.Color;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class TutorialScoreActivity extends AppCompatActivity {
    TextView textview;
    int index;
    RelativeLayout relativeLayout;
    String name;
    int height;
    EditText editText;
    Money money;
Tutorial tuts;
    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int width = metrics.widthPixels;
        height = metrics.heightPixels;
        relativeLayout = new RelativeLayout(this);
        textview = new TextView(this);
        editText = new EditText(this);
        getWindow().setLayout(width / 5 * 4, height / 5 * 4);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width, height / 8);
        params.topMargin = height / 4;
        textview.setText("Congratulation you have Finished tutorial. I give you 500 rupiah now buy Alfamart that located at Bottom left to begin the game");
        textview.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        textview.setTextSize(TypedValue.COMPLEX_UNIT_PX, height / 240 * 12);
        textview.setTextColor(Color.WHITE);
        relativeLayout.addView(textview);
        relativeLayout.addView(editText, params);
        relativeLayout.setBackgroundResource(R.drawable.samh);
        editText.setVisibility(View.INVISIBLE);
        editText.setTextSize(60);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});

        index = 0;
        money = new Money();
        money.addMoney(500);
        tuts = new Tutorial();
        tuts.setMission(7);

        setContentView(relativeLayout);
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() == MotionEvent.ACTION_UP) {
            setResult(1);
            MainActivity.onTutorialFinished=true;
            money.Save(this);
            tuts.Save(this);
            this.finish();

            return true;

        } else {
            return false;
        }
    }

}
