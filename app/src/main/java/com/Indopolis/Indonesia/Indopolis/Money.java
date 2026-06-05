package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;
import android.util.Log;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Created by bryan on 9/29/2017.
 */
public class Money {
    int money;
    FileInputStream fin;
    FileOutputStream fout;
    ObjectOutputStream oos;
    ObjectInputStream ois;
    public void addMoney(int add){
        this.money+=add;
        Log.d(""+add,"add");
    }
    public void minMoney(int min){
        this.money-=min;
    }

    public void LoadMoney(Context context){

        try {
            fin = context.openFileInput("money");
            ois = new ObjectInputStream(fin);
            this.money = ois.readInt();
            ois.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }
    public void Save(Context context) {
        try {
Log.d("save",money+"");
            fout = context.openFileOutput("money", Context.MODE_PRIVATE);
            oos = new ObjectOutputStream(fout);

            oos.flush();
            oos.writeInt(money);
            oos.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public int getMoney(){
        return money;
    }
    }
