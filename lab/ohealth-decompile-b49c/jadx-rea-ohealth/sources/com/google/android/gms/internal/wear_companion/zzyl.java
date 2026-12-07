package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzyl extends zzjjo implements zzyp {
    private static final zzyl zzC;
    private static volatile zzjlo zzD;
    private boolean zzA;
    private zzuy zzB;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private zzvr zzq;
    private zzxc zzr;
    private zztt zzs;
    private zzwx zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private boolean zzy;
    private zzxy zzz;

    static {
        zzyl zzylVar = new zzyl();
        zzC = zzylVar;
        zzjjo.zzaw(zzyl.class, zzylVar);
    }

    private zzyl() {
    }

    public static zzyk zzB() {
        return (zzyk) zzC.zzar();
    }

    public static zzyl zzC() {
        return zzC;
    }

    public final boolean zzA() {
        return this.zzA;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final boolean zzD() {
        return (this.zzb & 2097152) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final zzxy zzE() {
        zzxy zzxyVar = this.zzz;
        return zzxyVar == null ? zzxy.zze() : zzxyVar;
    }

    public final /* synthetic */ void zzF(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }

    public final /* synthetic */ void zzG(boolean z) {
        this.zzb |= 2;
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final boolean zzH() {
        return (this.zzb & 8388608) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final zzuy zzI() {
        zzuy zzuyVar = this.zzB;
        return zzuyVar == null ? zzuy.zze() : zzuyVar;
    }

    public final /* synthetic */ void zzJ(boolean z) {
        this.zzb |= 4;
        this.zzg = true;
    }

    public final /* synthetic */ void zzK(boolean z) {
        this.zzb |= 8;
        this.zzh = true;
    }

    public final /* synthetic */ void zzL(boolean z) {
        this.zzb |= 16;
        this.zzi = true;
    }

    public final /* synthetic */ void zzM(boolean z) {
        this.zzb |= 32;
        this.zzj = true;
    }

    public final /* synthetic */ void zzN(boolean z) {
        this.zzb |= 64;
        this.zzk = true;
    }

    public final /* synthetic */ void zzO(boolean z) {
        this.zzb |= 128;
        this.zzl = true;
    }

    public final /* synthetic */ void zzP(boolean z) {
        this.zzb |= 256;
        this.zzm = true;
    }

    public final /* synthetic */ void zzQ(boolean z) {
        this.zzb |= 512;
        this.zzn = true;
    }

    public final /* synthetic */ void zzR(boolean z) {
        this.zzb |= 1024;
        this.zzo = true;
    }

    public final /* synthetic */ void zzS(boolean z) {
        this.zzb |= 2048;
        this.zzp = true;
    }

    public final /* synthetic */ void zzT(zzvr zzvrVar) {
        zzvrVar.getClass();
        this.zzq = zzvrVar;
        this.zzb |= 4096;
    }

    public final /* synthetic */ void zzU(zzxc zzxcVar) {
        zzxcVar.getClass();
        this.zzr = zzxcVar;
        this.zzb |= 8192;
    }

    public final /* synthetic */ void zzV(zztt zzttVar) {
        zzttVar.getClass();
        this.zzs = zzttVar;
        this.zzb |= 16384;
    }

    public final /* synthetic */ void zzW(zzwx zzwxVar) {
        zzwxVar.getClass();
        this.zzt = zzwxVar;
        this.zzb |= 32768;
    }

    public final /* synthetic */ void zzX(boolean z) {
        this.zzb |= 65536;
        this.zzu = true;
    }

    public final /* synthetic */ void zzY(boolean z) {
        this.zzb |= 131072;
        this.zzv = true;
    }

    public final /* synthetic */ void zzZ(boolean z) {
        this.zzb |= 262144;
        this.zzw = true;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzyj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzyl();
            case 2:
                return new zzyk(bArr);
            case 3:
                return zzjjo.zzax(zzC, "\u0001\u0018\u0000\u0001\u0001\u0018\u0018\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nဇ\t\u000bဇ\n\fဇ\u000b\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဇ\u0010\u0012ဇ\u0011\u0013ဇ\u0012\u0014ဇ\u0013\u0015ဇ\u0014\u0016ဉ\u0015\u0017ဇ\u0016\u0018ဉ\u0017", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
            case 4:
                return zzC;
            case 5:
                zzjlo zzjloVar = zzD;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzyl.class) {
                    try {
                        zzjjjVar = zzD;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzC);
                            zzD = zzjjjVar;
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

    public final /* synthetic */ void zzaa(boolean z) {
        this.zzb |= 524288;
        this.zzx = true;
    }

    public final /* synthetic */ void zzab(boolean z) {
        this.zzb |= 1048576;
        this.zzy = true;
    }

    public final /* synthetic */ void zzac(zzxy zzxyVar) {
        zzxyVar.getClass();
        this.zzz = zzxyVar;
        this.zzb |= 2097152;
    }

    public final /* synthetic */ void zzad(boolean z) {
        this.zzb |= 4194304;
        this.zzA = true;
    }

    public final /* synthetic */ void zzae(zzuy zzuyVar) {
        zzuyVar.getClass();
        this.zzB = zzuyVar;
        this.zzb |= 8388608;
    }

    public final boolean zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return this.zzh;
    }

    public final boolean zze() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return this.zzl;
    }

    public final boolean zzj() {
        return this.zzm;
    }

    public final boolean zzk() {
        return this.zzn;
    }

    public final boolean zzl() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final boolean zzm() {
        return (this.zzb & 4096) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final zzvr zzn() {
        zzvr zzvrVar = this.zzq;
        return zzvrVar == null ? zzvr.zzl() : zzvrVar;
    }

    public final boolean zzo() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final boolean zzp() {
        return (this.zzb & 8192) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final zzxc zzq() {
        zzxc zzxcVar = this.zzr;
        return zzxcVar == null ? zzxc.zzg() : zzxcVar;
    }

    public final boolean zzr() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final boolean zzs() {
        return (this.zzb & 16384) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final zztt zzt() {
        zztt zzttVar = this.zzs;
        return zzttVar == null ? zztt.zzg() : zzttVar;
    }

    public final boolean zzu() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final boolean zzv() {
        return (this.zzb & 32768) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzyp
    public final zzwx zzw() {
        zzwx zzwxVar = this.zzt;
        return zzwxVar == null ? zzwx.zzm() : zzwxVar;
    }

    public final boolean zzx() {
        return this.zzw;
    }

    public final boolean zzy() {
        return this.zzx;
    }

    public final boolean zzz() {
        return this.zzy;
    }
}
