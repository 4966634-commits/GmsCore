package com.google.android.libraries.wear.companion.battery;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/google/android/libraries/wear/companion/battery/BatteryStatistics;", "", "batteryStatus", "Lcom/google/android/libraries/wear/companion/battery/BatteryStatus;", "batteryLevel", "", "timeRemainingMillis", "", "timeSinceLastChargedMillis", "lowBatteryLevel", "criticalBatteryLevel", "batterySaverMode", "Lcom/google/android/libraries/wear/companion/battery/BatterySaverMode;", "<init>", "(Lcom/google/android/libraries/wear/companion/battery/BatteryStatus;IJJIILcom/google/android/libraries/wear/companion/battery/BatterySaverMode;)V", "getBatteryStatus", "()Lcom/google/android/libraries/wear/companion/battery/BatteryStatus;", "getBatteryLevel", "()I", "getTimeRemainingMillis", "()J", "getTimeSinceLastChargedMillis$annotations", "()V", "getTimeSinceLastChargedMillis", "getLowBatteryLevel", "getCriticalBatteryLevel", "getBatterySaverMode", "()Lcom/google/android/libraries/wear/companion/battery/BatterySaverMode;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "java.com.google.android.libraries.wear.companion.battery_battery"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BatteryStatistics {

    /* renamed from: zza, reason: from toString */
    private final BatteryStatus batteryStatus;

    /* renamed from: zzb, reason: from toString */
    private final int batteryLevel;

    /* renamed from: zzc, reason: from toString */
    private final long timeRemainingMillis;

    /* renamed from: zzd, reason: from toString */
    private final long timeSinceLastChargedMillis;

    /* renamed from: zze, reason: from toString */
    private final int lowBatteryLevel;

    /* renamed from: zzf, reason: from toString */
    private final int criticalBatteryLevel;

    /* renamed from: zzg, reason: from toString */
    private final BatterySaverMode batterySaverMode;

    public BatteryStatistics(BatteryStatus batteryStatus, int i, long j, long j2, int i2, int i3, BatterySaverMode batterySaverMode) {
        Intrinsics.checkNotNullParameter(batteryStatus, "batteryStatus");
        Intrinsics.checkNotNullParameter(batterySaverMode, "batterySaverMode");
        this.batteryStatus = batteryStatus;
        this.batteryLevel = i;
        this.timeRemainingMillis = j;
        this.timeSinceLastChargedMillis = j2;
        this.lowBatteryLevel = i2;
        this.criticalBatteryLevel = i3;
        this.batterySaverMode = batterySaverMode;
    }

    public static /* synthetic */ BatteryStatistics copy$default(BatteryStatistics batteryStatistics, BatteryStatus batteryStatus, int i, long j, long j2, int i2, int i3, BatterySaverMode batterySaverMode, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            batteryStatus = batteryStatistics.batteryStatus;
        }
        if ((i4 & 2) != 0) {
            i = batteryStatistics.batteryLevel;
        }
        if ((i4 & 4) != 0) {
            j = batteryStatistics.timeRemainingMillis;
        }
        if ((i4 & 8) != 0) {
            j2 = batteryStatistics.timeSinceLastChargedMillis;
        }
        if ((i4 & 16) != 0) {
            i2 = batteryStatistics.lowBatteryLevel;
        }
        if ((i4 & 32) != 0) {
            i3 = batteryStatistics.criticalBatteryLevel;
        }
        if ((i4 & 64) != 0) {
            batterySaverMode = batteryStatistics.batterySaverMode;
        }
        BatterySaverMode batterySaverMode2 = batterySaverMode;
        int i5 = i2;
        long j3 = j2;
        long j4 = j;
        return batteryStatistics.copy(batteryStatus, i, j4, j3, i5, i3, batterySaverMode2);
    }

    @Deprecated(message = "Not available for Wear 4 watches and beyond.")
    public static /* synthetic */ void getTimeSinceLastChargedMillis$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final BatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTimeRemainingMillis() {
        return this.timeRemainingMillis;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTimeSinceLastChargedMillis() {
        return this.timeSinceLastChargedMillis;
    }

    /* renamed from: component5, reason: from getter */
    public final int getLowBatteryLevel() {
        return this.lowBatteryLevel;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCriticalBatteryLevel() {
        return this.criticalBatteryLevel;
    }

    /* renamed from: component7, reason: from getter */
    public final BatterySaverMode getBatterySaverMode() {
        return this.batterySaverMode;
    }

    public final BatteryStatistics copy(BatteryStatus batteryStatus, int batteryLevel, long timeRemainingMillis, long timeSinceLastChargedMillis, int lowBatteryLevel, int criticalBatteryLevel, BatterySaverMode batterySaverMode) {
        Intrinsics.checkNotNullParameter(batteryStatus, "batteryStatus");
        Intrinsics.checkNotNullParameter(batterySaverMode, "batterySaverMode");
        return new BatteryStatistics(batteryStatus, batteryLevel, timeRemainingMillis, timeSinceLastChargedMillis, lowBatteryLevel, criticalBatteryLevel, batterySaverMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryStatistics)) {
            return false;
        }
        BatteryStatistics batteryStatistics = (BatteryStatistics) other;
        return this.batteryStatus == batteryStatistics.batteryStatus && this.batteryLevel == batteryStatistics.batteryLevel && this.timeRemainingMillis == batteryStatistics.timeRemainingMillis && this.timeSinceLastChargedMillis == batteryStatistics.timeSinceLastChargedMillis && this.lowBatteryLevel == batteryStatistics.lowBatteryLevel && this.criticalBatteryLevel == batteryStatistics.criticalBatteryLevel && this.batterySaverMode == batteryStatistics.batterySaverMode;
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    public final BatterySaverMode getBatterySaverMode() {
        return this.batterySaverMode;
    }

    public final BatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    public final int getCriticalBatteryLevel() {
        return this.criticalBatteryLevel;
    }

    public final int getLowBatteryLevel() {
        return this.lowBatteryLevel;
    }

    public final long getTimeRemainingMillis() {
        return this.timeRemainingMillis;
    }

    public final long getTimeSinceLastChargedMillis() {
        return this.timeSinceLastChargedMillis;
    }

    public int hashCode() {
        return (((((((((((this.batteryStatus.hashCode() * 31) + Integer.hashCode(this.batteryLevel)) * 31) + Long.hashCode(this.timeRemainingMillis)) * 31) + Long.hashCode(this.timeSinceLastChargedMillis)) * 31) + Integer.hashCode(this.lowBatteryLevel)) * 31) + Integer.hashCode(this.criticalBatteryLevel)) * 31) + this.batterySaverMode.hashCode();
    }

    public String toString() {
        BatteryStatus batteryStatus = this.batteryStatus;
        int length = String.valueOf(batteryStatus).length();
        int i = this.batteryLevel;
        int length2 = String.valueOf(i).length();
        long j = this.timeRemainingMillis;
        int length3 = String.valueOf(j).length();
        long j2 = this.timeSinceLastChargedMillis;
        int length4 = String.valueOf(j2).length();
        int i2 = this.lowBatteryLevel;
        int length5 = String.valueOf(i2).length();
        int i3 = this.criticalBatteryLevel;
        int length6 = String.valueOf(i3).length();
        BatterySaverMode batterySaverMode = this.batterySaverMode;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 22 + length3 + 29 + length4 + 18 + length5 + 23 + length6 + 19 + String.valueOf(batterySaverMode).length() + 1);
        sb.append("BatteryStatistics(batteryStatus=");
        sb.append(batteryStatus);
        sb.append(", batteryLevel=");
        sb.append(i);
        sb.append(", timeRemainingMillis=");
        sb.append(j);
        sb.append(", timeSinceLastChargedMillis=");
        sb.append(j2);
        sb.append(", lowBatteryLevel=");
        sb.append(i2);
        sb.append(", criticalBatteryLevel=");
        sb.append(i3);
        sb.append(", batterySaverMode=");
        sb.append(batterySaverMode);
        sb.append(")");
        return sb.toString();
    }
}
