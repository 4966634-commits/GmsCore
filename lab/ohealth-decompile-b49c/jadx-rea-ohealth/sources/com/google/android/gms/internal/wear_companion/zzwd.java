package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzwd extends zzjjo implements zzjlh {
    private static final zzwd zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private zzys zzf;
    private zzwi zzh;
    private zzjla zzg = zzjla.zza();
    private String zze = "";
    private String zzi = "";

    static {
        zzwd zzwdVar = new zzwd();
        zzj = zzwdVar;
        zzjjo.zzaw(zzwd.class, zzwdVar);
    }

    private zzwd() {
    }

    public static zzwb zzc() {
        return (zzwb) zzj.zzar();
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzwa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzwd();
            case 2:
                return new zzwb(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u00032\u0004ဉ\u0002\u0005ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", zzwc.zza, "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzwd.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final Map zzb() {
        return Collections.unmodifiableMap(this.zzg);
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zze(zzys zzysVar) {
        zzysVar.getClass();
        this.zzf = zzysVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ Map zzg() {
        if (!this.zzg.zze()) {
            this.zzg = this.zzg.zzc();
        }
        return this.zzg;
    }

    public final /* synthetic */ void zzh(zzwi zzwiVar) {
        zzwiVar.getClass();
        this.zzh = zzwiVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzi(String str) {
        this.zzb |= 8;
        this.zzi = str;
    }
}
