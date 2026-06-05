package com.Indopolis.Indonesia.Indopolis;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;

import java.io.Serializable;

/**
 * Created by bryan on 8/13/2017.
 */
public abstract class Building extends Object implements Serializable {

    int image;
    double ratio;
    int level;
    char type;
    int price;
    int maxlevel = 5;
    String effects;

public abstract void setEffectText();


    protected void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price * 2 + 7;
        }
    }

    protected void setEffectText(String effects) {
        this.effects = effects;
    }

    protected String getEffectsText() {
        return effects;
    }

    public int getMaxlevel()

    {
        return maxlevel;
    }

    public int getLevel() {
        return level;
    }

    protected void addPrice() {
        price = price * 2 + 7;
    }

    protected void setImage(int image) {
        this.image = image;

    }

    protected int getPrice() {
        return price;
    }

    protected void setType(char type) {
        this.type = type;
    }

    protected void setLevel(int level) {
        this.level = level;
    }

    protected int getlevel() {
        return this.level;
    }

    protected void addLevel() {
        level += 1;
    }

    protected int getImage() {
        return image;
    }

    protected Character getType() {
        return type;
    }

    protected boolean isTransparent(Bitmap bitmap, Building building) {
        int bxtouch = World.xtouch - (int) building.getX();
        int bytouch =
                World.ytouch - (int) building.getY();
        Log.d("" + bxtouch, "" + bytouch);

        if (bitmap.getPixel(bxtouch, bytouch) != Color.TRANSPARENT) {
            return false;
        } else {
            return true;
        }
    }

    protected void setImage() {

    }

    ;

    protected abstract void setEffect(Effects effect);

}

