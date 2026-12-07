package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010$\u001a\u00020\u001fH\u0016J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0013\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\u0005R\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u0005R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006+"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/FamilySportRecord;", "", "sportMode", "", "<init>", "(I)V", "getSportMode", "()I", "setSportMode", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "setEndTimestamp", "totalDuration", "getTotalDuration", "setTotalDuration", "totalDistance", "getTotalDistance", "setTotalDistance", RecordCombinedLineChart.KEY_PACE, "getPace", "setPace", "totalCalorie", "getTotalCalorie", "setTotalCalorie", "sportName", "", "getSportName", "()Ljava/lang/String;", "setSportName", "(Ljava/lang/String;)V", "toString", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class FamilySportRecord {
    private long endTimestamp;
    private int pace;
    private int sportMode;

    @NotNull
    private String sportName = "";
    private long startTimestamp;
    private int totalCalorie;
    private long totalDistance;
    private long totalDuration;

    public FamilySportRecord(int i) {
        this.sportMode = i;
    }

    public static /* synthetic */ FamilySportRecord copy$default(FamilySportRecord familySportRecord, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = familySportRecord.sportMode;
        }
        return familySportRecord.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    @NotNull
    public final FamilySportRecord copy(int sportMode) {
        return new FamilySportRecord(sportMode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FamilySportRecord) && this.sportMode == ((FamilySportRecord) other).sportMode;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final int getPace() {
        return this.pace;
    }

    public final int getSportMode() {
        return this.sportMode;
    }

    @NotNull
    public final String getSportName() {
        return this.sportName;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getTotalCalorie() {
        return this.totalCalorie;
    }

    public final long getTotalDistance() {
        return this.totalDistance;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    public int hashCode() {
        return Integer.hashCode(this.sportMode);
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setPace(int i) {
        this.pace = i;
    }

    public final void setSportMode(int i) {
        this.sportMode = i;
    }

    public final void setSportName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sportName = str;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public final void setTotalCalorie(int i) {
        this.totalCalorie = i;
    }

    public final void setTotalDistance(long j) {
        this.totalDistance = j;
    }

    public final void setTotalDuration(long j) {
        this.totalDuration = j;
    }

    @NotNull
    public String toString() {
        return "FamilySportRecord(sportMode=" + this.sportMode + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", totalDuration=" + this.totalDuration + ", totalDistance=" + this.totalDistance + ", pace=" + this.pace + ", totalCalorie=" + this.totalCalorie + ")";
    }
}
