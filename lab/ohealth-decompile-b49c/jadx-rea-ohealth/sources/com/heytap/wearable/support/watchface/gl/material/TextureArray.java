package com.heytap.wearable.support.watchface.gl.material;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.work.Data;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes7.dex */
public class TextureArray extends Texture {
    private static final String TAG = "TextureArray";
    protected int mDepth = 0;
    private Lock mListLock = new ReentrantLock();
    protected Map<Integer, Bitmap> mBitMapList = new HashMap();
    private boolean mReady = false;
    private int mLoadNum = 0;
    private int mUpdateState = 0;

    private void update() {
        this.mListLock.lock();
        Iterator<Map.Entry<Integer, Bitmap>> it = this.mBitMapList.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<Integer, Bitmap> next = it.next();
            Integer key = next.getKey();
            updateArrayData(next.getValue(), key.intValue(), 0);
            this.mBitMapList.remove(key);
            this.mLoadNum++;
        }
        this.mListLock.unlock();
    }

    @Override // com.heytap.wearable.support.watchface.gl.material.Texture
    public void activeTexture(int i) {
        GLES20.glActiveTexture(i + 33984);
        GLES20.glBindTexture(35866, this.mTexture[0]);
        if (!this.mReady) {
            update();
        }
        for (int iGlGetError = GLES20.glGetError(); iGlGetError != 0; iGlGetError = GLES20.glGetError()) {
            SdkDebugLog.d(TAG, "checkGLError" + iGlGetError);
        }
    }

    public void init(int i, int i2, int i3) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mDepth = i3;
        GLES20.glGenTextures(1, this.mTexture, 0);
        GLES20.glBindTexture(35866, this.mTexture[0]);
        GLES20.glTexParameterf(35866, 10241, 9987.0f);
        GLES20.glTexParameterf(35866, Data.MAX_DATA_BYTES, 9987.0f);
        GLES20.glTexParameterf(35866, 10242, 33071.0f);
        GLES20.glTexParameterf(35866, 10243, 33071.0f);
        GLES30.glTexStorage3D(35866, 3, 32856, this.mWidth, this.mHeight, this.mDepth);
    }

    public boolean isElementReady(int i) {
        return ((this.mUpdateState >> i) & 1) == 1;
    }

    public boolean isReady() {
        if (this.mLoadNum == this.mDepth) {
            this.mReady = true;
        } else {
            update();
        }
        return this.mReady;
    }

    public void reSet() {
        this.mReady = false;
        this.mLoadNum = 0;
        this.mListLock.lock();
        this.mBitMapList.clear();
        this.mListLock.unlock();
        this.mUpdateState = 0;
    }

    public void updateArrayData(Bitmap bitmap, int i, int i2) {
        this.mUpdateState |= 1 << i;
        int iPow = (int) Math.pow(2.0d, i2);
        int i3 = this.mWidth / iPow;
        int i4 = this.mHeight / iPow;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3 * i4 * 4);
        if (bitmap != null) {
            bitmap.copyPixelsToBuffer(byteBufferAllocateDirect);
        }
        byteBufferAllocateDirect.position(0);
        if (bitmap == null || bitmap.isRecycled()) {
            SdkDebugLog.e(TAG, "updateSubData: bitmap is empty");
        } else {
            GLES20.glBindTexture(35866, this.mTexture[0]);
            GLES30.glTexSubImage3D(35866, i2, 0, 0, i, i3, i4, 1, 6408, 5121, byteBufferAllocateDirect);
            SdkDebugLog.d(TAG, "updateSubData");
        }
        GLES20.glGenerateMipmap(35866);
        for (int iGlGetError = GLES20.glGetError(); iGlGetError != 0; iGlGetError = GLES20.glGetError()) {
            SdkDebugLog.d(TAG, "checkGLError" + iGlGetError);
        }
    }

    public void updateBitmap(Bitmap bitmap, int i, int i2) {
        this.mListLock.lock();
        this.mBitMapList.put(Integer.valueOf(i), bitmap);
        this.mListLock.unlock();
        for (int iGlGetError = GLES20.glGetError(); iGlGetError != 0; iGlGetError = GLES20.glGetError()) {
            SdkDebugLog.d(TAG, "checkGLError" + iGlGetError);
        }
    }
}
