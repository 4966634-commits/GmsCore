package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzats extends zzjjo implements zzjlh {
    private static final zzats zze;
    private static volatile zzjlo zzf;
    private int zzb;

    static {
        zzats zzatsVar = new zzats();
        zze = zzatsVar;
        zzjjo.zzaw(zzats.class, zzatsVar);
    }

    private zzats() {
    }

    public static zzatp zza() {
        return (zzatp) zze.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzato.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzats();
            case 2:
                return new zzatp(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzats.class) {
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

    public final /* synthetic */ void zzc(int i) {
        this.zzb = zzatr.zza(i);
    }
}
