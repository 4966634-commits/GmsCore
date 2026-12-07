package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b)\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b,\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b-\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b0\u0010\"R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b.\u0010\"¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/brf;", "", "", "detailPaneWidthDp", "detailPaneCornerRadiusDp", "mapStartDp", "mapEndOverflowDp", "mapFadeWidthDp", "primaryMetricTopDp", "metricLabelGapDp", "gpsTopDp", "gpsEndDp", "mapPageIndicatorStartDp", "mapPageIndicatorBottomDp", "plainPageIndicatorBottomDp", "metricToPageIndicatorGapDp", "controlPanelWidthDp", "topBarTopDp", "topBarHorizontalInsetDp", "<init>", "(FFFFFFFFFFFFFFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "b", "j", "d", "f", "e", "g", "getPrimaryMetricTopDp", "k", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "getMetricToPageIndicatorGapDp", "n", "o", TtmlNode.TAG_P, "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.brf, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeTabletLayoutSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float detailPaneWidthDp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float detailPaneCornerRadiusDp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float mapStartDp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float mapEndOverflowDp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float mapFadeWidthDp;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float primaryMetricTopDp;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float metricLabelGapDp;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final float gpsTopDp;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final float gpsEndDp;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final float mapPageIndicatorStartDp;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final float mapPageIndicatorBottomDp;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final float plainPageIndicatorBottomDp;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final float metricToPageIndicatorGapDp;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final float controlPanelWidthDp;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final float topBarTopDp;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final float topBarHorizontalInsetDp;

    public RealtimeTabletLayoutSpec(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.detailPaneWidthDp = f;
        this.detailPaneCornerRadiusDp = f2;
        this.mapStartDp = f3;
        this.mapEndOverflowDp = f4;
        this.mapFadeWidthDp = f5;
        this.primaryMetricTopDp = f6;
        this.metricLabelGapDp = f7;
        this.gpsTopDp = f8;
        this.gpsEndDp = f9;
        this.mapPageIndicatorStartDp = f10;
        this.mapPageIndicatorBottomDp = f11;
        this.plainPageIndicatorBottomDp = f12;
        this.metricToPageIndicatorGapDp = f13;
        this.controlPanelWidthDp = f14;
        this.topBarTopDp = f15;
        this.topBarHorizontalInsetDp = f16;
    }

    /* renamed from: a, reason: from getter */
    public final float getControlPanelWidthDp() {
        return this.controlPanelWidthDp;
    }

    /* renamed from: b, reason: from getter */
    public final float getDetailPaneCornerRadiusDp() {
        return this.detailPaneCornerRadiusDp;
    }

    /* renamed from: c, reason: from getter */
    public final float getDetailPaneWidthDp() {
        return this.detailPaneWidthDp;
    }

    /* renamed from: d, reason: from getter */
    public final float getGpsEndDp() {
        return this.gpsEndDp;
    }

    /* renamed from: e, reason: from getter */
    public final float getGpsTopDp() {
        return this.gpsTopDp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeTabletLayoutSpec)) {
            return false;
        }
        RealtimeTabletLayoutSpec realtimeTabletLayoutSpec = (RealtimeTabletLayoutSpec) other;
        return Float.compare(this.detailPaneWidthDp, realtimeTabletLayoutSpec.detailPaneWidthDp) == 0 && Float.compare(this.detailPaneCornerRadiusDp, realtimeTabletLayoutSpec.detailPaneCornerRadiusDp) == 0 && Float.compare(this.mapStartDp, realtimeTabletLayoutSpec.mapStartDp) == 0 && Float.compare(this.mapEndOverflowDp, realtimeTabletLayoutSpec.mapEndOverflowDp) == 0 && Float.compare(this.mapFadeWidthDp, realtimeTabletLayoutSpec.mapFadeWidthDp) == 0 && Float.compare(this.primaryMetricTopDp, realtimeTabletLayoutSpec.primaryMetricTopDp) == 0 && Float.compare(this.metricLabelGapDp, realtimeTabletLayoutSpec.metricLabelGapDp) == 0 && Float.compare(this.gpsTopDp, realtimeTabletLayoutSpec.gpsTopDp) == 0 && Float.compare(this.gpsEndDp, realtimeTabletLayoutSpec.gpsEndDp) == 0 && Float.compare(this.mapPageIndicatorStartDp, realtimeTabletLayoutSpec.mapPageIndicatorStartDp) == 0 && Float.compare(this.mapPageIndicatorBottomDp, realtimeTabletLayoutSpec.mapPageIndicatorBottomDp) == 0 && Float.compare(this.plainPageIndicatorBottomDp, realtimeTabletLayoutSpec.plainPageIndicatorBottomDp) == 0 && Float.compare(this.metricToPageIndicatorGapDp, realtimeTabletLayoutSpec.metricToPageIndicatorGapDp) == 0 && Float.compare(this.controlPanelWidthDp, realtimeTabletLayoutSpec.controlPanelWidthDp) == 0 && Float.compare(this.topBarTopDp, realtimeTabletLayoutSpec.topBarTopDp) == 0 && Float.compare(this.topBarHorizontalInsetDp, realtimeTabletLayoutSpec.topBarHorizontalInsetDp) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final float getMapEndOverflowDp() {
        return this.mapEndOverflowDp;
    }

    /* renamed from: g, reason: from getter */
    public final float getMapFadeWidthDp() {
        return this.mapFadeWidthDp;
    }

    /* renamed from: h, reason: from getter */
    public final float getMapPageIndicatorBottomDp() {
        return this.mapPageIndicatorBottomDp;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((Float.hashCode(this.detailPaneWidthDp) * 31) + Float.hashCode(this.detailPaneCornerRadiusDp)) * 31) + Float.hashCode(this.mapStartDp)) * 31) + Float.hashCode(this.mapEndOverflowDp)) * 31) + Float.hashCode(this.mapFadeWidthDp)) * 31) + Float.hashCode(this.primaryMetricTopDp)) * 31) + Float.hashCode(this.metricLabelGapDp)) * 31) + Float.hashCode(this.gpsTopDp)) * 31) + Float.hashCode(this.gpsEndDp)) * 31) + Float.hashCode(this.mapPageIndicatorStartDp)) * 31) + Float.hashCode(this.mapPageIndicatorBottomDp)) * 31) + Float.hashCode(this.plainPageIndicatorBottomDp)) * 31) + Float.hashCode(this.metricToPageIndicatorGapDp)) * 31) + Float.hashCode(this.controlPanelWidthDp)) * 31) + Float.hashCode(this.topBarTopDp)) * 31) + Float.hashCode(this.topBarHorizontalInsetDp);
    }

    /* renamed from: i, reason: from getter */
    public final float getMapPageIndicatorStartDp() {
        return this.mapPageIndicatorStartDp;
    }

    /* renamed from: j, reason: from getter */
    public final float getMapStartDp() {
        return this.mapStartDp;
    }

    /* renamed from: k, reason: from getter */
    public final float getMetricLabelGapDp() {
        return this.metricLabelGapDp;
    }

    /* renamed from: l, reason: from getter */
    public final float getPlainPageIndicatorBottomDp() {
        return this.plainPageIndicatorBottomDp;
    }

    /* renamed from: m, reason: from getter */
    public final float getTopBarHorizontalInsetDp() {
        return this.topBarHorizontalInsetDp;
    }

    /* renamed from: n, reason: from getter */
    public final float getTopBarTopDp() {
        return this.topBarTopDp;
    }

    @NotNull
    public String toString() {
        return "RealtimeTabletLayoutSpec(detailPaneWidthDp=" + this.detailPaneWidthDp + ", detailPaneCornerRadiusDp=" + this.detailPaneCornerRadiusDp + ", mapStartDp=" + this.mapStartDp + ", mapEndOverflowDp=" + this.mapEndOverflowDp + ", mapFadeWidthDp=" + this.mapFadeWidthDp + ", primaryMetricTopDp=" + this.primaryMetricTopDp + ", metricLabelGapDp=" + this.metricLabelGapDp + ", gpsTopDp=" + this.gpsTopDp + ", gpsEndDp=" + this.gpsEndDp + ", mapPageIndicatorStartDp=" + this.mapPageIndicatorStartDp + ", mapPageIndicatorBottomDp=" + this.mapPageIndicatorBottomDp + ", plainPageIndicatorBottomDp=" + this.plainPageIndicatorBottomDp + ", metricToPageIndicatorGapDp=" + this.metricToPageIndicatorGapDp + ", controlPanelWidthDp=" + this.controlPanelWidthDp + ", topBarTopDp=" + this.topBarTopDp + ", topBarHorizontalInsetDp=" + this.topBarHorizontalInsetDp + ")";
    }
}
