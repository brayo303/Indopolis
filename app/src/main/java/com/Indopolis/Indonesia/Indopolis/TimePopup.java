package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

/**
 * Created by ROG on 27/12/2017.
 */

public class TimePopup extends Popup {
    TimePopup(float x, float y , float width , float height , Context context){
        super(x,y,width,height,context);
        maxindex = 11;
        index = 0;

        setUv(4,3);
        setBuffer();
        mTextureDataHandle = loadTexture(context, R.drawable.ztimesprite);
    }
}
