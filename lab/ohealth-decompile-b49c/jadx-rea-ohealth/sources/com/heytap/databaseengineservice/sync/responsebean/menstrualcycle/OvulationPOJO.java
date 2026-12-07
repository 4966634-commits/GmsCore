package com.heytap.databaseengineservice.sync.responsebean.menstrualcycle;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/OvulationPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "details", "", "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/OvulationPOJO$DataListBean;", "getDetails", "()Ljava/util/List;", "setDetails", "(Ljava/util/List;)V", "toString", "DataListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OvulationPOJO {

    @Nullable
    private String clientModel;

    @Nullable
    private String dataClient;

    @Nullable
    private List<DataListBean> details;

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006!"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/OvulationPOJO$DataListBean;", "", "<init>", "()V", "ovulationDateTimestamp", "", "getOvulationDateTimestamp", "()J", "setOvulationDateTimestamp", "(J)V", "predictionSource", "", "getPredictionSource", "()I", "setPredictionSource", "(I)V", "predictedTimestamp", "getPredictedTimestamp", "setPredictedTimestamp", "periodStartTimestamp", "getPeriodStartTimestamp", "setPeriodStartTimestamp", "periodEndTimestamp", "getPeriodEndTimestamp", "setPeriodEndTimestamp", "startTimestamp", "getStartTimestamp", "setStartTimestamp", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataListBean {
        private long modifiedTimestamp;
        private long ovulationDateTimestamp;
        private long periodEndTimestamp;
        private long periodStartTimestamp;
        private long predictedTimestamp;
        private int predictionSource;
        private long startTimestamp;

        public final long getModifiedTimestamp() {
            return this.modifiedTimestamp;
        }

        public final long getOvulationDateTimestamp() {
            return this.ovulationDateTimestamp;
        }

        public final long getPeriodEndTimestamp() {
            return this.periodEndTimestamp;
        }

        public final long getPeriodStartTimestamp() {
            return this.periodStartTimestamp;
        }

        public final long getPredictedTimestamp() {
            return this.predictedTimestamp;
        }

        public final int getPredictionSource() {
            return this.predictionSource;
        }

        public final long getStartTimestamp() {
            return this.startTimestamp;
        }

        public final void setModifiedTimestamp(long j) {
            this.modifiedTimestamp = j;
        }

        public final void setOvulationDateTimestamp(long j) {
            this.ovulationDateTimestamp = j;
        }

        public final void setPeriodEndTimestamp(long j) {
            this.periodEndTimestamp = j;
        }

        public final void setPeriodStartTimestamp(long j) {
            this.periodStartTimestamp = j;
        }

        public final void setPredictedTimestamp(long j) {
            this.predictedTimestamp = j;
        }

        public final void setPredictionSource(int i) {
            this.predictionSource = i;
        }

        public final void setStartTimestamp(long j) {
            this.startTimestamp = j;
        }

        @NotNull
        public String toString() {
            return "DataListBean(ovulationDateTimestamp=" + this.ovulationDateTimestamp + ", predictionSource=" + this.predictionSource + ", predictedTimestamp=" + this.predictedTimestamp + ", periodStartTimestamp=" + this.periodStartTimestamp + ", periodEndTimestamp=" + this.periodEndTimestamp + ", startTimestamp=" + this.startTimestamp + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
        }
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    @Nullable
    public final List<DataListBean> getDetails() {
        return this.details;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setDetails(@Nullable List<DataListBean> list) {
        this.details = list;
    }

    @NotNull
    public String toString() {
        return "OvulationPOJO(dataClient=" + this.dataClient + ", clientModel=" + this.clientModel + ", details=" + this.details + ")";
    }
}
