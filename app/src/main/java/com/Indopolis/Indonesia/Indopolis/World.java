package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/**
 * Created by bryan on 8/16/2017.
 */
public abstract class World extends SurfaceView implements Runnable {
    SurfaceHolder holder;//holder
    Canvas canvas;//canvas
    java.lang.Thread Thread = null;//thread
    boolean playing;//playing
    DisplayMetrics metrics;
    Paint paint;
    boolean onpopup;
    static int xtouch;
    static int ytouch;
    Context mcontext;
    double width;
    double height;
    private Object mPauseLock;
    private boolean mPaused;
    private boolean mFinished;
    public World(Context context) {
        super(context);
        holder = getHolder();
        metrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(metrics);
        width = metrics.widthPixels;
        height = metrics.heightPixels;
        paint = new Paint();
        mPauseLock = new Object();
        mPaused = false;
        mFinished = false;
    }

    public void pause() {
        synchronized (mPauseLock) {
            mPaused = true;
        }
    }


    public void resume() {
        synchronized (mPauseLock) {
            mPaused = false;
            mPauseLock.notifyAll();
        }
    }

    @Override
    public abstract void run();


    public void start() {


    playing = true;

    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {

            xtouch = (int) motionEvent.getX();
            ytouch = (int) motionEvent.getY();
            onDown();
        }
        if (motionEvent.getAction() == MotionEvent.ACTION_UP) {
            onUp();
            /*if (onmenu) {
                if (gameButton.onTouch()) {
                    onmenu = false;
                    playing = true;

                }

            }*/

        }

        return true;
    }

    public void stop() {// untuk stop thread

        Thread.interrupt();

        playing = false;
    }
    public abstract void onDown();

    public abstract void onUp();

    public void getpause(){
        synchronized (mPauseLock) {
            while (mPaused) {
                try {
                    mPauseLock.wait();
                } catch (InterruptedException e) {
                }
            }
        }
    }
}
