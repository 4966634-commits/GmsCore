package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J`\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/WristTemperatureObject;", "", "baseLineLeftTime", "", "startTimestamp", "", "endTimestamp", "wristTemperature", "symptoms", DBWristTemperatureStat.ACTIONS, "state", "<init>", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "getBaseLineLeftTime", "()Ljava/lang/Integer;", "setBaseLineLeftTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartTimestamp", "()Ljava/lang/Long;", "setStartTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getEndTimestamp", "setEndTimestamp", "getWristTemperature", "setWristTemperature", "getSymptoms", "setSymptoms", "getActions", "setActions", "getState", "()I", "setState", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)Lcom/heytap/databaseengineservice/sync/responsebean/WristTemperatureObject;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class WristTemperatureObject {

    @Nullable
    private Integer actions;

    @Nullable
    private Integer baseLineLeftTime;

    @Nullable
    private Long endTimestamp;

    @Nullable
    private Long startTimestamp;
    private int state;

    @Nullable
    private Integer symptoms;

    @Nullable
    private Integer wristTemperature;

    public WristTemperatureObject(@Nullable Integer num, @Nullable Long l, @Nullable Long l2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, int i) {
        this.baseLineLeftTime = num;
        this.startTimestamp = l;
        this.endTimestamp = l2;
        this.wristTemperature = num2;
        this.symptoms = num3;
        this.actions = num4;
        this.state = i;
    }

    public static /* synthetic */ WristTemperatureObject copy$default(WristTemperatureObject wristTemperatureObject, Integer num, Long l, Long l2, Integer num2, Integer num3, Integer num4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = wristTemperatureObject.baseLineLeftTime;
        }
        if ((i2 & 2) != 0) {
            l = wristTemperatureObject.startTimestamp;
        }
        if ((i2 & 4) != 0) {
            l2 = wristTemperatureObject.endTimestamp;
        }
        if ((i2 & 8) != 0) {
            num2 = wristTemperatureObject.wristTemperature;
        }
        if ((i2 & 16) != 0) {
            num3 = wristTemperatureObject.symptoms;
        }
        if ((i2 & 32) != 0) {
            num4 = wristTemperatureObject.actions;
        }
        if ((i2 & 64) != 0) {
            i = wristTemperatureObject.state;
        }
        Integer num5 = num4;
        int i3 = i;
        Integer num6 = num3;
        Long l3 = l2;
        return wristTemperatureObject.copy(num, l, l3, num2, num6, num5, i3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getBaseLineLeftTime() {
        return this.baseLineLeftTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Long getStartTimestamp() {
        return this.startTimestamp;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getWristTemperature() {
        return this.wristTemperature;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getSymptoms() {
        return this.symptoms;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getActions() {
        return this.actions;
    }

    /* renamed from: component7, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @NotNull
    public final WristTemperatureObject copy(@Nullable Integer baseLineLeftTime, @Nullable Long startTimestamp, @Nullable Long endTimestamp, @Nullable Integer wristTemperature, @Nullable Integer symptoms, @Nullable Integer actions, int state) {
        return new WristTemperatureObject(baseLineLeftTime, startTimestamp, endTimestamp, wristTemperature, symptoms, actions, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WristTemperatureObject)) {
            return false;
        }
        WristTemperatureObject wristTemperatureObject = (WristTemperatureObject) other;
        return Intrinsics.areEqual(this.baseLineLeftTime, wristTemperatureObject.baseLineLeftTime) && Intrinsics.areEqual(this.startTimestamp, wristTemperatureObject.startTimestamp) && Intrinsics.areEqual(this.endTimestamp, wristTemperatureObject.endTimestamp) && Intrinsics.areEqual(this.wristTemperature, wristTemperatureObject.wristTemperature) && Intrinsics.areEqual(this.symptoms, wristTemperatureObject.symptoms) && Intrinsics.areEqual(this.actions, wristTemperatureObject.actions) && this.state == wristTemperatureObject.state;
    }

    @Nullable
    public final Integer getActions() {
        return this.actions;
    }

    @Nullable
    public final Integer getBaseLineLeftTime() {
        return this.baseLineLeftTime;
    }

    @Nullable
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    @Nullable
    public final Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getState() {
        return this.state;
    }

    @Nullable
    public final Integer getSymptoms() {
        return this.symptoms;
    }

    @Nullable
    public final Integer getWristTemperature() {
        return this.wristTemperature;
    }

    public int hashCode() {
        Integer num = this.baseLineLeftTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.startTimestamp;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTimestamp;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.wristTemperature;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.symptoms;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.actions;
        return ((iHashCode5 + (num4 != null ? num4.hashCode() : 0)) * 31) + Integer.hashCode(this.state);
    }

    public final void setActions(@Nullable Integer num) {
        this.actions = num;
    }

    public final void setBaseLineLeftTime(@Nullable Integer num) {
        this.baseLineLeftTime = num;
    }

    public final void setEndTimestamp(@Nullable Long l) {
        this.endTimestamp = l;
    }

    public final void setStartTimestamp(@Nullable Long l) {
        this.startTimestamp = l;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setSymptoms(@Nullable Integer num) {
        this.symptoms = num;
    }

    public final void setWristTemperature(@Nullable Integer num) {
        this.wristTemperature = num;
    }

    @NotNull
    public String toString() {
        return "WristTemperatureObject(baseLineLeftTime=" + this.baseLineLeftTime + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", wristTemperature=" + this.wristTemperature + ", symptoms=" + this.symptoms + ", actions=" + this.actions + ", state=" + this.state + ")";
    }

    public /* synthetic */ WristTemperatureObject(Integer num, Long l, Long l2, Integer num2, Integer num3, Integer num4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, l, l2, num2, num3, num4, (i2 & 64) != 0 ? 0 : i);
    }
}
