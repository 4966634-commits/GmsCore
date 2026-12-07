package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzddt extends zzjjo implements zzjlh {
    private static final zzddt zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private String zze = "";
    private zzddq zzf;
    private zzddn zzg;
    private zzdec zzh;

    static {
        zzddt zzddtVar = new zzddt();
        zzi = zzddtVar;
        zzjjo.zzaw(zzddt.class, zzddtVar);
    }

    private zzddt() {
    }

    public static zzdds zza() {
        return (zzdds) zzi.zzar();
    }

    public static zzddt zzb() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzddr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzddt();
            case 2:
                return new zzdds(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzddt.class) {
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzd(zzddq zzddqVar) {
        zzddqVar.getClass();
        this.zzf = zzddqVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zze(zzddn zzddnVar) {
        zzddnVar.getClass();
        this.zzg = zzddnVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzg(zzdec zzdecVar) {
        zzdecVar.getClass();
        this.zzh = zzdecVar;
        this.zzb |= 8;
    }
}
