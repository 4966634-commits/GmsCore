package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzif extends zzjjo implements zzjlh {
    private static final zzif zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private zzjml zze;
    private zzjml zzf;
    private zzjml zzg;
    private zzjml zzh;
    private zzjkc zzi = zzjjo.zzaz();
    private zzjkc zzj = zzjjo.zzaz();
    private zzjkg zzk = zzjjo.zzaF();
    private zzjkc zzl = zzjjo.zzaz();

    static {
        zzif zzifVar = new zzif();
        zzm = zzifVar;
        zzjjo.zzaw(zzif.class, zzifVar);
    }

    private zzif() {
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzid.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzif();
            case 2:
                return new zzie(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0004\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005'\u0006'\u0007\u001b\b'", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzjml.class, "zzl"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzif.class) {
                    try {
                        zzjjjVar = zzn;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzm);
                            zzn = zzjjjVar;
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

    public final zzjml zzb() {
        zzjml zzjmlVar = this.zzf;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjml zzc() {
        zzjml zzjmlVar = this.zzh;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final List zzd() {
        return this.zzi;
    }

    public final List zze() {
        return this.zzj;
    }

    public final List zzg() {
        return this.zzk;
    }
}
