package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/DeviceStepsPOJO;", "", "<init>", "()V", "date", "", "getDate", "()I", "setDate", "(I)V", DBTableConstants.BloodPressure.MANUFACTURER, "", "getManufacturer", "()Ljava/lang/String;", "setManufacturer", "(Ljava/lang/String;)V", "mobileUniqueId", "getMobileUniqueId", "setMobileUniqueId", "deviceType", "getDeviceType", "setDeviceType", "displayName", "getDisplayName", "setDisplayName", "step", "getStep", "setStep", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DeviceStepsPOJO {
    private int date = 20240201;
    private int deviceType;

    @Nullable
    private String displayName;

    @Nullable
    private String manufacturer;

    @Nullable
    private String mobileUniqueId;
    private int step;

    public final int getDate() {
        return this.date;
    }

    public final int getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @Nullable
    public final String getMobileUniqueId() {
        return this.mobileUniqueId;
    }

    public final int getStep() {
        return this.step;
    }

    public final void setDate(int i) {
        this.date = i;
    }

    public final void setDeviceType(int i) {
        this.deviceType = i;
    }

    public final void setDisplayName(@Nullable String str) {
        this.displayName = str;
    }

    public final void setManufacturer(@Nullable String str) {
        this.manufacturer = str;
    }

    public final void setMobileUniqueId(@Nullable String str) {
        this.mobileUniqueId = str;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    @NotNull
    public String toString() {
        return "DeviceStepsPOJO(date=" + this.date + ", manufacturer=" + this.manufacturer + ", mobileUniqueId=" + this.mobileUniqueId + ", deviceType=" + this.deviceType + ", displayName=" + this.displayName + ", step=" + this.step + ")";
    }
}
