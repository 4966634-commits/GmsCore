package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzdr {
    final DataMap zza;

    public zzdr(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzdr) {
            return this.zza.equals(((zzdr) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final int zza() {
        return this.zza.getInt("low_battery_level", 0);
    }

    public final int zzb() {
        return this.zza.getInt("critical_battery_level", 0);
    }

    public final long zzc() {
        return this.zza.getLong("time_since_charged", 0L);
    }

    public final long zzd() {
        return this.zza.getLong("time_remaining", 0L);
    }

    public final int zze() {
        return this.zza.getInt("battery_level", 0);
    }

    public final zzdo zzf() {
        int i = this.zza.getInt("status", 1);
        zzdo zzdoVar = zzdo.UNKNOWN;
        zzdo zzdoVar2 = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : zzdo.FULL : zzdo.NOT_CHARGING : zzdo.DISCHARGING : zzdo.CHARGING : zzdo.UNKNOWN;
        return zzdoVar2 != null ? zzdoVar2 : zzdo.UNKNOWN;
    }

    public final zzdm zzg() {
        int i = this.zza.getInt("plugged", 0);
        zzdm zzdmVar = zzdm.NOT_PLUGGED;
        zzdm zzdmVar2 = i != 0 ? i != 1 ? i != 2 ? i != 4 ? null : zzdm.PLUGGED_WIRELESS : zzdm.PLUGGED_U_S_B : zzdm.PLUGGED_A_C : zzdm.NOT_PLUGGED;
        return zzdmVar2 != null ? zzdmVar2 : zzdm.NOT_PLUGGED;
    }

    public final zzdn zzh() {
        int i = this.zza.getInt("battery_saver_mode", 0);
        zzdn zzdnVar = zzdn.NONE;
        zzdn zzdnVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzdn.CUSTOM : zzdn.TIME_ONLY : zzdn.TRADITIONAL_WATCH : zzdn.LIGHT : zzdn.NONE;
        return zzdnVar2 != null ? zzdnVar2 : zzdn.NONE;
    }
}
