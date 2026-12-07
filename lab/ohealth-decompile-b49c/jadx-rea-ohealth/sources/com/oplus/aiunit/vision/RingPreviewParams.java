package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.model.VerticalGravity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b-\u0010(R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b%\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u00104\u001a\u0004\b1\u00105¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/p4h;", "", "", "bRingContentWidthPx", "bRingContentHeightPx", "bRingMarginLeftPx", "bRingMarginTopPx", "bRingMarginRightPx", "bRingMarginBottomPx", "Lcom/heytap/health/video/model/VerticalGravity;", "bRingVerticalGravity", "alpha", "", "forceLayout", "Lcom/oplus/aiunit/vision/hpe;", "shapeSpec", "<init>", "(FFFFFFLcom/heytap/health/video/model/VerticalGravity;FZLcom/oplus/aiunit/vision/hpe;)V", "j", "()Z", "", "viewWidthPx", "viewHeightPx", "Lkotlin/Pair;", "k", "(II)Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/wy0;", CmcdData.STREAM_TYPE_LIVE, "(II)Lcom/oplus/aiunit/vision/wy0;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "b", "e", "d", "g", "f", "Lcom/heytap/health/video/model/VerticalGravity;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/video/model/VerticalGravity;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "getForceLayout", "Lcom/oplus/aiunit/vision/hpe;", "()Lcom/oplus/aiunit/vision/hpe;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p4h, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class RingPreviewParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float bRingContentWidthPx;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float bRingContentHeightPx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float bRingMarginLeftPx;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float bRingMarginTopPx;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float bRingMarginRightPx;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float bRingMarginBottomPx;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final VerticalGravity bRingVerticalGravity;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final float alpha;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean forceLayout;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final PlayerPresentationShapeSpec shapeSpec;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.p4h$a */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerticalGravity.values().length];
            try {
                iArr[VerticalGravity.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerticalGravity.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerticalGravity.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RingPreviewParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, false, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    /* renamed from: a, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: b, reason: from getter */
    public final float getBRingContentHeightPx() {
        return this.bRingContentHeightPx;
    }

    /* renamed from: c, reason: from getter */
    public final float getBRingContentWidthPx() {
        return this.bRingContentWidthPx;
    }

    /* renamed from: d, reason: from getter */
    public final float getBRingMarginBottomPx() {
        return this.bRingMarginBottomPx;
    }

    /* renamed from: e, reason: from getter */
    public final float getBRingMarginLeftPx() {
        return this.bRingMarginLeftPx;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RingPreviewParams)) {
            return false;
        }
        RingPreviewParams ringPreviewParams = (RingPreviewParams) other;
        return Float.compare(this.bRingContentWidthPx, ringPreviewParams.bRingContentWidthPx) == 0 && Float.compare(this.bRingContentHeightPx, ringPreviewParams.bRingContentHeightPx) == 0 && Float.compare(this.bRingMarginLeftPx, ringPreviewParams.bRingMarginLeftPx) == 0 && Float.compare(this.bRingMarginTopPx, ringPreviewParams.bRingMarginTopPx) == 0 && Float.compare(this.bRingMarginRightPx, ringPreviewParams.bRingMarginRightPx) == 0 && Float.compare(this.bRingMarginBottomPx, ringPreviewParams.bRingMarginBottomPx) == 0 && this.bRingVerticalGravity == ringPreviewParams.bRingVerticalGravity && Float.compare(this.alpha, ringPreviewParams.alpha) == 0 && this.forceLayout == ringPreviewParams.forceLayout && Intrinsics.areEqual(this.shapeSpec, ringPreviewParams.shapeSpec);
    }

    /* renamed from: f, reason: from getter */
    public final float getBRingMarginRightPx() {
        return this.bRingMarginRightPx;
    }

    /* renamed from: g, reason: from getter */
    public final float getBRingMarginTopPx() {
        return this.bRingMarginTopPx;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final VerticalGravity getBRingVerticalGravity() {
        return this.bRingVerticalGravity;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((Float.hashCode(this.bRingContentWidthPx) * 31) + Float.hashCode(this.bRingContentHeightPx)) * 31) + Float.hashCode(this.bRingMarginLeftPx)) * 31) + Float.hashCode(this.bRingMarginTopPx)) * 31) + Float.hashCode(this.bRingMarginRightPx)) * 31) + Float.hashCode(this.bRingMarginBottomPx)) * 31) + this.bRingVerticalGravity.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.forceLayout)) * 31;
        PlayerPresentationShapeSpec playerPresentationShapeSpec = this.shapeSpec;
        return iHashCode + (playerPresentationShapeSpec == null ? 0 : playerPresentationShapeSpec.hashCode());
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final PlayerPresentationShapeSpec getShapeSpec() {
        return this.shapeSpec;
    }

    public final boolean j() {
        return this.forceLayout || this.alpha > 0.0f;
    }

    @NotNull
    public final Pair<Float, Float> k(int viewWidthPx, int viewHeightPx) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(viewWidthPx, 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(viewHeightPx, 1.0f);
        if (!j()) {
            return TuplesKt.to(Float.valueOf(fCoerceAtLeast), Float.valueOf(fCoerceAtLeast2));
        }
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast((fCoerceAtLeast - this.bRingMarginLeftPx) - this.bRingMarginRightPx, 1.0f);
        float fCoerceAtLeast4 = RangesKt.coerceAtLeast((fCoerceAtLeast2 - this.bRingMarginTopPx) - this.bRingMarginBottomPx, 1.0f);
        float f = this.bRingContentWidthPx;
        if (f > 0.0f) {
            float f2 = this.bRingContentHeightPx;
            if (f2 > 0.0f) {
                float f3 = f / f2;
                return f3 > fCoerceAtLeast3 / fCoerceAtLeast4 ? TuplesKt.to(Float.valueOf(fCoerceAtLeast3), Float.valueOf(fCoerceAtLeast3 / f3)) : TuplesKt.to(Float.valueOf(f3 * fCoerceAtLeast4), Float.valueOf(fCoerceAtLeast4));
            }
        }
        return TuplesKt.to(Float.valueOf(fCoerceAtLeast3), Float.valueOf(fCoerceAtLeast4));
    }

    @NotNull
    public final BRingLayout l(int viewWidthPx, int viewHeightPx) {
        float f;
        float f2;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(viewWidthPx, 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(viewHeightPx, 1.0f);
        Pair<Float, Float> pairK = k(viewWidthPx, viewHeightPx);
        float fFloatValue = pairK.component1().floatValue();
        float fFloatValue2 = pairK.component2().floatValue();
        if (!j()) {
            return new BRingLayout(0.0f, 0.0f, fFloatValue, fFloatValue2);
        }
        float f3 = this.bRingMarginLeftPx;
        float f4 = f3 + ((((fCoerceAtLeast - f3) - this.bRingMarginRightPx) - fFloatValue) * 0.5f);
        float f5 = ((fCoerceAtLeast2 - this.bRingMarginTopPx) - this.bRingMarginBottomPx) - fFloatValue2;
        int i = a.$EnumSwitchMapping$0[this.bRingVerticalGravity.ordinal()];
        if (i != 1) {
            if (i == 2) {
                f2 = this.bRingMarginTopPx;
                f5 *= 0.5f;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f2 = this.bRingMarginTopPx;
            }
            f = f2 + f5;
        } else {
            f = this.bRingMarginTopPx;
        }
        return new BRingLayout(f4, f, fFloatValue, fFloatValue2);
    }

    @NotNull
    public String toString() {
        return "RingPreviewParams(bRingContentWidthPx=" + this.bRingContentWidthPx + ", bRingContentHeightPx=" + this.bRingContentHeightPx + ", bRingMarginLeftPx=" + this.bRingMarginLeftPx + ", bRingMarginTopPx=" + this.bRingMarginTopPx + ", bRingMarginRightPx=" + this.bRingMarginRightPx + ", bRingMarginBottomPx=" + this.bRingMarginBottomPx + ", bRingVerticalGravity=" + this.bRingVerticalGravity + ", alpha=" + this.alpha + ", forceLayout=" + this.forceLayout + ", shapeSpec=" + this.shapeSpec + ")";
    }

    public RingPreviewParams(float f, float f2, float f3, float f4, float f5, float f6, @NotNull VerticalGravity bRingVerticalGravity, float f7, boolean z, @Nullable PlayerPresentationShapeSpec playerPresentationShapeSpec) {
        Intrinsics.checkNotNullParameter(bRingVerticalGravity, "bRingVerticalGravity");
        this.bRingContentWidthPx = f;
        this.bRingContentHeightPx = f2;
        this.bRingMarginLeftPx = f3;
        this.bRingMarginTopPx = f4;
        this.bRingMarginRightPx = f5;
        this.bRingMarginBottomPx = f6;
        this.bRingVerticalGravity = bRingVerticalGravity;
        this.alpha = f7;
        this.forceLayout = z;
        this.shapeSpec = playerPresentationShapeSpec;
    }

    public /* synthetic */ RingPreviewParams(float f, float f2, float f3, float f4, float f5, float f6, VerticalGravity verticalGravity, float f7, boolean z, PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.0f : f5, (i & 32) != 0 ? 0.0f : f6, (i & 64) != 0 ? VerticalGravity.CENTER : verticalGravity, (i & 128) != 0 ? 0.0f : f7, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : playerPresentationShapeSpec);
    }
}
