package com.Indopolis.Indonesia.Indopolis;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;

import com.google.android.gms.ads.AdView;

public class ScoreScreenActivity extends AppCompatActivity {
AdView adView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScoreScreen scorescreen = new ScoreScreen(this);

        setContentView(scorescreen);

    }
    @Override
    protected void onPause(){
        super.onPause();
        this.finish();
    }
}
