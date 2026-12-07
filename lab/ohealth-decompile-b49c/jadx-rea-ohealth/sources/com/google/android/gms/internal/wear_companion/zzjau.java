package com.google.android.gms.internal.wear_companion;

import java.util.Set;

/* loaded from: classes3.dex */
public final class zzjau extends zzjar {
    private final zzjdb zza = new zzjdb(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzjau) && ((zzjau) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(String str, zzjar zzjarVar) {
        this.zza.put(str, zzjarVar);
    }

    public final void zze(String str, String str2) {
        this.zza.put(str, new zzjax(str2));
    }

    public final Set zzf() {
        return this.zza.entrySet();
    }

    public final Set zzg() {
        return this.zza.keySet();
    }

    public final zzjar zzh(String str) {
        return (zzjar) this.zza.get(str);
    }
}
