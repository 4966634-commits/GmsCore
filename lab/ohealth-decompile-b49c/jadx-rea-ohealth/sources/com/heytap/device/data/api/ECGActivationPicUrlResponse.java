package com.heytap.device.data.api;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/device/data/api/ECGActivationPicUrlResponse;", "", "switchStatus", "", DBTableConstants.BreathRateTable.CONFIG, "", "<init>", "(ILjava/lang/String;)V", "getSwitchStatus", "()I", "getConfig", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class ECGActivationPicUrlResponse {

    @Nullable
    private final String config;
    private final int switchStatus;

    public ECGActivationPicUrlResponse(int i, @Nullable String str) {
        this.switchStatus = i;
        this.config = str;
    }

    public static /* synthetic */ ECGActivationPicUrlResponse copy$default(ECGActivationPicUrlResponse eCGActivationPicUrlResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = eCGActivationPicUrlResponse.switchStatus;
        }
        if ((i2 & 2) != 0) {
            str = eCGActivationPicUrlResponse.config;
        }
        return eCGActivationPicUrlResponse.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSwitchStatus() {
        return this.switchStatus;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getConfig() {
        return this.config;
    }

    @NotNull
    public final ECGActivationPicUrlResponse copy(int switchStatus, @Nullable String config) {
        return new ECGActivationPicUrlResponse(switchStatus, config);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ECGActivationPicUrlResponse)) {
            return false;
        }
        ECGActivationPicUrlResponse eCGActivationPicUrlResponse = (ECGActivationPicUrlResponse) other;
        return this.switchStatus == eCGActivationPicUrlResponse.switchStatus && Intrinsics.areEqual(this.config, eCGActivationPicUrlResponse.config);
    }

    @Nullable
    public final String getConfig() {
        return this.config;
    }

    public final int getSwitchStatus() {
        return this.switchStatus;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.switchStatus) * 31;
        String str = this.config;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ECGActivationPicUrlResponse(switchStatus=" + this.switchStatus + ", config=" + this.config + ")";
    }
}
