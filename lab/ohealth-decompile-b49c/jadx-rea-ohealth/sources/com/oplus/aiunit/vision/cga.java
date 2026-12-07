package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/cga;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "f", "(Landroid/graphics/Bitmap;)I", "", "c", "(Landroid/graphics/Bitmap;)V", "backgroundArgb", "", "e", "(I)Z", "", "colors", "b", "(Ljava/util/List;)I", "d", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "g", "(Landroid/graphics/Bitmap;)Ljava/util/List;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;IIII)Ljava/lang/Integer;", "I", "FALLBACK_COLOR", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvertReadableColorResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvertReadableColorResolver.kt\ncom/heytap/health/watch/watchface/business/view/InvertReadableColorResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,191:1\n1#2:192\n52#3:193\n*S KotlinDebug\n*F\n+ 1 InvertReadableColorResolver.kt\ncom/heytap/health/watch/watchface/business/view/InvertReadableColorResolver\n*L\n171#1:193\n*E\n"})
/* loaded from: classes2.dex */
public final class cga {

    @NotNull
    public static final cga a = new cga();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int FALLBACK_COLOR = ViewCompat.MEASURED_STATE_MASK;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer a(Bitmap bitmap, int left, int top, int right, int bottom) {
        boolean z;
        Object objM4889constructorimpl;
        Integer num;
        int i = right;
        boolean z2 = true;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i - left, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(bottom - top, 0);
        if (iCoerceAtLeast <= 0 || iCoerceAtLeast2 <= 0) {
            return null;
        }
        int iCoerceAtMost = RangesKt.coerceAtMost(Math.max(1, iCoerceAtLeast / 8), 4);
        int iCoerceAtMost2 = RangesKt.coerceAtMost(Math.max(1, iCoerceAtLeast2 / 8), 4);
        long jRed = 0;
        int i2 = 0;
        long jGreen = 0;
        long jBlue = 0;
        int i3 = top;
        while (i3 < bottom) {
            int i4 = left;
            int i5 = i2;
            while (i4 < i) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    z = z2;
                    try {
                        objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(bitmap.getPixel(i4, i3)));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        }
                        num = (Integer) objM4889constructorimpl;
                        if (num != null) {
                            jRed += Color.red(num.intValue());
                            jGreen += Color.green(num.intValue());
                            jBlue += Color.blue(num.intValue());
                            i5++;
                        }
                        i4 += iCoerceAtMost;
                        z2 = z;
                        i = right;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = z2;
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                num = (Integer) objM4889constructorimpl;
                if (num != null && Color.alpha(num.intValue()) >= 32) {
                    jRed += Color.red(num.intValue());
                    jGreen += Color.green(num.intValue());
                    jBlue += Color.blue(num.intValue());
                    i5++;
                }
                i4 += iCoerceAtMost;
                z2 = z;
                i = right;
            }
            i3 += iCoerceAtMost2;
            z2 = z2;
            i = right;
            i2 = i5;
        }
        if (i2 == 0) {
            return null;
        }
        long j = i2;
        return Integer.valueOf(Color.argb(255, (int) (jRed / j), (int) (jGreen / j), (int) (jBlue / j)));
    }

    public final int b(List<Integer> colors) {
        Iterator<Integer> it = colors.iterator();
        long jRed = 0;
        long jGreen = 0;
        long jBlue = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            jRed += Color.red(iIntValue);
            jGreen += Color.green(iIntValue);
            jBlue += Color.blue(iIntValue);
        }
        long size = colors.size();
        return Color.argb(255, (int) (jRed / size), (int) (jGreen / size), (int) (jBlue / size));
    }

    public final void c(Bitmap bitmap) {
        Object objM4889constructorimpl;
        File file;
        FileOutputStream fileOutputStream;
        if (ml0.n()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                File file2 = new File(jf8.a().getFilesDir(), "WatchFace/invert_sample");
                file2.mkdirs();
                file = new File(file2, "invert_sample_" + System.currentTimeMillis() + ".png");
                fileOutputStream = new FileOutputStream(file);
                try {
                } finally {
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                throw new IllegalStateException("bitmap compress failed");
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            hnp.d("InvertReadableColor", "invert sample saved to private dir: " + file.getAbsolutePath());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("InvertReadableColor", "invert sample save failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public final Bitmap d(Bitmap bitmap) {
        Object objM4889constructorimpl;
        if (bitmap.isRecycled()) {
            return null;
        }
        if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
            return bitmap;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(bitmap.copy(Bitmap.Config.ARGB_8888, false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final boolean e(int backgroundArgb) {
        int i = backgroundArgb | ViewCompat.MEASURED_STATE_MASK;
        double dCalculateContrast = ColorUtils.calculateContrast(-1, i);
        return dCalculateContrast >= 4.5d && dCalculateContrast > ColorUtils.calculateContrast(ViewCompat.MEASURED_STATE_MASK, i);
    }

    public final int f(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return FALLBACK_COLOR;
        }
        c(bitmap);
        Bitmap bitmapD = d(bitmap);
        if (bitmapD == null) {
            return FALLBACK_COLOR;
        }
        try {
            List<Integer> listG = g(bitmapD);
            if (listG.isEmpty()) {
                return FALLBACK_COLOR;
            }
            int i = e(b(listG)) ? -1 : ViewCompat.MEASURED_STATE_MASK;
            if (bitmapD != bitmap && !bitmapD.isRecycled()) {
                bitmapD.recycle();
            }
            return i;
        } finally {
            if (bitmapD != bitmap && !bitmapD.isRecycled()) {
                bitmapD.recycle();
            }
        }
    }

    public final List<Integer> g(Bitmap bitmap) {
        int iMax = Math.max(1, bitmap.getWidth() / 3);
        int iMax2 = Math.max(1, bitmap.getHeight() / 3);
        ArrayList arrayList = new ArrayList(9);
        int i = 0;
        while (i < 3) {
            int i2 = 0;
            while (i2 < 3) {
                int i3 = i2 * iMax;
                int i4 = i * iMax2;
                Bitmap bitmap2 = bitmap;
                cga cgaVar = this;
                Integer numA = cgaVar.a(bitmap2, i3, i4, i2 == 2 ? bitmap.getWidth() : i3 + iMax, i == 2 ? bitmap.getHeight() : i4 + iMax2);
                if (numA != null) {
                    arrayList.add(numA);
                }
                i2++;
                this = cgaVar;
                bitmap = bitmap2;
            }
            i++;
        }
        return arrayList;
    }
}
