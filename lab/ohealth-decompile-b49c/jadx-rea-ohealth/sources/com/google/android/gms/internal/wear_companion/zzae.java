package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzae extends zzjjo implements zzjlh {
    private static final zzae zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();
    private boolean zzf;

    static {
        zzae zzaeVar = new zzae();
        zzg = zzaeVar;
        zzjjo.zzaw(zzae.class, zzaeVar);
    }

    private zzae() {
    }

    public static zzad zza() {
        return (zzad) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzac.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzae();
            case 2:
                return new zzad(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000", new Object[]{"zzb", "zze", zzab.class, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzae.class) {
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

    public final /* synthetic */ void zzb(zzab zzabVar) {
        zzabVar.getClass();
        zzjkg zzjkgVar = this.zze;
        if (!zzjkgVar.zza()) {
            this.zze = zzjjo.zzaG(zzjkgVar);
        }
        this.zze.add(zzabVar);
    }

    public final /* synthetic */ void zzc(boolean z) {
        this.zzb |= 1;
        this.zzf = true;
    }
}
