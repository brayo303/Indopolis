package com.Indopolis.Indonesia.Indopolis;


/**
 * Created by ROG on 16/11/2017.
 */

public class Borobudur extends Building {
    Borobudur() {
        setImage();
        this.type = 'b';
        this.price = 3920;


    }

    @Override
    public void setEffect(Effects effect) {

        effect.addPercentage(1 * this.getlevel());
        setEffectText("add Score:"+1 * this.getlevel()+"%");
    }

    @Override
    public void addPrice() {

        price = price+1400;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price+1400;
        }
    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.borobudur1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.borobudur2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.borobudur3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.borobudur4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.borobudur5);
        }
        if(this.getlevel()!=0) {
            setEffectText();
        }
        if(this.getlevel()==0) {
            setEffectText("unknown");
        }
    }

    @Override
    public void setEffectText() {
        setEffectText("add Score:"+1 * this.getlevel()+"%");
    }
}

