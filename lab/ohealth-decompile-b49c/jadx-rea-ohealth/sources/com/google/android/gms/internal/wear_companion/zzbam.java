package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbam extends zzjjo implements zzjlh {
    private static final zzbam zze;
    private static volatile zzjlo zzf;
    private String zzb = "";

    static {
        zzbam zzbamVar = new zzbam();
        zze = zzbamVar;
        zzjjo.zzaw(zzbam.class, zzbamVar);
    }

    private zzbam() {
    }

    public static zzbal zza() {
        return (zzbal) zze.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbak.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbam();
            case 2:
                return new zzbal(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbam.class) {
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

    public final /* synthetic */ void zzb(String str) {
        str.getClass();
        this.zzb = str;
    }
}
