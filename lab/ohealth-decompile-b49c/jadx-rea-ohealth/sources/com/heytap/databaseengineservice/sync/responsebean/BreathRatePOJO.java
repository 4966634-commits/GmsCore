package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010&\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001a\u0010#\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015¨\u0006("}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/BreathRatePOJO;", "", "<init>", "()V", "deviceType", "", "getDeviceType", "()I", "setDeviceType", "(I)V", "deviceUniqueId", "", "getDeviceUniqueId", "()Ljava/lang/String;", "setDeviceUniqueId", "(Ljava/lang/String;)V", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "setEndTimestamp", "dataList", "", "Lcom/heytap/databaseengineservice/sync/responsebean/BreathRatePOJO$BreathRateListBean;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "updated", "getUpdated", "setUpdated", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "BreathRateListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class BreathRatePOJO {

    @Nullable
    private List<BreathRateListBean> dataList;
    private int deviceType;

    @Nullable
    private String deviceUniqueId;
    private long endTimestamp;
    private long modifiedTimestamp;
    private long startTimestamp;
    private int updated;

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/BreathRatePOJO$BreathRateListBean;", "", "<init>", "()V", "startTimeOffset", "", "getStartTimeOffset", "()I", "setStartTimeOffset", "(I)V", "respiratoryRate", "getRespiratoryRate", "setRespiratoryRate", "display", "getDisplay", "setDisplay", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BreathRateListBean {
        private int display;
        private int respiratoryRate;
        private int startTimeOffset;

        public final int getDisplay() {
            return this.display;
        }

        public final int getRespiratoryRate() {
            return this.respiratoryRate;
        }

        public final int getStartTimeOffset() {
            return this.startTimeOffset;
        }

        public final void setDisplay(int i) {
            this.display = i;
        }

        public final void setRespiratoryRate(int i) {
            this.respiratoryRate = i;
        }

        public final void setStartTimeOffset(int i) {
            this.startTimeOffset = i;
        }

        @NotNull
        public String toString() {
            return "BreathRateListBean(startTimeOffset=" + this.startTimeOffset + ", respiratoryRate=" + this.respiratoryRate + ", display=" + this.display + ")";
        }
    }

    @Nullable
    public final List<BreathRateListBean> getDataList() {
        return this.dataList;
    }

    public final int getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public final void setDataList(@Nullable List<BreathRateListBean> list) {
        this.dataList = list;
    }

    public final void setDeviceType(int i) {
        this.deviceType = i;
    }

    public final void setDeviceUniqueId(@Nullable String str) {
        this.deviceUniqueId = str;
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    @NotNull
    public String toString() {
        return "BreathRatePOJO(deviceType=" + this.deviceType + ", deviceUniqueId=" + this.deviceUniqueId + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", dataList=" + this.dataList + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
