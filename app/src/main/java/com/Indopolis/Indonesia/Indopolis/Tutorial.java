package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Created by ROG on 03/01/2018.
 */

public class Tutorial {
    int mission;
    FileInputStream fin;
    ObjectInputStream ois;
    FileOutputStream fout;
    ObjectOutputStream oos;
    public int getMission(Context context){
        try{
            fin = context.openFileInput("tutorial");
            ois = new ObjectInputStream(fin);
            mission = ois.readInt();
            ois.close();
        }

        catch(Exception e){

        }
        return mission;
    }
    public void Save(Context context) {
        try {
            fout = context.openFileOutput("tutorial", Context.MODE_PRIVATE);
            oos = new ObjectOutputStream(fout);
            oos.writeInt(mission);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void setMission(int mission){
        this.mission = mission;
    }
    public int getMission(){
        return mission;
    }
}
