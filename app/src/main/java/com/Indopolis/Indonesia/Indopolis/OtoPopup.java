package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

/**
 * Created by ROG on 31/12/2017.
 */

public class OtoPopup extends Popup {
    OtoPopup(float x , float y , float width , float height , Context mContext){
        super(x,y,width,height,mContext);
        maxindex = 19;
        index = 0;

        setUv(4,5);
        setBuffer();
        mTextureDataHandle = loadTexture(context, R.drawable.zotosprites);
    }
}
