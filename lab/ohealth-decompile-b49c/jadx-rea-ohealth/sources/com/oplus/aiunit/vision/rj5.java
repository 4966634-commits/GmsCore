package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0018\u0010\u0019Ja\u0010!\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b!\u0010\"J=\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b#\u0010$J+\u0010(\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/rj5;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "mask", "", "viewW", "viewH", "Landroid/graphics/RectF;", "c", "(Landroid/graphics/Bitmap;II)Landroid/graphics/RectF;", "", "viewAspect", "contentAspect", "limitRectNorm", "Lkotlin/Pair;", "f", "(FFLandroid/graphics/RectF;)Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/i9n;", "e", "(FFLandroid/graphics/RectF;)Lcom/oplus/aiunit/vision/i9n;", "visibleW", "visibleH", "g", "(FFFFLandroid/graphics/RectF;)F", "contentW", "contentH", "contentScale", "translateX", "translateY", "recordedViewW", "recordedViewH", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(IIIIFFFIILandroid/graphics/RectF;)Lcom/oplus/aiunit/vision/i9n;", CmcdData.STREAMING_FORMAT_HLS, "(FFFLandroid/graphics/RectF;)Lkotlin/Pair;", "window", "", "clampPan", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i9n;Landroid/graphics/RectF;Z)Lcom/oplus/aiunit/vision/i9n;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class rj5 {

    @NotNull
    public static final rj5 a = new rj5();

    public static /* synthetic */ TextureWindowState b(rj5 rj5Var, TextureWindowState textureWindowState, RectF rectF, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            rectF = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return rj5Var.a(textureWindowState, rectF, z);
    }

    public static /* synthetic */ RectF d(rj5 rj5Var, Bitmap bitmap, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return rj5Var.c(bitmap, i, i2);
    }

    @NotNull
    public final TextureWindowState a(@NotNull TextureWindowState window, @Nullable RectF limitRectNorm, boolean clampPan) {
        Intrinsics.checkNotNullParameter(window, "window");
        float fCoerceIn = RangesKt.coerceIn(window.getVisibleWidth(), 0.05f, 4.0f);
        float fCoerceIn2 = RangesKt.coerceIn(window.getVisibleHeight(), 0.05f, 4.0f);
        if (!clampPan) {
            return new TextureWindowState(fCoerceIn, fCoerceIn2, window.getPanX(), window.getPanY());
        }
        Pair<Float, Float> pairA = ak1.a.a(fCoerceIn, fCoerceIn2, window.getPanX(), window.getPanY(), limitRectNorm);
        return new TextureWindowState(fCoerceIn, fCoerceIn2, pairA.component1().floatValue(), pairA.component2().floatValue());
    }

    @Nullable
    public final RectF c(@NotNull Bitmap mask, int viewW, int viewH) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        return zj1.a.a(mask);
    }

    @NotNull
    public final TextureWindowState e(float viewAspect, float contentAspect, @Nullable RectF limitRectNorm) {
        Pair<Float, Float> pairF = f(viewAspect, contentAspect, limitRectNorm);
        float fFloatValue = pairF.component1().floatValue();
        float fFloatValue2 = pairF.component2().floatValue();
        Pair<Float, Float> pairE = ak1.a.e(fFloatValue, fFloatValue2, limitRectNorm);
        return new TextureWindowState(fFloatValue, fFloatValue2, pairE.component1().floatValue(), pairE.component2().floatValue());
    }

    @NotNull
    public final Pair<Float, Float> f(float viewAspect, float contentAspect, @Nullable RectF limitRectNorm) {
        ak1 ak1Var = ak1.a;
        Pair<Float, Float> pairD = ak1Var.d(viewAspect, contentAspect);
        float fFloatValue = pairD.component1().floatValue();
        float fFloatValue2 = pairD.component2().floatValue();
        return limitRectNorm != null ? ak1Var.h(fFloatValue, fFloatValue2, limitRectNorm, 1.0f) : TuplesKt.to(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
    }

    public final float g(float viewAspect, float contentAspect, float visibleW, float visibleH, @Nullable RectF limitRectNorm) {
        return ak1.a.j(viewAspect, contentAspect, visibleW, visibleH, limitRectNorm);
    }

    @NotNull
    public final Pair<Float, Float> h(float viewAspect, float contentAspect, float contentScale, @Nullable RectF limitRectNorm) {
        return ak1.a.m(viewAspect, contentAspect, contentScale, limitRectNorm);
    }

    @NotNull
    public final TextureWindowState i(int viewW, int viewH, int contentW, int contentH, float contentScale, float translateX, float translateY, int recordedViewW, int recordedViewH, @Nullable RectF limitRectNorm) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(contentScale, 0.05f);
        float f = recordedViewW;
        float f2 = contentW;
        float fCoerceIn = RangesKt.coerceIn(f / (f2 * fCoerceAtLeast), 0.05f, 4.0f);
        float f3 = recordedViewH;
        float f4 = contentH;
        float fCoerceIn2 = RangesKt.coerceIn(f3 / (fCoerceAtLeast * f4), 0.05f, 4.0f);
        float f5 = f2 / f4;
        Pair<Float, Float> pairH = h(viewW / viewH, f5, g(f / f3, f5, fCoerceIn, fCoerceIn2, limitRectNorm), limitRectNorm);
        return new TextureWindowState(RangesKt.coerceIn(pairH.component1().floatValue(), 0.05f, 4.0f), RangesKt.coerceIn(pairH.component2().floatValue(), 0.05f, 4.0f), (-0.5f) - (((translateX / f) - 0.5f) * fCoerceIn), (-0.5f) - (((translateY / f3) - 0.5f) * fCoerceIn2));
    }
}
