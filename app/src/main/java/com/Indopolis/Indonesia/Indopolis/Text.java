package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

import java.util.ArrayList;

/**
 * Created by ROG on 08/11/2017.
 */

public class Text {
    ArrayList<Number> number;
    TimeScoreImage timeScoreImage;
    String text;
    float x;
    float y;
    float width;
    float height;
    Context mContext;

    Text(float x, float y, float width, float height, Context mContext) {
        number = new ArrayList<>();

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.mContext = mContext;

    }

    public void setText(String text) {
        this.text = text;
        while (text.length() > number.size()) {
            //for(int i = 0 ; i)
            number.add(new Number(x, y, width, height, mContext));
            x += width;
        }

        for (int x = 0; x < text.length(); x++) {

            number.get(x).convChartoUV(text.charAt(x));

        }
    }

    public void draw() {
        for (int x = 0; x < number.size(); x++) {
            if (x<text.length()) {
                number.get(x).draw();
            }
        }
    }

}
