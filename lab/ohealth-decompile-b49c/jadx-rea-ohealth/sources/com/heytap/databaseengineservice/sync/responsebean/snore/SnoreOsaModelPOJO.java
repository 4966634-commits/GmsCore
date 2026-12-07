package com.heytap.databaseengineservice.sync.responsebean.snore;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010#\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000f¨\u0006%"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "setEndTimestamp", "recordStartTimestamp", "getRecordStartTimestamp", "setRecordStartTimestamp", "recordEndTimestamp", "getRecordEndTimestamp", "setRecordEndTimestamp", "modelDataList", "", "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO$OsaModelListBean;", "getModelDataList", "()Ljava/util/List;", "setModelDataList", "(Ljava/util/List;)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "OsaModelListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SnoreOsaModelPOJO {

    @Nullable
    private String dataClient;
    private long endTimestamp;

    @Nullable
    private List<OsaModelListBean> modelDataList;
    private long modifiedTimestamp;
    private long recordEndTimestamp;
    private long recordStartTimestamp;
    private long startTimestamp;

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO$OsaModelListBean;", "", "<init>", "()V", "startTimeOffset", "", "getStartTimeOffset", "()I", "setStartTimeOffset", "(I)V", "totalSignalLen", "getTotalSignalLen", "setTotalSignalLen", "curFrameSnoreNum", "getCurFrameSnoreNum", "setCurFrameSnoreNum", "lastFrameSnoreNum", "getLastFrameSnoreNum", "setLastFrameSnoreNum", "features", "", "", "getFeatures", "()Ljava/util/List;", "setFeatures", "(Ljava/util/List;)V", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OsaModelListBean {
        private int curFrameSnoreNum;

        @Nullable
        private List<Double> features;
        private int lastFrameSnoreNum;
        private int startTimeOffset;
        private int totalSignalLen;

        public final int getCurFrameSnoreNum() {
            return this.curFrameSnoreNum;
        }

        @Nullable
        public final List<Double> getFeatures() {
            return this.features;
        }

        public final int getLastFrameSnoreNum() {
            return this.lastFrameSnoreNum;
        }

        public final int getStartTimeOffset() {
            return this.startTimeOffset;
        }

        public final int getTotalSignalLen() {
            return this.totalSignalLen;
        }

        public final void setCurFrameSnoreNum(int i) {
            this.curFrameSnoreNum = i;
        }

        public final void setFeatures(@Nullable List<Double> list) {
            this.features = list;
        }

        public final void setLastFrameSnoreNum(int i) {
            this.lastFrameSnoreNum = i;
        }

        public final void setStartTimeOffset(int i) {
            this.startTimeOffset = i;
        }

        public final void setTotalSignalLen(int i) {
            this.totalSignalLen = i;
        }

        @NotNull
        public String toString() {
            return "OsaModelListBean(startTimeOffset=" + this.startTimeOffset + ", totalSignalLen=" + this.totalSignalLen + ", curFrameSnoreNum=" + this.curFrameSnoreNum + ", lastFrameSnoreNum=" + this.lastFrameSnoreNum + ", features=" + this.features + ")";
        }
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    @Nullable
    public final List<OsaModelListBean> getModelDataList() {
        return this.modelDataList;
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

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setModelDataList(@Nullable List<OsaModelListBean> list) {
        this.modelDataList = list;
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
        return "SnoreOsaModelPOJO(dataClient=" + this.dataClient + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", recordStartTimestamp=" + this.recordStartTimestamp + ", recordEndTimestamp=" + this.recordEndTimestamp + ", modelDataList=" + this.modelDataList + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
