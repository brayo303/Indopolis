package com.Indopolis.Indonesia.Indopolis;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Build;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {


    Button change;
    Button menu;
    Tutorial tuts;
    DisplayMetrics metrics;
    CityWorld world;
    LinearLayout gameView;
    RelativeLayout frame;
    int width;
    int height;
    static boolean onplay;
    public static boolean onTutorialFinished;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        Option.onSound = true;
        tuts = new Tutorial();
        if (tuts.getMission(this) < 7) {
            Intent intent = new Intent(this, TutorialActivity.class);
            startActivityForResult(intent, 1);
            onTutorialFinished = false;
        }


    }


    @Override
    protected void onStart() {
        onplay = false;
        setWorld();
        if (tuts.getMission() != 0) {
            world.start();


        }
        super.onStart();


    }


    @Override
    public void onBackPressed() {
        world.stop();

        if (mp.isPlaying()) {
            mp.stop();
        }
        super.onBackPressed();


    }

    @Override
    public void onDestroy() {
        world.Save(this);
        super.onDestroy();

    }

    public void onStop() {
        world.recycle();
        world.Save(this);
        if (tuts.getMission() != 0) {
            if (onplay != true) {
                this.finish();
            }
            world.pause();
            world.stop();
        }
        super.onStop();


    }

    @Override
    public void onResume() {
        world.resume();
        super.onResume();

        Log.d("startaa", "resume");


        play();
        if (Alfamart.alfamartbuy) {
            change.setText("");
        }


    }

    @Override
    public void onPause() {

        world.Save(this);
        world.pause();

        super.onPause();
        if (mp.isPlaying()) {
            mp.stop();
            mp.release();
        }
    }


    public void setWorld() {

        world = new CityWorld(this);

        metrics = this.getResources().getDisplayMetrics();
        width = metrics.widthPixels;
        height = metrics.heightPixels;
        RelativeLayout game = new RelativeLayout(this);
        LinearLayout gameWidgets = new LinearLayout(this);
        gameView = new LinearLayout(this);
        change = new Button(this);
        menu = new Button(this);
        RelativeLayout.LayoutParams lay = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        lay.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);

        Drawable d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                R.drawable.startbutton), width / 2, height / 20, true));
        Drawable a = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                R.drawable.optionbutton), width / 2, height / 20, true));
        gameView.addView(world);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            Log.d("button", "button");
            change.setBackground(d);
            menu.setBackground(a);
        }
        change.setTag("button1");
        change.setWidth(width / 2);
        change.setHeight(height / 20);

        //menu.setBackgroundResource(R.drawable.optionbutton);
        menu.setTag("button2");
        menu.setWidth(width / 2);
        menu.setHeight(height / 20);
        change.setOnClickListener(this);
        menu.setOnClickListener(this);

        gameWidgets.addView(change);
        gameWidgets.addView(menu);
        game.addView(gameView);
        game.addView(gameWidgets, lay);


        setContentView(game);


    }

    @Override
    public void onClick(View v) {


        //buat button baru besok !!!!!!!!!!!!!!!

        switch ((String) v.getTag()) {

            case "button1":
                if ((tuts.getMission(this) == 7 && Alfamart.alfamartbuy) || tuts.getMission(this) != 7) {
                    onplay = true;
                    world.stop();

                    Log.d("h", "h");
                    Intent intent = new Intent(this, BlockActivity.class);
                    intent.putExtra("effect", world.getEffects());
                    startActivityForResult(intent, 1);
                    if (mp != null) {
                        if (mp.isPlaying()) {
                            mp.stop();
                        }
                    }
                } else {
                    change.setText("Click & Buy Blue tiles");
                }
                break;
            case "button2":
                onplay = true;
                world.stop();
                Intent intent1 = new Intent(this, OptionActivity.class);
                startActivityForResult(intent1, 1);
                if (mp != null) {
                    if (mp.isPlaying()) {
                        mp.stop();

                    }
                }

        }

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            if (resultCode == 1) {

                world.getResult(data);
                world.resume();

            }
            if (resultCode == 2) {
                world.start();
                this.finish();
            }
            if (resultCode == 3) {


                /*if (mInterstitialAd.isLoaded()) {

                    mInterstitialAd.show();
                } else {
                    Log.d("TAG", "The interstitial wasn't loaded yet.");
                }*/
            }
        }


    }

    MediaPlayer mp;

    public void play() {
        if (Option.onSound != false) {
            mp = MediaPlayer.create(this, R.raw.lagu1);
            mp.start();
            mp.setLooping(true);
        }
    }
}
