package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zziv extends zzjjo implements zzjlh {
    private static final zziv zzs;
    private static volatile zzjlo zzt;
    private int zzb;
    private int zze;
    private long zzf;
    private boolean zzg;
    private long zzh;
    private boolean zzj;
    private int zzl;
    private int zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzr;
    private zzjkg zzi = zzjjo.zzaF();
    private String zzk = "";
    private String zzm = "";
    private String zzq = "";

    static {
        zziv zzivVar = new zziv();
        zzs = zzivVar;
        zzjjo.zzaw(zziv.class, zzivVar);
    }

    private zziv() {
    }

    public static zziv zzl(byte[] bArr) throws zzjkj {
        return (zziv) zzjjo.zzaI(zzs, bArr);
    }

    public static zziu zzm() {
        return (zziu) zzs.zzar();
    }

    public final boolean zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzit.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziv();
            case 2:
                return new zziu(bArr);
            case 3:
                return zzjjo.zzax(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005\u001b\u0006ဇ\u0004\u0007ဈ\u0005\bင\u0006\tဈ\u0007\nင\b\u000bဇ\t\fဇ\n\rဈ\u000b\u000eဇ\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzjn.class, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
            case 4:
                return zzs;
            case 5:
                zzjlo zzjloVar = zzt;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziv.class) {
                    try {
                        zzjjjVar = zzt;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzs);
                            zzt = zzjjjVar;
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

    public final long zzb() {
        return this.zzh;
    }

    public final List zzc() {
        return this.zzi;
    }

    public final String zzd() {
        return this.zzk;
    }

    public final int zze() {
        return this.zzl;
    }

    public final String zzg() {
        return this.zzm;
    }

    public final int zzh() {
        return this.zzn;
    }

    public final boolean zzi() {
        return this.zzo;
    }

    public final boolean zzj() {
        return this.zzp;
    }

    public final boolean zzk() {
        return this.zzr;
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zzb |= 4;
        this.zzg = z;
    }

    public final /* synthetic */ void zzo(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    public final /* synthetic */ void zzp(Iterable iterable) {
        zzjkg zzjkgVar = this.zzi;
        if (!zzjkgVar.zza()) {
            this.zzi = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzi);
    }

    public final /* synthetic */ void zzq() {
        this.zzi = zzjjo.zzaF();
    }

    public final /* synthetic */ void zzr(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzk = str;
    }

    public final /* synthetic */ void zzs(int i) {
        this.zzb |= 64;
        this.zzl = i;
    }

    public final /* synthetic */ void zzt(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzm = str;
    }

    public final /* synthetic */ void zzu(int i) {
        this.zzb |= 256;
        this.zzn = i;
    }

    public final /* synthetic */ void zzv(boolean z) {
        this.zzb |= 512;
        this.zzo = false;
    }

    public final /* synthetic */ void zzw(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzq = str;
    }

    public final /* synthetic */ void zzx(boolean z) {
        this.zzb |= 4096;
        this.zzr = z;
    }
}
