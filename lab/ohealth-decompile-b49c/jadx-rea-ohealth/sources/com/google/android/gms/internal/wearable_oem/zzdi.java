package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
public class zzdi {
    protected volatile zzdx zza;
    private volatile zzbu zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdi)) {
            return false;
        }
        zzdi zzdiVar = (zzdi) obj;
        zzdx zzdxVar = this.zza;
        zzdx zzdxVar2 = zzdiVar.zza;
        if (zzdxVar == null && zzdxVar2 == null) {
            return zzc().equals(zzdiVar.zzc());
        }
        if (zzdxVar != null && zzdxVar2 != null) {
            return zzdxVar.equals(zzdxVar2);
        }
        if (zzdxVar != null) {
            zzdiVar.zzd(zzdxVar.zzah());
            return zzdxVar.equals(zzdiVar.zza);
        }
        zzd(zzdxVar2.zzah());
        return this.zza.equals(zzdxVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzdx zza(zzdx zzdxVar) {
        zzdx zzdxVar2 = this.zza;
        this.zzb = null;
        this.zza = zzdxVar;
        return zzdxVar2;
    }

    public final int zzb() {
        if (this.zzb != null) {
            return ((zzbt) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzT();
        }
        return 0;
    }

    public final zzbu zzc() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                if (this.zza == null) {
                    this.zzb = zzbu.zzb;
                } else {
                    this.zzb = this.zza.zzH();
                }
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzd(zzdx zzdxVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzdxVar;
                this.zzb = zzbu.zzb;
            } catch (zzdd unused) {
                this.zzc = true;
                this.zza = zzdxVar;
                this.zzb = zzbu.zzb;
            }
        }
    }
}
