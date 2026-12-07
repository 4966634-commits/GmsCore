package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/ugj;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "c", "(Landroid/graphics/Bitmap;)I", "textureId", "", "b", "(I)V", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotMaskGlUpload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotMaskGlUpload.kt\ncom/heytap/health/video/internal/render/SlotMaskGlUpload\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: classes10.dex */
public final class ugj {

    @NotNull
    public static final ugj a = new ugj();

    public final Bitmap a(Bitmap source) {
        if (source.isRecycled()) {
            throw new IllegalStateException("Cannot copy recycled bitmap for GL upload");
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(source.getWidth(), 1), RangesKt.coerceAtLeast(source.getHeight(), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(source, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public final void b(int textureId) {
        if (textureId != 0) {
            GLES20.glDeleteTextures(1, new int[]{textureId}, 0);
        }
    }

    public final int c(@Nullable Bitmap bitmap) {
        Object objM4889constructorimpl;
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(a(bitmap));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
                Bitmap bitmap2 = (Bitmap) objM4889constructorimpl;
                int iA = wm5.a.a();
                try {
                    GLES20.glBindTexture(3553, iA);
                    GLUtils.texImage2D(3553, 0, bitmap2, 0);
                    GLES20.glBindTexture(3553, 0);
                    return iA;
                } catch (Throwable th2) {
                    try {
                        tho.f("SlotMaskGlUpload", "texImage2D failed w=" + bitmap2.getWidth() + " h=" + bitmap2.getHeight() + " cfg=" + bitmap2.getConfig(), th2);
                        GLES20.glDeleteTextures(1, new int[]{iA}, 0);
                        return 0;
                    } finally {
                        bitmap2.recycle();
                    }
                }
            }
            tho.f("SlotMaskGlUpload", "copyBitmapForGlUpload failed w=" + bitmap.getWidth() + " h=" + bitmap.getHeight(), thM4892exceptionOrNullimpl);
        }
        return 0;
    }
}
