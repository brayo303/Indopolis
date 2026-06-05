package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

/**
 * Created by ROG on 15/01/2018.
 */

public class TimeScoreImage extends Popup {
    TimeScoreImage(float x, float y, float width, float height, Context context , char type) {
        super(x,y,width,height,context);
        index = 0;
        setUv(1,1);
        setBuffer();
        if(type =='s') {
            mTextureDataHandle = loadTexture(context, R.drawable.score);
        }
        if(type =='t') {
            mTextureDataHandle = loadTexture(context, R.drawable.time);
        }
    }



}
