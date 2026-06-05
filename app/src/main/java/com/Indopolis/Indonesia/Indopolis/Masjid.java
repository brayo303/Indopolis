package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 16/11/2017.
 */

public class Masjid extends Building {
    Masjid(){
        setImage();

        super.type='j';
        this.price =4480;

    }

    @Override
    public void setEffect(Effects effect) {
        effect.addPercentage(2*this.getlevel());

    }
    @Override
    public void addPrice(){

        price = price +1600;

    }
    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price +1600;
        }
    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.mesjid1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.mesjid2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.mesjid3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.mesjid4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.mesjid5);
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
        setEffectText("add Score by:"+2*this.getlevel()+"%");
    }
}

