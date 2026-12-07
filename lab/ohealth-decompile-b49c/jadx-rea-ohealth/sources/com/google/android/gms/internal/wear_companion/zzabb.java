package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzabb extends zzjjo implements zzjlh {
    private static final zzabb zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private boolean zzf;

    static {
        zzabb zzabbVar = new zzabb();
        zzg = zzabbVar;
        zzjjo.zzaw(zzabb.class, zzabbVar);
    }

    private zzabb() {
    }

    public static zzaba zzb() {
        return (zzaba) zzg.zzar();
    }

    public final boolean zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaaz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzabb();
            case 2:
                return new zzaba(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzabb.class) {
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzd(boolean z) {
        this.zzb |= 2;
        this.zzf = z;
    }
}
