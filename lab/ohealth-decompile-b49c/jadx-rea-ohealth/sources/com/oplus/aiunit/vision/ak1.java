package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJK\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010#J7\u0010$\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b$\u0010%J;\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b'\u0010(J3\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010*JC\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u00100J;\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u0010\u001eJ7\u00107\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/ak1;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/sm5;", "state", "", "k", "(Lcom/oplus/aiunit/vision/sm5;)Z", "pendingDefaultCenterPan", "fromUserScale", "", "visibleWidth", "visibleHeight", CmcdData.STREAM_TYPE_LIVE, "(ZZFF)Z", "viewAspect", "contentAspect", "Lkotlin/Pair;", "d", "(FF)Lkotlin/Pair;", "baseW", "baseH", "Landroid/graphics/RectF;", "limitNorm", "globalZoom", CmcdData.STREAMING_FORMAT_HLS, "(FFLandroid/graphics/RectF;F)Lkotlin/Pair;", "zoomMin", "g", "(FFFF)Lkotlin/Pair;", "visibleW", "visibleH", "zoomMax", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(FFFFLandroid/graphics/RectF;FF)F", "j", "(FFFFLandroid/graphics/RectF;)F", "contentScale", CmcdData.OBJECT_TYPE_MANIFEST, "(FFFLandroid/graphics/RectF;)Lkotlin/Pair;", "e", "(FFLandroid/graphics/RectF;)Lkotlin/Pair;", "panX", "panY", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFFLandroid/graphics/RectF;)Lkotlin/Pair;", "f", "(FFLandroid/graphics/RectF;)F", "c", "pan", "visible", "contentSize", "limitStart", "limitSize", "b", "(FFFFF)F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBgMaskWindowMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgMaskWindowMath.kt\ncom/heytap/health/video/depth/mask/BgMaskWindowMath\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
/* loaded from: classes10.dex */
public final class ak1 {

    @NotNull
    public static final ak1 a = new ak1();

    @NotNull
    public final Pair<Float, Float> a(float visibleW, float visibleH, float panX, float panY, @Nullable RectF limitNorm) {
        RectF rectF = null;
        if (limitNorm != null && limitNorm.width() > 0.001f && limitNorm.height() > 0.001f) {
            rectF = limitNorm;
        }
        if (rectF == null) {
            return c(visibleW, visibleH, panX, panY);
        }
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right - f;
        float f4 = rectF.bottom - f2;
        float fCoerceAtLeast = 1.0f / RangesKt.coerceAtLeast(visibleW, 0.05f);
        float fCoerceAtLeast2 = 1.0f / RangesKt.coerceAtLeast(visibleH, 0.05f);
        return TuplesKt.to(Float.valueOf(b(panX, visibleW, fCoerceAtLeast, f, f3)), Float.valueOf(b(panY, visibleH, fCoerceAtLeast2, f2, f4)));
    }

    public final float b(float pan, float visible, float contentSize, float limitStart, float limitSize) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(visible, 0.05f);
        float f = limitStart + limitSize;
        if (contentSize <= limitSize) {
            return (fCoerceAtLeast * (0.5f - (limitStart + ((limitSize - contentSize) * 0.5f)))) - 0.5f;
        }
        float f2 = ((0.5f - limitStart) * fCoerceAtLeast) - 0.5f;
        float f3 = 0.5f - (fCoerceAtLeast * (f - 0.5f));
        if (f2 > f3) {
            return (f2 + f3) * 0.5f;
        }
        float fCoerceAtMost = RangesKt.coerceAtMost(4.8828125E-4f, (f3 - f2) * 0.25f);
        return RangesKt.coerceIn(pan, f2 + fCoerceAtMost, f3 - fCoerceAtMost);
    }

    public final Pair<Float, Float> c(float visibleW, float visibleH, float panX, float panY) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((1.0f - RangesKt.coerceIn(visibleW, 0.05f, 4.0f)) * 0.5f, 0.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast((1.0f - RangesKt.coerceIn(visibleH, 0.05f, 4.0f)) * 0.5f, 0.0f);
        float fCoerceAtMost = RangesKt.coerceAtMost(4.8828125E-4f, fCoerceAtLeast * 0.25f);
        float fCoerceAtMost2 = RangesKt.coerceAtMost(4.8828125E-4f, 0.25f * fCoerceAtLeast2);
        return TuplesKt.to(Float.valueOf(RangesKt.coerceIn(panX, (-fCoerceAtLeast) + fCoerceAtMost, fCoerceAtLeast - fCoerceAtMost)), Float.valueOf(RangesKt.coerceIn(panY, (-fCoerceAtLeast2) + fCoerceAtMost2, fCoerceAtLeast2 - fCoerceAtMost2)));
    }

    @NotNull
    public final Pair<Float, Float> d(float viewAspect, float contentAspect) {
        Float fValueOf = Float.valueOf(1.0f);
        return viewAspect > contentAspect ? TuplesKt.to(fValueOf, Float.valueOf(contentAspect / viewAspect)) : TuplesKt.to(Float.valueOf(viewAspect / contentAspect), fValueOf);
    }

    @NotNull
    public final Pair<Float, Float> e(float visibleW, float visibleH, @Nullable RectF limitNorm) {
        if (limitNorm == null) {
            return TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        return TuplesKt.to(Float.valueOf(visibleW * (0.5f - ((limitNorm.left + limitNorm.right) * 0.5f))), Float.valueOf(visibleH * (0.5f - ((limitNorm.top + limitNorm.bottom) * 0.5f))));
    }

    public final float f(float baseW, float baseH, RectF limitNorm) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(limitNorm.width(), 0.001f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(limitNorm.height(), 0.001f);
        return RangesKt.coerceAtLeast(Math.max(fCoerceAtLeast / (1.0f / RangesKt.coerceAtLeast(baseW, 0.05f)), fCoerceAtLeast2 / (1.0f / RangesKt.coerceAtLeast(baseH, 0.05f))), 0.001f);
    }

    @NotNull
    public final Pair<Float, Float> g(float viewAspect, float contentAspect, float globalZoom, float zoomMin) {
        Pair<Float, Float> pairD = d(viewAspect, contentAspect);
        float fFloatValue = pairD.component1().floatValue();
        float fFloatValue2 = pairD.component2().floatValue();
        float fCoerceAtLeast = RangesKt.coerceAtLeast(globalZoom, zoomMin);
        return TuplesKt.to(Float.valueOf(RangesKt.coerceIn(fFloatValue / fCoerceAtLeast, 0.05f, 4.0f)), Float.valueOf(RangesKt.coerceIn(fFloatValue2 / fCoerceAtLeast, 0.05f, 4.0f)));
    }

    @NotNull
    public final Pair<Float, Float> h(float baseW, float baseH, @NotNull RectF limitNorm, float globalZoom) {
        Intrinsics.checkNotNullParameter(limitNorm, "limitNorm");
        float f = f(baseW, baseH, limitNorm);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(globalZoom, 1.0f);
        return TuplesKt.to(Float.valueOf(RangesKt.coerceAtLeast((baseW / f) / fCoerceAtLeast, 0.05f)), Float.valueOf(RangesKt.coerceAtLeast((baseH / f) / fCoerceAtLeast, 0.05f)));
    }

    public final float i(float viewAspect, float contentAspect, float visibleW, float visibleH, @Nullable RectF limitNorm, float zoomMin, float zoomMax) {
        Pair<Float, Float> pairD = d(viewAspect, contentAspect);
        float fFloatValue = pairD.component1().floatValue();
        float fFloatValue2 = pairD.component2().floatValue();
        return viewAspect > contentAspect ? limitNorm != null ? RangesKt.coerceIn((fFloatValue / f(fFloatValue, fFloatValue2, limitNorm)) / RangesKt.coerceAtLeast(visibleW, 0.05f), zoomMin, zoomMax) : RangesKt.coerceIn(fFloatValue / RangesKt.coerceAtLeast(visibleW, 0.05f), zoomMin, zoomMax) : limitNorm != null ? RangesKt.coerceIn((fFloatValue2 / f(fFloatValue, fFloatValue2, limitNorm)) / RangesKt.coerceAtLeast(visibleH, 0.05f), zoomMin, zoomMax) : RangesKt.coerceIn(fFloatValue2 / RangesKt.coerceAtLeast(visibleH, 0.05f), zoomMin, zoomMax);
    }

    public final float j(float viewAspect, float contentAspect, float visibleW, float visibleH, @Nullable RectF limitNorm) {
        Pair<Float, Float> pairD = d(viewAspect, contentAspect);
        float fFloatValue = pairD.component1().floatValue();
        float fFloatValue2 = pairD.component2().floatValue();
        return viewAspect > contentAspect ? limitNorm != null ? RangesKt.coerceIn((fFloatValue / f(fFloatValue, fFloatValue2, limitNorm)) / RangesKt.coerceAtLeast(visibleW, 0.05f), 0.05f, 3.0f) : RangesKt.coerceIn(fFloatValue / RangesKt.coerceAtLeast(visibleW, 0.05f), 0.05f, 3.0f) : limitNorm != null ? RangesKt.coerceIn((fFloatValue2 / f(fFloatValue, fFloatValue2, limitNorm)) / RangesKt.coerceAtLeast(visibleH, 0.05f), 0.05f, 3.0f) : RangesKt.coerceIn(fFloatValue2 / RangesKt.coerceAtLeast(visibleH, 0.05f), 0.05f, 3.0f);
    }

    public final boolean k(@NotNull sm5 state) {
        RectF maskLimitRectNorm;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getWindowPolicy().getApplyMaskLimit() && (maskLimitRectNorm = state.getMaskLimitRectNorm()) != null && maskLimitRectNorm.width() > 0.001f && maskLimitRectNorm.height() > 0.001f) {
            return (state.getUseStaticBgFgImages() && state.getRingPreviewParams() == null) ? false : true;
        }
        return false;
    }

    public final boolean l(boolean pendingDefaultCenterPan, boolean fromUserScale, float visibleWidth, float visibleHeight) {
        return !fromUserScale ? true ^ pendingDefaultCenterPan : visibleWidth > 1.0f || visibleHeight > 1.0f;
    }

    @NotNull
    public final Pair<Float, Float> m(float viewAspect, float contentAspect, float contentScale, @Nullable RectF limitNorm) {
        Pair<Float, Float> pairD = d(viewAspect, contentAspect);
        float fFloatValue = pairD.component1().floatValue();
        float fFloatValue2 = pairD.component2().floatValue();
        float fCoerceIn = RangesKt.coerceIn(contentScale, 0.05f, 3.0f);
        if (limitNorm == null) {
            return TuplesKt.to(Float.valueOf(RangesKt.coerceIn(fFloatValue / fCoerceIn, 0.05f, 4.0f)), Float.valueOf(RangesKt.coerceIn(fFloatValue2 / fCoerceIn, 0.05f, 4.0f)));
        }
        float f = f(fFloatValue, fFloatValue2, limitNorm);
        return TuplesKt.to(Float.valueOf(RangesKt.coerceAtLeast((fFloatValue / f) / fCoerceIn, 0.05f)), Float.valueOf(RangesKt.coerceAtLeast((fFloatValue2 / f) / fCoerceIn, 0.05f)));
    }
}
