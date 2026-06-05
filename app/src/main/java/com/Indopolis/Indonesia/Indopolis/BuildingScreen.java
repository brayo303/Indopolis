package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.util.Log;

/**
 * Created by bryan on 9/22/2017.
 */
public class BuildingScreen extends Frame {
    GameButton button;
    GameButton button2;
    GameButton button3;
    Building building;
    int index;
    Money money;
    int text;
    Bitmap bitmap;
    Bitmap bitmap2;
    MediaPlayer mp;

    BuildingScreen(Context context) {

        super(context);

        mcontext = this.getContext();
        holder.setFormat(PixelFormat.TRANSLUCENT);
        button = new GameButton("Exit");
        button2 = new GameButton("Buy");
        button3 = new GameButton("History");
        building = (Building) ((Activity) mcontext).getIntent().getSerializableExtra("Object");
        index = ((Activity) mcontext).getIntent().getIntExtra("index", 0);
        money = new Money();
        money.LoadMoney(mcontext);//belum bisa
        if (building.getlevel() != 0) {
            setText();
            button2.setText("Upgrade");
        } else {
            text = R.drawable.defaulttext;

        }
        Log.d(index + "", "=");
        width = metrics.widthPixels / 5 * 4;
        height = metrics.heightPixels / 5 * 4;
        button.setX(width / 10);
        button.setY(height / 10 * 9);
        button.setWidth(width / 10 * 3);
        button.setHeight(height / 10 * 1);
        button2.setX(width / 10 * 5);
        button2.setY(height / 10 * 9);
        button2.setWidth(width / 10 * 4);
        button2.setHeight(height / 10 * 1);
        button3.setX(width / 10 * 6);
        button3.setY(height / 20 * 1);
        button3.setWidth(width / 10 * 3);
        button3.setHeight(height / 20 * 1);
        setBuildingPosition();
        setBuildingTextPosition();
        //untuk memanggil kembali


    }


    public void setText() {


        if (building.getType() == 'm') {

            text = R.drawable.monastext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.monas);
                mp.start();
            }
        }
        if (building.getType() == 'p') {

            text = R.drawable.pertamoneytext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.pombensin);
                mp.start();
            }
        }
        if (building.getType() == 's') {
            text = R.drawable.sekolahtext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext,R.raw.school);
                if(mp!=null) {
                    mp.start();
                }
            }
        }
        if (building.getType() == 't') {
            text = R.drawable.tongkonantext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.padang);
                mp.start();
            }
        }
        if (building.getType() == 'b') {
            text = R.drawable.borobudurtext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.borobudur);
                mp.start();
            }
        }
        if (building.getType() == 'g') {
            text = R.drawable.gedungsatetext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.gedungsate);
                mp.start();
            }
        }
        if (building.getType() == 'a') {
            text = R.drawable.alphamarttext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.alfamart);
                mp.start();
            }
        }
        if (building.getType() == 'k') {
            text = R.drawable.zootext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.zoo);
                mp.start();
            }
        }
        if (building.getType() == 'j') {
            text = R.drawable.masjidtext;
            if (Option.onSound == true) {
                mp = MediaPlayer.create(mcontext, R.raw.masjid);
                mp.start();
            }
        }


    }

    public void pause() {


        super.pause();
        onpopup = false;

    }

    public void resume() {
        onpopup = true;
        money.LoadMoney(mcontext);
        super.resume();
    }

    public void finish() {
        Intent data = new Intent();
        data.putExtra("Object", building);
        data.putExtra("index", index);
        ((Activity) mcontext).setResult(1, data);
        ((Activity) mcontext).finish();
        money.Save(mcontext);
    }

    public void onDown() {
        Log.d("tou", "tou");
        if (button.onTouch()) {
            bitmap.recycle();
            bitmap2.recycle();
            this.stop();

            if(mp!=null) {
                if (mp.isPlaying()) {
                    mp.stop();

                }
                mp.release();
            }

            finish();



            onpopup = false;
            CityWorld.onBuidlingChoosen = false;

        }
        if (button2.onTouch()) {
            upgrade();
        }
        if (button3.onTouch()) {
            if (building.getlevel() == 5) {
                //masih kacau sih;
                MainActivity.onplay=true;
                onpopup = false;
                bitmap.recycle();
                bitmap2.recycle();
                this.stop();


                Intent intent = new Intent(this.getContext(), Achievment.class);
                intent.putExtra("type", building.getType());
                ((Activity) mcontext).startActivityForResult(intent, 1);


                if(mp!=null) {
                    if (mp.isPlaying()) {
                        mp.stop();

                    }
                    mp.release();
                }
            }

        }
    }

    public void onUp() {

    }

    public void run() {
        while (onpopup) {
            draw();
            getpause();
        }
    }

    public void upgrade() {
        if (money.getMoney() >= building.getPrice() && building.getLevel() < building.getMaxlevel()) {
            if(mp!=null) {
                if (mp.isPlaying()) {
                    mp.stop();

                }
                mp.release();
            }
            building.addLevel();
            money.minMoney(building.getPrice());
            building.addPrice();
            bitmap.recycle();
            bitmap2.recycle();

            building.setImage();

            setBuildingPosition();
            setText();
            button2.setText("Upgrade");
            setBuildingTextPosition();
        }
    }

    public void draw() {
        if (holder.getSurface().isValid()) {
            while (onpopup == true) {
                canvas = holder.lockCanvas();
                canvas.drawColor(Color.RED);
                paint.setColor(Color.RED);
                paint.setTextSize((float) height / 25);

                paint.setColor(Color.WHITE);

                if (building.getlevel() < 5) {
                    canvas.drawText("price:" + building.getPrice(), (int) width / 10, (int) height / 10, paint);
                    canvas.drawText("level:" + building.getlevel(), (int) width / 10 * 5, (int) height / 10 * 2, paint);

                } else {
                    canvas.drawText("Max level", (int) width / 10 * 5, (int) height / 10 * 2, paint);
                }

                canvas.drawText(building.getEffectsText(), (int) width / 10, (int) height / 10 * 8, paint);
                button.drawButton(canvas);
                button2.drawButton(canvas);
                if (building.getlevel() == 5) {
                    button3.drawButton(canvas);
                }
                drawBuilding();
                drawBuildingText();
                holder.unlockCanvasAndPost(canvas);
            }
        }
    }

    public void drawBuilding() {
        if(bitmap!=null&&!bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, new Rect(0, 0, (int) building.getWidth(), (int) building.getHeight()), new RectF((int) building.getX(), (int) building.getY(), (int) (building.getX() + building.getWidth()), (int) (building.getY() + building.getHeight())), paint);
        }
    }

    public void drawBuildingText() {
        if(bitmap2!=null&&!bitmap2.isRecycled()) {
            canvas.drawBitmap(bitmap2, (int) width / 10, (int) height / 10 * 3, paint);
        }
    }

    public void setBuildingPosition() {
        bitmap = BitmapFactory.decodeResource(this.getResources(), building.getImage());
        int widtha = bitmap.getWidth();
        int heighta = bitmap.getHeight();
        building.setWidth(metrics.widthPixels / 10 * 3);
        building.setHeight(metrics.widthPixels * heighta / widtha / 10 * 3);
        building.setX(width / 10);
        building.setY(height / 20 * 3 + building.getWidth() / Math.sqrt(3) - building.getHeight());//harus di minus rationya
        bitmap = Bitmap.createScaledBitmap(bitmap, (int) building.getWidth(), (int) building.getHeight(), false);

    }

    public void setBuildingTextPosition() {
        bitmap2 = BitmapFactory.decodeResource(this.getResources(), text);
        int widtha = bitmap2.getWidth();
        int heighta = bitmap2.getHeight();
        bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) width / 5 * 4, (int) width * heighta / widtha / 5 * 4, false);

    }

}
