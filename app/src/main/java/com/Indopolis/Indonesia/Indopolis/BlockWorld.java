package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.DisplayMetrics;
import android.view.MotionEvent;

import java.util.Random;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Created by ROG on 25/10/2017.
 */

public class BlockWorld extends GlWorld {

    boolean isTap;
int schedule;
    public BlockWorld(Context context) {
        super(context);
        setEGLContextClientVersion(2);
        super.setEGLConfigChooser(8, 8, 8, 8, 16, 0);

        setRenderer(this);
        setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);
        metrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(metrics);
        mContext = context;
        getEfFect();
        rand = new Random();
        setTimer();


    }

/*private void setTimerSpeed(){
    if(score.getScore()>1600&&schedule!=5){
        timer.setTimerSpeed(300);
        schedule=4;
    }
    else if(score.getScore()>800&&schedule!=4){
        timer.setTimerSpeed(400);
        schedule=4;
    }
    else if(score.getScore()>400&&schedule!=3){
        timer.setTimerSpeed(600);
        schedule=3;
    }
    else if(score.getScore()>200&&schedule!=2){
        timer.setTimerSpeed(900);
        schedule = 2;
    }
    else if(score.getScore()>100&&schedule!=1){
        timer.setTimerSpeed(900);
        schedule = 1;
    }
}*/

    public void onSurfaceCreated(GL10 unused, EGLConfig config) {


        GLES20.glEnable(GLES20.GL_CULL_FACE);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        setSfx();
        moving = false;
        setBlocks(8, 8);
        setBlocksPosition();
        setMissile();

        setScore();
        setText();


        playing = true;
        timer.start();
    }

    public void getEfFect() {
        effects = (Effects) ((Activity) mContext).getIntent().getParcelableExtra("effect");

    }

    public void resume() {
        super.resume();
        if (isTap == true) {
            timer.setIsrunning(true);
        }
    }

    public void onDrawFrame(GL10 unused) {

        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        if (timer != null) {
            if (timer.getSecondleft() <= 0) {
                if (timer.isrunning) {

                    timer.setIsrunning(false);
                    score.addScore(score.getScore() * effects.getPercentage() / 100 + effects.getAddScore());
                    Intent intent = new Intent(mContext, ScoreScreenActivity.class);
                    intent.putExtra("Score", score.getScore());
                    intent.putExtra("addMoney", effects.getAddmoney());
                    intent.putExtra("addMoneyPercentage", effects.getAddmoneypercentage());

                    ((Activity) mContext).startActivityForResult(intent, 1);
                    // mcontext.startActivity(intent);
                    this.pause();

                }
            }
        }
        if (playing) {
            update();
            draw();
//setTimerSpeed();

        }

        //Log.d("playing:", playing + "");
    }

    @Override
    public void onSurfaceChanged(GL10 unused, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
    }


    public void setBlocks(int horizontal, int vertical) {
        this.horizontal = horizontal;
        this.vertical = vertical;
        blocks = new Blocks[vertical][horizontal];
        spaceX = 2.0f / (horizontal * 20);
        spaceY = 2.0f / (horizontal * 20);
        width = 2.0f - spaceX;
        height = 2.0f + spaceY;
        horizcount = width / horizontal;
        verticount = height / vertical / 20 * 14;
        setPopup();
        for (int j = 0; j < blocks.length; j++) {
            for (int i = 0; i < blocks[j].length; i++) {
                if (rand.nextInt(25) == 2) {
                    blocks[j][i] = new SpecialBlock(horizcount - spaceX, verticount - spaceY, mContext);
                } else {
                    blocks[j][i] = new Blocks(horizcount - spaceX, verticount - spaceY, mContext);
                }
            }
        }


    }


    public void setScore() {
        score = new Score();
        score.setScore(0);
    }

    public void setTimer() {
        timer = new GameTimer();
        timer.setTask();
        timer.setCountDown(50 + effects.getAddstartingtime());


    }


    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {
            timer.setIsrunning(true);
            isTap = true;
        }
        return super.onTouchEvent(motionEvent);
    }
}

