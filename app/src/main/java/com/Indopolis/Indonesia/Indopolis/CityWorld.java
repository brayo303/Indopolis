package com.Indopolis.Indonesia.Indopolis;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 * Created by bryan on 8/13/2017.
 */
public class CityWorld extends World {
    protected Bitmap bitmap;
    protected FileOutputStream fout;
    protected FileInputStream fin;
    protected ArrayList<Building> building;
    protected ArrayList<Road> road;
    protected ArrayList<Bitmap> bitmapList;
    protected ArrayList<Bitmap> bitmapList2;//buat road
    protected ObjectOutputStream oos;
    protected ObjectInputStream ois;
    protected int heighta;
    protected int widtha;
    //int buildingcount; //contant
    protected Money money;
    //boolean isVisible;
    static boolean onBuidlingChoosen;
    Effects effects;

    public CityWorld(Context context) {

        super(context);
        mcontext = this.getContext();
        setBuilding();
        setRoad();
        money = new Money();

        start();

    }

    public Effects getEffects() {
        effects = new Effects();
        for (Building b : building) {
            b.setEffect(effects);
        }
        return effects;
    }

    public void setRoad() {
        road = new ArrayList<Road>();
        bitmapList2 = new ArrayList<Bitmap>();
        addRoad();

        for (int x = 0; x < road.size(); x++) {

            setRoadPosition(x);
            bitmapList2.add(bitmap);
        }
        //road harus bisa tambah nga tambah kalo 9 tapi 10 kalo 10
    }

    public void setBuilding() {

        building = new ArrayList<Building>();


        //bisa diganti max nya
        addBuilding();
        Load(mcontext);
        for (Building b : building) {
            b.setPrice();
            b.setImage();
        }
        bitmapList = new ArrayList<Bitmap>();
// apakah harus dipisah jadi method -->
        for (int x = 0; x < building.size(); x++) {

            setBuildingPosition(x);
            bitmapList.add(bitmap);
        }

    }

    public void draw() {

        if (holder.getSurface().isValid()) {
            Log.d("startaa", "draw");
            canvas = holder.lockCanvas();
            canvas.drawColor(Color.GREEN);
            canvas.drawBitmap(BitmapFactory.decodeResource(getResources(),
                    R.drawable.grass), 0, 0, null);
            int x = 0;
            for (int y = 1; y <= bitmapList.size(); y++) {
                if (bitmapList.get(y - 1) != null && !bitmapList.get(y - 1).isRecycled()) {
                    canvas.drawBitmap(bitmapList.get(y - 1), new Rect(0, 0, (int) building.get(y - 1).getWidth(), (int) building.get(y - 1).getHeight()), new RectF((int) building.get(y - 1).getX(), (int) building.get(y - 1).getY(), (int) (building.get(y - 1).getX() + building.get(y - 1).getWidth()), (int) (building.get(y - 1).getY() + building.get(y - 1).getHeight())), paint);
                }
                if (y % 3 == 0) {
                    if (bitmapList2.get(x) != null && !bitmapList2.get(x).isRecycled()) {
                        canvas.drawBitmap(bitmapList2.get(x), new Rect(0, 0, (int) road.get(x).getWidth(), (int) road.get(x).getHeight()), new RectF((int) road.get(x).getX(), (int) road.get(x).getY(), (int) (road.get(x).getX() + road.get(x).getWidth()), (int) (road.get(x).getY() + road.get(x).getHeight())), paint);
                        x = x + 1;
                    }
                }
            }


            drawMoney(canvas);
            holder.unlockCanvasAndPost(canvas);

        }
    }

    @Override
    public void run() {
        while (playing) {
            draw();
        }
    }

    public void onUp() {

    }

    public void onDown() {
        for (Building build : building) {
            if (build.onTouch()) {
                if (build.isTransparent(bitmapList.get(building.indexOf(build)), build) == false) {
                    pause();


                    if (onBuidlingChoosen != true) {
                        MainActivity.onplay = true;
                        onBuidlingChoosen = true;
                        Intent intent = new Intent(this.getContext(), BuildingActivity.class);
                        intent.putExtra("Object", build);
                        intent.putExtra("index", building.indexOf(build));
                        ((Activity) mcontext).startActivityForResult(intent, 1);
                    }


                }
            }
        }
    }

    public void start() {
        super.start();
        Thread = new Thread(this);
        Thread.start();


        money.LoadMoney(mcontext);

    }

    public void Save(Context context) {
        Log.d("save", "save");
        try {
            fout = context.openFileOutput("Building", Context.MODE_PRIVATE);
            oos = new ObjectOutputStream(fout);
            for (int i = 0; i < building.size(); i++) {
                oos.writeInt(building.get(i).getlevel());
            }
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void Save() {
        money.Save(mcontext);
        this.Save(mcontext);

    }

    public void Load(Context context) {
        try {
            fin = context.openFileInput("Building");

            ois = new ObjectInputStream(fin);

            for (int i = 0; i < building.size(); i++) {
                building.get(i).setLevel(ois.readInt());
            }
            fin.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addBuilding() {

        if (building.size() < 1) {
            building.add(new Borobudur());
        }
        if (building.size() < 2) {
            building.add(new Gedungsate());
        }
        if (building.size() < 3) {
            building.add(new Tongkonan());
        }
        if (building.size() < 4) {
            building.add(new Masjid());
        }
        if (building.size() < 5) {
            building.add(new Monas());
        }
        if (building.size() < 6) {
            building.add(new PomBensin());
        }
        if (building.size() < 7) {
            building.add(new Alfamart());
        }
        if (building.size() < 8) {
            building.add(new Sekolah());
        }
        if (building.size() < 9) {
            building.add(new KebunBinatang());
        }
    }

    public void addRoad() {
        for (int x = 0; x < building.size() / 3; x++) {
            road.add(new Road());
        }
    }

    public void getResult(Intent data) {//dapat result dari Ativity lain

        building.set(data.getIntExtra("index", 0), (Building) (data.getExtras().getSerializable("Object")));
        setBuildingPosition(data.getIntExtra("index", 0));
        bitmapList.set(data.getIntExtra("index", 0), bitmap);
    }

    public void pause() {

        super.pause();

        money.Save(mcontext);
        this.Save(mcontext);

    }

    public void resume() {


        super.resume();
        money.LoadMoney(mcontext);
    }

    public void setBuildingPosition(int index) {//set bitmap dll
        bitmap = BitmapFactory.decodeResource(this.getResources(), building.get(index).getImage());
        //entah kenapa harus buat dua variable
        widtha = bitmap.getWidth();
        heighta = bitmap.getHeight();
        building.get(index).setWidth(metrics.widthPixels / 2);
        building.get(index).setHeight(metrics.widthPixels * heighta / widtha / 2);
        building.get(index).setX(building.get(index).getWidth() / 2 * (index % 3));
        building.get(index).setY(building.get(index).getWidth() / 2 / Math.sqrt(3)
                + building.get(index).getWidth() / 2 / Math.sqrt(3) * index - (building.get(index).getHeight() - building.get(index).getWidth() / 2 / Math.sqrt(3)));
        bitmap = Bitmap.createScaledBitmap(bitmap, (int) building.get(index).getWidth(), (int) building.get(index).getHeight(), false);
    }

    public void setRoadPosition(int index) {
        bitmap = BitmapFactory.decodeResource(this.getResources(), road.get(index).getImage());

        road.get(index).setWidth(metrics.widthPixels);
        road.get(index).setHeight(building.get(index * 3).getWidth() / Math.sqrt(3) / 2 * 5);
        road.get(index).setX(0);
        road.get(index).setY(building.get(index * 3).getWidth() / Math.sqrt(3) / 2 +
                building.get(index * 3).getWidth() / Math.sqrt(3) * index / 2 * 3
        );
        //indexnya masih ahrus dibetulkan
        bitmap = Bitmap.createScaledBitmap(bitmap, (int) road.get(index).getWidth(), (int) road.get(index).getHeight(), false);
    }

    public void drawMoney(Canvas canvas) {
        paint.setTextSize((int) width / 20);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(Color.BLACK);
        if (money != null) {
            canvas.drawText("Rp. " + money.getMoney(), (int) width / 2, (int) height / 20, paint);
        }
    }

public void recycle(){
    for(int x = 0 ; x <bitmapList.size();x++){
        bitmapList.get(x).recycle();
    }
    for(int y = 0 ; y <bitmapList2.size();y++){
        bitmapList2.get(y).recycle();
    }
}
}
