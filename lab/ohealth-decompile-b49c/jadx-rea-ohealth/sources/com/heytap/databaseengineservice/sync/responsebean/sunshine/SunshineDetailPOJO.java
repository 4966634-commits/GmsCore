package com.heytap.databaseengineservice.sync.responsebean.sunshine;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineDetailPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "details", "", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineDetailPOJO$DataListBean;", "getDetails", "()Ljava/util/List;", "setDetails", "(Ljava/util/List;)V", "toString", "DataListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SunshineDetailPOJO {

    @Nullable
    private String clientModel;

    @Nullable
    private String dataClient;

    @Nullable
    private List<DataListBean> details;

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineDetailPOJO$DataListBean;", "", "<init>", "()V", "sunBathing", "", "getSunBathing", "()Ljava/lang/Integer;", "setSunBathing", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "lightIntensity", "getLightIntensity", "setLightIntensity", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "display", "getDisplay", "()I", "setDisplay", "(I)V", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataListBean {
        private int display;

        @Nullable
        private Integer lightIntensity;
        private long modifiedTimestamp;
        private long startTimestamp;

        @Nullable
        private Integer sunBathing;

        public final int getDisplay() {
            return this.display;
        }

        @Nullable
        public final Integer getLightIntensity() {
            return this.lightIntensity;
        }

        public final long getModifiedTimestamp() {
            return this.modifiedTimestamp;
        }

        public final long getStartTimestamp() {
            return this.startTimestamp;
        }

        @Nullable
        public final Integer getSunBathing() {
            return this.sunBathing;
        }

        public final void setDisplay(int i) {
            this.display = i;
        }

        public final void setLightIntensity(@Nullable Integer num) {
            this.lightIntensity = num;
        }

        public final void setModifiedTimestamp(long j) {
            this.modifiedTimestamp = j;
        }

        public final void setStartTimestamp(long j) {
            this.startTimestamp = j;
        }

        public final void setSunBathing(@Nullable Integer num) {
            this.sunBathing = num;
        }

        @NotNull
        public String toString() {
            return "DataListBean(sunBathing=" + this.sunBathing + ", lightIntensity=" + this.lightIntensity + ", startTimestamp=" + this.startTimestamp + ", modifiedTimestamp=" + this.modifiedTimestamp + ", display=" + this.display + ")";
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
        return "SunshineDetailPOJO(dataClient=" + this.dataClient + ", clientModel=" + this.clientModel + ", details=" + this.details + ")";
    }
}
