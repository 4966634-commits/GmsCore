package com.heytap.health.health.familymode.request;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/health/familymode/request/FamilyAtrialFibrillation;", "", "atrialFibrillationCount", "", "atrialFibrillationTime", "<init>", "(II)V", "getAtrialFibrillationCount", "()I", "setAtrialFibrillationCount", "(I)V", "getAtrialFibrillationTime", "setAtrialFibrillationTime", "toString", "", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.health.familymode.request.FamilyAtrialFibrillation, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class AtrialFibrillation {
    private int atrialFibrillationCount;
    private int atrialFibrillationTime;

    public AtrialFibrillation(int i, int i2) {
        this.atrialFibrillationCount = i;
        this.atrialFibrillationTime = i2;
    }

    public static /* synthetic */ AtrialFibrillation copy$default(AtrialFibrillation atrialFibrillation, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = atrialFibrillation.atrialFibrillationCount;
        }
        if ((i3 & 2) != 0) {
            i2 = atrialFibrillation.atrialFibrillationTime;
        }
        return atrialFibrillation.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAtrialFibrillationCount() {
        return this.atrialFibrillationCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAtrialFibrillationTime() {
        return this.atrialFibrillationTime;
    }

    @NotNull
    public final AtrialFibrillation copy(int atrialFibrillationCount, int atrialFibrillationTime) {
        return new AtrialFibrillation(atrialFibrillationCount, atrialFibrillationTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AtrialFibrillation)) {
            return false;
        }
        AtrialFibrillation atrialFibrillation = (AtrialFibrillation) other;
        return this.atrialFibrillationCount == atrialFibrillation.atrialFibrillationCount && this.atrialFibrillationTime == atrialFibrillation.atrialFibrillationTime;
    }

    public final int getAtrialFibrillationCount() {
        return this.atrialFibrillationCount;
    }

    public final int getAtrialFibrillationTime() {
        return this.atrialFibrillationTime;
    }

    public int hashCode() {
        return (Integer.hashCode(this.atrialFibrillationCount) * 31) + Integer.hashCode(this.atrialFibrillationTime);
    }

    public final void setAtrialFibrillationCount(int i) {
        this.atrialFibrillationCount = i;
    }

    public final void setAtrialFibrillationTime(int i) {
        this.atrialFibrillationTime = i;
    }

    @NotNull
    public String toString() {
        return "AtrialFibrillation(atrialFibrillationCount=" + this.atrialFibrillationCount + ", atrialFibrillationTime=" + this.atrialFibrillationTime + ")";
    }
}
