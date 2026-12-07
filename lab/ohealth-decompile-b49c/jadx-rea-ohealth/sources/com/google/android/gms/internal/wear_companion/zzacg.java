package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzacg {
    final DataMap zza;

    public zzacg(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        dataMap2.putAll(dataMap);
    }

    public static zzacf zza() {
        return new zzacf(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzacg) {
            return this.zza.equals(((zzacg) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final boolean zzb() {
        return this.zza.containsKey("bridge_mode");
    }

    public final zzace zzc() {
        zzace zzaceVarZza = zzace.zza(this.zza.getInt("bridge_mode", 0));
        return zzaceVarZza != null ? zzaceVarZza : zzace.BRIDGE_MODE_BRIDGING;
    }

    public final boolean zzd() {
        return this.zza.containsKey("bridge_mode_dynamic");
    }

    public final zzace zze() {
        zzace zzaceVarZza = zzace.zza(this.zza.getInt("bridge_mode_dynamic", 0));
        return zzaceVarZza != null ? zzaceVarZza : zzace.BRIDGE_MODE_BRIDGING;
    }
}
