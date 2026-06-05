package com.Indopolis.Indonesia.Indopolis;

/**
 * Created by ROG on 16/11/2017.
 */

public class Tongkonan extends Building {
    Tongkonan() {
        setImage(R.drawable.tongkonan5);

        this.type = 't';
        price = 2600;

    }

    @Override
    public void setEffect(Effects effect) {
        effect.setDecreasereloadtime(5*this.getlevel());

    }

    @Override
    public void addPrice() {

        price = price +1000;

    }

    @Override
    public void setPrice() {
        for (int i = 0; i < this.getlevel(); i++) {
            price = price +1000;
        }
    }

    public void setImage() {
        if (this.getlevel() == 0) {
            setImage(R.drawable.tiles);
        }
        if (this.getlevel() == 1) {
            setImage(R.drawable.tongkonan1);
        } else if (this.getlevel() == 2) {
            setImage(R.drawable.tongkonan2);
        } else if (this.getlevel() == 3) {
            setImage(R.drawable.tongkonan3);
        } else if (this.getlevel() == 4) {
            setImage(R.drawable.tongkonan4);
        } else if (this.getlevel() == 5) {
            setImage(R.drawable.tongkonan5);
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
        setEffectText("increase missile speed by:"+5*this.getlevel());
    }
}
