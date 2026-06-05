package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 03/01/2018.
 */

public class PomBensin extends Building {
    PomBensin() {
        setImage();
        this.type = 'p';
        this.price = 1920;

    }

    @Override
    public void setEffect(Effects effect) {
        effect.addTime(5+2*getlevel());

    }



    @Override
    public void addPrice() {

        price = price +800;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price +800;
        }
    }
    public void setImage(){
        if(this.getlevel()==0){
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.pombensin1);
        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.pombensin2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.pombensin3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.pombensin4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.pombensin5);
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
        setEffectText("add time blocks add by:"+(5+2*getlevel()));
    }
}
