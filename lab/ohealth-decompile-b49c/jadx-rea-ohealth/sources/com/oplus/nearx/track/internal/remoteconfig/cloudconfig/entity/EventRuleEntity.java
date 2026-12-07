package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.il7;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b/\b\u0081\b\u0018\u0000 72\u00020\u0001:\u00018Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ~\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010%\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b\b\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b/\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u001cR\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b2\u0010\u0017R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b3\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b4\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b5\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b6\u0010\u001c¨\u00069"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", "", "", "eventType", "eventId", "", "eventLevel", "", "isRealTime", "acceptNetType", "", "headSwitch", "trackType", "uploadType", "dataType", "samplingIntervals", "bitMapConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;JIIILjava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "component5", "component6", "()J", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;JIIILjava/lang/String;J)Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventType", "getEventId", "I", "getEventLevel", "Z", "getAcceptNetType", "J", "getHeadSwitch", "getTrackType", "getUploadType", "getDataType", "getSamplingIntervals", "getBitMapConfig", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final /* data */ class EventRuleEntity {

    @NotNull
    public static final String ACCEPT_NET_4G = "4G";

    @NotNull
    public static final String ACCEPT_NET_5G = "5G";

    @NotNull
    public static final String ACCEPT_NET_ALL = "ALL";

    @NotNull
    public static final String ACCEPT_NET_WIFI = "WIFI";

    @NotNull
    public static final String DEFAULT_SAMPLING_INTERVAL = "[0-100000]";

    @il7(index = 5)
    @NotNull
    private final String acceptNetType;

    @il7(index = 13)
    private final long bitMapConfig;

    @il7(index = 10)
    private final int dataType;

    @il7(index = 2)
    @NotNull
    private final String eventId;

    @il7(index = 3)
    private final int eventLevel;

    @il7(index = 1)
    @NotNull
    private final String eventType;

    @il7(index = 6)
    private final long headSwitch;

    @il7(index = 4)
    private final boolean isRealTime;

    @il7(index = 12)
    @NotNull
    private final String samplingIntervals;

    @il7(index = 7)
    private final int trackType;

    @il7(index = 9)
    private final int uploadType;

    public EventRuleEntity() {
        this(null, null, 0, false, null, 0L, 0, 0, 0, null, 0L, 2047, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getSamplingIntervals() {
        return this.samplingIntervals;
    }

    /* renamed from: component11, reason: from getter */
    public final long getBitMapConfig() {
        return this.bitMapConfig;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getEventLevel() {
        return this.eventLevel;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsRealTime() {
        return this.isRealTime;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getAcceptNetType() {
        return this.acceptNetType;
    }

    /* renamed from: component6, reason: from getter */
    public final long getHeadSwitch() {
        return this.headSwitch;
    }

    /* renamed from: component7, reason: from getter */
    public final int getTrackType() {
        return this.trackType;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUploadType() {
        return this.uploadType;
    }

    /* renamed from: component9, reason: from getter */
    public final int getDataType() {
        return this.dataType;
    }

    @NotNull
    public final EventRuleEntity copy(@NotNull String eventType, @NotNull String eventId, int eventLevel, boolean isRealTime, @NotNull String acceptNetType, long headSwitch, int trackType, int uploadType, int dataType, @NotNull String samplingIntervals, long bitMapConfig) {
        Intrinsics.checkParameterIsNotNull(eventType, "eventType");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(acceptNetType, "acceptNetType");
        Intrinsics.checkParameterIsNotNull(samplingIntervals, "samplingIntervals");
        return new EventRuleEntity(eventType, eventId, eventLevel, isRealTime, acceptNetType, headSwitch, trackType, uploadType, dataType, samplingIntervals, bitMapConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventRuleEntity)) {
            return false;
        }
        EventRuleEntity eventRuleEntity = (EventRuleEntity) other;
        return Intrinsics.areEqual(this.eventType, eventRuleEntity.eventType) && Intrinsics.areEqual(this.eventId, eventRuleEntity.eventId) && this.eventLevel == eventRuleEntity.eventLevel && this.isRealTime == eventRuleEntity.isRealTime && Intrinsics.areEqual(this.acceptNetType, eventRuleEntity.acceptNetType) && this.headSwitch == eventRuleEntity.headSwitch && this.trackType == eventRuleEntity.trackType && this.uploadType == eventRuleEntity.uploadType && this.dataType == eventRuleEntity.dataType && Intrinsics.areEqual(this.samplingIntervals, eventRuleEntity.samplingIntervals) && this.bitMapConfig == eventRuleEntity.bitMapConfig;
    }

    @NotNull
    public final String getAcceptNetType() {
        return this.acceptNetType;
    }

    public final long getBitMapConfig() {
        return this.bitMapConfig;
    }

    public final int getDataType() {
        return this.dataType;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    public final int getEventLevel() {
        return this.eventLevel;
    }

    @NotNull
    public final String getEventType() {
        return this.eventType;
    }

    public final long getHeadSwitch() {
        return this.headSwitch;
    }

    @NotNull
    public final String getSamplingIntervals() {
        return this.samplingIntervals;
    }

    public final int getTrackType() {
        return this.trackType;
    }

    public final int getUploadType() {
        return this.uploadType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.eventType;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.eventId;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.eventLevel)) * 31;
        boolean z = this.isRealTime;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        String str3 = this.acceptNetType;
        int iHashCode3 = (((((((((i2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.headSwitch)) * 31) + Integer.hashCode(this.trackType)) * 31) + Integer.hashCode(this.uploadType)) * 31) + Integer.hashCode(this.dataType)) * 31;
        String str4 = this.samplingIntervals;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.bitMapConfig);
    }

    public final boolean isRealTime() {
        return this.isRealTime;
    }

    @NotNull
    public String toString() {
        return "EventRuleEntity(eventType=" + this.eventType + ", eventId=" + this.eventId + ", eventLevel=" + this.eventLevel + ", isRealTime=" + this.isRealTime + ", acceptNetType=" + this.acceptNetType + ", headSwitch=" + this.headSwitch + ", trackType=" + this.trackType + ", uploadType=" + this.uploadType + ", dataType=" + this.dataType + ", samplingIntervals=" + this.samplingIntervals + ", bitMapConfig=" + this.bitMapConfig + ")";
    }

    public EventRuleEntity(@NotNull String eventType, @NotNull String eventId, int i, boolean z, @NotNull String acceptNetType, long j, int i2, int i3, int i4, @NotNull String samplingIntervals, long j2) {
        Intrinsics.checkParameterIsNotNull(eventType, "eventType");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(acceptNetType, "acceptNetType");
        Intrinsics.checkParameterIsNotNull(samplingIntervals, "samplingIntervals");
        this.eventType = eventType;
        this.eventId = eventId;
        this.eventLevel = i;
        this.isRealTime = z;
        this.acceptNetType = acceptNetType;
        this.headSwitch = j;
        this.trackType = i2;
        this.uploadType = i3;
        this.dataType = i4;
        this.samplingIntervals = samplingIntervals;
        this.bitMapConfig = j2;
    }

    public /* synthetic */ EventRuleEntity(String str, String str2, int i, boolean z, String str3, long j, int i2, int i3, int i4, String str4, long j2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) == 0 ? str2 : "", (i5 & 4) != 0 ? EventNetType.NET_TYPE_ALL_NET.getLevel() : i, (i5 & 8) != 0 ? false : z, (i5 & 16) != 0 ? "ALL" : str3, (i5 & 32) != 0 ? 0L : j, (i5 & 64) == 0 ? i2 : 0, (i5 & 128) != 0 ? UploadType.TIMING.getUploadType() : i3, (i5 & 256) != 0 ? DataType.BIZ.getDataType() : i4, (i5 & 512) != 0 ? DEFAULT_SAMPLING_INTERVAL : str4, (i5 & 1024) != 0 ? 0L : j2);
    }
}
