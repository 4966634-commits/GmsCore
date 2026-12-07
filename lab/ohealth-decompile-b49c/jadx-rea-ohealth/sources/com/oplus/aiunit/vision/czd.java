package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/czd;", "", "<init>", "()V", "", "inside", "maskOutsideVideoAlpha", "d", "(FF)F", "Landroid/graphics/Bitmap;", TypedValues.AttributesType.S_FRAME, "backgroundSlotMask", "foregroundSlotMask", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "alphaMask", "g", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "c", "(IILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "src", "w", CmcdData.STREAMING_FORMAT_HLS, "f", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "pixel", "e", "(I)F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlaySlotMaskCpuApplier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlaySlotMaskCpuApplier.kt\ncom/heytap/health/video/depth/OverlaySlotMaskCpuApplier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes10.dex */
public final class czd {

    @NotNull
    public static final czd a = new czd();

    public static /* synthetic */ Bitmap b(czd czdVar, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, float f, int i, Object obj) {
        if ((i & 8) != 0) {
            f = 0.0f;
        }
        return czdVar.a(bitmap, bitmap2, bitmap3, f);
    }

    @NotNull
    public final Bitmap a(@NotNull Bitmap frame, @Nullable Bitmap backgroundSlotMask, @Nullable Bitmap foregroundSlotMask, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (backgroundSlotMask == null && foregroundSlotMask == null) {
            return frame;
        }
        int width = frame.getWidth();
        int height = frame.getHeight();
        if (width > 0 && height > 0) {
            if (!frame.isMutable()) {
                Bitmap bitmapCopy = frame.copy(Bitmap.Config.ARGB_8888, true);
                if (bitmapCopy != null) {
                    frame = bitmapCopy;
                }
            }
            Bitmap bitmapC = c(width, height, backgroundSlotMask, foregroundSlotMask, maskOutsideVideoAlpha);
            if (bitmapC == null) {
                return frame;
            }
            try {
                Bitmap bitmapG = g(frame, bitmapC);
                if (!bitmapC.isRecycled()) {
                    bitmapC.recycle();
                }
                return bitmapG;
            } finally {
            }
        }
        return frame;
    }

    @Nullable
    public final Bitmap c(int width, int height, @Nullable Bitmap backgroundSlotMask, @Nullable Bitmap foregroundSlotMask, float maskOutsideVideoAlpha) {
        Bitmap bitmap;
        int[] iArr;
        Bitmap bitmap2;
        Bitmap bitmap3 = (backgroundSlotMask == null || backgroundSlotMask.isRecycled()) ? null : backgroundSlotMask;
        Bitmap bitmap4 = (foregroundSlotMask == null || foregroundSlotMask.isRecycled()) ? null : foregroundSlotMask;
        if (bitmap3 == null && bitmap4 == null) {
            return null;
        }
        Bitmap bitmapF = bitmap3 != null ? a.f(bitmap3, width, height) : null;
        Bitmap bitmapF2 = bitmap4 != null ? a.f(bitmap4, width, height) : null;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int i = width * height;
        int[] iArr2 = new int[i];
        Bitmap bitmap5 = bitmapF;
        int[] iArr3 = new int[i];
        int[] iArr4 = new int[i];
        if (bitmap5 != null) {
            bitmap5.getPixels(iArr3, 0, width, 0, 0, width, height);
        }
        if (bitmapF2 != null) {
            bitmap2 = bitmap5;
            iArr = iArr4;
            bitmapF2.getPixels(iArr, 0, width, 0, 0, width, height);
            bitmap = bitmapF2;
        } else {
            bitmap = bitmapF2;
            iArr = iArr4;
            bitmap2 = bitmap5;
        }
        boolean z = bitmap2 != null;
        boolean z2 = bitmap != null;
        for (int i2 = 0; i2 < i; i2++) {
            float fE = z ? e(iArr3[i2]) : 1.0f;
            float fE2 = z2 ? e(iArr[i2]) : 1.0f;
            if (z && z2) {
                fE = Math.min(fE, fE2);
            } else if (!z) {
                fE = fE2;
            }
            iArr2[i2] = (RangesKt.coerceIn((int) (d(fE, maskOutsideVideoAlpha) * 255.0f), 0, 255) << 24) | ViewCompat.MEASURED_SIZE_MASK;
        }
        bitmapCreateBitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
        if (bitmap2 != null && bitmap2 != bitmap3 && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        if (bitmap != null && bitmap != bitmap4 && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public final float d(float inside, float maskOutsideVideoAlpha) {
        float fCoerceIn = RangesKt.coerceIn(inside, 0.0f, 1.0f);
        return (RangesKt.coerceIn(maskOutsideVideoAlpha, 0.0f, 1.0f) * (1.0f - fCoerceIn)) + fCoerceIn;
    }

    public final float e(int pixel) {
        return (Math.max((pixel >>> 16) & 255, Math.max((pixel >>> 8) & 255, pixel & 255)) / 255.0f) * (((pixel >>> 24) & 255) / 255.0f);
    }

    public final Bitmap f(Bitmap src, int w, int h) {
        if (src.getWidth() == w && src.getHeight() == h) {
            return src;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(src, w, h, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    @NotNull
    public final Bitmap g(@NotNull Bitmap frame, @NotNull Bitmap alphaMask) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(alphaMask, "alphaMask");
        Canvas canvas = new Canvas(frame);
        Paint paint = new Paint(2);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(alphaMask, 0.0f, 0.0f, paint);
        return frame;
    }
}
