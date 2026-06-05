package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

/**
 * Created by bryan on 8/23/2017.
 */
public abstract class Frame extends World {

    Frame(Context context) {
        super(context);
        onpopup = true;
        Thread = new Thread(this);
        Thread.start();

    }

}
