package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Created by ROG on 26/10/2017.
 */

public class Blocks extends BlocksGameObject {
    char blockcode;
    int[] textureHandle;

    static final int COORDS_PER_VERTEX = 2;//kalau 3d harus 3
    boolean destroy;
    boolean ismoving;
    float squareCoords[] = {
            -0.5f, 0.5f, 0.0f,   // top left
            -0.5f, -0.5f, 0.0f,   // bottom left
            0.5f, -0.5f, 0.0f,   // bottom right
            0.5f, 0.5f, 0.0f}; // top right
    float[] cubeTextureCoordinateData =
            {
                    0.0f, 0.0f,
                    0.0f, 1.0f,
                    1.0f, 1.0f,
                    1.0f, 0.0f

            };
    protected final String vertexShaderCode =
            "uniform mat4 uMVPMatrix;" +
                    "attribute vec2 a_TexCoordinate;" +
                    "varying vec2 v_TexCoordinate;" +
                    "attribute vec4 vPosition;" +
                    "void main() {" +
                    "v_TexCoordinate=a_TexCoordinate;" +
                    "gl_Position =  uMVPMatrix * vPosition;" +
                    "}";

    protected final String fragmentShaderCode =
            "precision mediump float;" +
                    "uniform sampler2D u_Texture;" +
                    "varying vec2 v_TexCoordinate;" +
                    //"uniform vec4 vColor;" +
                    "void main() {" +
                    "  gl_FragColor = (texture2D(u_Texture, v_TexCoordinate));" +
                    "}";


    int mProgram;

    public char getblockCode() {
        return blockcode;
    }

    public void move() {
        x += dx;
        y += dy;
    }

    public Blocks() {

    }

    protected void setBuffer() {
        ByteBuffer bb = ByteBuffer.allocateDirect(squareCoords.length * 4);
        bb.order(ByteOrder.nativeOrder());
        vertexBuffer = bb.asFloatBuffer();
        vertexBuffer.put(squareCoords);
        vertexBuffer.position(0);
        ByteBuffer dlb = ByteBuffer.allocateDirect(drawOrder.length * 2);
        dlb.order(ByteOrder.nativeOrder());
        drawListBuffer = dlb.asShortBuffer();
        drawListBuffer.put(drawOrder);
        drawListBuffer.position(0);
        int vertexShader = BlockWorld.loadShader(GLES20.GL_VERTEX_SHADER, vertexShaderCode);
        int fragmentShader = BlockWorld.loadShader(GLES20.GL_FRAGMENT_SHADER, fragmentShaderCode);
        mProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(mProgram, vertexShader);
        GLES20.glAttachShader(mProgram, fragmentShader);
        GLES20.glLinkProgram(mProgram);
    }

    public Blocks(float width, float height, Context context) {
        setColor();
        this.height = height;
        this.width = width;
        squareCoords = new float[]{
                -1f, 1f, //0.0f,    top left
                -1f, 1f - (float) height, //0.0f,    bottom left
                (float) width - 1f, 1f - (float) height, //0.0f,    bottom right
                (float) width - 1f, 1f, //0.0f top right (kalau 3d harus hilangkan komen)
        };
        setBuffer();
        colorIndextoColor(context);

    }
    public Blocks(float width, float height,int index , Context context) {
        setColorindex(index);
        this.height = height;
        this.width = width;
        squareCoords = new float[]{
                -1f, 1f, //0.0f,    top left
                -1f, 1f - (float) height, //0.0f,    bottom left
                (float) width - 1f, 1f - (float) height, //0.0f,    bottom right
                (float) width - 1f, 1f, //0.0f top right (kalau 3d harus hilangkan komen)
        };
        setBuffer();
        colorIndextoColor(context);

    }


    private int mMVPMatrixHandle;
    private int mPositionHandle;
    private int mColorHandle;
    private final int vertexCount = squareCoords.length / COORDS_PER_VERTEX;
    private final int vertexStride = COORDS_PER_VERTEX * 4;

    public void draw() {

        GLES20.glUseProgram(mProgram);
        mPositionHandle = GLES20.glGetAttribLocation(mProgram, "vPosition");
        GLES20.glEnableVertexAttribArray(mPositionHandle);
        GLES20.glVertexAttribPointer(mPositionHandle, COORDS_PER_VERTEX,
                GLES20.GL_FLOAT, false,
                vertexStride, vertexBuffer);
        setMatrix();
        mMVPMatrixHandle = GLES20.glGetUniformLocation(mProgram, "uMVPMatrix");
        /*mColorHandle = GLES20.glGetUniformLocation(mProgram, "vColor");
        GLES20.glUniform4fv(mColorHandle, 1, color, 0); buat warna ...!*/
        GLES20.glUniformMatrix4fv(mMVPMatrixHandle, 1, false, mMatrix, 0);
        GLES20.glVertexAttribPointer(mTextureCoordinateHandle, 2,
                GLES20.GL_FLOAT, false,
                0, TextureBuffer);
        drawTexture();
        GLES20.glEnableVertexAttribArray(mTextureCoordinateHandle);
        GLES20.glDrawElements(GLES20.GL_TRIANGLES, drawOrder.length, GLES20.GL_UNSIGNED_SHORT, drawListBuffer);
        GLES20.glDisableVertexAttribArray(mTextureCoordinateHandle);
        GLES20.glDisableVertexAttribArray(mPositionHandle);

    }

    private float[] mMatrix = new float[16];

    public void setMatrix() {
        move();
        Matrix.setRotateM(mMatrix, 0, 0.0f, 0, 0, 1.0f);
        Matrix.translateM(mMatrix, 0, x, -y, 0.0f);
    }

    public void Destroy(boolean destroy) {
        this.destroy = destroy;
    }

    public boolean isDestroy() {
        return destroy;
    }

    public void moveTo(float y) {

        if (this.getY() != y) {
            this.y += 50 * 2.0f / 1920;

        }
        if (this.getY() >= y) {

            ismoving = false;
            this.y = y;

        }
    }

    private int mTextureUniformHandle;
    private int mTextureCoordinateHandle;
    private final int mTextureCoordinateDataSize = 2;
    protected int mTextureDataHandle;

    public int loadTexture(final Context context, final int resourceId) {
        if (textureHandle != null) {
            GLES20.glDeleteTextures(1, textureHandle, 0);
        }
        ByteBuffer tb = ByteBuffer.allocateDirect(cubeTextureCoordinateData.length * 4);
        tb.order(ByteOrder.nativeOrder());
        TextureBuffer = tb.asFloatBuffer();
        TextureBuffer.put(cubeTextureCoordinateData);
        TextureBuffer.position(0);

        textureHandle = new int[1];

        GLES20.glGenTextures(1, textureHandle, 0);

        if (textureHandle[0] != 0) {
            final BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;    // No pre-scaling

            // Read in the resource
            Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), resourceId, options);

            // Bind to the texture in OpenGL
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, textureHandle[0]);

            // Set filtering
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);

            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);


            // Load the bitmap into the bound texture.
            GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, bitmap, 0);

            // Recycle the bitmap, since its data has been loaded into OpenGL.
            bitmap.recycle();

        }

        if (textureHandle[0] == 0) {
            throw new RuntimeException("Error loading texture.");

        }

        return textureHandle[0];
    }

    public void drawTexture() {
        mTextureUniformHandle = GLES20.glGetUniformLocation(mProgram, "u_Texture");
        mTextureCoordinateHandle = GLES20.glGetAttribLocation(mProgram, "a_TexCoordinate");

        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);

        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mTextureDataHandle);

        GLES20.glUniform1i(mTextureUniformHandle, 0);
    }

    public boolean onCollision(BlocksGameObject blocksGameObject, float spaceX, float spaceY) {

        if (blocksGameObject.getY() <= y + height && blocksGameObject.getX() <= x + width + (spaceX) && blocksGameObject.getX()  >= x -(spaceX )) {

            return true;

        } else {

            return false;

        }
    }

    public void colorIndextoColor(Context context) {
        if (colorindex == 0) {
            mTextureDataHandle = loadTexture(context, R.drawable.green);
        }
        if (colorindex == 1) {
            mTextureDataHandle = loadTexture(context, R.drawable.red);
        }
        if (colorindex == 2) {
            mTextureDataHandle = loadTexture(context, R.drawable.blue);
        }
        if (colorindex == 3) {
            mTextureDataHandle = loadTexture(context, R.drawable.black);
        }
        if (colorindex == 4) {
            mTextureDataHandle = loadTexture(context, R.drawable.white);
        }
    }

}
