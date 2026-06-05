package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 16/11/2017.
 */

public class Gedungsate extends Building {
    Gedungsate(){
        setImage();
        this.type='g';
        this.price = 3120;

    }
    @Override
    public void setEffect(Effects effect) {

        effect.addMoneyPercentage(this.getlevel()*5);

    }@Override
    public void addPrice(){

        price = price +1200;

    }
    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price +1200;
        }
    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.gedungsate1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.gedungsate2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.gedungsate3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.gedungsate4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.gedungsate5);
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
        setEffectText("add money by:"+this.getlevel()*5+"%");
    }
}
