package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ'\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/kdi;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "source", "", "radiusDp", "b", "(Landroid/content/Context;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "c", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "outW", "outH", "e", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "alpha", "f", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "radius", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "image", "blurRadius", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageBlurProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageBlurProcessor.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageBlurProcessor\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,196:1\n76#2,2:197\n76#2,2:199\n76#2,2:201\n76#2,2:203\n*S KotlinDebug\n*F\n+ 1 ShareImageBlurProcessor.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageBlurProcessor\n*L\n61#1:197,2\n96#1:199,2\n135#1:201,2\n151#1:203,2\n*E\n"})
/* loaded from: classes2.dex */
public final class kdi {

    @NotNull
    public static final kdi a = new kdi();

    public final Bitmap a(Context context, Bitmap source, float radius) {
        Bitmap bitmapCopy;
        Object objM4889constructorimpl;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(radius, 0.1f);
        float f = fCoerceAtLeast > 25.0f ? 25.0f / fCoerceAtLeast : 1.0f;
        int iMax = Math.max(1, MathKt.roundToInt(source.getWidth() * f));
        int iMax2 = Math.max(1, MathKt.roundToInt(source.getHeight() * f));
        if (f < 1.0f) {
            bitmapCopy = Bitmap.createScaledBitmap(source, iMax, iMax2, true);
        } else {
            Bitmap.Config config = source.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config == config2 || (bitmapCopy = source.copy(config2, false)) == null) {
                bitmapCopy = source;
            }
        }
        float fCoerceIn = RangesKt.coerceIn(Math.min(25.0f, fCoerceAtLeast * f), 0.1f, 25.0f);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(d(context, bitmapCopy, fCoerceIn));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bitmapCopy;
        }
        Bitmap bitmap = (Bitmap) objM4889constructorimpl;
        if (bitmapCopy != source && bitmapCopy != bitmap && !bitmapCopy.isRecycled()) {
            bitmapCopy.recycle();
        }
        if (bitmap.getWidth() == source.getWidth() && bitmap.getHeight() == source.getHeight()) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, source.getWidth(), source.getHeight(), true);
        if (bitmap != bitmapCreateScaledBitmap && bitmap != source && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    @NotNull
    public final Bitmap b(@NotNull Context context, @NotNull Bitmap source, float radiusDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        return a(context, source, RangesKt.coerceAtLeast(oth.a(context, radiusDp), 0.1f));
    }

    @NotNull
    public final Bitmap c(@NotNull Context context, @NotNull Bitmap source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(oth.a(context, 500.0f), 1);
        int iMax = Math.max(1, MathKt.roundToInt((source.getHeight() / source.getWidth()) * iCoerceAtLeast));
        Bitmap bitmapCreateScaledBitmap = (source.getWidth() == iCoerceAtLeast && source.getHeight() == iMax) ? source : Bitmap.createScaledBitmap(source, iCoerceAtLeast, iMax, true);
        Bitmap bitmapE = e(bitmapCreateScaledBitmap, RangesKt.coerceAtLeast(oth.a(context, 340.0f), 1), RangesKt.coerceAtLeast(oth.a(context, 350.0f), 1));
        if (bitmapCreateScaledBitmap != source && bitmapCreateScaledBitmap != bitmapE && !bitmapCreateScaledBitmap.isRecycled()) {
            bitmapCreateScaledBitmap.recycle();
        }
        Bitmap bitmapF = f(bitmapE, 0.8f);
        if (bitmapE != bitmapF && !bitmapE.isRecycled()) {
            bitmapE.recycle();
        }
        Bitmap bitmapA = a(context, bitmapF, RangesKt.coerceAtLeast(oth.a(context, 60.0f), 0.1f));
        if (bitmapF != bitmapA && !bitmapF.isRecycled()) {
            bitmapF.recycle();
        }
        return bitmapA;
    }

    public final Bitmap d(Context context, Bitmap image, float blurRadius) {
        Bitmap bitmapCopy;
        Allocation allocation;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate;
        RenderScript renderScript;
        RenderScript renderScriptCreate;
        Allocation allocationCreateFromBitmap;
        Bitmap.Config config = image.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2 || (bitmapCopy = image.copy(config2, true)) == null) {
            bitmapCopy = image;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Allocation allocationCreateFromBitmap2 = null;
        try {
            renderScriptCreate = RenderScript.create(context.getApplicationContext());
            try {
                scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                try {
                    allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCopy);
                } catch (Throwable th) {
                    th = th;
                    renderScript = renderScriptCreate;
                    allocation = null;
                }
            } catch (Throwable th2) {
                th = th2;
                renderScript = renderScriptCreate;
                allocation = null;
                scriptIntrinsicBlurCreate = null;
            }
        } catch (Throwable th3) {
            th = th3;
            allocation = null;
            scriptIntrinsicBlurCreate = null;
            renderScript = null;
        }
        try {
            allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(blurRadius);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            if (allocationCreateFromBitmap != null) {
                allocationCreateFromBitmap.destroy();
            }
            allocationCreateFromBitmap2.destroy();
            scriptIntrinsicBlurCreate.destroy();
            if (renderScriptCreate != null) {
                renderScriptCreate.destroy();
            }
            if (bitmapCopy != image && !bitmapCopy.isRecycled()) {
                bitmapCopy.recycle();
            }
            return bitmapCreateBitmap;
        } catch (Throwable th4) {
            th = th4;
            renderScript = renderScriptCreate;
            allocation = allocationCreateFromBitmap2;
            allocationCreateFromBitmap2 = allocationCreateFromBitmap;
            try {
                if (!bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                throw th;
            } catch (Throwable th5) {
                if (allocationCreateFromBitmap2 != null) {
                    allocationCreateFromBitmap2.destroy();
                }
                if (allocation != null) {
                    allocation.destroy();
                }
                if (scriptIntrinsicBlurCreate != null) {
                    scriptIntrinsicBlurCreate.destroy();
                }
                if (renderScript != null) {
                    renderScript.destroy();
                }
                if (bitmapCopy != image && !bitmapCopy.isRecycled()) {
                    bitmapCopy.recycle();
                }
                throw th5;
            }
        }
    }

    public final Bitmap e(Bitmap source, int outW, int outH) {
        Bitmap bitmapCreateScaledBitmap;
        if (source.getWidth() == outW && source.getHeight() == outH) {
            Bitmap bitmapCopy = source.copy(Bitmap.Config.ARGB_8888, false);
            return bitmapCopy == null ? source : bitmapCopy;
        }
        if (source.getWidth() < outW || source.getHeight() < outH) {
            float fMax = Math.max(outW / source.getWidth(), outH / source.getHeight());
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(source, Math.max(1, MathKt.roundToInt(source.getWidth() * fMax)), Math.max(1, MathKt.roundToInt(source.getHeight() * fMax)), true);
        } else {
            bitmapCreateScaledBitmap = source;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((bitmapCreateScaledBitmap.getWidth() - outW) / 2, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((bitmapCreateScaledBitmap.getHeight() - outH) / 2, 0);
        int iMin = Math.min(outW, bitmapCreateScaledBitmap.getWidth() - iCoerceAtLeast);
        int iMin2 = Math.min(outH, bitmapCreateScaledBitmap.getHeight() - iCoerceAtLeast2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(outW, outH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCreateScaledBitmap, new Rect(iCoerceAtLeast, iCoerceAtLeast2, iMin + iCoerceAtLeast, iMin2 + iCoerceAtLeast2), new Rect(0, 0, outW, outH), new Paint(2));
        if (bitmapCreateScaledBitmap != source && !bitmapCreateScaledBitmap.isRecycled()) {
            bitmapCreateScaledBitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public final Bitmap f(Bitmap source, float alpha) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        Paint paint = new Paint(2);
        paint.setAlpha(RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(alpha, 0.0f, 1.0f) * 255.0f), 0, 255));
        canvas.drawBitmap(source, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }
}
