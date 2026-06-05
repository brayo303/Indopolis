package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;
import android.media.MediaPlayer;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Created by ROG on 04/01/2018.
 */

public abstract class GlWorld extends GLSurfaceView implements GLSurfaceView.Renderer {
    DisplayMetrics metrics;
    boolean playing;
    int horizontal;
    int vertical;
    float spaceX;
    float spaceY;
    float width;
    float height;
    float horizcount;
    float verticount;
    boolean stillprocess;
    boolean moving;
    boolean onTap;
    final float missilewidth = 0.05f;
    Context mContext;
    boolean islegalcolor;
    boolean isotoeffect;
    List<Integer> colorlist;
    Random rand;
    Effects effects;
    Explosion explosions[][];
    TimePopup timepopup;
    OtoPopup otopopup;
    GameTimer timer;
    Score score;
    Text text;
    Text text2;
    TimeScoreImage tsImage;
    TimeScoreImage tsImage2;
    boolean isoneffect;
    MediaPlayer[] mp;

    public GlWorld(Context context) {
        super(context);
        isoneffect = false;
        moving = false;

    }

    @Override
    public abstract void onSurfaceChanged(GL10 unused, int width, int height);


    @Override
    public abstract void onSurfaceCreated(GL10 unused, EGLConfig config);

    public void setSfx() {
        mp = new MediaPlayer[4];

        mp[0] = MediaPlayer.create(this.getContext(), R.raw.scoreadd);
        mp[1] = MediaPlayer.create(this.getContext(), R.raw.oto);
        mp[2] = MediaPlayer.create(this.getContext(), R.raw.miss);
        mp[3] = MediaPlayer.create(this.getContext(), R.raw.healthadd);


    }

    public abstract void onDrawFrame(GL10 unused);

    int xtouch;
    int ytouch;

    protected Blocks blocks[][];
    protected Missile missile;
    float xtouchb;
    float ytouchb;

    public void onDown() {

        if (playing) {
            xtouchb = xtouch / (float) metrics.widthPixels * 2.0f;
            ytouchb = ytouch / (float) metrics.heightPixels * 2.0f;
            if (missile != null && moving == false) {
                if (ytouchb < height && height / 20 * 14 < ytouchb && xtouchb > spaceX && (width - spaceX) > xtouchb) {
                    moving = true;
                    Log.d("move", "move");

                    //ship.setX(xtouch - ship.getWidth() / 2);
                    //ship.setY(ytouch);
                    //if (missile.isMoving() != true) {
                    missile.setX(xtouchb);
                    missile.setY(ytouchb);
                    missile.setSpeed((effects.getDecreasereloadtime() + 20) * height / 1080);

                    //}
                }
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {

        if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {

            xtouch = (int) motionEvent.getX();
            ytouch = (int) motionEvent.getY();
            onDown();
        }
        if (motionEvent.getAction() == MotionEvent.ACTION_UP) {
            //onUp();
            /*if (onmenu) {
                if (gameButton.onTouch()) {
                    onmenu = false;
                    playing = true;

                }

            }*/

        }

        return true;
    }

    public void update() {
        if (moving) {

            if (missile != null) {

                missile.move();


            }

        }

        reload();


        collisionCheck();
        if (isotoeffect != true && isoneffect != true) {
            RelatedBlockCheck();


        } else if (isotoeffect == true) {
            otoeffect();
        }
        for (int y = 0; y < blocks.length; y++) {
            for (int x = 0; x < blocks[y].length; x++) {
                if (blocks[y][x] != null) {
                    if (blocks[y][x].isDestroy() == true) {
                        blocks[y][x] = null;
                        if (isotoeffect != true) {
                            explosions[y][x].Start();
                        }

                        haveexploded = false;
                        score.addScore(1);
                        text.setText("" + score.getScore());

                    }
                }
            }
        }
        explodeCheck();
        int n[] = new int[horizontal];
        for (int x = 0; x < horizontal; x++) {
            n[x] = 0;
            for (int y = vertical - 1; y >= 0; y--) {
                if (blocks[y][x] == null) {
                    n[x] += 1;
                }
                if (blocks[y][x] != null && blocks[y + n[x]][x] == null) {
                    blocks[y + n[x]][x] = blocks[y][x];
                    blocks[y][x] = null;
                }

            }
        }
        float blocksX;
        float blocksY;
        int b;
        for (int x = 0; x < horizontal; x++) {
            blocksX = spaceX + x * horizcount;
            b = 0;
            if (n[x] != vertical) {
                for (int y = vertical - 1; y >= 0; y--) {

                    if (blocks[y][x] == null) {
                        if (rand.nextInt(100) == 2) {
                            blocks[y][x] = new SpecialBlock(horizcount - spaceX, verticount - spaceY, mContext);
                        } else {
                            blocks[y][x] = new Blocks(horizcount - spaceX, verticount - spaceY, mContext);
                        }
                        blocks[y][x].setX(blocksX);
                        //first vertical untuk mengetahui yang atas dan bawah
                        //if(first[x]>=vertical/2) {
                        blocks[y][x].setY(blocks[n[x]][x].getY() - verticount * (n[x] + b));
                        b++;
                        //}
                        /*else{
                            blocks[y][x].setY(blocks[n[x]][x].getY() - verticount * (n[x] - y));
                        }*/
                    }
                }
            } else if (n[x] == vertical) {
                for (int y = 0; y < vertical; y++) {
                    blocksY = spaceY + y * verticount;

                    if (blocks[y][x] == null) {
                        if (rand.nextInt(100) == 2) {
                            blocks[y][x] = new SpecialBlock(horizcount - spaceX, verticount - spaceY, mContext);
                        } else {
                            blocks[y][x] = new Blocks(horizcount - spaceX, verticount - spaceY, mContext);
                        }
                        blocks[y][x].setX(blocksX);
                        blocks[y][x].setY(blocksY - verticount * n[x]);
                    }
                }
            }

            for (int y = 0; y < vertical; y++) {
                blocksY = spaceY + y * verticount;

                if (blocks[y][x] != null && haveexploded == true) {
                    blocks[y][x].moveTo(blocksY);
                    blocks[y][x].setX(blocksX);

                }

            }
        }


    }

    public static int loadShader(int type, String shaderCode) {
        int shader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader, shaderCode);
        GLES20.glCompileShader(shader);
        return shader;
    }

    protected void collisionCheck() {
        //cek colision dan tag
        for (int x = 0; x < horizontal; x++) {
            if (blocks[vertical - 1][x] != null && missile != null && moving == true) {
                if (blocks[vertical - 1][x].onCollision(missile, spaceX, spaceY)) {
                    if (blocks[vertical - 1][x].getblockCode() != '\u0000') {
                        if (blocks[vertical - 1][x].getblockCode() == 't') {
                            if (Option.onSound == true) {
                                if(mp[3]!=null) {
                                    mp[3].seekTo(0);
                                    mp[3].start();
                                }
                            }
                            timer.addtime(effects.getAddtime());
                            blocks[vertical - 1][x].Destroy(true);
                            timepopup.Start();
                            isoneffect = true;

                        }
                        if (blocks[vertical - 1][x].getblockCode() == 'o') {
                            otopopup.Start();
                            blocks[vertical - 1][x].Destroy(true);
                            isotoeffect = true;


                        }
                    } else if (blocks[vertical - 1][x].getColorIndex() == missile.getColorIndex() && blocks[vertical - 1][x].getblockCode() == '\u0000') {
                        blocks[vertical - 1][x].Destroy(true);
                        isoneffect = false;

                        if (Option.onSound == true) {
                            if(mp[0]!=null) {
                                mp[0].seekTo(0);
                                mp[0].start();
                            }
                        }

                    } else {
                        timer.minTime(1);
                        if (Option.onSound == true) {
                            if(mp[2]!=null) {
                                mp[2].seekTo(0);
                                mp[2].start();
                            }
                        }
                    }

                    missile = null;
                    moving = false;
                    stillprocess = true;
                    //colorlist = new ArrayList<Integer>();
                }
            }

        }
    }

    private void RelatedBlockCheck() {
        //cek penyebaran  dan tag;
        while (stillprocess) {
            for (int i = 0; i < 2; i++) {
                stillprocess = false;
                for (int y = blocks.length - 1; y >= 0; y--) {
                    for (int x = 0; x < blocks[y].length; x++) {
                        if (blocks[y][x].isDestroy() == false) {
                            if (y != blocks.length - 1) {
                                if (blocks[y][x].getColorIndex() == blocks[y + 1][x].getColorIndex() && blocks[y + 1][x].isDestroy() == true) {
                                    blocks[y][x].Destroy(true);
                                    stillprocess = true;
                                }
                            }
                            if (x != 0) {
                                if (blocks[y][x].getColorIndex() == blocks[y][x - 1].getColorIndex() && blocks[y][x - 1].isDestroy() == true) {
                                    blocks[y][x].Destroy(true);
                                    stillprocess = true;
                                }
                            }
                        }

                    }
                }
                for (int y = 0; y < blocks.length; y++) {
                    for (int x = blocks[y].length - 1; x >= 0; x--) {
                        if (blocks[y][x].isDestroy() == false) {
                            if (y != 0) {
                                if (blocks[y][x].getColorIndex() == blocks[y - 1][x].getColorIndex() && blocks[y - 1][x].isDestroy() == true) {
                                    blocks[y][x].Destroy(true);
                                    stillprocess = true;
                                }
                            }
                            if (x != blocks[y].length - 1) {
                                if (blocks[y][x].getColorIndex() == blocks[y][x + 1].getColorIndex() && blocks[y][x + 1].isDestroy() == true) {
                                    blocks[y][x].Destroy(true);
                                    stillprocess = true;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    boolean haveexploded;

    private void explodeCheck() {
        isotoeffect = false;
        if (haveexploded == false) {
            haveexploded = true;
            for (int y = 0; y < blocks.length; y++) {
                for (int x = 0; x < blocks[y].length; x++) {
                    if (explosions[y][x].getFinish() == false) {
                        haveexploded = false;
                    }
                }
            }
        }
    }

    public void reload() {

        if (missile == null) {


            setNewMissile();

        }


    }

    public void setMissile() {
        missile = new Missile(missilewidth);
        colorlist = new ArrayList<Integer>();
        setColorlist();
        missile.setColor(colorlist);
        missile.setX(width / 20 * 19);
        missile.setY(height / 20 * 17 + height / 20);
    }


    public void setNewMissile() {
        missile = new Missile(missilewidth);
        colorlist = new ArrayList<Integer>();
        setColorlist();
        missile.setColor(colorlist);
        missile.setX(xtouchb);
        missile.setY(height / 20 * 17 + height / 20);
    }

    public void otoeffect() {
        if (Option.onSound == true) {

            if (mp[1] != null) {
                mp[1].seekTo(0);
                mp[1].start();
            }

        }

        for (int y = 0; y < blocks.length; y++) {
            for (int x = 0; x < blocks[y].length; x++) {

                if (blocks[y][x].getblockCode() != 't') {
                    blocks[y][x].Destroy(true);
                    score.addScore((effects.getFevermultiplier() / 5));

                }


            }
        }
    }

    public void setColorlist() {
        for (int x = 0; x < horizontal; x++) {
            islegalcolor = true;
            for (int color : colorlist) {
                if (blocks[vertical - 1][x].getColorIndex() == color) {
                    islegalcolor = false;
                }
            }
            if (islegalcolor && blocks[vertical - 1][x].getColorIndex() != 5) {
                colorlist.add(blocks[vertical - 1][x].getColorIndex());
            }

        }
    }

    public void setPopup() {
        explosions = new Explosion[vertical][horizontal];
        timepopup = new TimePopup(0.5f, 0.2f, 1f, 1f, mContext);
        otopopup = new OtoPopup(0.0f, 0.0f, 2f, 1.2f, mContext);
    }

    public void setText() {
        tsImage = new TimeScoreImage(0.0f, 1.8f, 0.5f, 0.2f, mContext, 's');
        tsImage2 = new TimeScoreImage(0.0f, 1.6f, 0.5f, 0.2f, mContext, 't');
        text = new Text(0.5f, 1.8f, 0.2f, 0.2f, mContext);
        text2 = new Text(0.5f, 1.6f, 0.2f, 0.2f, mContext);
    }

    public void setBlocksPosition() {
        float blocksX;
        float blocksY;
        for (int j = 0; j < blocks.length; j++) {
            blocksY = spaceY + j * verticount;
            for (int i = 0; i < blocks[j].length; i++) {
                if (blocks[j][i] != null) {
                    blocksX = spaceX + i * horizcount;
                    blocks[j][i].setX(blocksX);
                    blocks[j][i].setY(height / 20 * 17 + height / 20);
                    explosions[j][i] = new Explosion(blocksX, blocksY, horizcount - spaceX, verticount - spaceY, mContext);
                }

            }
        }
    }


    public void draw() {
        drawMissile();
        drawBlocks();
        drawPopup();
        drawText();


    }

    public void drawPopup() {
        for (int j = 0; j < explosions.length; j++) {
            for (int i = 0; i < explosions[j].length; i++) {
                if (explosions[j][i].getFinish() == false) {
                    explosions[j][i].draw();
                    explosions[j][i].animate(false);
                }

            }

        }
        if (timepopup.getFinish() == false) {
            timepopup.draw();
            timepopup.animate(3);
        }
        if (otopopup.getFinish() == false) {
            otopopup.draw();
            otopopup.animate(false);
        }
    }

    public void drawText() {
        if (tsImage != null) {
            tsImage.draw();
        }
        if (tsImage2 != null) {
            tsImage2.draw();
        }
        if (text != null) {
            text.draw();
        }
        if (text2 != null) {
            text2.draw();
            text2.setText(timer.getSecondleft() + "");
        }

    }

    public void drawMissile() {
        if (missile != null) {

            missile.draw();
        }
    }

    public void drawBlocks() {
        for (int y = 0; y < blocks.length; y++) {
            for (int x = 0; x < blocks[y].length; x++) {
                if (blocks[y][x] != null) {
                    blocks[y][x].draw();
                }
            }
        }
    }

    public void pause() {

        playing = false;
        timer.setIsrunning(false);
    }

    public void resume() {
        playing = true;

    }

    public void releaseSound() {
        for (MediaPlayer m : mp) {
            m.stop();
            m.release();
        }
    }


}
