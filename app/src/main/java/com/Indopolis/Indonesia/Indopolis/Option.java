package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.Log;

import java.util.ArrayList;

/**
 * Created by ROG on 22/01/2018.
 */

public class Option extends Frame {
    private ArrayList<GameButton> button;
    public static boolean onSound;
    Option(Context context) {

        super(context);
        mcontext = this.getContext();
        width = metrics.widthPixels / 4 * 3;
        height = metrics.heightPixels / 4 * 3;

        button = new ArrayList<GameButton>();
        Log.d("e:", "" + width);
        if(onSound !=false) {
            button.add(new GameButton("Sound Off"));
        }
        else if(onSound == false) {
            button.add(new GameButton("Sound On"));
        }
        button.add(new GameButton("Resume"));
        button.add(new GameButton("Exit"));
        for (int i = 0; i < button.size(); i++) {
            button.get(i).setX(width / 10);
            button.get(i).setY(height / 10 * i * 3 + height / 10);
            button.get(i).setWidth(width / 10 * 8);
            button.get(i).setHeight(height / 10 * 2);
        }

    }

    @Override
    public void run() {
        while (onpopup) {
            draw();
            getpause();

        }
    }

    public void draw() {
        if (holder.getSurface().isValid()) {

            canvas = holder.lockCanvas();
            canvas.drawColor(Color.RED);
            for (int i = 0; i < button.size(); i++) {
                button.get(i).drawButton(canvas);
            }
            holder.unlockCanvasAndPost(canvas);

        }
    }

    public void onUp() {

    }

    public void onDown() {
        if (button.get(0).onTouch()) {
            if(onSound!=false){
                onSound = false;
                Log.d("s","sound");
                button.get(0).setText("Sound On");
            }
            else {
                onSound = true;
                button.get(0).setText("Sound Off");
            }
        }
        if (button.get(1).onTouch()) {
            ((Activity) mcontext).setResult(3);
            ((Activity) mcontext).finish();
            onpopup = false;
            stop();

        }
        if (button.get(2).onTouch()) {
            ((Activity) mcontext).setResult(2);
            ((Activity) mcontext).finish();

            onpopup = false;
            stop();

        }
    }
}
