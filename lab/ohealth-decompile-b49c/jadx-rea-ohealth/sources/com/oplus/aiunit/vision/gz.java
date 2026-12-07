package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.heytap.wearable.support.watchface.gl.RenderObject;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgram;
import com.heytap.wearable.support.watchface.gl.material.ShaderProgram3D;
import com.heytap.wearable.support.watchface.gl.material.Texture;
import com.oplus.aiunit.vision.fjo;
import java.io.IOException;

/* loaded from: classes7.dex */
public class gz extends fjo {
    public float[] R;
    public float[] W;
    public float[] X;
    public float[] Y;
    public int Z;
    public boolean d0;
    public Bitmap e0;
    public ShaderProgram f0;
    public Texture[] g0;
    public RenderObject h0;
    public String i0;
    public boolean j0;
    public boolean k0;

    public gz(Context context, com.heytap.wearable.support.watchface.engine.gl.a aVar, fjo.a aVar2, String str, String str2) {
        super(context, aVar, aVar2, str, str2);
        this.R = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        this.W = new float[]{1.0f, 0.0f, 0.0f, 1.0f};
        this.X = new float[]{0.0f, 1.0f, 0.0f, 1.0f};
        this.Y = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.Z = 0;
        this.d0 = false;
        this.f0 = new ShaderProgram3D();
        this.h0 = new RenderObject();
        this.j0 = false;
        this.k0 = false;
    }

    public static void B(float[] fArr, int i) {
        fArr[3] = (((-16777216) & i) >> 24) / 255.0f;
        fArr[0] = ((16711680 & i) >> 16) / 255.0f;
        fArr[1] = ((65280 & i) >> 8) / 255.0f;
        fArr[2] = (i & 255) / 255.0f;
    }

    public static float F(float f, float f2) {
        return f2 > f ? 1.0f : 0.0f;
    }

    public static Bitmap t(Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        float[] fArr3 = new float[4];
        float[] fArr4 = new float[4];
        float[] fArr5 = new float[4];
        B(fArr2, i);
        B(fArr3, i2);
        B(fArr4, i3);
        B(fArr5, i4);
        if (i5 == 0) {
            for (int i6 = 0; i6 < bitmap.getWidth(); i6++) {
                for (int i7 = 0; i7 < bitmap.getHeight(); i7++) {
                    B(fArr, bitmap.getPixel(i6, i7));
                    bitmapCreateBitmap.setPixel(i6, i7, u(fArr, fArr2, fArr3, fArr4, fArr5));
                }
            }
        } else if (i5 == 1) {
            for (int i8 = 0; i8 < bitmap.getWidth(); i8++) {
                for (int i9 = 0; i9 < bitmap.getHeight(); i9++) {
                    B(fArr, bitmap.getPixel(i8, i9));
                    bitmapCreateBitmap.setPixel(i8, i9, v(fArr, fArr2, fArr3, fArr4, fArr5));
                }
            }
        } else if (i5 == 2) {
            for (int i10 = 0; i10 < bitmap.getWidth(); i10++) {
                for (int i11 = 0; i11 < bitmap.getHeight(); i11++) {
                    B(fArr, bitmap.getPixel(i10, i11));
                    bitmapCreateBitmap.setPixel(i10, i11, w(fArr, fArr2, fArr3, fArr4, fArr5));
                }
            }
        } else if (i5 == 3) {
            for (int i12 = 0; i12 < bitmap.getWidth(); i12++) {
                for (int i13 = 0; i13 < bitmap.getHeight(); i13++) {
                    B(fArr, bitmap.getPixel(i12, i13));
                    bitmapCreateBitmap.setPixel(i12, i13, x(fArr, fArr2, fArr3, fArr4, fArr5));
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public static int u(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5) {
        float F = F(0.99f, fArr[0]) * F(0.99f, fArr[1]) * F(0.99f, fArr[2]);
        float F2 = F(0.99f, 1.0f - fArr[0]) * F(0.99f, 1.0f - fArr[1]) * F(0.99f, 1.0f - fArr[2]);
        float[] fArr6 = {F, F, F, 1.0f};
        float[] fArr7 = {fArr2[0] * F2, fArr2[1] * F2, fArr2[2] * F2, 1.0f};
        float f = fArr[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = f2 + (fArr4[0] * f3);
        float f5 = fArr[2];
        float[] fArr8 = {f4 + (fArr5[0] * f5), (fArr3[1] * f) + (fArr4[1] * f3) + (fArr5[1] * f5), (f * fArr3[2]) + (f3 * fArr4[2]) + (f5 * fArr5[2]), 1.0f};
        float f6 = (1.0f - F) - F2;
        float[] fArr9 = {fArr6[0] + (fArr8[0] * f6) + fArr7[0], fArr6[1] + (fArr8[1] * f6) + fArr7[1], fArr6[2] + (f6 * fArr8[2]) + fArr7[2], 1.0f};
        return (((int) (fArr9[3] * 255.0f)) << 24) + (((int) (fArr9[0] * 255.0f)) << 16) + (((int) (fArr9[1] * 255.0f)) << 8) + ((int) (fArr9[2] * 255.0f));
    }

    public static int v(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5) {
        float F = F(0.99f, fArr[0]) * F(0.99f, fArr[1]) * F(0.99f, fArr[2]);
        float F2 = F(0.99f, 1.0f - fArr[0]) * F(0.99f, 1.0f - fArr[1]) * F(0.99f, 1.0f - fArr[2]);
        float[] fArr6 = {F, F, F, 1.0f};
        float[] fArr7 = {fArr2[0] * F2, fArr2[1] * F2, fArr2[2] * F2, 1.0f};
        float fMin = Math.min(Math.min(fArr[0], Math.min(fArr[1], fArr[2])), 0.2f);
        fArr[0] = Math.max(fArr[0] - fMin, 0.0f);
        fArr[1] = Math.max(fArr[1] - fMin, 0.0f);
        float fMax = Math.max(fArr[2] - fMin, 0.0f);
        fArr[2] = fMax;
        float fMax2 = Math.max(fArr[0] + fArr[1] + fMax, 0.001f);
        float f = fArr[0] / fMax2;
        fArr[0] = f;
        float f2 = fArr[1] / fMax2;
        fArr[1] = f2;
        float f3 = fArr[2] / fMax2;
        fArr[2] = f3;
        float[] fArr8 = {(fArr3[0] * f) + (fArr4[0] * f2) + (fArr5[0] * f3), (fArr3[1] * f) + (fArr4[1] * f2) + (fArr5[1] * f3), (f * fArr3[2]) + (f2 * fArr4[2]) + (f3 * fArr5[2]), 1.0f};
        float f4 = (1.0f - F) - F2;
        float[] fArr9 = {fArr6[0] + (fArr8[0] * f4) + fArr7[0], fArr6[1] + (fArr8[1] * f4) + fArr7[1], fArr6[2] + (f4 * fArr8[2]) + fArr7[2], 1.0f};
        return (((int) (fArr9[3] * 255.0f)) << 24) + (((int) (fArr9[0] * 255.0f)) << 16) + (((int) (fArr9[1] * 255.0f)) << 8) + ((int) (fArr9[2] * 255.0f));
    }

    public static int w(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5) {
        float F = F(0.92f, 1.0f - fArr[0]) * F(0.92f, 1.0f - fArr[1]) * F(0.92f, 1.0f - fArr[2]);
        float[] fArr6 = {fArr2[0] * F, fArr2[1] * F, fArr2[2] * F, 1.0f};
        float fMin = Math.min(Math.min(fArr[0], Math.min(fArr[1], fArr[2])), 0.2f);
        float fMax = Math.max(fArr[0], Math.max(fArr[1], fArr[2]));
        float fMax2 = Math.max(fArr[2] - fMin, 0.0f);
        float[] fArr7 = {Math.max(fArr[0] - fMin, 0.0f), Math.max(fArr[1] - fMin, 0.0f), fMax2, 0.0f};
        float fMax3 = Math.max(fArr7[0] + fArr7[1] + fMax2, 0.001f);
        fArr7[0] = fArr7[0] / fMax3;
        fArr7[1] = fArr7[1] / fMax3;
        fArr7[2] = fArr7[2] / fMax3;
        float F2 = F(0.7f, 1.0f - fArr[0]);
        float F3 = F(0.7f, 1.0f - fArr[1]);
        float F4 = F(0.7f, 1.0f - fArr[2]);
        float f = F3 * F4;
        float f2 = F4 * F2;
        float f3 = F2 * F3;
        float fZ = z(fArr7[0], F(fMax, fArr[0] + 0.001f) * fArr[0], f);
        float fZ2 = z(fArr7[1], F(fMax, fArr[1] + 0.001f) * fArr[1], f2);
        float fZ3 = z(fArr7[2], F(fMax, fArr[2] + 0.001f) * fArr[2], f3);
        float[] fArr8 = {(fArr3[0] * fZ) + (fArr4[0] * fZ2) + (fArr5[0] * fZ3), (fArr3[1] * fZ) + (fArr4[1] * fZ2) + (fArr5[1] * fZ3), (fZ * fArr3[2]) + (fZ2 * fArr4[2]) + (fZ3 * fArr5[2]), 1.0f};
        float f4 = 1.0f - F;
        float[] fArr9 = {(fArr8[0] * f4) + fArr6[0], (fArr8[1] * f4) + fArr6[1], (f4 * fArr8[2]) + fArr6[2], 1.0f};
        return (((int) (fArr9[3] * 255.0f)) << 24) + (((int) (fArr9[0] * 255.0f)) << 16) + (((int) (fArr9[1] * 255.0f)) << 8) + ((int) (fArr9[2] * 255.0f));
    }

    public static int x(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5) {
        float F = F(0.99f, 1.0f - fArr[0]) * F(0.99f, 1.0f - fArr[1]) * F(0.99f, 1.0f - fArr[2]);
        float[] fArr6 = {fArr2[0] * F, fArr2[1] * F, fArr2[2] * F, 1.0f};
        float fMax = Math.max(fArr[0], Math.max(fArr[1], fArr[2]));
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float[] fArr7 = {f, f2, f3, 0.0f};
        float fMax2 = Math.max(f + f2 + f3, 0.001f);
        float f4 = fArr7[0] / fMax2;
        fArr7[0] = f4;
        fArr7[1] = fArr7[1] / fMax2;
        fArr7[2] = fArr7[2] / fMax2;
        float F2 = F(0.7f, 1.0f - f4);
        float F3 = F(0.7f, 1.0f - fArr7[1]);
        float F4 = F(0.7f, 1.0f - fArr7[2]);
        float f5 = F3 * F4;
        float f6 = F4 * F2;
        float f7 = F2 * F3;
        float fZ = z(fArr7[0], F(fMax, fArr[0] + 0.01f) * fArr[0], f5);
        float fZ2 = z(fArr7[1], F(fMax, fArr[1] + 0.01f) * fArr[1], f6);
        float fZ3 = z(fArr7[2], F(fMax, fArr[2] + 0.01f) * fArr[2], f7);
        float[] fArr8 = {(fArr3[0] * fZ) + (fArr4[0] * fZ2) + (fArr5[0] * fZ3), (fArr3[1] * fZ) + (fArr4[1] * fZ2) + (fArr5[1] * fZ3), (fZ * fArr3[2]) + (fZ2 * fArr4[2]) + (fZ3 * fArr5[2]), 1.0f};
        float f8 = 1.0f - F;
        float[] fArr9 = {(fArr8[0] * f8) + fArr6[0], (fArr8[1] * f8) + fArr6[1], (f8 * fArr8[2]) + fArr6[2], 1.0f};
        return (((int) (fArr9[3] * 255.0f)) << 24) + (((int) (fArr9[0] * 255.0f)) << 16) + (((int) (fArr9[1] * 255.0f)) << 8) + ((int) (fArr9[2] * 255.0f));
    }

    public static float z(float f, float f2, float f3) {
        return (f * (1.0f - f3)) + (f2 * f3);
    }

    public void A(int i) {
        B(this.R, i);
    }

    public void C(int i) {
        B(this.W, i);
    }

    public void D(int i) {
        B(this.X, i);
    }

    public void E(int i) {
        B(this.Y, i);
    }

    public final void G() throws IOException {
        if (this.k0) {
            this.k0 = false;
            GLES20.glDeleteProgram(this.y.getProgram());
            if (this.j0) {
                this.y.create(g("shader/videoDisplay.vert"), this.i0);
            } else {
                d(this.y, "shader/videoDisplay.vert", this.i0);
            }
            this.y.getUniformLocation("uColorBG");
            this.y.getUniformLocation("uColorA");
            this.y.getUniformLocation("uColorB");
            this.y.getUniformLocation("uColorC");
        }
    }

    public void H() {
        if (!this.d0 || this.e0 == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new Texture[]{new Texture()};
        }
        e(this.g0[0], this.e0);
        this.d0 = false;
    }

    @Override // com.oplus.aiunit.vision.fjo, com.heytap.wearable.support.watchface.engine.gl.GLWatchFaceRenderer
    public void b() throws IOException {
        G();
        int i = this.Z;
        if (i == 0) {
            this.y.useProgram();
            this.y.setUniform("uColorBG", this.R);
            this.y.setUniform("uColorA", this.W);
            this.y.setUniform("uColorB", this.X);
            this.y.setUniform("uColorC", this.Y);
            super.b();
            return;
        }
        if (i == 1) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            y();
            o();
        }
    }

    @Override // com.oplus.aiunit.vision.fjo, com.heytap.wearable.support.watchface.engine.gl.GLWatchFaceRenderer
    public void c() {
        super.c();
        this.y.getUniformLocation("uColorBG");
        this.y.getUniformLocation("uColorA");
        this.y.getUniformLocation("uColorB");
        this.y.getUniformLocation("uColorC");
        d(this.f0, "shader/ai/imageDisplay.vert", "shader/ai/imageDisplay.frag");
        this.f0.getUniformLocation("uColorBG");
        this.f0.getUniformLocation("uColorA");
        this.f0.getUniformLocation("uColorB");
        this.f0.getUniformLocation("uColorC");
    }

    @Override // com.oplus.aiunit.vision.fjo
    public void r() {
        super.r();
        H();
    }

    public boolean s(String str) {
        this.i0 = str;
        this.j0 = false;
        this.k0 = true;
        return d(this.y, "shader/videoDisplay.vert", str);
    }

    public void y() {
        this.f0.useProgram();
        this.f0.setUniform("uColorBG", this.R);
        this.f0.setUniform("uColorA", this.W);
        this.f0.setUniform("uColorB", this.X);
        this.f0.setUniform("uColorC", this.Y);
        this.h0.setMesh(this.A);
        this.h0.setShaderProgram(this.f0);
        this.h0.setTexture(this.g0);
        this.h0.draw();
    }
}
