package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.DisplayMetrics;

import java.util.ArrayList;
import java.util.Random;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Created by ROG on 04/01/2018.
 */

public class TutorialWorld extends GlWorld {
    Tutorial tuts;
    TutorialPopup tpopup;

    TutorialWorld(Context context) {
        super(context);
        setEGLContextClientVersion(2);
        super.setEGLConfigChooser(8, 8, 8, 8, 16, 0);

        setRenderer(this);
        setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);
        metrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(metrics);
        mContext = context;
        playing = true;
        rand = new Random();

        setTimer();
        setTutorial();
        getEfFect();
        u = 0;
    }

    public void setTutorial() {
        tuts = new Tutorial();
        tuts.getMission(mContext);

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
        tpopup = new TutorialPopup(0.0f, 1.5f, 2f, 0.5f, mContext);
        for (int j = 6; j < blocks.length; j++) {
            for (int i = 0; i < blocks[j].length; i++) {
                blocks[j][i] = new Blocks(horizcount - spaceX, verticount - spaceY, 1, mContext);

            }
        }
        for (int j = 0; j < 6; j++) {
            for (int i = 0; i < 4; i++) {
                blocks[j][i] = new Blocks(horizcount - spaceX, verticount - spaceY, 2, mContext);
                if (j == 2 && i == 2) {
                    blocks[j][i] = new SpecialBlock(horizcount - spaceX, verticount - spaceY, 'o', mContext);
                }
            }
            for (int i = 4; i < blocks[j].length; i++) {
                blocks[j][i] = new Blocks(horizcount - spaceX, verticount - spaceY, 4, mContext);
                if (j == 2 && i == 5) {
                    blocks[j][i] = new SpecialBlock(horizcount - spaceX, verticount - spaceY, 't', mContext);
                }

            }
        }
    }

    public void drawTutorialPopup()

    {
        if (tuts.getMission() != 9) {
            if (tpopup != null) {
                tpopup.draw();
            }

        }
    }

    @Override
    public void onSurfaceChanged(GL10 unused, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
    }

    @Override
    protected void collisionCheck() {
        for (int x = 0; x < horizontal; x++) {
            if (blocks[vertical - 1][x] != null && missile != null && moving == true) {
                if (blocks[vertical - 1][x].onCollision(missile, spaceX, spaceY)) {
                    if (blocks[vertical - 1][x].getblockCode() != '\u0000') {
                        if (blocks[vertical - 1][x].getblockCode() == 't') {
                            if (tuts.getMission() == 6) {
                                timer.addtime(effects.getAddtime());
                                blocks[vertical - 1][x].Destroy(true);
                                timepopup.Start();
                                tuts.setMission(7);
                                if(Option.onSound == true) {

                                    mp[3].start();
                                }
                                Intent intent = new Intent(this.getContext(), TutorialScoreActivity.class);
                                ((Activity) mContext).startActivityForResult(intent, 1);

                            }
                        }
                        if (blocks[vertical - 1][x].getblockCode() == 'o') {
                            if(Option.onSound == true) {

                                mp[2].start();
                            }
                            otopopup.Start();
                            blocks[vertical - 1][x].Destroy(true);
                            isotoeffect = true;
                            if (tuts.getMission() == 5) {
                                tpopup.setIndex(5);
                                tuts.setMission(6);
                            }
                        }
                    } else if (blocks[vertical - 1][x].getColorIndex() == missile.getColorIndex() && blocks[vertical - 1][x].getblockCode() == '\u0000') {
                        if (tuts.getMission() == 0) {
                            blocks[vertical - 1][x].Destroy(true);
                            tuts.setMission(1);
                            tpopup.setIndex(1);
                            //hancur red
                        } else if (tuts.getMission() == 2) {
                            tuts.setMission(1);
                            tpopup.setIndex(1);
                        } else if (tuts.getMission() == 3) {
                            blocks[vertical - 1][x].Destroy(true);
                            tuts.setMission(4);
                            tpopup.setIndex(3);
                        } else if (tuts.getMission() == 4) {
                            blocks[vertical - 1][x].Destroy(true);
                            tuts.setMission(5);
                            tpopup.setIndex(4);
                        }
                        if(Option.onSound == true) {

                            mp[0].start();
                        }


                    } else if (tuts.getMission() == 2 && blocks[vertical - 1][x].getColorIndex() == 4) {
                        tuts.setMission(3);
                        tpopup.setIndex(2);
                    }
                    missile = null;
                    moving = false;
                    stillprocess = true;
                    //colorlist = new ArrayList<Integer>();
                }
            }
        }
    }

    @Override
    public void draw() {

        drawBlocks();
        drawPopup();
        drawText();
        drawTutorialPopup();
        drawMissile();
    }

    @Override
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
    }

    public void onDrawFrame(GL10 unused) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        if (playing) {

            draw();
            update();

        }
    }


    public void setScore() {
        score = new Score();
        score.setScore(0);
    }

    public void setTimer() {
        timer = new GameTimer();
        timer.setIsrunning(true);
        timer.setTask();
        timer.setCountDown(60);


    }

    public void getEfFect() {
        effects = new Effects();
        effects.addTime(5);

    }

    int u;

    @Override
    public void setNewMissile() {
        missile = new Missile(missilewidth);

        if (tuts.getMission() == 1) {
            missile.setColorindex(2);
            missile.colorIndextoColor();
            tuts.setMission(2);

        } else if (tuts.getMission() == 3) {
            missile.setColorindex(4);

            missile.colorIndextoColor();
        } else if (tuts.getMission() == 4) {
            missile.setColorindex(2);
            missile.colorIndextoColor();
        } else {
            colorlist = new ArrayList<Integer>();
            setColorlist();
            missile.setColor(colorlist);
        }
        missile.setX(xtouchb);
        missile.setY(height / 20 * 17 + height / 20);
    }

}
