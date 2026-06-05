package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.Log;

/**
 * Created by bryan on 9/9/2017.
 */
public class ScoreScreen extends Frame {
    GameButton button;
    Score score;
    boolean onhi;
    Money money;


    ScoreScreen(Context context) {
        super(context);
        mcontext = this.getContext();
        onhi = false;
        score = new Score();
        money = new Money();
        money.LoadMoney(context);
        score.setScore(0);
        score.setScore(((Activity) context).getIntent().getIntExtra("Score", 0));
        if (score.getScore() > score.Load(context) && score.getScore() != 0) {
            score.Save(context);
            onhi = true;
            Log.d(score.Load(context) + "", "load");
        }
        setGameButton();


    }

    public void setGameButton() {
        button = new GameButton("Continue");
        button.setX(width / 10);
        button.setY(height / 10 );
        button.setWidth(width / 10 * 8);
        button.setHeight(height / 5);
    }

    @Override
    public void run() {
        while (onpopup) {
            draw();
        }
    }

    public void onUp() {

    }

    public void onDown() {
        if (button.onTouch()) {
            ((Activity) mcontext).setResult(1);
            ((Activity) mcontext).finish();

            onpopup = false;
            money.addMoney((score.getScore()) * ((Activity) mcontext).getIntent().getIntExtra("addMoneyPercentage", 0)/100+
                    ((Activity) mcontext).getIntent().getIntExtra("addMoney", 0)+score.getScore());
            money.Save(mcontext);

        }
    }

    public void draw() {
        if (holder.getSurface().isValid()) {
            canvas = holder.lockCanvas();
            paint.setColor(Color.BLACK);
            paint.setTextAlign(Paint.Align.CENTER);
            if (onhi == true) {
                canvas.drawColor(Color.GREEN);
                paint.setTextSize((float) height / 8);
                canvas.drawText("new ", (int) width / 2, (int) height / 10 * 5, paint);
                canvas.drawText("Hi-Score:", (int) width / 2, (int) height / 10 * 7, paint);
                canvas.drawText("" + score.getScore(), (int) width / 2, (int) height / 10 * 9, paint);
            }
            if (onhi == false) {
                canvas.drawColor(Color.rgb(209, 250, 255));
                paint.setTextSize((float) height / 5);
                canvas.drawText("Score:", (int) width / 2, (int) height / 10 * 6, paint);
                paint.setTextSize((float) height / 8);
                canvas.drawText("" + score.getScore(), (int) width / 2, (int) height / 10 * 8, paint);
            }


            button.drawButton(canvas);
            holder.unlockCanvasAndPost(canvas);

        }
    }

}



