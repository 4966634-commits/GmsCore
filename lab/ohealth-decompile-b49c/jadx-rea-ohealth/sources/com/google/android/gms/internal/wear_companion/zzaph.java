package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaph extends zzjjo implements zzjlh {
    private static final zzjkd zze = new zzape();
    private static final zzaph zzf;
    private static volatile zzjlo zzg;
    private zzjkc zzb = zzjjo.zzaz();

    static {
        zzaph zzaphVar = new zzaph();
        zzf = zzaphVar;
        zzjjo.zzaw(zzaph.class, zzaphVar);
    }

    private zzaph() {
    }

    public static zzapg zza() {
        return (zzapg) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzapf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaph();
            case 2:
                return new zzapg(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001,", new Object[]{"zzb"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaph.class) {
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

    public final /* synthetic */ void zzb(zzapr zzaprVar) {
        zzaprVar.getClass();
        zzjkc zzjkcVar = this.zzb;
        if (!zzjkcVar.zza()) {
            this.zzb = zzjjo.zzaA(zzjkcVar);
        }
        this.zzb.zzg(zzaprVar.zza());
    }
}
