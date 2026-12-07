package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class zzixc extends zzjjo implements zzjlh {
    private static final zzjkd zzp = new zziwh();
    private static final zzjkd zzs = new zziwi();
    private static final zzixc zzu;
    private static volatile zzjlo zzv;
    private int zzb;
    private int zzg;
    private int zzi;
    private int zzj;
    private zzizh zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzq;
    private boolean zzt;
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private zzjkc zzo = zzjjo.zzaz();
    private zzjkc zzr = zzjjo.zzaz();

    static {
        zzixc zzixcVar = new zzixc();
        zzu = zzixcVar;
        zzjjo.zzaw(zzixc.class, zzixcVar);
    }

    private zzixc() {
    }

    public static zziwj zza() {
        return (zziwj) zzu.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzixc();
            case 2:
                return new zziwj(bArr);
            case 3:
                int i2 = zziwv.zza;
                zzjka zzjkaVar = zziwu.zza;
                zzixb zzixbVar = zzixb.UNSPECIFIED_STYLE;
                zzjka zzjkaVar2 = zzixa.zza;
                int i3 = zziwp.zza;
                zzjka zzjkaVar3 = zziwo.zza;
                zziwm zziwmVar = zziwm.ALERT_UNSPECIFIED;
                zzjka zzjkaVar4 = zziwl.zza;
                int i4 = zziwy.zza;
                zzjka zzjkaVar5 = zziwx.zza;
                zziws zziwsVar = zziws.UNSPECIFIED_CHANGED;
                return zzjjo.zzax(zzu, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဉ\u0006\bဇ\u0007\tဇ\b\nဇ\t\u000bࠬ\f᠌\n\rࠬ\u000eဇ\u000b", new Object[]{"zzb", "zze", "zzf", "zzg", zzjkaVar, "zzh", "zzi", zzjkaVar2, "zzj", zzjkaVar3, "zzk", "zzl", "zzm", "zzn", "zzo", zzjkaVar4, "zzq", zzjkaVar5, "zzr", zziwr.zza, "zzt"});
            case 4:
                return zzu;
            case 5:
                zzjlo zzjloVar = zzv;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzixc.class) {
                    try {
                        zzjjjVar = zzv;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzu);
                            zzv = zzjjjVar;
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

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(zzixb zzixbVar) {
        this.zzi = zzixbVar.zza();
        this.zzb |= 16;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb |= 256;
        this.zzm = z;
    }

    public final /* synthetic */ void zzg(boolean z) {
        this.zzb |= 512;
        this.zzn = z;
    }

    public final /* synthetic */ void zzh(Iterable iterable) {
        zzjkc zzjkcVar = this.zzo;
        if (!zzjkcVar.zza()) {
            this.zzo = zzjjo.zzaA(zzjkcVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzo.zzg(((zziwm) it.next()).zza());
        }
    }

    public final /* synthetic */ void zzi(Iterable iterable) {
        zzjkc zzjkcVar = this.zzr;
        if (!zzjkcVar.zza()) {
            this.zzr = zzjjo.zzaA(zzjkcVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzr.zzg(((zziws) it.next()).zza());
        }
    }

    public final /* synthetic */ void zzj(boolean z) {
        this.zzb |= 2048;
        this.zzt = z;
    }

    public final /* synthetic */ void zzl(int i) {
        this.zzg = zziwv.zza(i);
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzm(int i) {
        this.zzq = zziwy.zza(i);
        this.zzb |= 1024;
    }
}
