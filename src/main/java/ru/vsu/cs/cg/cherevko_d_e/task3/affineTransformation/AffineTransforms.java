package ru.vsu.cs.cg.cherevko_d_e.task3.affineTransformation;

import com.min.matrix.Matrix4f;

public class AffineTransforms {

    public static Matrix4f scale(float sx, float sy, float sz) {
        float[][] m = {
                { sx, 0f, 0f, 0f },
                { 0f, sy, 0f, 0f },
                { 0f, 0f, sz, 0f },
                { 0f, 0f, 0f, 1f }
        };
        return new Matrix4f(m);
    }

    public static Matrix4f rotateX(float angleRad) {
        float c = (float) Math.cos(angleRad);
        float s = (float) Math.sin(angleRad);

        float[][] m = {
                { 1f, 0f, 0f, 0f },
                { 0f,  c, -s, 0f },
                { 0f,  s,  c, 0f },
                { 0f, 0f, 0f, 1f }
        };
        return new Matrix4f(m);
    }

    public static Matrix4f rotateY(float angleRad) {
        float c = (float) Math.cos(angleRad);
        float s = (float) Math.sin(angleRad);

        float[][] m = {
                {  c, 0f,  s, 0f },
                { 0f, 1f, 0f, 0f },
                { -s, 0f,  c, 0f },
                { 0f, 0f, 0f, 1f }
        };
        return new Matrix4f(m);
    }

    public static Matrix4f rotateZ(float angleRad) {
        float c = (float) Math.cos(angleRad);
        float s = (float) Math.sin(angleRad);

        float[][] m = {
                {  c, -s, 0f, 0f },
                {  s,  c, 0f, 0f },
                { 0f, 0f, 1f, 0f },
                { 0f, 0f, 0f, 1f }
        };
        return new Matrix4f(m);
    }

    public static Matrix4f translate(float tx, float ty, float tz) {
        float[][] m = {
                { 1f, 0f, 0f, tx },
                { 0f, 1f, 0f, ty },
                { 0f, 0f, 1f, tz },
                { 0f, 0f, 0f, 1f }
        };
        return new Matrix4f(m);
    }
}