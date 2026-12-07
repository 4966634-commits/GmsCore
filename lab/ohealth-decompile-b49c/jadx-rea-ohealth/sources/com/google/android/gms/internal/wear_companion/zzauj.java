package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzauj extends zzjjo implements zzjlh {
    private static final zzauj zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjjr zze;
    private zzjkg zzf = zzjjo.zzaF();

    static {
        zzauj zzaujVar = new zzauj();
        zzg = zzaujVar;
        zzjjo.zzaw(zzauj.class, zzaujVar);
    }

    private zzauj() {
    }

    public static zzaui zzc() {
        return (zzaui) zzg.zzar();
    }

    public static zzauj zzd() {
        return zzg;
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzauh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzauj();
            case 2:
                return new zzaui(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002Ț", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzauj.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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
        return this.zzf;
    }

    public final /* synthetic */ void zze(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(Iterable iterable) {
        zzjkg zzjkgVar = this.zzf;
        if (!zzjkgVar.zza()) {
            this.zzf = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzf);
    }
}
