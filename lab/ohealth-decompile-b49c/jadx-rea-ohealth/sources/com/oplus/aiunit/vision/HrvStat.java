package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/nk9;", "", "", "timeStamp", "", "avgStress", "stressState", "<init>", "(JII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "setTimeStamp", "(J)V", "b", "I", "setAvgStress", "(I)V", "setStressState", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nk9, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class HrvStat {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long timeStamp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int avgStress;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int stressState;

    public HrvStat() {
        this(0L, 0, 0, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getAvgStress() {
        return this.avgStress;
    }

    /* renamed from: b, reason: from getter */
    public final int getStressState() {
        return this.stressState;
    }

    /* renamed from: c, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HrvStat)) {
            return false;
        }
        HrvStat hrvStat = (HrvStat) other;
        return this.timeStamp == hrvStat.timeStamp && this.avgStress == hrvStat.avgStress && this.stressState == hrvStat.stressState;
    }

    public int hashCode() {
        return (((Long.hashCode(this.timeStamp) * 31) + Integer.hashCode(this.avgStress)) * 31) + Integer.hashCode(this.stressState);
    }

    @NotNull
    public String toString() {
        return "HrvStat(timeStamp=" + this.timeStamp + ", avgStress=" + this.avgStress + ", stressState=" + this.stressState + ")";
    }

    public HrvStat(long j, int i, int i2) {
        this.timeStamp = j;
        this.avgStress = i;
        this.stressState = i2;
    }

    public /* synthetic */ HrvStat(long j, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
