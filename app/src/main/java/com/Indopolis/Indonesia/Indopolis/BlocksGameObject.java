package com.Indopolis.Indonesia.Indopolis;

import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Created by ROG on 28/10/2017.
 */

public class BlocksGameObject {
    protected FloatBuffer vertexBuffer;
    protected ShortBuffer drawListBuffer;
    protected FloatBuffer TextureBuffer;

    protected boolean ismoving;
    protected List<Integer> colorlist;
    protected int index;
    protected int colorindex;
    protected Random rand;
    protected float x;
    protected float y;
    protected float dx;
    protected float dy;
    protected float height;
    protected float width;
    protected float color[] = {255.0f, 255.0f, 255.0f, 1.0f};
    protected final short drawOrder[] = {0, 1, 2, 0, 2, 3};

    BlocksGameObject() {

        ismoving = false;
    }

    public void move() {
        x += dx;
        y += dy;
        ismoving = true;
    }

    public void setSpeed(float speed) {
        dy = -speed;
    }

    public void setColorindex(int index) {
        colorindex = index;
    }

    public void setColor() {
        rand = new Random();
        colorindex = rand.nextInt(5);


    }

    public void colorIndextoColor() {
        if (colorindex == 0) {
            color = new float[]{0.0f, 255.0f, 0f, 1.0f};
        }
        if (colorindex == 1) {
            color = new float[]{255.0f, 0.0f, 0f, 1.0f};
        }
        if (colorindex == 2) {
            color = new float[]{0f, 0.0f, 255.0f, 1.0f};
        }
        if (colorindex == 3) {
            color = new float[]{0f, 0.0f, 0.0f, 1.0f};
        }
        if (colorindex == 4) {
            color = new float[]{255.0f, 255.0f, 255.0f, 1.0f};
        }
    }

    public void setColor(List<Integer> colorlist) {
        rand = new Random();
        this.colorlist = new ArrayList<Integer>(colorlist);
        if (this.colorlist.size() != 0) {
            index = rand.nextInt(this.colorlist.size());
            colorindex = colorlist.get(index);
        }
        colorIndextoColor();
    }


    public void setColor(float[] color) {
        this.color = color;
    }

    public int getColorIndex() {
        return colorindex;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public boolean onCollision(BlocksGameObject blocksGameObject) {
        if (blocksGameObject.getY() <= y + height && blocksGameObject.getY() >= y && blocksGameObject.getX() + (blocksGameObject.width / 2) <= x + width && blocksGameObject.getX() + (blocksGameObject.width / 2) > x) {
            return true;
        } else {
            return false;
        }
    }

    public void destroy() {

    }


    public boolean isMoving() {
        return ismoving;
    }
}
