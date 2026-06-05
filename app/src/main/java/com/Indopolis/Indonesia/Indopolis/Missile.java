package com.Indopolis.Indonesia.Indopolis;

import android.opengl.GLES20;
import android.opengl.Matrix;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Created by ROG on 28/10/2017.
 */

public class Missile extends BlocksGameObject {

    private int mProgram, mPositionHandle, mColorHandle, mMVPMatrixHandle;
    private float vertices[] = new float[364 * 3];

    private final String vertexShaderCode =
            "uniform mat4 uMVPMatrix;" +
                    "attribute vec4 vPosition;" +
                    "void main() {" +
                    "  gl_Position =  uMVPMatrix * vPosition;" +
                    "}";

    private final String fragmentShaderCode =
            "precision mediump float;" +
                    "uniform vec4 vColor;" +
                    "void main() {" +
                    "  gl_FragColor = vColor;" +
                    "}";

    Missile(float radius) {
        colorIndextoColor();
        vertices[0] = -1.0f;
        vertices[1] = 1.0f;
        this.height = radius * 2.0f;
        this.width = radius * 2;

        for (int i = 1; i < 364; i++) {
            vertices[(i * 3) + 0] = (float) (radius * Math.cos((3.14 / 180) * (float) i) + vertices[0]);
            vertices[(i * 3) + 1] = (float) (radius * Math.sin((3.14 / 180) * (float) i) + vertices[1]);

        }


        ByteBuffer vertexByteBuffer = ByteBuffer.allocateDirect(vertices.length * 4);
        vertexByteBuffer.order(ByteOrder.nativeOrder());
        vertexBuffer = vertexByteBuffer.asFloatBuffer();
        vertexBuffer.put(vertices);
        vertexBuffer.position(0);
        int vertexShader = BlockWorld.loadShader(GLES20.GL_VERTEX_SHADER, vertexShaderCode);
        int fragmentShader = BlockWorld.loadShader(GLES20.GL_FRAGMENT_SHADER, fragmentShaderCode);

        mProgram = GLES20.glCreateProgram();             // create empty OpenGL ES Program
        GLES20.glAttachShader(mProgram, vertexShader);   // add the vertex shader to program
        GLES20.glAttachShader(mProgram, fragmentShader); // add the fragment shader to program
        GLES20.glLinkProgram(mProgram);

    }


    public void draw() {
        setMatrix();
        GLES20.glUseProgram(mProgram);
        mPositionHandle = GLES20.glGetAttribLocation(mProgram, "vPosition");

        GLES20.glEnableVertexAttribArray(mPositionHandle);
        GLES20.glVertexAttribPointer(mPositionHandle, 3,
                GLES20.GL_FLOAT, false, 12
                , vertexBuffer);
        mMVPMatrixHandle = GLES20.glGetUniformLocation(mProgram, "uMVPMatrix");
        // get handle to fragment shader's vColor member
        mColorHandle = GLES20.glGetUniformLocation(mProgram, "vColor");

        GLES20.glUniform4fv(mColorHandle, 1, color, 0);
        GLES20.glUniformMatrix4fv(mMVPMatrixHandle, 1, false, mMatrix, 0);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_FAN, 0, 364);

        GLES20.glDisableVertexAttribArray(mPositionHandle);

    }

    private float[] mMatrix = new float[16];

    public void setMatrix() {
        move();
        Matrix.setRotateM(mMatrix, 0, 0.0f, 0, 0, 1.0f);
        Matrix.translateM(mMatrix, 0, x, -y, 0.0f);
    }

}
