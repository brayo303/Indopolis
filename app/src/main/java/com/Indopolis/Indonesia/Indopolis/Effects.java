package com.Indopolis.Indonesia.Indopolis;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Created by ROG on 07/12/2017.
 */

public class Effects implements Parcelable {
    int percentage;
    int addtime;
    int addmoney;
    int fevermultiplier;
    int addmoneypercentage;
    int addstartingtime;
    int decreasereloadtime;
    int addScore;

    public Effects() {

    }

    public Effects(Parcel in) {
        percentage = in.readInt();
        addtime = in.readInt();
        addmoney = in.readInt();
        fevermultiplier = in.readInt();
        addmoneypercentage = in.readInt();
        addstartingtime = in.readInt();
        decreasereloadtime = in.readInt();
        addScore = in.readInt();
    }

    public void addPercentage(int percentage) {
        this.percentage += percentage;
    }

    public void addTime(int addtime) {
        this.addtime += addtime;
    }

    public static final Creator<Effects> CREATOR
            = new Creator<Effects>() {
        public Effects createFromParcel(Parcel in) {
            return new Effects(in);
        }

        public Effects[] newArray(int size) {
            return new Effects[size];
        }
    };

    public void addMoney(int addmoney) {
        this.addmoney = addmoney;
    }

    public void addMoneyPercentage(int addmoneypercentage) {
        this.addmoneypercentage = addmoneypercentage;
    }

    public void addStartingtime(int addstartingtime) {
        this.addstartingtime = addstartingtime;
    }

    public void fever(int fevermultiplier) {
        this.fevermultiplier = fevermultiplier;
    }


    public void setDecreasereloadtime(int decreasereloadtime) {
        this.decreasereloadtime = decreasereloadtime;
    }

    public Effects getEffect() {
        return this;
    }

    public int getPercentage() {
        return percentage;
    }

    public int getAddtime() {
        return addtime;
    }

    public int getAddstartingtime() {
        return addstartingtime;
    }

    public int getDecreasereloadtime() {
        return decreasereloadtime;
    }

    public int getAddScore() {
        return addScore;
    }

    public int getAddmoney() {
        return addmoney;
    }

    public int getAddmoneypercentage() {
        return addmoneypercentage;
    }

    public int getFevermultiplier() {
        return fevermultiplier;
    }

    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(percentage);
        out.writeInt(addtime);
        out.writeInt(addmoney);
        out.writeInt(fevermultiplier);
        out.writeInt(addmoneypercentage);
        out.writeInt(addstartingtime);
        out.writeInt(decreasereloadtime);
        out.writeInt(addScore);
    }

    public int describeContents() {
        return 0;
    }
}
