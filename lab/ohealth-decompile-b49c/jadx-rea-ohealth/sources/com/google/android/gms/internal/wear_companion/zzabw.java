package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.C;

/* loaded from: classes3.dex */
public final class zzabw extends zzjjo implements zzjlh {
    private static final zzabw zzI;
    private static volatile zzjlo zzJ;
    private long zzA;
    private long zzB;
    private int zzC;
    private long zzD;
    private int zzE;
    private zzjhx zzF;
    private String zzG;
    private boolean zzH;
    private int zzb;
    private boolean zzf;
    private float zzg;
    private boolean zzh;
    private boolean zzi;
    private int zzn;
    private boolean zzo;
    private boolean zzq;
    private long zzt;
    private long zzu;
    private long zzv;
    private float zzx;
    private boolean zzy;
    private zzjhx zzz;
    private String zze = "";
    private String zzj = "";
    private String zzk = "";
    private zzjkg zzl = zzjjo.zzaF();
    private String zzm = "";
    private zzjkg zzp = zzjjo.zzaF();
    private String zzr = "";
    private String zzs = "";
    private String zzw = "";

    static {
        zzabw zzabwVar = new zzabw();
        zzI = zzabwVar;
        zzjjo.zzaw(zzabw.class, zzabwVar);
    }

    private zzabw() {
        zzjhx zzjhxVar = zzjhx.zzb;
        this.zzz = zzjhxVar;
        this.zzF = zzjhxVar;
        this.zzG = "";
    }

    public static zzabv zzb() {
        return (zzabv) zzI.zzar();
    }

    public final /* synthetic */ void zzA(int i) {
        this.zzb |= 4194304;
        this.zzC = i;
    }

    public final /* synthetic */ void zzB(long j) {
        this.zzb |= 8388608;
        this.zzD = j;
    }

    public final /* synthetic */ void zzC(int i) {
        this.zzb |= 16777216;
        this.zzE = i;
    }

    public final /* synthetic */ void zzD(zzjhx zzjhxVar) {
        zzjhxVar.getClass();
        this.zzb |= 33554432;
        this.zzF = zzjhxVar;
    }

    public final /* synthetic */ void zzE(String str) {
        this.zzb |= 67108864;
        this.zzG = str;
    }

    public final /* synthetic */ void zzF(boolean z) {
        this.zzb |= C.BUFFER_FLAG_FIRST_SAMPLE;
        this.zzH = z;
    }

    public final zzjhx zza() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzabu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzabw();
            case 2:
                return new zzabv(bArr);
            case 3:
                return zzjjo.zzax(zzI, "\u0001\u001e\u0000\u0001\u0001\u001e\u001e\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ခ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\b\u001b\tဈ\u0007\nင\b\u000bဇ\t\f\u001b\rဇ\n\u000eဈ\u000b\u000fဈ\f\u0010ဂ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ခ\u0011\u0015ဇ\u0012\u0016ဂ\u0014\u0017ဂ\u0015\u0018ည\u0013\u0019င\u0016\u001aဂ\u0017\u001bင\u0018\u001cည\u0019\u001dဈ\u001a\u001eဇ\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzabq.class, "zzm", "zzn", "zzo", "zzp", zzabt.class, "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzA", "zzB", "zzz", "zzC", "zzD", "zzE", "zzF", "zzG", "zzH"});
            case 4:
                return zzI;
            case 5:
                zzjlo zzjloVar = zzJ;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzabw.class) {
                    try {
                        zzjjjVar = zzJ;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzI);
                            zzJ = zzjjjVar;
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

    public final /* synthetic */ void zze(float f) {
        this.zzb |= 4;
        this.zzg = f;
    }

    public final /* synthetic */ void zzg(boolean z) {
        this.zzb |= 8;
        this.zzh = z;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 16;
        this.zzi = z;
    }

    public final /* synthetic */ void zzi(String str) {
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzj(String str) {
        str.getClass();
        this.zzb |= 64;
        this.zzk = str;
    }

    public final /* synthetic */ void zzk(Iterable iterable) {
        zzjkg zzjkgVar = this.zzl;
        if (!zzjkgVar.zza()) {
            this.zzl = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzl);
    }

    public final /* synthetic */ void zzl(String str) {
        this.zzb |= 128;
        this.zzm = str;
    }

    public final /* synthetic */ void zzm(int i) {
        this.zzb |= 256;
        this.zzn = i;
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zzb |= 512;
        this.zzo = z;
    }

    public final /* synthetic */ void zzo(Iterable iterable) {
        zzjkg zzjkgVar = this.zzp;
        if (!zzjkgVar.zza()) {
            this.zzp = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzp);
    }

    public final /* synthetic */ void zzp(String str) {
        this.zzb |= 2048;
        this.zzr = str;
    }

    public final /* synthetic */ void zzq(String str) {
        this.zzb |= 4096;
        this.zzs = str;
    }

    public final /* synthetic */ void zzr(long j) {
        this.zzb |= 8192;
        this.zzt = j;
    }

    public final /* synthetic */ void zzs(long j) {
        this.zzb |= 16384;
        this.zzu = j;
    }

    public final /* synthetic */ void zzt(long j) {
        this.zzb |= 32768;
        this.zzv = j;
    }

    public final /* synthetic */ void zzu(String str) {
        this.zzb |= 65536;
        this.zzw = str;
    }

    public final /* synthetic */ void zzv(float f) {
        this.zzb |= 131072;
        this.zzx = f;
    }

    public final /* synthetic */ void zzw(boolean z) {
        this.zzb |= 262144;
        this.zzy = z;
    }

    public final /* synthetic */ void zzx(zzjhx zzjhxVar) {
        this.zzb |= 524288;
        this.zzz = zzjhxVar;
    }

    public final /* synthetic */ void zzy(long j) {
        this.zzb |= 1048576;
        this.zzA = j;
    }

    public final /* synthetic */ void zzz(long j) {
        this.zzb |= 2097152;
        this.zzB = j;
    }
}
