package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjhb;
import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkg;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;
import java.util.List;

/* loaded from: classes5.dex */
public final class zzaq extends zzjjo implements zzjlh {
    private static final zzaq zzf;
    private static volatile zzjlo zzg;
    private zzjkg zzb = zzjjo.zzaF();
    private zzjkg zze = zzjjo.zzaF();

    static {
        zzaq zzaqVar = new zzaq();
        zzf = zzaqVar;
        zzjjo.zzaw(zzaq.class, zzaqVar);
    }

    private zzaq() {
    }

    public static zzaq zzc(byte[] bArr) throws zzjkj {
        return (zzaq) zzjjo.zzaI(zzf, bArr);
    }

    public static zzah zzd() {
        return (zzah) zzf.zzar();
    }

    @Deprecated
    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzag.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaq();
            case 2:
                return new zzah(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zzb", "zze", zzap.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaq.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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
        return this.zze;
    }

    public final /* synthetic */ void zze(Iterable iterable) {
        zzjkg zzjkgVar = this.zzb;
        if (!zzjkgVar.zza()) {
            this.zzb = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzb);
    }

    public final /* synthetic */ void zzg(Iterable iterable) {
        zzjkg zzjkgVar = this.zze;
        if (!zzjkgVar.zza()) {
            this.zze = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zze);
    }
}
