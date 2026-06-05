package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by bryan on 8/13/2017.
 */
public class Object {

    protected double x;
    protected double  y;
    protected double dx;
    protected double dy;
    protected double width;
    protected double height;
    public double getWidth(){
        return this.width;
    }
    public double getHeight(){
        return this.height;

    }
    public double  getX(){
        return x;
    }
    public double  getY(){
        return y;
    }
    public void setX(double  x){
        this.x=x;
    }
    public void setY(double  y){
        this.y=y;
    }
    public void setHeight(double  height){
        this.height=height;
    }
    public void setWidth(double  width){
        this.width=width;
    }
    public boolean onTouch() {

        int xtouch = World.xtouch;
        int ytouch = World.ytouch;
        if (xtouch > this.getX() && xtouch < this.getX() + this.getWidth()
                && ytouch > this.getY() && ytouch < this.getY() + this.getHeight()) {
            return true;

        } else {

            return false;
        }
    }
}
