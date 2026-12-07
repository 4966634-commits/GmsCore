package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzarg extends zzjjo implements zzjlh {
    private static final zzarg zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjml zze;
    private zzaty zzf;
    private zzjkg zzg = zzjjo.zzaF();

    static {
        zzarg zzargVar = new zzarg();
        zzh = zzargVar;
        zzjjo.zzaw(zzarg.class, zzargVar);
    }

    private zzarg() {
    }

    public static zzarf zzc() {
        return (zzarf) zzh.zzar();
    }

    public static zzarg zzd() {
        return zzh;
    }

    public final zzaty zza() {
        zzaty zzatyVar = this.zzf;
        return zzatyVar == null ? zzaty.zzd() : zzatyVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzare.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzarg();
            case 2:
                return new zzarf(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", zzaum.class});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzarg.class) {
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

    public final List zzb() {
        return this.zzg;
    }

    public final /* synthetic */ void zze(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zze = zzjmlVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(zzaty zzatyVar) {
        zzatyVar.getClass();
        this.zzf = zzatyVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzh(Iterable iterable) {
        zzjkg zzjkgVar = this.zzg;
        if (!zzjkgVar.zza()) {
            this.zzg = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzg);
    }
}
