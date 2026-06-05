package com.Indopolis.Indonesia.Indopolis;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.DisplayMetrics;

public class BuildingActivity extends AppCompatActivity {
    BuildingScreen bs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;
        getWindow().setLayout(width / 5 * 4, height / 5 * 4);
        bs = new BuildingScreen(this);
        setContentView(bs);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {


            bs.finish();
            CityWorld.onBuidlingChoosen = false;
        }


    }

    public void onStop() {
        
        bs.stop();
        super.onStop();

        CityWorld.onBuidlingChoosen = false;

    }

    public void onDestroy() {

        super.onDestroy();

        CityWorld.onBuidlingChoosen = false;
    }

    public void onBackPressed() {

        bs.finish();
        super.onBackPressed();


        CityWorld.onBuidlingChoosen = false;
    }

    @Override
    protected void onPause() {
        bs.pause();
        super.onPause();

    }

    @Override
    protected void onResume() {
        bs.resume();
        super.onResume();


    }

}
