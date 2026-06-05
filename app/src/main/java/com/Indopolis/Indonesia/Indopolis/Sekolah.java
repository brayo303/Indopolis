package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 03/01/2018.
 */

public class Sekolah extends Building {
    Sekolah(){
        setImage();
        this.type='s';
        this.price=880;

    }

    @Override
    public void setEffect(Effects effect) {
        effect.addStartingtime(2*getlevel());
    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.sekolah1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.sekolah2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.sekolah3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.sekolah4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.sekolah5);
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
        setEffectText("add starting time by:"+2*getlevel());
    }
    @Override
    public void addPrice() {

        price = price+400;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price+400;
        }
    }
}