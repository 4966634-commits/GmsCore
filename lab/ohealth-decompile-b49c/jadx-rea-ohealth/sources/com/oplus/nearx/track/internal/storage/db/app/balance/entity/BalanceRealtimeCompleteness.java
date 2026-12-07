package com.oplus.nearx.track.internal.storage.db.app.balance.entity;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.ap9;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\fJB\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b!\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010 R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010 R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", "Lcom/oplus/aiunit/vision/ap9;", "", "_id", "eventTime", "createNum", "uploadNum", "", "sequenceId", "<init>", "(JJJJLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "()J", "component2", "component3", "component4", "component5", "copy", "(JJJJLjava/lang/String;)Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "J", "get_id", "set_id", "(J)V", "getEventTime", "getCreateNum", "setCreateNum", "getUploadNum", "setUploadNum", "Ljava/lang/String;", "getSequenceId", "setSequenceId", "(Ljava/lang/String;)V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
@c75(addedVersion = 2, tableName = "balance_realtime_completeness")
/* loaded from: classes12.dex */
public final /* data */ class BalanceRealtimeCompleteness implements ap9 {
    private long _id;

    @d75
    private long createNum;

    @d75
    private final long eventTime;

    @d75
    @NotNull
    private String sequenceId;

    @d75
    private long uploadNum;

    public BalanceRealtimeCompleteness() {
        this(0L, 0L, 0L, 0L, null, 31, null);
    }

    public final long component1() {
        return get_id();
    }

    public final long component2() {
        return getEventTime();
    }

    public final long component3() {
        return getCreateNum();
    }

    public final long component4() {
        return getUploadNum();
    }

    @NotNull
    public final String component5() {
        return getSequenceId();
    }

    @NotNull
    public final BalanceRealtimeCompleteness copy(long _id, long eventTime, long createNum, long uploadNum, @NotNull String sequenceId) {
        Intrinsics.checkParameterIsNotNull(sequenceId, "sequenceId");
        return new BalanceRealtimeCompleteness(_id, eventTime, createNum, uploadNum, sequenceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceRealtimeCompleteness)) {
            return false;
        }
        BalanceRealtimeCompleteness balanceRealtimeCompleteness = (BalanceRealtimeCompleteness) other;
        return get_id() == balanceRealtimeCompleteness.get_id() && getEventTime() == balanceRealtimeCompleteness.getEventTime() && getCreateNum() == balanceRealtimeCompleteness.getCreateNum() && getUploadNum() == balanceRealtimeCompleteness.getUploadNum() && Intrinsics.areEqual(getSequenceId(), balanceRealtimeCompleteness.getSequenceId());
    }

    @Override // com.oplus.aiunit.vision.ap9
    public long getCreateNum() {
        return this.createNum;
    }

    @Override // com.oplus.aiunit.vision.ap9
    public long getEventTime() {
        return this.eventTime;
    }

    @Override // com.oplus.aiunit.vision.ap9
    @NotNull
    public String getSequenceId() {
        return this.sequenceId;
    }

    @Override // com.oplus.aiunit.vision.ap9
    public long getUploadNum() {
        return this.uploadNum;
    }

    @Override // com.oplus.aiunit.vision.ap9
    public long get_id() {
        return this._id;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(get_id()) * 31) + Long.hashCode(getEventTime())) * 31) + Long.hashCode(getCreateNum())) * 31) + Long.hashCode(getUploadNum())) * 31;
        String sequenceId = getSequenceId();
        return iHashCode + (sequenceId != null ? sequenceId.hashCode() : 0);
    }

    public void setCreateNum(long j) {
        this.createNum = j;
    }

    public void setSequenceId(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.sequenceId = str;
    }

    public void setUploadNum(long j) {
        this.uploadNum = j;
    }

    public void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return '\"' + getEventTime() + "\":{\"createNum\":" + getCreateNum() + ", \"uploadNum\":" + getUploadNum() + ", \"sequence_id\":\"" + getSequenceId() + "\"}";
    }

    public BalanceRealtimeCompleteness(long j, long j2, long j3, long j4, @NotNull String sequenceId) {
        Intrinsics.checkParameterIsNotNull(sequenceId, "sequenceId");
        this._id = j;
        this.eventTime = j2;
        this.createNum = j3;
        this.uploadNum = j4;
        this.sequenceId = sequenceId;
    }

    public /* synthetic */ BalanceRealtimeCompleteness(long j, long j2, long j3, long j4, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? "0" : str);
    }
}
