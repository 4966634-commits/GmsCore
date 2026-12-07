package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzazu extends zzjjo implements zzjlh {
    private static final zzazu zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzazp zze;
    private zzjkg zzf = zzjjo.zzaF();
    private zzjhx zzg = zzjhx.zzb;

    static {
        zzazu zzazuVar = new zzazu();
        zzh = zzazuVar;
        zzjjo.zzaw(zzazu.class, zzazuVar);
    }

    private zzazu() {
    }

    public static zzazu zzd() {
        return zzh;
    }

    public final zzazp zza() {
        zzazp zzazpVar = this.zze;
        return zzazpVar == null ? zzazp.zzd() : zzazpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzazs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzazu();
            case 2:
                return new zzazt(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ည\u0001", new Object[]{"zzb", "zze", "zzf", zzbam.class, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzazu.class) {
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
        return this.zzf;
    }

    public final zzjhx zzc() {
        return this.zzg;
    }

    public final /* synthetic */ void zze(Iterable iterable) {
        zzjkg zzjkgVar = this.zzf;
        if (!zzjkgVar.zza()) {
            this.zzf = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzf);
    }

    public final /* synthetic */ void zzg() {
        this.zzf = zzjjo.zzaF();
    }

    public final /* synthetic */ void zzh(zzjhx zzjhxVar) {
        this.zzb |= 2;
        this.zzg = zzjhxVar;
    }
}
