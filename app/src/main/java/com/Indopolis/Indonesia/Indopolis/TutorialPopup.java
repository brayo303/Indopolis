package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

/**
 * Created by ROG on 05/01/2018.
 */

public class TutorialPopup extends Popup {
    TutorialPopup(float x , float y , float width , float height , Context context){
        super(x,y,width,height,context);
        maxindex = 11;
        index = 0;

        setUv(3,2);
        setBuffer();
        mTextureDataHandle = loadTexture(context, R.drawable.tutorial);


    }
    public void setIndex(int index){
        this.index = index;
        convIndextoUv();
    }
}
