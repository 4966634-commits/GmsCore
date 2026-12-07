package com.google.android.libraries.wear.companion.battery;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/battery/BatteryStatus;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "CHARGING", "DISCHARGING", "NOT_CHARGING", "FULL", "java.com.google.android.libraries.wear.companion.battery_battery"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BatteryStatus {
    public static final BatteryStatus CHARGING;
    public static final BatteryStatus DISCHARGING;
    public static final BatteryStatus FULL;
    public static final BatteryStatus NOT_CHARGING;
    public static final BatteryStatus UNKNOWN;
    private static final /* synthetic */ BatteryStatus[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        BatteryStatus batteryStatus = new BatteryStatus("UNKNOWN", 0);
        UNKNOWN = batteryStatus;
        BatteryStatus batteryStatus2 = new BatteryStatus("CHARGING", 1);
        CHARGING = batteryStatus2;
        BatteryStatus batteryStatus3 = new BatteryStatus("DISCHARGING", 2);
        DISCHARGING = batteryStatus3;
        BatteryStatus batteryStatus4 = new BatteryStatus("NOT_CHARGING", 3);
        NOT_CHARGING = batteryStatus4;
        BatteryStatus batteryStatus5 = new BatteryStatus("FULL", 4);
        FULL = batteryStatus5;
        BatteryStatus[] batteryStatusArr = {batteryStatus, batteryStatus2, batteryStatus3, batteryStatus4, batteryStatus5};
        zza = batteryStatusArr;
        zzb = EnumEntriesKt.enumEntries(batteryStatusArr);
    }

    private BatteryStatus(String str, int i) {
    }

    public static EnumEntries<BatteryStatus> getEntries() {
        return zzb;
    }

    public static BatteryStatus valueOf(String str) {
        return (BatteryStatus) Enum.valueOf(BatteryStatus.class, str);
    }

    public static BatteryStatus[] values() {
        return (BatteryStatus[]) zza.clone();
    }
}
