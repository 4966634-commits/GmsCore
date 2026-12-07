package com.heytap.wearable.support.watchface.gl;

import android.opengl.GLES20;
import androidx.work.Data;

/* loaded from: classes7.dex */
public class FrameBufferDepthObject extends FrameBufferObject {
    @Override // com.heytap.wearable.support.watchface.gl.FrameBufferObject
    public boolean init(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        int[] iArr = this.mFrameBuffers;
        if (iArr[0] == 0) {
            GLES20.glGenFramebuffers(1, iArr, 0);
        }
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0]);
        int[] iArr2 = this.mTexture;
        if (iArr2[0] == 0) {
            GLES20.glGenTextures(1, iArr2, 0);
        }
        int i3 = this.mTexture[0];
        GLES20.glBindTexture(3553, i3);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9728.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6402, this.mWidth, this.mHeight, 0, 6402, 5123, null);
        GLES20.glFramebufferTexture2D(36160, 36096, 3553, i3, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return GLES20.glCheckFramebufferStatus(36160) == 36053;
    }
}
