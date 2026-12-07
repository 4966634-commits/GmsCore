package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjhb;
import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkc;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;
import java.util.List;

/* loaded from: classes5.dex */
public final class zzr extends zzjjo implements zzjlh {
    private static final zzr zze;
    private static volatile zzjlo zzf;
    private zzjkc zzb = zzjjo.zzaz();

    static {
        zzr zzrVar = new zzr();
        zze = zzrVar;
        zzjjo.zzaw(zzr.class, zzrVar);
    }

    private zzr() {
    }

    public static zzr zzb(byte[] bArr) throws zzjkj {
        return (zzr) zzjjo.zzaI(zze, bArr);
    }

    public static zzq zzc() {
        return (zzq) zze.zzar();
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzr();
            case 2:
                return new zzq(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0016", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzr.class) {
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
