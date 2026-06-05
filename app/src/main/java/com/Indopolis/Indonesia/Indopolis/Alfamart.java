package com.Indopolis.Indonesia.Indopolis;



/**
 * Created by ROG on 03/01/2018.
 */

public class Alfamart extends Building {
    static boolean alfamartbuy;
    Alfamart(){

        setImage();


        this.type='a';
        this.price=400;

    }

    @Override
    public void setEffect(Effects effect) {
        effect.addMoney(10*this.getlevel());



    }
    public void setImage(){
        if(this.getlevel()==0&&MainActivity.onTutorialFinished==true){
            setImage(R.drawable.tiles2);

        }else{
            setImage(R.drawable.tiles);
        }
        if(this.getlevel()==1){
            setImage(R.drawable.alphamart1);

        }
        else if(this.getlevel()==2) {
            setImage(R.drawable.alphamart2);
        }
        else if(this.getlevel()==3){
            setImage(R.drawable.alphamart3);
        }
        else if(this.getlevel()==4){
            setImage(R.drawable.alphamart4);
        }
        else if(this.getlevel()==5){
            setImage(R.drawable.alphamart5);
        }
        if(this.getlevel()!=0) {
            setEffectText();
            alfamartbuy = true;
        }
        if(this.getlevel()==0) {
            setEffectText("unknown");
            alfamartbuy = false;
        }
    }

    @Override
    public void setEffectText() {
        setEffectText("add Money per game by:"+10*this.getlevel());
    }

    @Override
    public void addPrice() {

        price = price+200;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price+200;
        }
    }

}
