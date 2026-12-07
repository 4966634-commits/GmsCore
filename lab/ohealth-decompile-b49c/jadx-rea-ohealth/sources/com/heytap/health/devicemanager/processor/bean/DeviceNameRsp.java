package com.heytap.health.devicemanager.processor.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/devicemanager/processor/bean/DeviceNameRsp;", "", "deviceType", "", "<init>", "(Ljava/lang/String;)V", "getDeviceType", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class DeviceNameRsp {

    @Nullable
    private final String deviceType;

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceNameRsp() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DeviceNameRsp copy$default(DeviceNameRsp deviceNameRsp, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceNameRsp.deviceType;
        }
        return deviceNameRsp.copy(str);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final DeviceNameRsp copy(@Nullable String deviceType) {
        return new DeviceNameRsp(deviceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceNameRsp) && Intrinsics.areEqual(this.deviceType, ((DeviceNameRsp) other).deviceType);
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    public int hashCode() {
        String str = this.deviceType;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceNameRsp(deviceType=" + this.deviceType + ")";
    }

    public DeviceNameRsp(@Nullable String str) {
        this.deviceType = str;
    }

    public /* synthetic */ DeviceNameRsp(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}
