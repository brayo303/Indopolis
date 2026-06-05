package com.Indopolis.Indonesia.Indopolis;


import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.DisplayMetrics;

public class MenuActivity extends AppCompatActivity {

    Menu menu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;
        getWindow().setLayout(width / 4 * 3, height / 4 * 3);
        menu = new Menu(this);
        setContentView(menu);
    }

    @Override
    protected void onPause() {
        super.onPause();
        menu.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        menu.resume();

    }
}
