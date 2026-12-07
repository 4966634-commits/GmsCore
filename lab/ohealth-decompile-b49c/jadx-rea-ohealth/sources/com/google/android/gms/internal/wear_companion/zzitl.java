package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public abstract class zzitl {
    private final zzisc zza;
    private int zzb = 0;
    private int zzc = -1;

    public zzitl(zzisc zziscVar) {
        zzitq.zza(zziscVar, "context");
        this.zza = zziscVar;
    }

    public abstract void zzb(int i, int i2, zzitg zzitgVar);

    public abstract Object zzg();

    public final zzitm zzh() {
        return this.zza.zza();
    }

    public final String zzi() {
        return this.zza.zzb();
    }

    public final int zzj() {
        return this.zzc + 1;
    }

    public final void zzk(int i, int i2, zzitg zzitgVar) {
        if (zzitgVar.zzc() < 32) {
            this.zzb |= 1 << zzitgVar.zzc();
        }
        this.zzc = Math.max(this.zzc, zzitgVar.zzc());
        zzb(i, i2, zzitgVar);
    }

    public final Object zzl() throws zzitn {
        zzisc zziscVar = this.zza;
        zziscVar.zza().zzc(this);
        int i = this.zzb;
        if (((i + 1) & i) != 0 || (this.zzc > 31 && i != -1)) {
            throw zzitn.zzd(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i))), zziscVar.zzb());
        }
        return zzg();
    }
}
