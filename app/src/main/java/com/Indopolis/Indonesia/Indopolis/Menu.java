package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.Log;

import java.util.ArrayList;

/**
 * Created by bryan on 9/9/2017.
 */
public class Menu extends Frame {
    ArrayList<GameButton> button;

    Menu(Context context) {

        super(context);
        mcontext = this.getContext();
        width = metrics.widthPixels / 4 * 3;
        height = metrics.heightPixels / 4 * 3;

        button = new ArrayList<GameButton>();
        Log.d("e:", "" + width);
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
            ((Activity) mcontext).finish();
            ((Activity) mcontext).setResult(2);
            onpopup = false;
            stop();
        }
        if (button.get(1).onTouch()) {
            ((Activity) mcontext).setResult(1);
            ((Activity) mcontext).finish();
            onpopup = false;
            stop();

        }
    }

}
