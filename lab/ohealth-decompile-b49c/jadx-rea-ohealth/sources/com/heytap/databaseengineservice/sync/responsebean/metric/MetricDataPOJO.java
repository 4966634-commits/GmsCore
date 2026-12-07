package com.heytap.databaseengineservice.sync.responsebean.metric;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u0014H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/metric/MetricDataPOJO;", "", "<init>", "()V", "type", "", "getType", "()I", "setType", "(I)V", "value", "", "getValue", "()J", "setValue", "(J)V", "startTimestamp", "getStartTimestamp", "setStartTimestamp", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MetricDataPOJO {

    @Nullable
    private String dataClient;
    private long modifiedTimestamp;
    private long startTimestamp;
    private int type;
    private long value;

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getType() {
        return this.type;
    }

    public final long getValue() {
        return this.value;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setValue(long j) {
        this.value = j;
    }

    @NotNull
    public String toString() {
        return "MetricDataPOJO(type=" + this.type + ", value=" + this.value + ", startTimestamp=" + this.startTimestamp + ", dataClient=" + this.dataClient + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
