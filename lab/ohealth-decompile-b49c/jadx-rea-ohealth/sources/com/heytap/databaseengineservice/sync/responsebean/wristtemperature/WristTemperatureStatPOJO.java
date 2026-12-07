package com.heytap.databaseengineservice.sync.responsebean.wristtemperature;

import androidx.annotation.Keep;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00101\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001a\u0010%\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/wristtemperature/WristTemperatureStatPOJO;", "", "<init>", "()V", "dataClient", "", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "clientModel", "getClientModel", "setClientModel", "dateBaseLineWristTemperature", "", "getDateBaseLineWristTemperature", "()I", "setDateBaseLineWristTemperature", "(I)V", "date", "getDate", "setDate", "wristTemperature", "getWristTemperature", "setWristTemperature", "confidence", "getConfidence", "setConfidence", "symptoms", "getSymptoms", "setSymptoms", DBWristTemperatureStat.ACTIONS, "getActions", "setActions", "temperatureUpRange", "getTemperatureUpRange", "setTemperatureUpRange", "temperatureDownRange", "getTemperatureDownRange", "setTemperatureDownRange", "updateTimestamp", "", "getUpdateTimestamp", "()J", "setUpdateTimestamp", "(J)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class WristTemperatureStatPOJO {
    private int actions;

    @Nullable
    private String clientModel;
    private int confidence;

    @Nullable
    private String dataClient;
    private int date;
    private int dateBaseLineWristTemperature;
    private long modifiedTimestamp;
    private int symptoms;
    private int temperatureDownRange;
    private int temperatureUpRange;
    private long updateTimestamp;
    private int wristTemperature;

    public final int getActions() {
        return this.actions;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    public final int getConfidence() {
        return this.confidence;
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getDateBaseLineWristTemperature() {
        return this.dateBaseLineWristTemperature;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final int getSymptoms() {
        return this.symptoms;
    }

    public final int getTemperatureDownRange() {
        return this.temperatureDownRange;
    }

    public final int getTemperatureUpRange() {
        return this.temperatureUpRange;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final int getWristTemperature() {
        return this.wristTemperature;
    }

    public final void setActions(int i) {
        this.actions = i;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setConfidence(int i) {
        this.confidence = i;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDateBaseLineWristTemperature(int i) {
        this.dateBaseLineWristTemperature = i;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setSymptoms(int i) {
        this.symptoms = i;
    }

    public final void setTemperatureDownRange(int i) {
        this.temperatureDownRange = i;
    }

    public final void setTemperatureUpRange(int i) {
        this.temperatureUpRange = i;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }

    public final void setWristTemperature(int i) {
        this.wristTemperature = i;
    }

    @NotNull
    public String toString() {
        return "WristTemperatureStatPOJO(dataClient=" + this.dataClient + ", clientModel=" + this.clientModel + ", dateBaseLineWristTemperature=" + this.dateBaseLineWristTemperature + ", date=" + this.date + ", wristTemperature=" + this.wristTemperature + ", confidence=" + this.confidence + ", symptoms=" + this.symptoms + ", actions=" + this.actions + ", temperatureUpRange=" + this.temperatureUpRange + ", temperatureDownRange=" + this.temperatureDownRange + ", updateTimestamp=" + this.updateTimestamp + ", modifiedTimestamp=" + this.modifiedTimestamp + ")";
    }
}
