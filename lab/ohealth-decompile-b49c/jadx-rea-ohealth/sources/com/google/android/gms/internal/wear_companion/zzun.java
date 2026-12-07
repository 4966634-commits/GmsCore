package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzun extends zzjjo implements zzjlh {
    private static final zzun zze;
    private static volatile zzjlo zzf;
    private zzjkc zzb = zzjjo.zzaz();

    static {
        zzun zzunVar = new zzun();
        zze = zzunVar;
        zzjjo.zzaw(zzun.class, zzunVar);
    }

    private zzun() {
    }

    public static zzum zzb() {
        return (zzum) zze.zzar();
    }

    public static zzun zzc() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzul.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzun();
            case 2:
                return new zzum(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0016", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzun.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzjkc zzjkcVar = this.zzb;
        if (!zzjkcVar.zza()) {
            this.zzb = zzjjo.zzaA(zzjkcVar);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
