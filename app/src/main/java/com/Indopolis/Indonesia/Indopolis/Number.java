package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

/**
 * Created by ROG on 25/12/2017.
 */

public class Number extends Popup {



    Number(float x, float y, float width, float height, Context context) {
        super(x,y,width,height,context);
        index = 0;
        setUv(5,2);
        setBuffer();
        mTextureDataHandle = loadTexture(context, R.drawable.number);
    }

    public void convChartoUV(char c){
        index = c -48;
        convIndextoUv();
    }

}
