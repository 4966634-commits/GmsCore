package com.oplus.nearx.track.internal.storage.db.app.track.entity;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.mx9;
import com.oplus.aiunit.vision.z5a;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017Jj\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010)R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010-R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010)R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b\n\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b3\u0010\u0017R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b4\u0010\u0017R\u001a\u0010\r\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b5\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b6\u0010\u0017¨\u00067"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/track/entity/TrackEventHashAllNet;", "Lcom/oplus/aiunit/vision/mx9;", "", "_id", "", "data", "eventTime", "", "netType", "", "isRealTime", "uploadType", "encryptType", "dataType", "eventCacheStatus", "<init>", "(JLjava/lang/String;JIZIIII)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()I", "component5", "()Z", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;JIZIIII)Lcom/oplus/nearx/track/internal/storage/db/app/track/entity/TrackEventHashAllNet;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "get_id", "set_id", "(J)V", "Ljava/lang/String;", "getData", "setData", "(Ljava/lang/String;)V", "getEventTime", "setEventTime", "I", "getNetType", "Z", "getUploadType", "getEncryptType", "getDataType", "getEventCacheStatus", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
@c75(addedVersion = 4, indices = {@z5a({"event_time"})}, tableName = "event_hash_all_net")
/* loaded from: classes12.dex */
public final /* data */ class TrackEventHashAllNet implements mx9 {
    private long _id;

    @d75
    @NotNull
    private String data;

    @d75(dbColumnName = DBTableConstants.DBHealthOriginDataTable.DATA_TYPE, defaultValue = "0")
    private final int dataType;

    @d75
    private final int encryptType;

    @d75(addedVersion = 5, dbColumnName = "event_cache_status", defaultValue = "1")
    private final int eventCacheStatus;

    @d75(dbColumnName = "event_time")
    private long eventTime;
    private final boolean isRealTime;
    private final int netType;
    private final int uploadType;

    public TrackEventHashAllNet() {
        this(0L, null, 0L, 0, false, 0, 0, 0, 0, 511, null);
    }

    public final long component1() {
        return get_id();
    }

    @NotNull
    public final String component2() {
        return getData();
    }

    public final long component3() {
        return getEventTime();
    }

    public final int component4() {
        return getNetType();
    }

    public final boolean component5() {
        return getIsRealTime();
    }

    public final int component6() {
        return getUploadType();
    }

    public final int component7() {
        return getEncryptType();
    }

    public final int component8() {
        return getDataType();
    }

    public final int component9() {
        return getEventCacheStatus();
    }

    @NotNull
    public final TrackEventHashAllNet copy(long _id, @NotNull String data, long eventTime, int netType, boolean isRealTime, int uploadType, int encryptType, int dataType, int eventCacheStatus) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        return new TrackEventHashAllNet(_id, data, eventTime, netType, isRealTime, uploadType, encryptType, dataType, eventCacheStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackEventHashAllNet)) {
            return false;
        }
        TrackEventHashAllNet trackEventHashAllNet = (TrackEventHashAllNet) other;
        return get_id() == trackEventHashAllNet.get_id() && Intrinsics.areEqual(getData(), trackEventHashAllNet.getData()) && getEventTime() == trackEventHashAllNet.getEventTime() && getNetType() == trackEventHashAllNet.getNetType() && getIsRealTime() == trackEventHashAllNet.getIsRealTime() && getUploadType() == trackEventHashAllNet.getUploadType() && getEncryptType() == trackEventHashAllNet.getEncryptType() && getDataType() == trackEventHashAllNet.getDataType() && getEventCacheStatus() == trackEventHashAllNet.getEventCacheStatus();
    }

    @Override // com.oplus.aiunit.vision.mx9
    @NotNull
    public String getData() {
        return this.data;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public int getDataType() {
        return this.dataType;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public int getEncryptType() {
        return this.encryptType;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public int getEventCacheStatus() {
        return this.eventCacheStatus;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public long getEventTime() {
        return this.eventTime;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public int getNetType() {
        return this.netType;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public int getUploadType() {
        return this.uploadType;
    }

    @Override // com.oplus.aiunit.vision.mx9
    public long get_id() {
        return this._id;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(get_id()) * 31;
        String data = getData();
        int iHashCode2 = (((((iHashCode + (data != null ? data.hashCode() : 0)) * 31) + Long.hashCode(getEventTime())) * 31) + Integer.hashCode(getNetType())) * 31;
        boolean isRealTime = getIsRealTime();
        int i = isRealTime;
        if (isRealTime) {
            i = 1;
        }
        return ((((((((iHashCode2 + i) * 31) + Integer.hashCode(getUploadType())) * 31) + Integer.hashCode(getEncryptType())) * 31) + Integer.hashCode(getDataType())) * 31) + Integer.hashCode(getEventCacheStatus());
    }

    @Override // com.oplus.aiunit.vision.mx9
    /* renamed from: isRealTime, reason: from getter */
    public boolean getIsRealTime() {
        return this.isRealTime;
    }

    public void setData(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data = str;
    }

    public void setEventTime(long j) {
        this.eventTime = j;
    }

    public void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "TrackEventHashAllNet(_id=" + get_id() + ", data=" + getData() + ", eventTime=" + getEventTime() + ", netType=" + getNetType() + ", isRealTime=" + getIsRealTime() + ", uploadType=" + getUploadType() + ", encryptType=" + getEncryptType() + ", dataType=" + getDataType() + ", eventCacheStatus=" + getEventCacheStatus() + ")";
    }

    public TrackEventHashAllNet(long j, @NotNull String data, long j2, int i, boolean z, int i2, int i3, int i4, int i5) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this._id = j;
        this.data = data;
        this.eventTime = j2;
        this.netType = i;
        this.isRealTime = z;
        this.uploadType = i2;
        this.encryptType = i3;
        this.dataType = i4;
        this.eventCacheStatus = i5;
    }

    public /* synthetic */ TrackEventHashAllNet(long j, String str, long j2, int i, boolean z, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0L : j, (i6 & 2) != 0 ? "" : str, (i6 & 4) != 0 ? 0L : j2, (i6 & 8) != 0 ? EventNetType.NET_TYPE_ALL_NET.getLevel() : i, (i6 & 16) != 0 ? false : z, (i6 & 32) != 0 ? UploadType.HASH.getUploadType() : i2, (i6 & 64) != 0 ? 0 : i3, (i6 & 128) != 0 ? DataType.BIZ.getDataType() : i4, (i6 & 256) != 0 ? 0 : i5);
    }
}
