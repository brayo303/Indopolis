package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 22/10/2017.
 */

public class Monas extends Building {
    Monas(){
        setImage(R.drawable.monas1);

        setType('m');
        price = 5400;

    }
    @Override
    public void setEffect(Effects effect) {
effect.addPercentage(3*this.getlevel());

    }
    @Override
    public void addPrice() {

        price +=1800;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price +=1800;
        }
    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.monas1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.monas2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.monas3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.monas4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.monas5);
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
        setEffectText("add Score:"+3 * this.getlevel()+"%");
    }
}
