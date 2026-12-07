package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaff extends zzjjo implements zzjlh {
    private static final zzaff zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private boolean zzf;
    private int zzg;
    private String zze = "";
    private String zzh = "";

    static {
        zzaff zzaffVar = new zzaff();
        zzi = zzaffVar;
        zzjjo.zzaw(zzaff.class, zzaffVar);
    }

    private zzaff() {
    }

    public static zzafe zza() {
        return (zzafe) zzi.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzafd.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaff();
            case 2:
                return new zzafe(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ለ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ለ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaff.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzc(boolean z) {
        this.zzb |= 2;
        this.zzf = z;
    }

    public final /* synthetic */ void zzd(zzaew zzaewVar) {
        this.zzg = zzaewVar.zza();
        this.zzb |= 4;
    }

    public final /* synthetic */ void zze(String str) {
        this.zzb |= 8;
        this.zzh = str;
    }
}
