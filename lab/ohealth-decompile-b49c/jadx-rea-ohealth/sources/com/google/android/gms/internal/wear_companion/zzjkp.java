package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzjkp {
    protected volatile zzjlg zza;
    private volatile zzjhx zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzjkp)) {
            return false;
        }
        zzjkp zzjkpVar = (zzjkp) obj;
        zzjlg zzjlgVar = this.zza;
        zzjlg zzjlgVar2 = zzjkpVar.zza;
        if (zzjlgVar == null && zzjlgVar2 == null) {
            return zzc().equals(zzjkpVar.zzc());
        }
        if (zzjlgVar != null && zzjlgVar2 != null) {
            return zzjlgVar.equals(zzjlgVar2);
        }
        if (zzjlgVar != null) {
            zzjkpVar.zzd(zzjlgVar.zzaO());
            return zzjlgVar.equals(zzjkpVar.zza);
        }
        zzd(zzjlgVar2.zzaO());
        return this.zza.equals(zzjlgVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzjlg zza(zzjlg zzjlgVar) {
        zzjlg zzjlgVar2 = this.zza;
        this.zzb = null;
        this.zza = zzjlgVar;
        return zzjlgVar2;
    }

    public final int zzb() {
        if (this.zzb != null) {
            return ((zzjhu) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzau();
        }
        return 0;
    }

    public final zzjhx zzc() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                if (this.zza == null) {
                    this.zzb = zzjhx.zzb;
                } else {
                    this.zzb = this.zza.zzag();
                }
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzd(zzjlg zzjlgVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzjlgVar;
                this.zzb = zzjhx.zzb;
            } catch (zzjkj unused) {
                this.zzc = true;
                this.zza = zzjlgVar;
                this.zzb = zzjhx.zzb;
            }
        }
    }
}
