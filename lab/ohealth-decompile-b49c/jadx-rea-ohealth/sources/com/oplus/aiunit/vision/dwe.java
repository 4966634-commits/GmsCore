package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.heytap.health.video.model.PlayerPresentationShape;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/dwe;", "", "<init>", "()V", "Lcom/heytap/health/video/model/PlayerPresentationShape;", "shape", "", "viewWidthPx", "viewHeightPx", "", "cornerRadiusPx", "", "oval", "textureUnit", "samplerUniformLocation", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/model/PlayerPresentationShape;IIFZII)V", "e", "(Lcom/heytap/health/video/model/PlayerPresentationShape;IIFZ)I", "d", "c", "()I", "inscribedCircle", "b", "(IIFZZ)I", "Landroid/graphics/Bitmap;", "bitmap", "g", "(Landroid/graphics/Bitmap;)I", "f", "I", "cornerMaskTexId", "opaqueMaskTexId", "", "J", "cachedCornerKey", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class dwe {

    /* renamed from: a, reason: from kotlin metadata */
    public int cornerMaskTexId;

    /* renamed from: b, reason: from kotlin metadata */
    public int opaqueMaskTexId;

    /* renamed from: c, reason: from kotlin metadata */
    public long cachedCornerKey = Long.MIN_VALUE;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlayerPresentationShape.values().length];
            try {
                iArr[PlayerPresentationShape.CORNER_PATH_RECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerPresentationShape.CIRCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerPresentationShape.RECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void a(@NotNull PlayerPresentationShape shape, int viewWidthPx, int viewHeightPx, float cornerRadiusPx, boolean oval, int textureUnit, int samplerUniformLocation) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        if (samplerUniformLocation < 0) {
            return;
        }
        int iE = e(shape, viewWidthPx, viewHeightPx, cornerRadiusPx, oval);
        GLES20.glActiveTexture(textureUnit);
        GLES20.glBindTexture(3553, iE);
        GLES20.glUniform1i(samplerUniformLocation, textureUnit - 33984);
    }

    public final int b(int viewWidthPx, int viewHeightPx, float cornerRadiusPx, boolean oval, boolean inscribedCircle) {
        bwe bweVar = bwe.a;
        long jA = bweVar.a(viewWidthPx, viewHeightPx, cornerRadiusPx, oval, inscribedCircle);
        int i = this.cornerMaskTexId;
        if (i != 0 && this.cachedCornerKey == jA) {
            return i;
        }
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.cornerMaskTexId = 0;
        }
        Bitmap bitmapB = bweVar.b(viewWidthPx, viewHeightPx, cornerRadiusPx, oval, inscribedCircle);
        this.cornerMaskTexId = f(bitmapB);
        bitmapB.recycle();
        this.cachedCornerKey = jA;
        return this.cornerMaskTexId;
    }

    public final int c() {
        int i = this.opaqueMaskTexId;
        if (i != 0) {
            return i;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(-1);
        this.opaqueMaskTexId = g(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        return this.opaqueMaskTexId;
    }

    public final void d() {
        int i = this.cornerMaskTexId;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.cornerMaskTexId = 0;
        }
        int i2 = this.opaqueMaskTexId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.opaqueMaskTexId = 0;
        }
        this.cachedCornerKey = Long.MIN_VALUE;
    }

    public final int e(@NotNull PlayerPresentationShape shape, int viewWidthPx, int viewHeightPx, float cornerRadiusPx, boolean oval) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        int i = a.$EnumSwitchMapping$0[shape.ordinal()];
        if (i == 1) {
            return b(viewWidthPx, viewHeightPx, cornerRadiusPx, oval, false);
        }
        if (i == 2) {
            return b(viewWidthPx, viewHeightPx, 0.0f, false, true);
        }
        if (i == 3) {
            return c();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int f(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    public final int g(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }
}
