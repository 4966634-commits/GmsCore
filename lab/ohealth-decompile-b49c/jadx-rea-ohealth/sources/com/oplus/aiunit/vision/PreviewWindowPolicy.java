package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0019B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\fJB\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b#\u0010\f¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/rxe;", "", "", "applyMaskLimit", "clampPanWithMask", "", "zoomMin", "zoomMax", "baselineZoom", "<init>", "(ZZFFF)V", "f", "()F", "e", "c", "(ZZFFF)Lcom/oplus/aiunit/vision/rxe;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "g", "()Z", "b", CmcdData.STREAMING_FORMAT_HLS, UserInfo.SEX_FEMALE, "getZoomMin", "d", "getZoomMax", "getBaselineZoom", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rxe, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PreviewWindowPolicy {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final PreviewWindowPolicy g = new PreviewWindowPolicy(false, false, 0.0f, 0.0f, 0.0f, 31, null);

    @NotNull
    public static final PreviewWindowPolicy h = new PreviewWindowPolicy(false, false, 0.25f, 2.0f, 1.0f);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean applyMaskLimit;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean clampPanWithMask;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float zoomMin;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float zoomMax;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float baselineZoom;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/rxe$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/rxe;", "DEFAULT", "Lcom/oplus/aiunit/vision/rxe;", "b", "()Lcom/oplus/aiunit/vision/rxe;", "COOP", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.rxe$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PreviewWindowPolicy a() {
            return PreviewWindowPolicy.h;
        }

        @NotNull
        public final PreviewWindowPolicy b() {
            return PreviewWindowPolicy.g;
        }

        public Companion() {
        }
    }

    public PreviewWindowPolicy() {
        this(false, false, 0.0f, 0.0f, 0.0f, 31, null);
    }

    public static /* synthetic */ PreviewWindowPolicy d(PreviewWindowPolicy previewWindowPolicy, boolean z, boolean z2, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = previewWindowPolicy.applyMaskLimit;
        }
        if ((i & 2) != 0) {
            z2 = previewWindowPolicy.clampPanWithMask;
        }
        if ((i & 4) != 0) {
            f = previewWindowPolicy.zoomMin;
        }
        if ((i & 8) != 0) {
            f2 = previewWindowPolicy.zoomMax;
        }
        if ((i & 16) != 0) {
            f3 = previewWindowPolicy.baselineZoom;
        }
        float f4 = f3;
        float f5 = f;
        return previewWindowPolicy.c(z, z2, f5, f2, f4);
    }

    @NotNull
    public final PreviewWindowPolicy c(boolean applyMaskLimit, boolean clampPanWithMask, float zoomMin, float zoomMax, float baselineZoom) {
        return new PreviewWindowPolicy(applyMaskLimit, clampPanWithMask, zoomMin, zoomMax, baselineZoom);
    }

    public final float e() {
        return RangesKt.coerceAtLeast(this.zoomMax * RangesKt.coerceAtLeast(this.baselineZoom, 0.001f), f());
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewWindowPolicy)) {
            return false;
        }
        PreviewWindowPolicy previewWindowPolicy = (PreviewWindowPolicy) other;
        return this.applyMaskLimit == previewWindowPolicy.applyMaskLimit && this.clampPanWithMask == previewWindowPolicy.clampPanWithMask && Float.compare(this.zoomMin, previewWindowPolicy.zoomMin) == 0 && Float.compare(this.zoomMax, previewWindowPolicy.zoomMax) == 0 && Float.compare(this.baselineZoom, previewWindowPolicy.baselineZoom) == 0;
    }

    public final float f() {
        return RangesKt.coerceAtLeast(this.zoomMin * RangesKt.coerceAtLeast(this.baselineZoom, 0.001f), 0.05f);
    }

    /* renamed from: g, reason: from getter */
    public final boolean getApplyMaskLimit() {
        return this.applyMaskLimit;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getClampPanWithMask() {
        return this.clampPanWithMask;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.applyMaskLimit) * 31) + Boolean.hashCode(this.clampPanWithMask)) * 31) + Float.hashCode(this.zoomMin)) * 31) + Float.hashCode(this.zoomMax)) * 31) + Float.hashCode(this.baselineZoom);
    }

    @NotNull
    public String toString() {
        return "PreviewWindowPolicy(applyMaskLimit=" + this.applyMaskLimit + ", clampPanWithMask=" + this.clampPanWithMask + ", zoomMin=" + this.zoomMin + ", zoomMax=" + this.zoomMax + ", baselineZoom=" + this.baselineZoom + ")";
    }

    public PreviewWindowPolicy(boolean z, boolean z2, float f, float f2, float f3) {
        this.applyMaskLimit = z;
        this.clampPanWithMask = z2;
        this.zoomMin = f;
        this.zoomMax = f2;
        this.baselineZoom = f3;
    }

    public /* synthetic */ PreviewWindowPolicy(boolean z, boolean z2, float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? 1.0f : f, (i & 8) != 0 ? 3.0f : f2, (i & 16) != 0 ? 1.0f : f3);
    }
}
