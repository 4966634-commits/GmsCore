package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/PullDataVersionsParams;", "", "startModifiedTimestamp", "", "endModifiedTimestamp", "<init>", "(JJ)V", "getStartModifiedTimestamp", "()J", "getEndModifiedTimestamp", "toString", "", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class PullDataVersionsParams {
    private final long endModifiedTimestamp;
    private final long startModifiedTimestamp;

    public PullDataVersionsParams() {
        this(0L, 0L, 3, null);
    }

    public static /* synthetic */ PullDataVersionsParams copy$default(PullDataVersionsParams pullDataVersionsParams, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = pullDataVersionsParams.startModifiedTimestamp;
        }
        if ((i & 2) != 0) {
            j2 = pullDataVersionsParams.endModifiedTimestamp;
        }
        return pullDataVersionsParams.copy(j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStartModifiedTimestamp() {
        return this.startModifiedTimestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEndModifiedTimestamp() {
        return this.endModifiedTimestamp;
    }

    @NotNull
    public final PullDataVersionsParams copy(long startModifiedTimestamp, long endModifiedTimestamp) {
        return new PullDataVersionsParams(startModifiedTimestamp, endModifiedTimestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PullDataVersionsParams)) {
            return false;
        }
        PullDataVersionsParams pullDataVersionsParams = (PullDataVersionsParams) other;
        return this.startModifiedTimestamp == pullDataVersionsParams.startModifiedTimestamp && this.endModifiedTimestamp == pullDataVersionsParams.endModifiedTimestamp;
    }

    public final long getEndModifiedTimestamp() {
        return this.endModifiedTimestamp;
    }

    public final long getStartModifiedTimestamp() {
        return this.startModifiedTimestamp;
    }

    public int hashCode() {
        return (Long.hashCode(this.startModifiedTimestamp) * 31) + Long.hashCode(this.endModifiedTimestamp);
    }

    @NotNull
    public String toString() {
        return "PullDataVersionsParams(startModifiedTimestamp=" + this.startModifiedTimestamp + ", endModifiedTimestamp=" + this.endModifiedTimestamp + ")";
    }

    public PullDataVersionsParams(long j, long j2) {
        this.startModifiedTimestamp = j;
        this.endModifiedTimestamp = j2;
    }

    public /* synthetic */ PullDataVersionsParams(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2);
    }
}
