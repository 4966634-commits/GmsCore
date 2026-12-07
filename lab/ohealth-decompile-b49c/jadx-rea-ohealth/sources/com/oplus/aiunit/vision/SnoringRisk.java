package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/erj;", "", "", "snoringRiskAssessmentSwitch", "automaticSnoringMonitorSwitch", "autoCleanUpSwitch", "saveToCloudSwitch", "<init>", "(ZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "d", "()Z", "b", "c", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.erj, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class SnoringRisk {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean snoringRiskAssessmentSwitch;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean automaticSnoringMonitorSwitch;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean autoCleanUpSwitch;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean saveToCloudSwitch;

    public SnoringRisk(boolean z, boolean z2, boolean z3, boolean z4) {
        this.snoringRiskAssessmentSwitch = z;
        this.automaticSnoringMonitorSwitch = z2;
        this.autoCleanUpSwitch = z3;
        this.saveToCloudSwitch = z4;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAutoCleanUpSwitch() {
        return this.autoCleanUpSwitch;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAutomaticSnoringMonitorSwitch() {
        return this.automaticSnoringMonitorSwitch;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSaveToCloudSwitch() {
        return this.saveToCloudSwitch;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSnoringRiskAssessmentSwitch() {
        return this.snoringRiskAssessmentSwitch;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnoringRisk)) {
            return false;
        }
        SnoringRisk snoringRisk = (SnoringRisk) other;
        return this.snoringRiskAssessmentSwitch == snoringRisk.snoringRiskAssessmentSwitch && this.automaticSnoringMonitorSwitch == snoringRisk.automaticSnoringMonitorSwitch && this.autoCleanUpSwitch == snoringRisk.autoCleanUpSwitch && this.saveToCloudSwitch == snoringRisk.saveToCloudSwitch;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.snoringRiskAssessmentSwitch) * 31) + Boolean.hashCode(this.automaticSnoringMonitorSwitch)) * 31) + Boolean.hashCode(this.autoCleanUpSwitch)) * 31) + Boolean.hashCode(this.saveToCloudSwitch);
    }

    @NotNull
    public String toString() {
        return "SnoringRisk(snoringRiskAssessmentSwitch=" + this.snoringRiskAssessmentSwitch + ", automaticSnoringMonitorSwitch=" + this.automaticSnoringMonitorSwitch + ", autoCleanUpSwitch=" + this.autoCleanUpSwitch + ", saveToCloudSwitch=" + this.saveToCloudSwitch + ")";
    }
}
