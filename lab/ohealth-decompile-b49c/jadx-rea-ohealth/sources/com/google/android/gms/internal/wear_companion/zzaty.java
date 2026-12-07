package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaty extends zzjjo implements zzjlh {
    private static final zzaty zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private zzjjr zze;
    private zzjml zzf;
    private zzbaq zzg;
    private zzjkg zzh = zzjjo.zzaF();
    private zzjhx zzi = zzjhx.zzb;

    static {
        zzaty zzatyVar = new zzaty();
        zzj = zzatyVar;
        zzjjo.zzaw(zzaty.class, zzatyVar);
    }

    private zzaty() {
    }

    public static zzatx zzc() {
        return (zzatx) zzj.zzar();
    }

    public static zzaty zzd() {
        return zzj;
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzatw.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaty();
            case 2:
                return new zzatx(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\u001b\u0005\n", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzhu.class, "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaty.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final List zzb() {
        return this.zzh;
    }

    public final /* synthetic */ void zze(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zzf = zzjmlVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzh(zzbaq zzbaqVar) {
        zzbaqVar.getClass();
        this.zzg = zzbaqVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzi(Iterable iterable) {
        zzjkg zzjkgVar = this.zzh;
        if (!zzjkgVar.zza()) {
            this.zzh = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzh);
    }

    public final /* synthetic */ void zzj(zzjhx zzjhxVar) {
        zzjhxVar.getClass();
        this.zzi = zzjhxVar;
    }
}
