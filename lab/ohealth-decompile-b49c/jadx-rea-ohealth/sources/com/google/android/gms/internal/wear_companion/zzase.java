package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class zzase extends zzjjo implements zzjlh {
    private static final zzjkd zzj = new zzasb();
    private static final zzase zzl;
    private static volatile zzjlo zzm;
    private int zzb;
    private int zze;
    private int zzg;
    private int zzh;
    private zzaru zzk;
    private zzjkg zzf = zzjjo.zzaF();
    private zzjkc zzi = zzjjo.zzaz();

    static {
        zzase zzaseVar = new zzase();
        zzl = zzaseVar;
        zzjjo.zzaw(zzase.class, zzaseVar);
    }

    private zzase() {
    }

    public static zzasd zza() {
        return (zzasd) zzl.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzasc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzase();
            case 2:
                return new zzasd(bArr);
            case 3:
                return zzjjo.zzax(zzl, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003\u0004\u0004\u0004\u0005,\u0006ဉ\u0000", new Object[]{"zzb", "zze", "zzf", zzarx.class, "zzg", "zzh", "zzi", "zzk"});
            case 4:
                return zzl;
            case 5:
                zzjlo zzjloVar = zzm;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzase.class) {
                    try {
                        zzjjjVar = zzm;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzl);
                            zzm = zzjjjVar;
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

    public final /* synthetic */ void zzb(Iterable iterable) {
        zzjkc zzjkcVar = this.zzi;
        if (!zzjkcVar.zza()) {
            this.zzi = zzjjo.zzaA(zzjkcVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzi.zzg(((zzaud) it.next()).zza());
        }
    }

    public final /* synthetic */ void zzc(zzaru zzaruVar) {
        zzaruVar.getClass();
        this.zzk = zzaruVar;
        this.zzb |= 1;
    }
}
