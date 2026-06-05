package com.Indopolis.Indonesia.Indopolis;


import android.content.Context;
import android.util.Log;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Created by bryan on 8/9/2017.
 */
public class Score {
    FileOutputStream fout;
    FileInputStream fin;
    ObjectOutputStream oos;
    ObjectInputStream ois;
    int score;
    int hiscore;

    public void setScore(int score) {
        this.score = score;
    }

    public void addScore(int addscore) {
        this.score += addscore;
    }

    public int getScore() {
        return score;
    }

    public void Save(Context context) {
        try {
            fout = context.openFileOutput("Hi", Context.MODE_PRIVATE);
            oos = new ObjectOutputStream(fout);
            oos.flush();
            Log.d("wscore:",score+"");
            oos.writeInt(score);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int Load(Context context) {
        try {
            fin = context.openFileInput("Hi");
            ois = new ObjectInputStream(fin);

            hiscore = ois.readInt();
            ois.close();
            Log.d("p", "" + hiscore);
            return hiscore;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }


    }
}
