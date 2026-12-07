package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010#\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000f¨\u0006%"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO;", "", "<init>", "()V", "clientId", "", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "setEndTimestamp", "recordStartTimestamp", "getRecordStartTimestamp", "setRecordStartTimestamp", "recordEndTimestamp", "getRecordEndTimestamp", "setRecordEndTimestamp", "featureDataList", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO$FeatureListBean;", "getFeatureDataList", "()Ljava/util/List;", "setFeatureDataList", "(Ljava/util/List;)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "FeatureListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SnoreFeaturePOJO {

    /* renamed from: clientId, reason: from kotlin metadata and from toString */
    @SerializedName("deviceId")
    @Nullable
    private String deviceId;
    private long endTimestamp;

    @Nullable
    private List<FeatureListBean> featureDataList;
    private long modifiedTimestamp;
    private long recordEndTimestamp;
    private long recordStartTimestamp;
    private long startTimestamp;

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/SnoreFeaturePOJO$FeatureListBean;", "", "<init>", "()V", "startTimeOffset", "", "getStartTimeOffset", "()I", "setStartTimeOffset", "(I)V", "endTimeOffset", "getEndTimeOffset", "setEndTimeOffset", "snoreFeatureList", "", "", "getSnoreFeatureList", "()Ljava/util/List;", "setSnoreFeatureList", "(Ljava/util/List;)V", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FeatureListBean {
        private int endTimeOffset;

        @Nullable
        private List<Double> snoreFeatureList;
        private int startTimeOffset;

        public final int getEndTimeOffset() {
            return this.endTimeOffset;
        }

        @Nullable
        public final List<Double> getSnoreFeatureList() {
            return this.snoreFeatureList;
        }

        public final int getStartTimeOffset() {
            return this.startTimeOffset;
        }

        public final void setEndTimeOffset(int i) {
            this.endTimeOffset = i;
        }

        public final void setSnoreFeatureList(@Nullable List<Double> list) {
            this.snoreFeatureList = list;
        }

        public final void setStartTimeOffset(int i) {
            this.startTimeOffset = i;
        }

        @NotNull
        public String toString() {
            return "FeatureListBean(startTimeOffset=" + this.startTimeOffset + ", endTimeOffset=" + this.endTimeOffset + ", snoreFeatureList=" + this.snoreFeatureList + ")";
        }
    }

    @Nullable
    /* renamed from: getClientId, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    @Nullable
    public final List<FeatureListBean> getFeatureDataList() {
        return this.featureDataList;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getRecordEndTimestamp() {
        return this.recordEndTimestamp;
    }

    public final long getRecordStartTimestamp() {
        return this.recordStartTimestamp;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final void setClientId(@Nullable String str) {
        this.deviceId = str;
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setFeatureDataList(@Nullable List<FeatureListBean> list) {
        this.featureDataList = list;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setRecordEndTimestamp(long j) {
        this.recordEndTimestamp = j;
    }

    public final void setRecordStartTimestamp(long j) {
        this.recordStartTimestamp = j;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    @NotNull
    public String toString() {
        return "SnoreFeaturePOJO(deviceId=" + this.deviceId + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", recordStartTimestamp=" + this.recordStartTimestamp + ", recordEndTimestamp=" + this.recordEndTimestamp + ", featureDataList=" + this.featureDataList + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
