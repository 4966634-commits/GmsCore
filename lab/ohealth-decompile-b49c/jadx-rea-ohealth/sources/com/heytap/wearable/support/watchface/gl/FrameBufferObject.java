package com.heytap.wearable.support.watchface.gl;

import android.opengl.GLES20;
import androidx.work.Data;
import com.heytap.wearable.support.watchface.gl.material.Texture;

/* loaded from: classes7.dex */
public class FrameBufferObject extends Texture {
    protected int[] mDepthRenderBuffers = new int[1];
    protected int[] mFrameBuffers = new int[1];

    /* renamed from: com.heytap.wearable.support.watchface.gl.FrameBufferObject$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$wearable$support$watchface$gl$FrameBufferObject$FboBufferType;

        static {
            int[] iArr = new int[FboBufferType.values().length];
            $SwitchMap$com$heytap$wearable$support$watchface$gl$FrameBufferObject$FboBufferType = iArr;
            try {
                iArr[FboBufferType.FBO_SHORT565.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$wearable$support$watchface$gl$FrameBufferObject$FboBufferType[FboBufferType.FBO_BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$wearable$support$watchface$gl$FrameBufferObject$FboBufferType[FboBufferType.FBO_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum FboBufferType {
        FBO_SHORT565,
        FBO_BYTE,
        FBO_FLOAT
    }

    public void BeginRenderToTarget() {
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0]);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
    }

    public void EndRenderToTarget() {
        GLES20.glBindFramebuffer(36160, 0);
    }

    public boolean init(int i, int i2) {
        return init(i, i2, FboBufferType.FBO_SHORT565);
    }

    public boolean init(int i, int i2, FboBufferType fboBufferType) {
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
        GLES20.glTexParameterf(3553, 10242, 33648.0f);
        GLES20.glTexParameterf(3553, 10243, 33648.0f);
        int i4 = AnonymousClass1.$SwitchMap$com$heytap$wearable$support$watchface$gl$FrameBufferObject$FboBufferType[fboBufferType.ordinal()];
        if (i4 == 1) {
            GLES20.glTexImage2D(3553, 0, 6407, this.mWidth, this.mHeight, 0, 6407, 33635, null);
        } else if (i4 == 2) {
            GLES20.glTexImage2D(3553, 0, 6407, this.mWidth, this.mHeight, 0, 6407, 5121, null);
        } else if (i4 == 3) {
            GLES20.glTexImage2D(3553, 0, 34843, this.mWidth, this.mHeight, 0, 6407, 5131, null);
        }
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i3, 0);
        int[] iArr3 = this.mDepthRenderBuffers;
        if (iArr3[0] == 0) {
            GLES20.glGenRenderbuffers(1, iArr3, 0);
        }
        int i5 = this.mDepthRenderBuffers[0];
        GLES20.glBindRenderbuffer(36161, i5);
        GLES20.glRenderbufferStorage(36161, 33189, this.mWidth, this.mHeight);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, i5);
        GLES20.glBindFramebuffer(36160, 0);
        return GLES20.glCheckFramebufferStatus(36160) == 36053;
    }
}
