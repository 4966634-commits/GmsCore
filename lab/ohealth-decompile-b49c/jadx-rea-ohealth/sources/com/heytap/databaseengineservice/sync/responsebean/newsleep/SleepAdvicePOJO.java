package com.heytap.databaseengineservice.sync.responsebean.newsleep;

import androidx.annotation.Keep;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000f¨\u0006#"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/newsleep/SleepAdvicePOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "dataCreatedTimestamp", "", "getDataCreatedTimestamp", "()J", "setDataCreatedTimestamp", "(J)V", DBSleepAdvice.BEDTIME, "", "getBedtime", "()I", "setBedtime", "(I)V", "outBedtime", "getOutBedtime", "setOutBedtime", "duration", "getDuration", "setDuration", DBSleepAdvice.BURDEN, "getBurden", "setBurden", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepAdvicePOJO {
    private int bedtime;
    private int burden;

    @Nullable
    private String dataClient;
    private long dataCreatedTimestamp;
    private int duration;
    private long modifiedTimestamp;
    private int outBedtime;

    public final int getBedtime() {
        return this.bedtime;
    }

    public final int getBurden() {
        return this.burden;
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getOutBedtime() {
        return this.outBedtime;
    }

    public final void setBedtime(int i) {
        this.bedtime = i;
    }

    public final void setBurden(int i) {
        this.burden = i;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOutBedtime(int i) {
        this.outBedtime = i;
    }

    @NotNull
    public String toString() {
        return "SleepAdvicePOJO(dataClient=" + this.dataClient + ", dataCreatedTimestamp=" + this.dataCreatedTimestamp + ", bedtime=" + this.bedtime + ", outBedtime=" + this.outBedtime + ", duration=" + this.duration + ", burden=" + this.burden + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
