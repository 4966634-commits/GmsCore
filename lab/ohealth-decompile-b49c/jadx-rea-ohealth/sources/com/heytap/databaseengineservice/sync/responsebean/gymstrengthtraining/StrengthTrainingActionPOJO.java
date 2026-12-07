package com.heytap.databaseengineservice.sync.responsebean.gymstrengthtraining;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "details", "", "Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO$DataListBean;", "getDetails", "()Ljava/util/List;", "setDetails", "(Ljava/util/List;)V", "toString", "DataListBean", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class StrengthTrainingActionPOJO {

    @Nullable
    private List<DataListBean> details;

    @NotNull
    private String dataClient = "";
    private long startTimestamp = 1746028800000L;
    private long modifiedTimestamp = 1746028800000L;

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010.\u001a\u00020/H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001a\u0010+\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018¨\u00060"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO$DataListBean;", "", "<init>", "()V", "breakthroughType", "", "getBreakthroughType", "()I", "setBreakthroughType", "(I)V", "valueUnitType", "getValueUnitType", "setValueUnitType", "display", "getDisplay", "setDisplay", "weightValue", "getWeightValue", "setWeightValue", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "actionIndex", "getActionIndex", "setActionIndex", "weightType", "getWeightType", "setWeightType", "workoutType", "getWorkoutType", "setWorkoutType", "setIndex", "getSetIndex", "setSetIndex", "actionId", "getActionId", "setActionId", "restDuration", "getRestDuration", "setRestDuration", "value", "getValue", "setValue", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataListBean {
        private int actionId;
        private int actionIndex;
        private int breakthroughType;
        private int display;
        private long duration;
        private long restDuration;
        private int setIndex;
        private long value;
        private int valueUnitType;
        private int weightType;
        private int weightValue;
        private int workoutType;

        public final int getActionId() {
            return this.actionId;
        }

        public final int getActionIndex() {
            return this.actionIndex;
        }

        public final int getBreakthroughType() {
            return this.breakthroughType;
        }

        public final int getDisplay() {
            return this.display;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final long getRestDuration() {
            return this.restDuration;
        }

        public final int getSetIndex() {
            return this.setIndex;
        }

        public final long getValue() {
            return this.value;
        }

        public final int getValueUnitType() {
            return this.valueUnitType;
        }

        public final int getWeightType() {
            return this.weightType;
        }

        public final int getWeightValue() {
            return this.weightValue;
        }

        public final int getWorkoutType() {
            return this.workoutType;
        }

        public final void setActionId(int i) {
            this.actionId = i;
        }

        public final void setActionIndex(int i) {
            this.actionIndex = i;
        }

        public final void setBreakthroughType(int i) {
            this.breakthroughType = i;
        }

        public final void setDisplay(int i) {
            this.display = i;
        }

        public final void setDuration(long j) {
            this.duration = j;
        }

        public final void setRestDuration(long j) {
            this.restDuration = j;
        }

        public final void setSetIndex(int i) {
            this.setIndex = i;
        }

        public final void setValue(long j) {
            this.value = j;
        }

        public final void setValueUnitType(int i) {
            this.valueUnitType = i;
        }

        public final void setWeightType(int i) {
            this.weightType = i;
        }

        public final void setWeightValue(int i) {
            this.weightValue = i;
        }

        public final void setWorkoutType(int i) {
            this.workoutType = i;
        }

        @NotNull
        public String toString() {
            return "DataListBean(breakthroughType=" + this.breakthroughType + ", valueUnitType=" + this.valueUnitType + ", display=" + this.display + ", weightValue=" + this.weightValue + ", duration=" + this.duration + ", actionIndex=" + this.actionIndex + ", weightType=" + this.weightType + ", workoutType=" + this.workoutType + ", setIndex=" + this.setIndex + ", actionId=" + this.actionId + ", restDuration=" + this.restDuration + ", value=" + this.value + ")";
        }
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    @Nullable
    public final List<DataListBean> getDetails() {
        return this.details;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDetails(@Nullable List<DataListBean> list) {
        this.details = list;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    @NotNull
    public String toString() {
        return "StrengthTrainingActionPOJO(dataClient='" + this.dataClient + "', startTimestamp=" + this.startTimestamp + ", modifiedTimestamp=" + this.modifiedTimestamp + ", details=" + this.details + ")";
    }
}
