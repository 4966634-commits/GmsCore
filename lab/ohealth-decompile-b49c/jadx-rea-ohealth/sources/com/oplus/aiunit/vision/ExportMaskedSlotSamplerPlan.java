package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/oa7;", "", "", "slotMaskModeOn", "fgMaskModeOn", "", "slotMaskBindTexId", "fgMaskBindTexId", "<init>", "(ZZII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "d", "()Z", "b", "c", "I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.oa7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportMaskedSlotSamplerPlan {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean slotMaskModeOn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean fgMaskModeOn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int slotMaskBindTexId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int fgMaskBindTexId;

    public ExportMaskedSlotSamplerPlan(boolean z, boolean z2, int i, int i2) {
        this.slotMaskModeOn = z;
        this.fgMaskModeOn = z2;
        this.slotMaskBindTexId = i;
        this.fgMaskBindTexId = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getFgMaskBindTexId() {
        return this.fgMaskBindTexId;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getFgMaskModeOn() {
        return this.fgMaskModeOn;
    }

    /* renamed from: c, reason: from getter */
    public final int getSlotMaskBindTexId() {
        return this.slotMaskBindTexId;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSlotMaskModeOn() {
        return this.slotMaskModeOn;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportMaskedSlotSamplerPlan)) {
            return false;
        }
        ExportMaskedSlotSamplerPlan exportMaskedSlotSamplerPlan = (ExportMaskedSlotSamplerPlan) other;
        return this.slotMaskModeOn == exportMaskedSlotSamplerPlan.slotMaskModeOn && this.fgMaskModeOn == exportMaskedSlotSamplerPlan.fgMaskModeOn && this.slotMaskBindTexId == exportMaskedSlotSamplerPlan.slotMaskBindTexId && this.fgMaskBindTexId == exportMaskedSlotSamplerPlan.fgMaskBindTexId;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.slotMaskModeOn) * 31) + Boolean.hashCode(this.fgMaskModeOn)) * 31) + Integer.hashCode(this.slotMaskBindTexId)) * 31) + Integer.hashCode(this.fgMaskBindTexId);
    }

    @NotNull
    public String toString() {
        return "ExportMaskedSlotSamplerPlan(slotMaskModeOn=" + this.slotMaskModeOn + ", fgMaskModeOn=" + this.fgMaskModeOn + ", slotMaskBindTexId=" + this.slotMaskBindTexId + ", fgMaskBindTexId=" + this.fgMaskBindTexId + ")";
    }
}
