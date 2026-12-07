package com.heytap.databaseengineservice.sync.responsebean.sunshine;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineStatPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "details", "", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineStatPOJO$DataListBean;", "getDetails", "()Ljava/util/List;", "setDetails", "(Ljava/util/List;)V", "toString", "DataListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SunshineStatPOJO {

    @Nullable
    private String clientModel;

    @Nullable
    private String dataClient;

    @Nullable
    private List<DataListBean> details;

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006!"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineStatPOJO$DataListBean;", "", "<init>", "()V", "totalDuration", "", "getTotalDuration", "()I", "setTotalDuration", "(I)V", "targetDuration", "getTargetDuration", "setTargetDuration", "vitaminD", "getVitaminD", "setVitaminD", "avgVD", "getAvgVD", "setAvgVD", "goalComplete", "getGoalComplete", "setGoalComplete", "modifiedTimestamp", "", "getModifiedTimestamp", "()J", "setModifiedTimestamp", "(J)V", "date", "getDate", "setDate", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataListBean {
        private int avgVD;
        private int date;
        private int goalComplete;
        private long modifiedTimestamp;
        private int targetDuration;
        private int totalDuration;
        private int vitaminD;

        public final int getAvgVD() {
            return this.avgVD;
        }

        public final int getDate() {
            return this.date;
        }

        public final int getGoalComplete() {
            return this.goalComplete;
        }

        public final long getModifiedTimestamp() {
            return this.modifiedTimestamp;
        }

        public final int getTargetDuration() {
            return this.targetDuration;
        }

        public final int getTotalDuration() {
            return this.totalDuration;
        }

        public final int getVitaminD() {
            return this.vitaminD;
        }

        public final void setAvgVD(int i) {
            this.avgVD = i;
        }

        public final void setDate(int i) {
            this.date = i;
        }

        public final void setGoalComplete(int i) {
            this.goalComplete = i;
        }

        public final void setModifiedTimestamp(long j) {
            this.modifiedTimestamp = j;
        }

        public final void setTargetDuration(int i) {
            this.targetDuration = i;
        }

        public final void setTotalDuration(int i) {
            this.totalDuration = i;
        }

        public final void setVitaminD(int i) {
            this.vitaminD = i;
        }

        @NotNull
        public String toString() {
            return "DataListBean(totalDuration=" + this.totalDuration + ", targetDuration=" + this.targetDuration + ", vitaminD=" + this.vitaminD + ", avgVD=" + this.avgVD + ", goalComplete=" + this.goalComplete + ", modifiedTimestamp=" + this.modifiedTimestamp + ", date=" + this.date + ")";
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
        return "SunshineStatPOJO(dataClient=" + this.dataClient + ", clientModel=" + this.clientModel + ", details=" + this.details + ")";
    }
}
