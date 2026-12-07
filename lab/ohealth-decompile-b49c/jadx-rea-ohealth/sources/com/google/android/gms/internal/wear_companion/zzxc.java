package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzxc extends zzjjo implements zzxg {
    private static final zzxc zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private zzvr zzg;

    static {
        zzxc zzxcVar = new zzxc();
        zzh = zzxcVar;
        zzjjo.zzaw(zzxc.class, zzxcVar);
    }

    private zzxc() {
    }

    public static zzxb zze() {
        return (zzxb) zzh.zzar();
    }

    public static zzxc zzg() {
        return zzh;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzxa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzxc();
            case 2:
                return new zzxb(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzxc.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zzjjjVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final boolean zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzxg
    public final boolean zzc() {
        return (this.zzb & 4) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzxg
    public final zzvr zzd() {
        zzvr zzvrVar = this.zzg;
        return zzvrVar == null ? zzvr.zzl() : zzvrVar;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }

    public final /* synthetic */ void zzi(boolean z) {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void zzj(zzvr zzvrVar) {
        zzvrVar.getClass();
        this.zzg = zzvrVar;
        this.zzb |= 4;
    }
}
