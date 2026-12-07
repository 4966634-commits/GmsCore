package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.battery.BatterySaverMode;
import com.google.android.libraries.wear.companion.battery.BatteryStatus;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbxv {
    public static final BatteryStatus zza(zzdo apiBatteryStatus, zzdm batteryPluggedType) {
        Intrinsics.checkNotNullParameter(apiBatteryStatus, "apiBatteryStatus");
        Intrinsics.checkNotNullParameter(batteryPluggedType, "batteryPluggedType");
        int i = zzbxu.zzb[batteryPluggedType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return apiBatteryStatus == zzdo.FULL ? BatteryStatus.FULL : BatteryStatus.CHARGING;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = zzbxu.zza[apiBatteryStatus.ordinal()];
        if (i2 == 1) {
            return BatteryStatus.CHARGING;
        }
        if (i2 == 2) {
            return BatteryStatus.DISCHARGING;
        }
        if (i2 == 3) {
            return BatteryStatus.NOT_CHARGING;
        }
        if (i2 == 4) {
            return BatteryStatus.FULL;
        }
        if (i2 == 5) {
            return BatteryStatus.UNKNOWN;
        }
        String strZza = zzbxz.zza();
        if (Log.isLoggable(strZza, 5)) {
            String strName = apiBatteryStatus.name();
            int iZza = apiBatteryStatus.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 30 + String.valueOf(iZza).length() + 1);
            sb.append("Unknown API battery status: ");
            sb.append(strName);
            sb.append(" (");
            sb.append(iZza);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZza.length()).iterator();
            while (it.hasNext()) {
                Log.w(strZza, it.next());
            }
        }
        return BatteryStatus.UNKNOWN;
    }

    public static final BatterySaverMode zzb(zzdn zzdnVar) {
        Intrinsics.checkNotNullParameter(zzdnVar, "<this>");
        int i = zzbxu.zzc[zzdnVar.ordinal()];
        if (i == 1) {
            return BatterySaverMode.NONE;
        }
        if (i == 2) {
            return BatterySaverMode.LIGHT;
        }
        if (i == 3) {
            return BatterySaverMode.TRADITIONAL_WATCH;
        }
        if (i == 4) {
            return BatterySaverMode.TIME_ONLY;
        }
        if (i == 5) {
            return BatterySaverMode.CUSTOM;
        }
        String strZza = zzbxz.zza();
        if (Log.isLoggable(strZza, 5)) {
            String strName = zzdnVar.name();
            int iZza = zzdnVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 30 + String.valueOf(iZza).length() + 1);
            sb.append("Unknown API battery status: ");
            sb.append(strName);
            sb.append(" (");
            sb.append(iZza);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZza.length()).iterator();
            while (it.hasNext()) {
                Log.w(strZza, it.next());
            }
        }
        return BatterySaverMode.NONE;
    }

    public static final BatterySaverMode zzc(zzdt zzdtVar) {
        Intrinsics.checkNotNullParameter(zzdtVar, "<this>");
        int i = zzbxu.zzd[zzdtVar.ordinal()];
        if (i == 1) {
            return BatterySaverMode.NONE;
        }
        if (i == 2) {
            return BatterySaverMode.LIGHT;
        }
        if (i == 3) {
            return BatterySaverMode.TRADITIONAL_WATCH;
        }
        if (i == 4) {
            return BatterySaverMode.TIME_ONLY;
        }
        if (i == 5) {
            return BatterySaverMode.CUSTOM;
        }
        String strZza = zzbxz.zza();
        if (Log.isLoggable(strZza, 5)) {
            String strName = zzdtVar.name();
            int iZza = zzdtVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 30 + String.valueOf(iZza).length() + 1);
            sb.append("Unknown API battery status: ");
            sb.append(strName);
            sb.append(" (");
            sb.append(iZza);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZza.length()).iterator();
            while (it.hasNext()) {
                Log.w(strZza, it.next());
            }
        }
        return BatterySaverMode.NONE;
    }
}
