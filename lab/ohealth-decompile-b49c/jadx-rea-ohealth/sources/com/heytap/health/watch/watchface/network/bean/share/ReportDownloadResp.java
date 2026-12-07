package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ReportDownloadResp;", "", "downloadLogId", "", "<init>", "(J)V", "getDownloadLogId", "()J", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ReportDownloadResp {
    public static final int $stable = 0;
    private final long downloadLogId;

    public ReportDownloadResp() {
        this(0L, 1, null);
    }

    public static /* synthetic */ ReportDownloadResp copy$default(ReportDownloadResp reportDownloadResp, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = reportDownloadResp.downloadLogId;
        }
        return reportDownloadResp.copy(j);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDownloadLogId() {
        return this.downloadLogId;
    }

    @NotNull
    public final ReportDownloadResp copy(long downloadLogId) {
        return new ReportDownloadResp(downloadLogId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReportDownloadResp) && this.downloadLogId == ((ReportDownloadResp) other).downloadLogId;
    }

    public final long getDownloadLogId() {
        return this.downloadLogId;
    }

    public int hashCode() {
        return Long.hashCode(this.downloadLogId);
    }

    @NotNull
    public String toString() {
        return "ReportDownloadResp(downloadLogId=" + this.downloadLogId + ")";
    }

    public ReportDownloadResp(long j) {
        this.downloadLogId = j;
    }

    public /* synthetic */ ReportDownloadResp(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j);
    }
}
