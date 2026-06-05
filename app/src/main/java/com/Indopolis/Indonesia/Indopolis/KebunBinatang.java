package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 03/01/2018.
 */

public class KebunBinatang extends Building {
    KebunBinatang(){
        setImage(R.drawable.kebunbinatang1);

        this.type='k';
        this.price=1440;

    }

    @Override
    public void setEffect(Effects effect) {
        effect.fever(2*this.getlevel());

    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.kebunbinatang1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.kebunbinatang2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.kebunbinatang3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.kebunbinatang4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.kebunbinatang5);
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

            setEffectText("om telolet multiplier:" + (float) 2 * this.getlevel() / 5   + "x");




    }
    @Override
    public void addPrice() {

        price = price+600;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price+600;
        }
    }
}
