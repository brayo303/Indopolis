package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

import java.util.Random;

/**
 * Created by ROG on 26/12/2017.
 */

public class SpecialBlock extends Blocks{
    Random rand;
    int randvalue;
    SpecialBlock(float width , float height , Context context){
        this.height = height;
        this.width = width;
        rand = new Random();
        squareCoords = new float[]{
                -1f, 1f, //0.0f,    top left
                -1f, 1f - (float) height, //0.0f,    bottom left
                (float) width - 1f, 1f - (float) height, //0.0f,    bottom right
                (float) width - 1f, 1f, //0.0f top right kalau 3d hilangkan komen
        };
        setBuffer();
        randvalue = rand.nextInt(2);
        if(randvalue==0) {
            blockcode = 't';
            mTextureDataHandle = loadTexture(context, R.drawable.timeblock);
        }
        if(randvalue==1){
            blockcode = 'o';
            mTextureDataHandle = loadTexture(context, R.drawable.bi);
        }
        colorindex = 5;
    }
    SpecialBlock(float width , float height ,char blockcode, Context context){
        this.height = height;
        this.width = width;
        this.blockcode = blockcode;
        rand = new Random();
        squareCoords = new float[]{
                -1f, 1f, //0.0f,    top left
                -1f, 1f - (float) height, //0.0f,    bottom left
                (float) width - 1f, 1f - (float) height, //0.0f,    bottom right
                (float) width - 1f, 1f, //0.0f top right kalau 3d hilangkan komen
        };
        setBuffer();

        if(blockcode == 't') {

            mTextureDataHandle = loadTexture(context, R.drawable.timeblock);
        }
        if(blockcode == 'o'){

            mTextureDataHandle = loadTexture(context, R.drawable.bi);
        }
        colorindex = 5;
    }

}
