package com.heytap.health.core.widget.charts.data;

import android.text.format.DateFormat;
import androidx.health.connect.client.records.OvulationTestRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0019\u001a\u00020\u0014H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleData;", "", "timestamp", "", "low", "", OvulationTestRecord.Result.HIGH, "<init>", "(JFF)V", "getTimestamp", "()J", "setTimestamp", "(J)V", "getLow", "()F", "setLow", "(F)V", "getHigh", "setHigh", "expandStr", "", "getExpandStr", "()Ljava/lang/String;", "setExpandStr", "(Ljava/lang/String;)V", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimeStampedCandleData {

    @NotNull
    private String expandStr = "";
    private float high;
    private float low;
    private long timestamp;

    public TimeStampedCandleData(long j, float f, float f2) {
        this.timestamp = j;
        this.low = f;
        this.high = f2;
    }

    @NotNull
    public final String getExpandStr() {
        return this.expandStr;
    }

    public final float getHigh() {
        return this.high;
    }

    public final float getLow() {
        return this.low;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setExpandStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expandStr = str;
    }

    public final void setHigh(float f) {
        this.high = f;
    }

    public final void setLow(float f) {
        this.low = f;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = DateFormat.format("yyyy/MM/dd HH:mm:ss", this.timestamp);
        return "TimeStampedCandleData(timestamp=" + ((Object) charSequence) + ", low=" + this.low + ", high=" + this.high + ")";
    }
}
