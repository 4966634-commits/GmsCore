package com.heytap.health.device_data_sync.data_sync;

import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public final class SportRecordFileImportResult implements Serializable {
    public static final int ERROR_INVALID_FILE = 1001;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_PARSE_EMPTY = 1002;
    public static final int ERROR_QUERY_FAILED = 1004;
    public static final int ERROR_SAVE_FAILED = 1003;
    public static final int ERROR_UNKNOWN = 1099;
    private final int avgHeartRate;
    private final int avgSpeed;
    private final String clientDataId;
    private final int errorCode;
    private final String message;
    private final int sportType;
    private final boolean success;
    private final int totalCalories;
    private final int totalDistance;
    private final int totalTime;

    private SportRecordFileImportResult(boolean z, String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.success = z;
        this.clientDataId = str;
        this.errorCode = i;
        this.message = str2 == null ? "" : str2;
        this.sportType = i2;
        this.totalDistance = i3;
        this.totalTime = i4;
        this.totalCalories = i5;
        this.avgHeartRate = i6;
        this.avgSpeed = i7;
    }

    public static SportRecordFileImportResult failure(int i, String str) {
        return new SportRecordFileImportResult(false, "", i, str, 0, 0, 0, 0, 0, 0);
    }

    public static SportRecordFileImportResult success(String str) {
        return new SportRecordFileImportResult(true, str, 0, "", 0, 0, 0, 0, 0, 0);
    }

    public int getAvgHeartRate() {
        return this.avgHeartRate;
    }

    public int getAvgSpeed() {
        return this.avgSpeed;
    }

    public String getClientDataId() {
        return this.clientDataId;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMessage() {
        return this.message;
    }

    public int getSportType() {
        return this.sportType;
    }

    public int getTotalCalories() {
        return this.totalCalories;
    }

    public int getTotalDistance() {
        return this.totalDistance;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public String toString() {
        return "SportRecordFileImportResult{success=" + this.success + ", clientDataId='" + this.clientDataId + "', errorCode=" + this.errorCode + ", message='" + this.message + "', sportType=" + this.sportType + ", totalDistance=" + this.totalDistance + ", totalTime=" + this.totalTime + ", totalCalories=" + this.totalCalories + ", avgHeartRate=" + this.avgHeartRate + ", avgSpeed=" + this.avgSpeed + AbstractJsonLexerKt.END_OBJ;
    }

    public static SportRecordFileImportResult success(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        return new SportRecordFileImportResult(true, str, 0, "", i, i2, i3, i4, i5, i6);
    }
}
