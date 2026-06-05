package com.Indopolis.Indonesia.Indopolis;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

public class Achievment extends AppCompatActivity {

    Drawable d;
    RelativeLayout relativeLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;
        char b = this.getIntent().getCharExtra("type",'s');
        relativeLayout = new RelativeLayout(this);

        if (b== 'm') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h9), width , height , true));

        }
        if (b == 'p') {

            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h7), width , height , true));
        }
        if (b == 's') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h6), width , height , true));
        }
        if (b == 't') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h2), width , height , true));
        }
        if (b == 'b') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h3), width , height , true));
        }
        if (b == 'g') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h1), width , height , true));
        }
        if (b == 'a') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h8), width , height , true));
        }
        if (b == 'k') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h5), width , height , true));
        }
        if (b== 'j') {
            d = new BitmapDrawable(this.getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.h4), width , height , true));
        }
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1)
        relativeLayout.setBackground(d);
        setContentView(relativeLayout);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {

        if (event.getAction() == MotionEvent.ACTION_DOWN){
            setResult(1);
            this.finish();

            return true;

        }
        else {
            return false;
        }
    }
}
