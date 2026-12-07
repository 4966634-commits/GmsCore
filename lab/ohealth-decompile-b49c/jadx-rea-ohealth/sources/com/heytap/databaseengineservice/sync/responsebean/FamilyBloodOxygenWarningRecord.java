package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/FamilyBloodOxygenWarningRecord;", "Ljava/io/Serializable;", "startTimestamp", "", "endTimestamp", "maxBloodOxygenSaturation", "", "minBloodOxygenSaturation", "<init>", "(JJII)V", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "getEndTimestamp", "setEndTimestamp", "getMaxBloodOxygenSaturation", "()I", "setMaxBloodOxygenSaturation", "(I)V", "getMinBloodOxygenSaturation", "setMinBloodOxygenSaturation", "toString", "", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class FamilyBloodOxygenWarningRecord implements Serializable {
    private long endTimestamp;
    private int maxBloodOxygenSaturation;

    /* renamed from: minBloodOxygenSaturation, reason: from kotlin metadata and from toString */
    private int mixBloodOxygenSaturation;
    private long startTimestamp;

    public FamilyBloodOxygenWarningRecord(long j, long j2, int i, int i2) {
        this.startTimestamp = j;
        this.endTimestamp = j2;
        this.maxBloodOxygenSaturation = i;
        this.mixBloodOxygenSaturation = i2;
    }

    public static /* synthetic */ FamilyBloodOxygenWarningRecord copy$default(FamilyBloodOxygenWarningRecord familyBloodOxygenWarningRecord, long j, long j2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = familyBloodOxygenWarningRecord.startTimestamp;
        }
        long j3 = j;
        if ((i3 & 2) != 0) {
            j2 = familyBloodOxygenWarningRecord.endTimestamp;
        }
        long j4 = j2;
        if ((i3 & 4) != 0) {
            i = familyBloodOxygenWarningRecord.maxBloodOxygenSaturation;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = familyBloodOxygenWarningRecord.mixBloodOxygenSaturation;
        }
        return familyBloodOxygenWarningRecord.copy(j3, j4, i4, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMaxBloodOxygenSaturation() {
        return this.maxBloodOxygenSaturation;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMixBloodOxygenSaturation() {
        return this.mixBloodOxygenSaturation;
    }

    @NotNull
    public final FamilyBloodOxygenWarningRecord copy(long startTimestamp, long endTimestamp, int maxBloodOxygenSaturation, int minBloodOxygenSaturation) {
        return new FamilyBloodOxygenWarningRecord(startTimestamp, endTimestamp, maxBloodOxygenSaturation, minBloodOxygenSaturation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyBloodOxygenWarningRecord)) {
            return false;
        }
        FamilyBloodOxygenWarningRecord familyBloodOxygenWarningRecord = (FamilyBloodOxygenWarningRecord) other;
        return this.startTimestamp == familyBloodOxygenWarningRecord.startTimestamp && this.endTimestamp == familyBloodOxygenWarningRecord.endTimestamp && this.maxBloodOxygenSaturation == familyBloodOxygenWarningRecord.maxBloodOxygenSaturation && this.mixBloodOxygenSaturation == familyBloodOxygenWarningRecord.mixBloodOxygenSaturation;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final int getMaxBloodOxygenSaturation() {
        return this.maxBloodOxygenSaturation;
    }

    public final int getMinBloodOxygenSaturation() {
        return this.mixBloodOxygenSaturation;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.startTimestamp) * 31) + Long.hashCode(this.endTimestamp)) * 31) + Integer.hashCode(this.maxBloodOxygenSaturation)) * 31) + Integer.hashCode(this.mixBloodOxygenSaturation);
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setMaxBloodOxygenSaturation(int i) {
        this.maxBloodOxygenSaturation = i;
    }

    public final void setMinBloodOxygenSaturation(int i) {
        this.mixBloodOxygenSaturation = i;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    @NotNull
    public String toString() {
        return "FamilyBloodOxygenWarningRecord(startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", maxBloodOxygenSaturation=" + this.maxBloodOxygenSaturation + ", mixBloodOxygenSaturation=" + this.mixBloodOxygenSaturation + ")";
    }
}
