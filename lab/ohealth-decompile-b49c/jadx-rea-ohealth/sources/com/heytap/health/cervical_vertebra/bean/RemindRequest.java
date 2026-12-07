package com.heytap.health.cervical_vertebra.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/cervical_vertebra/bean/RemindRequest;", "", "remindType", "", "remindTime", "", "<init>", "(IJ)V", "getRemindType", "()I", "getRemindTime", "()J", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class RemindRequest {
    private final long remindTime;
    private final int remindType;

    public RemindRequest(int i, long j) {
        this.remindType = i;
        this.remindTime = j;
    }

    public static /* synthetic */ RemindRequest copy$default(RemindRequest remindRequest, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = remindRequest.remindType;
        }
        if ((i2 & 2) != 0) {
            j = remindRequest.remindTime;
        }
        return remindRequest.copy(i, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getRemindType() {
        return this.remindType;
    }

    /* renamed from: component2, reason: from getter */
    public final long getRemindTime() {
        return this.remindTime;
    }

    @NotNull
    public final RemindRequest copy(int remindType, long remindTime) {
        return new RemindRequest(remindType, remindTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemindRequest)) {
            return false;
        }
        RemindRequest remindRequest = (RemindRequest) other;
        return this.remindType == remindRequest.remindType && this.remindTime == remindRequest.remindTime;
    }

    public final long getRemindTime() {
        return this.remindTime;
    }

    public final int getRemindType() {
        return this.remindType;
    }

    public int hashCode() {
        return (Integer.hashCode(this.remindType) * 31) + Long.hashCode(this.remindTime);
    }

    @NotNull
    public String toString() {
        return "RemindRequest(remindType=" + this.remindType + ", remindTime=" + this.remindTime + ")";
    }
}
