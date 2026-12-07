package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzcht extends zzjjo implements zzjlh {
    private static final zzjkd zzl = new zzchq();
    private static final zzcht zzo;
    private static volatile zzjlo zzp;
    private boolean zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzi;
    private boolean zzj;
    private long zzm;
    private long zzn;
    private zzjkg zzh = zzjjo.zzaF();
    private zzjkc zzk = zzjjo.zzaz();

    static {
        zzcht zzchtVar = new zzcht();
        zzo = zzchtVar;
        zzjjo.zzaw(zzcht.class, zzchtVar);
    }

    private zzcht() {
    }

    public static zzchs zzl() {
        return (zzchs) zzo.zzar();
    }

    public static zzcht zzm() {
        return zzo;
    }

    public final boolean zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzchr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzcht();
            case 2:
                return new zzchs(bArr);
            case 3:
                return zzjjo.zzax(zzo, "\u0004\n\u0000\u0000\u0001\n\n\u0000\u0002\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u001b\u0006\u0007\u0007\u0007\bࠬ\t\u0002\n\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzamy.class, "zzi", "zzj", "zzk", zzakr.zzc(), "zzm", "zzn"});
            case 4:
                return zzo;
            case 5:
                zzjlo zzjloVar = zzp;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzcht.class) {
                    try {
                        zzjjjVar = zzp;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzo);
                            zzp = zzjjjVar;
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

    public final boolean zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return this.zzg;
    }

    public final List zze() {
        return this.zzh;
    }

    public final boolean zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return this.zzj;
    }

    public final List zzi() {
        return new zzjke(this.zzk, zzl);
    }

    public final long zzj() {
        return this.zzm;
    }

    public final long zzk() {
        return this.zzn;
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zzb = z;
    }

    public final /* synthetic */ void zzo(boolean z) {
        this.zze = z;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzf = z;
    }

    public final /* synthetic */ void zzq(boolean z) {
        this.zzg = z;
    }

    public final /* synthetic */ void zzr(Iterable iterable) {
        zzjkg zzjkgVar = this.zzh;
        if (!zzjkgVar.zza()) {
            this.zzh = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzh);
    }

    public final /* synthetic */ void zzs(boolean z) {
        this.zzi = z;
    }

    public final /* synthetic */ void zzt(boolean z) {
        this.zzj = z;
    }

    public final /* synthetic */ void zzu(Iterable iterable) {
        zzjkc zzjkcVar = this.zzk;
        if (!zzjkcVar.zza()) {
            this.zzk = zzjjo.zzaA(zzjkcVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzk.zzg(((zzakr) it.next()).zza());
        }
    }

    public final /* synthetic */ void zzv(long j) {
        this.zzm = j;
    }

    public final /* synthetic */ void zzw(long j) {
        this.zzn = j;
    }
}
