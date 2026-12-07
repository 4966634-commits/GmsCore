package com.heytap.wearable.support.watchface.gl.shape;

import android.renderscript.Float3;
import com.heytap.wearable.support.watchface.gl.math.VectorMath;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes7.dex */
public class Line extends CurveLine {
    private float mEndX;
    private float mEndY;
    private float mRatio;
    private float mStartX;
    private float mStartY;

    public Line() {
        this.mRatio = 1.0f;
    }

    @Override // com.heytap.wearable.support.watchface.gl.shape.CurveLine
    public void createCombined(CombinedMesh combinedMesh, int i, int i2) {
        int i3;
        int i4 = this.mSamples;
        float[] fArr = new float[i4 * 6];
        float[] fArr2 = new float[i4 * 4];
        float f = 0.0f;
        Float3 float3 = new Float3(this.mEndX - this.mStartX, this.mEndY - this.mStartY, 0.0f);
        float length = VectorMath.length(float3) / (this.mSamples - 1);
        VectorMath.normalize(float3);
        Float3 float32 = new Float3();
        VectorMath.rotate(float32, float3, -90.0f, 0.0f, 0.0f, 1.0f);
        VectorMath.normalize(float32);
        float fSin = (float) Math.sin(this.mRotateRadian);
        float fCos = (float) Math.cos(this.mRotateRadian);
        int i5 = 0;
        while (true) {
            i3 = this.mSamples;
            if (i5 >= i3) {
                break;
            }
            float f2 = i5;
            float f3 = this.mStartX + (float3.x * length * f2);
            float f4 = this.mStartY + (float3.y * length * f2);
            int i6 = i5 * 6;
            float f5 = (f3 * fCos) - (f4 * fSin);
            fArr[i6] = f5;
            float f6 = (f3 * fSin) + (f4 * fCos);
            float f7 = this.mRatio;
            fArr[i6 + 1] = f6 * f7;
            fArr[i6 + 2] = 1.0f;
            int i7 = i5 * 4;
            float f8 = f;
            float f9 = float32.x;
            float f10 = float32.y;
            fArr2[i7] = (f9 * fCos) - (f10 * fSin);
            fArr2[i7 + 1] = (f9 * fSin) + (f10 * fCos);
            fArr[i6 + 3] = f5;
            fArr[i6 + 4] = f6 * f7;
            fArr[i6 + 5] = f8;
            fArr2[i7 + 2] = -((f9 * fCos) - (f10 * fSin));
            fArr2[i7 + 3] = -((f9 * fSin) + (f10 * fCos));
            i5++;
            f = f8;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3 * 24);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(this.mSamples * 16);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(fArr2);
        floatBufferAsFloatBuffer2.position(0);
        int vertexCount = combinedMesh.getVertexCount();
        combinedMesh.updateSubVertexData(floatBufferAsFloatBuffer, i * 3, this.mSamples * 6);
        combinedMesh.updateSubVertexData(floatBufferAsFloatBuffer2, (vertexCount * 3) + (i * 2), this.mSamples * 4);
        short[] sArr = new short[(this.mSamples - 1) * 6];
        short s = 0;
        while (true) {
            int i8 = this.mSamples;
            if (s >= i8 - 1) {
                ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect((i8 - 1) * 12);
                byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
                ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect3.asShortBuffer();
                shortBufferAsShortBuffer.put(sArr);
                shortBufferAsShortBuffer.position(0);
                combinedMesh.updateIndexSubData(shortBufferAsShortBuffer, i2, (this.mSamples - 1) * 6);
                return;
            }
            int i9 = s * 6;
            int i10 = i + (s * 2);
            sArr[i9] = (short) i10;
            int i11 = s + 1;
            int i12 = i + (i11 * 2);
            short s2 = (short) i12;
            sArr[i9 + 1] = s2;
            short s3 = (short) (i10 + 1);
            sArr[i9 + 2] = s3;
            sArr[i9 + 3] = s3;
            sArr[i9 + 4] = s2;
            sArr[i9 + 5] = (short) (i12 + 1);
            s = (short) i11;
        }
    }

    public void init(float f, float f2, float f3, float f4, float f5, int i) {
        this.mStartX = f2;
        this.mStartY = f3;
        this.mEndX = f4;
        this.mEndY = f5;
        if (i > 2) {
            this.mSamples = i;
        }
        this.mRotateRadian = (float) Math.toRadians(f);
    }

    public Line(float f) {
        this.mRatio = f;
    }
}
