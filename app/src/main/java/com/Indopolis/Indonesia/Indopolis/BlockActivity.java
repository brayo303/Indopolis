package com.Indopolis.Indonesia.Indopolis;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PixelFormat;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Build;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;


public class BlockActivity extends AppCompatActivity implements View.OnClickListener {

    GlWorld world;
    MediaPlayer mp;
    DisplayMetrics metrics;
    LinearLayout gameView;
    Button menu;
    Tutorial tuts;
int width;
    int height;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setWorld();

    }

    public void setWorld() {
        tuts = new Tutorial();
        if (tuts.getMission(this) < 7) {
            world = new TutorialWorld(this);
        } else {
            world = new BlockWorld(this);
        }
        world.getHolder().setFormat(PixelFormat.TRANSLUCENT);
        world.setBackgroundResource(R.drawable.opening);
        world.setZOrderOnTop(true);

        RelativeLayout game = new RelativeLayout(this);
        LinearLayout gameWidgets = new LinearLayout(this);
        gameView = new LinearLayout(this);
        menu = new Button(this);
        RelativeLayout.LayoutParams lay = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        lay.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);
        lay.addRule(RelativeLayout.ALIGN_PARENT_RIGHT);

        gameView.addView(world);
        metrics = this.getResources().getDisplayMetrics();
        width = metrics.widthPixels;
        height = metrics.heightPixels;
        menu.setWidth(width/4);
        menu.setHeight(height/20);
        menu.setTextSize(metrics.heightPixels/100);
        Drawable a = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                R.drawable.menubutton), width/4, height/20, true));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {


            menu.setBackground(a);
        }else {
            menu.setText("Menu");
        }
        menu.setOnClickListener(this);

        game.addView(gameView);
        gameWidgets.addView(menu);

        game.addView(gameWidgets, lay);
        setContentView(game);
    }

    @Override
    protected void onPause() {
        super.onPause();
        world.pause();
        if(mp!=null) {
            if (mp.isPlaying()) {
                mp.stop();

            }
            mp.release();
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        world.resume();
        play();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            if (resultCode == 1) {
                setResult(3);
                this.finish();

            }
            if (resultCode == 2) {
                world.onResume();
                if (mp.isPlaying()) {
                    mp.stop();


                }
                mp.release();
            }


        }


    }


    public void play() {
        if (Option.onSound != false) {
            mp = MediaPlayer.create(this, R.raw.lagu2);
            mp.start();
            mp.setLooping(true);
        }
    }

    @Override
    public void onClick(View v) {


        Intent intent = new Intent(this, MenuActivity.class);
        startActivityForResult(intent, 1);

    }


}
