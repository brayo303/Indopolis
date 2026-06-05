package com.Indopolis.Indonesia.Indopolis;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Created by ROG on 18/12/2017.
 */

public class Popup extends BlocksGameObject {
    int u;
    int v;
    int index;
    protected int maxindex;
    float du;
    float dv;
    Context context;
    boolean finish;
    float squarecoords[] = {
            0.0f, 0.0f,
            0.0f, 0.0f,
            0.0f, 0.0f,
            0.0f, 0.0f
    };
    int textureHandle[];
    float[] uv =
            {
                    0.0f, 0.0f,
                    0.0f, 0.25f,
                    0.2f, 0.25f,
                    0.2f, 0.0f

            };
    private int mProgram;
    final int COORDS_PER_VERTEX = 2;//kalau 3d harus 3
    private final String VertexShaderCode =
            "uniform vec2 vUv;" +
                    "attribute vec2 a_TexCoordinate;" +
                    "varying vec2 v_TexCoordinate;" +
                    "attribute vec4 vPosition;" +

                    "void main() {" +
                    "v_TexCoordinate=a_TexCoordinate + vUv;" +
                    "gl_Position = vPosition;" +
                    "}";

    private final String fragmentShaderCode =
            "precision mediump float;" +
                    "uniform sampler2D u_Texture;" +
                    "varying vec2 v_TexCoordinate;" +
                    "uniform vec4 vColor;" +
                    "void main() {" +
                    "  gl_FragColor = (texture2D(u_Texture, v_TexCoordinate));" +
                    "}";

    Popup(float x, float y, float width, float height, Context context) {
        Log.d("pop", "pop");
        squarecoords = new float[]{
                x - 1.0f, 1f - y, //0.0f,   // top left
                x - 1.0f, 1f - y - height, //0.0f,   // bottom left
                width + x - 1.0f, 1f - y - height, //0.0f,   // bottom right
                width + x - 1.0f, 1f - y, //0.0f// top right
        };
        finish = true;
        this.context = context;

        //color = new float[]{0.0f, 0.0f, 255.0f, 1f};
        //seUv(5,2);
        //setBuffer();
    }

    public void setBuffer() {
        ByteBuffer bb = ByteBuffer.allocateDirect(squarecoords.length * 4);
        bb.order(ByteOrder.nativeOrder());
        vertexBuffer = bb.asFloatBuffer();
        vertexBuffer.put(squarecoords);
        vertexBuffer.position(0);
        ByteBuffer dlb = ByteBuffer.allocateDirect(drawOrder.length * 2);
        dlb.order(ByteOrder.nativeOrder());
        drawListBuffer = dlb.asShortBuffer();
        drawListBuffer.put(drawOrder);
        drawListBuffer.position(0);
        int vertexshader = BlockWorld.loadShader(GLES20.GL_VERTEX_SHADER, VertexShaderCode);
        int fragmentshader = BlockWorld.loadShader(GLES20.GL_FRAGMENT_SHADER, fragmentShaderCode);
        mProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(mProgram, vertexshader);
        GLES20.glAttachShader(mProgram, fragmentshader);
        GLES20.glLinkProgram(mProgram);

    }

    protected int mPositionHandle;
    //protected int mColorHandle;
    protected int mTextureDataHandle;
    protected int mTextureCoordinateHandle;
    protected int mUVMatrix;
    protected int mTextureUniformHandle;
    //    private final int vertexCount = squarecoords.length / COORDS_PER_VERTEX;
    private final int vertexStride = COORDS_PER_VERTEX * 4;

    public void draw() {

        GLES20.glUseProgram(mProgram);
        mPositionHandle = GLES20.glGetAttribLocation(mProgram, "vPosition");
        GLES20.glEnableVertexAttribArray(mPositionHandle);
        GLES20.glVertexAttribPointer(mPositionHandle, COORDS_PER_VERTEX,
                GLES20.GL_FLOAT, false, vertexStride, vertexBuffer);
       /* mColorHandle = GLES20.glGetUniformLocation(mProgram, "vColor");
        GLES20.glUniform4fv(mColorHandle, 1, color, 0);*/
        mUVMatrix = GLES20.glGetUniformLocation(mProgram, "vUv");
        GLES20.glUniform2f(mUVMatrix, du, dv);
        GLES20.glVertexAttribPointer(mTextureCoordinateHandle, 2,
                GLES20.GL_FLOAT, false,
                0, TextureBuffer);
        drawTexture();
        GLES20.glEnableVertexAttribArray(mTextureCoordinateHandle);
        GLES20.glDrawElements(GLES20.GL_TRIANGLES, drawOrder.length, GLES20.GL_UNSIGNED_SHORT, drawListBuffer);
        GLES20.glDisableVertexAttribArray(mTextureCoordinateHandle);
        GLES20.glDisableVertexAttribArray(mPositionHandle);
    }

    public int loadTexture(final Context context, final int resourceId) {
        if (textureHandle != null) {
            GLES20.glDeleteTextures(1, textureHandle, 0);
        }
        ByteBuffer tb = ByteBuffer.allocateDirect(uv.length * 4);
        tb.order(ByteOrder.nativeOrder());
        TextureBuffer = tb.asFloatBuffer();
        TextureBuffer.put(uv);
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

    protected void animate(boolean isloop) {

        convIndextoUv();
        if (isloop == true) {
            if (maxindex > index) {
                index += 1;
            } else {
                index = 0;
            }
        } else {
            if (maxindex == index) {
                finish = true;
            } else {
                index++;
            }

        }

    }

    int loopcount;

    protected void animate(int loop) {
        convIndextoUv();
        if (loop > loopcount) {
            if (maxindex > index) {
                index += 1;
            } else {
                index = 0;
                loopcount += 1;
            }
        } else {
            finish = true;
        }
    }

    public void setUv(int u, int v) {
        this.u = u;
        this.v = v;
        uv[0] = 0f;
        uv[1] = 0f;
        uv[2] = 0f;
        uv[3] = (1f / v);
        uv[4] = (1f / u);
        uv[5] = (1f / v);
        uv[6] = (1f / u);
        uv[7] = 0f;
    }

    public void Start() {
        finish = false;
        du = 0;
        dv = 0;
        index = 0;
        loopcount = 0;
    }

    public void convIndextoUv() {
        du = 1f / u * ((index + u) % u);
        dv = 1f / v * ((int) index / u);
    }

    public boolean getFinish() {
        return finish;
    }

}