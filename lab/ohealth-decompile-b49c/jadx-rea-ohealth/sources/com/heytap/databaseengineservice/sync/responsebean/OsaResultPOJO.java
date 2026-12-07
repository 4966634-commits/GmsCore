package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0001uB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010t\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010%\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010(\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R\u001a\u0010+\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001a\u0010.\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!R\u001a\u00101\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\u001a\u00104\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u0010!R\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R$\u0010@\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0010\"\u0004\bI\u0010\u0012R\u001a\u0010J\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0010\"\u0004\bL\u0010\u0012R\u001a\u0010M\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0010\"\u0004\bO\u0010\u0012R\u001a\u0010P\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0010\"\u0004\bR\u0010\u0012R\u001c\u0010S\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0007\"\u0004\bU\u0010\tR\u001a\u0010V\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0010\"\u0004\bX\u0010\u0012R\u001a\u0010Y\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0010\"\u0004\b[\u0010\u0012R\u001a\u0010\\\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0010\"\u0004\b^\u0010\u0012R\u001a\u0010_\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u001f\"\u0004\ba\u0010!R$\u0010b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010c\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010D\"\u0004\be\u0010FR\u001a\u0010f\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001a\u0010k\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0010\"\u0004\bm\u0010\u0012R\u001a\u0010n\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0010\"\u0004\bp\u0010\u0012R\u001a\u0010q\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0010\"\u0004\bs\u0010\u0012¨\u0006v"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/OsaResultPOJO;", "", "<init>", "()V", "ssoid", "", "getSsoid", "()Ljava/lang/String;", "setSsoid", "(Ljava/lang/String;)V", "deviceUniqueId", "getDeviceUniqueId", "setDeviceUniqueId", "date", "", "getDate", "()I", "setDate", "(I)V", "snoreFileDataIdList", "getSnoreFileDataIdList", "setSnoreFileDataIdList", "osaLevel", "getOsaLevel", "setOsaLevel", "timeZone", "getTimeZone", "setTimeZone", "firstSleepTime", "", "getFirstSleepTime", "()J", "setFirstSleepTime", "(J)V", "lastSleepTime", "getLastSleepTime", "setLastSleepTime", "firstSpo2Time", "getFirstSpo2Time", "setFirstSpo2Time", "lastSpo2Time", "getLastSpo2Time", "setLastSpo2Time", "firstHrvTime", "getFirstHrvTime", "setFirstHrvTime", "lastHrvTime", "getLastHrvTime", "setLastHrvTime", "firstSnoreInfoTime", "getFirstSnoreInfoTime", "setFirstSnoreInfoTime", "lastSnoreInfoTime", "getLastSnoreInfoTime", "setLastSnoreInfoTime", "snoreResultBean", "getSnoreResultBean", "setSnoreResultBean", "typicalFragmentBeanList", "getTypicalFragmentBeanList", "setTypicalFragmentBeanList", "typicalFragmentNum", "getTypicalFragmentNum", "setTypicalFragmentNum", "osaFeatureList", "", "", "getOsaFeatureList", "()Ljava/util/List;", "setOsaFeatureList", "(Ljava/util/List;)V", "sleepBreathType", "getSleepBreathType", "setSleepBreathType", "invalidSpo2ratio", "getInvalidSpo2ratio", "setInvalidSpo2ratio", "snoreRatio", "getSnoreRatio", "setSnoreRatio", "snoreParamType", "getSnoreParamType", "setSnoreParamType", "extension", "getExtension", "setExtension", "version", "getVersion", "setVersion", "updated", "getUpdated", "setUpdated", "syncStatus", "getSyncStatus", "setSyncStatus", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "snoreOperationTimeList", "Lcom/heytap/databaseengineservice/sync/responsebean/OsaResultPOJO$SnoreOperationTimeListBean;", "getSnoreOperationTimeList", "setSnoreOperationTimeList", "ahi", "getAhi", "()D", "setAhi", "(D)V", "fromType", "getFromType", "setFromType", "silencedRatio", "getSilencedRatio", "setSilencedRatio", "silencedTime", "getSilencedTime", "setSilencedTime", "toString", "SnoreOperationTimeListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OsaResultPOJO {
    private double ahi;
    private int date;

    @Nullable
    private String deviceUniqueId;

    @Nullable
    private String extension;
    private long firstHrvTime;
    private long firstSleepTime;
    private long firstSnoreInfoTime;
    private long firstSpo2Time;
    private int fromType;
    private int invalidSpo2ratio;
    private long lastHrvTime;
    private long lastSleepTime;
    private long lastSnoreInfoTime;
    private long lastSpo2Time;
    private long modifiedTimestamp;

    @Nullable
    private List<Double> osaFeatureList;
    private int osaLevel;
    private int silencedRatio;
    private int silencedTime;
    private int sleepBreathType;

    @Nullable
    private String snoreFileDataIdList;

    @Nullable
    private List<SnoreOperationTimeListBean> snoreOperationTimeList;
    private int snoreParamType;
    private int snoreRatio;

    @Nullable
    private String snoreResultBean;

    @Nullable
    private String ssoid;
    private int syncStatus;

    @Nullable
    private String timeZone;

    @Nullable
    private String typicalFragmentBeanList;
    private int typicalFragmentNum;
    private int updated;
    private int version;

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/OsaResultPOJO$SnoreOperationTimeListBean;", "", "<init>", "()V", "startTime", "", "getStartTime", "()J", "setStartTime", "(J)V", "endTime", "getEndTime", "setEndTime", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SnoreOperationTimeListBean {
        private long endTime;
        private long startTime;

        public final long getEndTime() {
            return this.endTime;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final void setEndTime(long j) {
            this.endTime = j;
        }

        public final void setStartTime(long j) {
            this.startTime = j;
        }

        @NotNull
        public String toString() {
            return "SnoreOperationTimeListBean(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
        }
    }

    public final double getAhi() {
        return this.ahi;
    }

    public final int getDate() {
        return this.date;
    }

    @Nullable
    public final String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    @Nullable
    public final String getExtension() {
        return this.extension;
    }

    public final long getFirstHrvTime() {
        return this.firstHrvTime;
    }

    public final long getFirstSleepTime() {
        return this.firstSleepTime;
    }

    public final long getFirstSnoreInfoTime() {
        return this.firstSnoreInfoTime;
    }

    public final long getFirstSpo2Time() {
        return this.firstSpo2Time;
    }

    public final int getFromType() {
        return this.fromType;
    }

    public final int getInvalidSpo2ratio() {
        return this.invalidSpo2ratio;
    }

    public final long getLastHrvTime() {
        return this.lastHrvTime;
    }

    public final long getLastSleepTime() {
        return this.lastSleepTime;
    }

    public final long getLastSnoreInfoTime() {
        return this.lastSnoreInfoTime;
    }

    public final long getLastSpo2Time() {
        return this.lastSpo2Time;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final List<Double> getOsaFeatureList() {
        return this.osaFeatureList;
    }

    public final int getOsaLevel() {
        return this.osaLevel;
    }

    public final int getSilencedRatio() {
        return this.silencedRatio;
    }

    public final int getSilencedTime() {
        return this.silencedTime;
    }

    public final int getSleepBreathType() {
        return this.sleepBreathType;
    }

    @Nullable
    public final String getSnoreFileDataIdList() {
        return this.snoreFileDataIdList;
    }

    @Nullable
    public final List<SnoreOperationTimeListBean> getSnoreOperationTimeList() {
        return this.snoreOperationTimeList;
    }

    public final int getSnoreParamType() {
        return this.snoreParamType;
    }

    public final int getSnoreRatio() {
        return this.snoreRatio;
    }

    @Nullable
    public final String getSnoreResultBean() {
        return this.snoreResultBean;
    }

    @Nullable
    public final String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    @Nullable
    public final String getTimeZone() {
        return this.timeZone;
    }

    @Nullable
    public final String getTypicalFragmentBeanList() {
        return this.typicalFragmentBeanList;
    }

    public final int getTypicalFragmentNum() {
        return this.typicalFragmentNum;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setAhi(double d) {
        this.ahi = d;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDeviceUniqueId(@Nullable String str) {
        this.deviceUniqueId = str;
    }

    public final void setExtension(@Nullable String str) {
        this.extension = str;
    }

    public final void setFirstHrvTime(long j) {
        this.firstHrvTime = j;
    }

    public final void setFirstSleepTime(long j) {
        this.firstSleepTime = j;
    }

    public final void setFirstSnoreInfoTime(long j) {
        this.firstSnoreInfoTime = j;
    }

    public final void setFirstSpo2Time(long j) {
        this.firstSpo2Time = j;
    }

    public final void setFromType(int i) {
        this.fromType = i;
    }

    public final void setInvalidSpo2ratio(int i) {
        this.invalidSpo2ratio = i;
    }

    public final void setLastHrvTime(long j) {
        this.lastHrvTime = j;
    }

    public final void setLastSleepTime(long j) {
        this.lastSleepTime = j;
    }

    public final void setLastSnoreInfoTime(long j) {
        this.lastSnoreInfoTime = j;
    }

    public final void setLastSpo2Time(long j) {
        this.lastSpo2Time = j;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOsaFeatureList(@Nullable List<Double> list) {
        this.osaFeatureList = list;
    }

    public final void setOsaLevel(int i) {
        this.osaLevel = i;
    }

    public final void setSilencedRatio(int i) {
        this.silencedRatio = i;
    }

    public final void setSilencedTime(int i) {
        this.silencedTime = i;
    }

    public final void setSleepBreathType(int i) {
        this.sleepBreathType = i;
    }

    public final void setSnoreFileDataIdList(@Nullable String str) {
        this.snoreFileDataIdList = str;
    }

    public final void setSnoreOperationTimeList(@Nullable List<SnoreOperationTimeListBean> list) {
        this.snoreOperationTimeList = list;
    }

    public final void setSnoreParamType(int i) {
        this.snoreParamType = i;
    }

    public final void setSnoreRatio(int i) {
        this.snoreRatio = i;
    }

    public final void setSnoreResultBean(@Nullable String str) {
        this.snoreResultBean = str;
    }

    public final void setSsoid(@Nullable String str) {
        this.ssoid = str;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTimeZone(@Nullable String str) {
        this.timeZone = str;
    }

    public final void setTypicalFragmentBeanList(@Nullable String str) {
        this.typicalFragmentBeanList = str;
    }

    public final void setTypicalFragmentNum(int i) {
        this.typicalFragmentNum = i;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    @NotNull
    public String toString() {
        return "OsaResultPOJO(ssoid=" + this.ssoid + ", deviceUniqueId=" + this.deviceUniqueId + ", date=" + this.date + ", snoreFileDataIdList=" + this.snoreFileDataIdList + ", osaLevel=" + this.osaLevel + ", timeZone=" + this.timeZone + ", firstSleepTime=" + this.firstSleepTime + ", lastSleepTime=" + this.lastSleepTime + ", firstSpo2Time=" + this.firstSpo2Time + ", lastSpo2Time=" + this.lastSpo2Time + ", firstHrvTime=" + this.firstHrvTime + ", lastHrvTime=" + this.lastHrvTime + ", firstSnoreInfoTime=" + this.firstSnoreInfoTime + ", lastSnoreInfoTime=" + this.lastSnoreInfoTime + ", snoreResultBean=" + this.snoreResultBean + ", typicalFragmentBeanList=" + this.typicalFragmentBeanList + ", typicalFragmentNum=" + this.typicalFragmentNum + ", osaFeatureList=" + this.osaFeatureList + ", sleepBreathType=" + this.sleepBreathType + ", invalidSpo2ratio=" + this.invalidSpo2ratio + ", snoreRatio=" + this.snoreRatio + ", snoreParamType=" + this.snoreParamType + ", extension=" + this.extension + ", version=" + this.version + ", updated=" + this.updated + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", snoreOperationTimeList=" + this.snoreOperationTimeList + ", ahi=" + this.ahi + ", fromType=" + this.fromType + ", silencedRatio=" + this.silencedRatio + ", silencedTime=" + this.silencedTime + ")";
    }
}
