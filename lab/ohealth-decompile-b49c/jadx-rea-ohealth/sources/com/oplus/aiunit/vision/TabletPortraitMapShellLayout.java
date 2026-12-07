package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/rjm;", "", "", "mapHeightDp", "bottomHeightDp", "dataTopGapDp", "controlBandHeightDp", "dataAreaHeightDp", "Lcom/oplus/aiunit/vision/qjm;", "metricLayout", "<init>", "(FFFFFLcom/oplus/aiunit/vision/qjm;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "d", "()F", "b", "c", "e", "getDataAreaHeightDp", "f", "Lcom/oplus/aiunit/vision/qjm;", "()Lcom/oplus/aiunit/vision/qjm;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rjm, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TabletPortraitMapShellLayout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float mapHeightDp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float bottomHeightDp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float dataTopGapDp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float controlBandHeightDp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float dataAreaHeightDp;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TabletMetricLayoutResult metricLayout;

    public TabletPortraitMapShellLayout(float f, float f2, float f3, float f4, float f5, @NotNull TabletMetricLayoutResult metricLayout) {
        Intrinsics.checkNotNullParameter(metricLayout, "metricLayout");
        this.mapHeightDp = f;
        this.bottomHeightDp = f2;
        this.dataTopGapDp = f3;
        this.controlBandHeightDp = f4;
        this.dataAreaHeightDp = f5;
        this.metricLayout = metricLayout;
    }

    /* renamed from: a, reason: from getter */
    public final float getBottomHeightDp() {
        return this.bottomHeightDp;
    }

    /* renamed from: b, reason: from getter */
    public final float getControlBandHeightDp() {
        return this.controlBandHeightDp;
    }

    /* renamed from: c, reason: from getter */
    public final float getDataTopGapDp() {
        return this.dataTopGapDp;
    }

    /* renamed from: d, reason: from getter */
    public final float getMapHeightDp() {
        return this.mapHeightDp;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TabletMetricLayoutResult getMetricLayout() {
        return this.metricLayout;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabletPortraitMapShellLayout)) {
            return false;
        }
        TabletPortraitMapShellLayout tabletPortraitMapShellLayout = (TabletPortraitMapShellLayout) other;
        return Float.compare(this.mapHeightDp, tabletPortraitMapShellLayout.mapHeightDp) == 0 && Float.compare(this.bottomHeightDp, tabletPortraitMapShellLayout.bottomHeightDp) == 0 && Float.compare(this.dataTopGapDp, tabletPortraitMapShellLayout.dataTopGapDp) == 0 && Float.compare(this.controlBandHeightDp, tabletPortraitMapShellLayout.controlBandHeightDp) == 0 && Float.compare(this.dataAreaHeightDp, tabletPortraitMapShellLayout.dataAreaHeightDp) == 0 && Intrinsics.areEqual(this.metricLayout, tabletPortraitMapShellLayout.metricLayout);
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.mapHeightDp) * 31) + Float.hashCode(this.bottomHeightDp)) * 31) + Float.hashCode(this.dataTopGapDp)) * 31) + Float.hashCode(this.controlBandHeightDp)) * 31) + Float.hashCode(this.dataAreaHeightDp)) * 31) + this.metricLayout.hashCode();
    }

    @NotNull
    public String toString() {
        return "TabletPortraitMapShellLayout(mapHeightDp=" + this.mapHeightDp + ", bottomHeightDp=" + this.bottomHeightDp + ", dataTopGapDp=" + this.dataTopGapDp + ", controlBandHeightDp=" + this.controlBandHeightDp + ", dataAreaHeightDp=" + this.dataAreaHeightDp + ", metricLayout=" + this.metricLayout + ")";
    }
}
