package com.Indopolis.Indonesia.Indopolis;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/**
 * Created by bryan on 8/25/2017.
 */
public class GameButton extends Object {
    Paint paint;
    Canvas canvas;
    String text;

    public GameButton(String text) {
        paint = new Paint();
        this.text = text;
    }


    public void drawButton(Canvas canvas) {

        paint.setColor(Color.BLUE);
        canvas.drawRect((int) this.getX(), (int) this.getY(), (int) (this.getX() + this.getWidth()), (int) (this.getY() + this.getHeight()), paint);
        paint.setColor(Color.WHITE);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize((int) this.getHeight() / 2);
        canvas.drawText(text, (int) (this.getX() + this.getWidth() / 2), (int) (this.getY() + this.getHeight() / 4 * 3), paint);
    }
    public void setText(String text){
        this.text = text;
    }

}
