package com.Indopolis.Indonesia.Indopolis;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Created by bryan on 9/8/2017.
 */
public class GameTimer {
    Timer timer;
    int countdown;
    int secleft;
    boolean isrunning;
    TimerTask timerTask;
    int speed;
int counter;
    GameTimer() {
        timer = new Timer();

        speed = 1000;
        counter = 0;
        timerTask = new TimerTask() {
            @Override
            public void run() {
                if (isrunning) {
                    if(speed<=counter) {
                        secleft--;

                        counter = 0;
                    }
                    counter+=100;
                }
            }
        };
    }

    public void setTask() {


    }

    public void start() {
        secleft = countdown;

        timer.schedule(timerTask, 1000,100);
    }

    public void setCountDown(int countdown) {
        this.countdown = countdown;
    }

    public int getSecondleft() {
        return secleft;
    }

    public void setIsrunning(boolean isrunning) {
        this.isrunning = isrunning;
    }

    public void addtime(int addtime) {
        secleft = secleft + addtime;
    }

    public void minTime(int mintime) {
        secleft = secleft - mintime;
    }

    protected void setTimerSpeed(int speed) {
this.speed = speed;
    }

}
