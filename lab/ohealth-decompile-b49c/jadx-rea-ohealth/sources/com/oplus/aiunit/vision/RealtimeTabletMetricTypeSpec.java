package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/crf;", "", "", "primaryValueFontSizeSp", "secondaryValueFontSizeSp", "labelFontSizeSp", "lightValueColorArgb", "lightLabelColorArgb", "<init>", "(IIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "d", "getLightValueColorArgb", "e", "getLightLabelColorArgb", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.crf, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeTabletMetricTypeSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int primaryValueFontSizeSp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int secondaryValueFontSizeSp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int labelFontSizeSp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int lightValueColorArgb;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int lightLabelColorArgb;

    public RealtimeTabletMetricTypeSpec(int i, int i2, int i3, int i4, int i5) {
        this.primaryValueFontSizeSp = i;
        this.secondaryValueFontSizeSp = i2;
        this.labelFontSizeSp = i3;
        this.lightValueColorArgb = i4;
        this.lightLabelColorArgb = i5;
    }

    /* renamed from: a, reason: from getter */
    public final int getLabelFontSizeSp() {
        return this.labelFontSizeSp;
    }

    /* renamed from: b, reason: from getter */
    public final int getPrimaryValueFontSizeSp() {
        return this.primaryValueFontSizeSp;
    }

    /* renamed from: c, reason: from getter */
    public final int getSecondaryValueFontSizeSp() {
        return this.secondaryValueFontSizeSp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeTabletMetricTypeSpec)) {
            return false;
        }
        RealtimeTabletMetricTypeSpec realtimeTabletMetricTypeSpec = (RealtimeTabletMetricTypeSpec) other;
        return this.primaryValueFontSizeSp == realtimeTabletMetricTypeSpec.primaryValueFontSizeSp && this.secondaryValueFontSizeSp == realtimeTabletMetricTypeSpec.secondaryValueFontSizeSp && this.labelFontSizeSp == realtimeTabletMetricTypeSpec.labelFontSizeSp && this.lightValueColorArgb == realtimeTabletMetricTypeSpec.lightValueColorArgb && this.lightLabelColorArgb == realtimeTabletMetricTypeSpec.lightLabelColorArgb;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.primaryValueFontSizeSp) * 31) + Integer.hashCode(this.secondaryValueFontSizeSp)) * 31) + Integer.hashCode(this.labelFontSizeSp)) * 31) + Integer.hashCode(this.lightValueColorArgb)) * 31) + Integer.hashCode(this.lightLabelColorArgb);
    }

    @NotNull
    public String toString() {
        return "RealtimeTabletMetricTypeSpec(primaryValueFontSizeSp=" + this.primaryValueFontSizeSp + ", secondaryValueFontSizeSp=" + this.secondaryValueFontSizeSp + ", labelFontSizeSp=" + this.labelFontSizeSp + ", lightValueColorArgb=" + this.lightValueColorArgb + ", lightLabelColorArgb=" + this.lightLabelColorArgb + ")";
    }
}
