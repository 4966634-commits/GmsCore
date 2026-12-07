package com.google.android.libraries.wear.companion.deviceusagemetrics.common;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/deviceusagemetrics/common/DeviceUsageMetricsType;", "", "<init>", "(Ljava/lang/String;I)V", "ON_OFF_BODY", "DISK_USAGE", "java.com.google.android.libraries.wear.companion.deviceusagemetrics.common_common"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DeviceUsageMetricsType {
    public static final DeviceUsageMetricsType DISK_USAGE;
    public static final DeviceUsageMetricsType ON_OFF_BODY;
    private static final /* synthetic */ DeviceUsageMetricsType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        DeviceUsageMetricsType deviceUsageMetricsType = new DeviceUsageMetricsType("ON_OFF_BODY", 0);
        ON_OFF_BODY = deviceUsageMetricsType;
        DeviceUsageMetricsType deviceUsageMetricsType2 = new DeviceUsageMetricsType("DISK_USAGE", 1);
        DISK_USAGE = deviceUsageMetricsType2;
        DeviceUsageMetricsType[] deviceUsageMetricsTypeArr = {deviceUsageMetricsType, deviceUsageMetricsType2};
        zza = deviceUsageMetricsTypeArr;
        zzb = EnumEntriesKt.enumEntries(deviceUsageMetricsTypeArr);
    }

    private DeviceUsageMetricsType(String str, int i) {
    }

    public static EnumEntries<DeviceUsageMetricsType> getEntries() {
        return zzb;
    }

    public static DeviceUsageMetricsType valueOf(String str) {
        return (DeviceUsageMetricsType) Enum.valueOf(DeviceUsageMetricsType.class, str);
    }

    public static DeviceUsageMetricsType[] values() {
        return (DeviceUsageMetricsType[]) zza.clone();
    }
}
