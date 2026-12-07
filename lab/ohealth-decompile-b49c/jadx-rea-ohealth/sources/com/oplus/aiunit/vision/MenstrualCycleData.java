package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u001e\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u001cR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b!\u0010\u001c¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/wvb;", "", "", "hasData", "", "periodAvg", "follicularAvg", "ovulationAvg", "lutealAvg", "<init>", "(ZIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "setHasData", "(Z)V", "I", "e", "setPeriodAvg", "(I)V", "c", "setFollicularAvg", "d", "setOvulationAvg", "setLutealAvg", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wvb, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class MenstrualCycleData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean hasData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int periodAvg;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int follicularAvg;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int ovulationAvg;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public int lutealAvg;

    public MenstrualCycleData() {
        this(false, 0, 0, 0, 0, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getFollicularAvg() {
        return this.follicularAvg;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHasData() {
        return this.hasData;
    }

    /* renamed from: c, reason: from getter */
    public final int getLutealAvg() {
        return this.lutealAvg;
    }

    /* renamed from: d, reason: from getter */
    public final int getOvulationAvg() {
        return this.ovulationAvg;
    }

    /* renamed from: e, reason: from getter */
    public final int getPeriodAvg() {
        return this.periodAvg;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenstrualCycleData)) {
            return false;
        }
        MenstrualCycleData menstrualCycleData = (MenstrualCycleData) other;
        return this.hasData == menstrualCycleData.hasData && this.periodAvg == menstrualCycleData.periodAvg && this.follicularAvg == menstrualCycleData.follicularAvg && this.ovulationAvg == menstrualCycleData.ovulationAvg && this.lutealAvg == menstrualCycleData.lutealAvg;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.hasData) * 31) + Integer.hashCode(this.periodAvg)) * 31) + Integer.hashCode(this.follicularAvg)) * 31) + Integer.hashCode(this.ovulationAvg)) * 31) + Integer.hashCode(this.lutealAvg);
    }

    @NotNull
    public String toString() {
        return "MenstrualCycleData(hasData=" + this.hasData + ", periodAvg=" + this.periodAvg + ", follicularAvg=" + this.follicularAvg + ", ovulationAvg=" + this.ovulationAvg + ", lutealAvg=" + this.lutealAvg + ")";
    }

    public MenstrualCycleData(boolean z, int i, int i2, int i3, int i4) {
        this.hasData = z;
        this.periodAvg = i;
        this.follicularAvg = i2;
        this.ovulationAvg = i3;
        this.lutealAvg = i4;
    }

    public /* synthetic */ MenstrualCycleData(boolean z, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
    }
}
