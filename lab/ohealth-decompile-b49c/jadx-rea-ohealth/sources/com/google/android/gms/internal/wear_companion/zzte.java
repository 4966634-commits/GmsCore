package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public final class zzte extends zzjjo implements zzjlh {
    private static final zzte zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzte zzteVar = new zzte();
        zzf = zzteVar;
        zzjjo.zzaw(zzte.class, zzteVar);
    }

    private zzte() {
    }

    public static zztc zzs() {
        return (zztc) zzf.zzar();
    }

    public static zzte zzt() {
        return zzf;
    }

    public final /* synthetic */ void zzA(float f) {
        this.zzb = 7;
        this.zze = Float.valueOf(f);
    }

    public final /* synthetic */ void zzB(double d) {
        this.zzb = 8;
        this.zze = Double.valueOf(d);
    }

    public final /* synthetic */ void zzC(zzvh zzvhVar) {
        zzvhVar.getClass();
        this.zze = zzvhVar;
        this.zzb = 9;
    }

    public final /* synthetic */ void zzD(zzta zztaVar) {
        zztaVar.getClass();
        this.zze = zztaVar;
        this.zzb = 10;
    }

    public final /* synthetic */ void zzE(zzzj zzzjVar) {
        zzzjVar.getClass();
        this.zze = zzzjVar;
        this.zzb = 11;
    }

    public final /* synthetic */ void zzF(zzth zzthVar) {
        zzthVar.getClass();
        this.zze = zzthVar;
        this.zzb = 12;
    }

    public final /* synthetic */ void zzG(zzun zzunVar) {
        zzunVar.getClass();
        this.zze = zzunVar;
        this.zzb = 13;
    }

    public final /* synthetic */ void zzH(zzun zzunVar) {
        zzunVar.getClass();
        this.zze = zzunVar;
        this.zzb = 14;
    }

    public final /* synthetic */ void zzI(zzvd zzvdVar) {
        zzvdVar.getClass();
        this.zze = zzvdVar;
        this.zzb = 15;
    }

    public final /* synthetic */ void zzJ(zzuh zzuhVar) {
        zzuhVar.getClass();
        this.zze = zzuhVar;
        this.zzb = 16;
    }

    public final /* synthetic */ void zzK(zzue zzueVar) {
        zzueVar.getClass();
        this.zze = zzueVar;
        this.zzb = 17;
    }

    public final int zzM() {
        int i = this.zzb;
        int i2 = zztd.zza;
        switch (i) {
            case 0:
                return zztd.zzr;
            case 1:
                return zztd.zza;
            case 2:
                return zztd.zzb;
            case 3:
                return zztd.zzc;
            case 4:
                return zztd.zzd;
            case 5:
                return zztd.zze;
            case 6:
                return zztd.zzf;
            case 7:
                return zztd.zzg;
            case 8:
                return zztd.zzh;
            case 9:
                return zztd.zzi;
            case 10:
                return zztd.zzj;
            case 11:
                return zztd.zzk;
            case 12:
                return zztd.zzl;
            case 13:
                return zztd.zzm;
            case 14:
                return zztd.zzn;
            case 15:
                return zztd.zzo;
            case 16:
                return zztd.zzp;
            case 17:
                return zztd.zzq;
            default:
                return 0;
        }
    }

    public final boolean zza() {
        if (this.zzb == 1) {
            return ((Boolean) this.zze).booleanValue();
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zztb.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzte();
            case 2:
                return new zztc(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0011\u0001\u0000\u0001\u0011\u0011\u0000\u0000\u0000\u0001:\u0000\u0002;\u0000\u00037\u0000\u00047\u0000\u00057\u0000\u00065\u0000\u00074\u0000\b3\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000", new Object[]{"zze", "zzb", zzvh.class, zzta.class, zzzj.class, zzth.class, zzun.class, zzun.class, zzvd.class, zzuh.class, zzue.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzte.class) {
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

    public final String zzb() {
        return this.zzb == 2 ? (String) this.zze : "";
    }

    public final int zzc() {
        if (this.zzb == 3) {
            return ((Integer) this.zze).intValue();
        }
        return 0;
    }

    public final int zzd() {
        if (this.zzb == 4) {
            return ((Integer) this.zze).intValue();
        }
        return 0;
    }

    public final int zze() {
        if (this.zzb == 5) {
            return ((Integer) this.zze).intValue();
        }
        return 0;
    }

    public final long zzg() {
        if (this.zzb == 6) {
            return ((Long) this.zze).longValue();
        }
        return 0L;
    }

    public final float zzh() {
        if (this.zzb == 7) {
            return ((Float) this.zze).floatValue();
        }
        return 0.0f;
    }

    public final double zzi() {
        return this.zzb == 8 ? ((Double) this.zze).doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    public final zzvh zzj() {
        return this.zzb == 9 ? (zzvh) this.zze : zzvh.zzc();
    }

    public final zzta zzk() {
        return this.zzb == 10 ? (zzta) this.zze : zzta.zzc();
    }

    public final zzzj zzl() {
        return this.zzb == 11 ? (zzzj) this.zze : zzzj.zzc();
    }

    public final zzth zzm() {
        return this.zzb == 12 ? (zzth) this.zze : zzth.zzc();
    }

    public final zzun zzn() {
        return this.zzb == 13 ? (zzun) this.zze : zzun.zzc();
    }

    public final zzun zzo() {
        return this.zzb == 14 ? (zzun) this.zze : zzun.zzc();
    }

    public final zzvd zzp() {
        return this.zzb == 15 ? (zzvd) this.zze : zzvd.zzc();
    }

    public final zzuh zzq() {
        return this.zzb == 16 ? (zzuh) this.zze : zzuh.zzc();
    }

    public final zzue zzr() {
        return this.zzb == 17 ? (zzue) this.zze : zzue.zzc();
    }

    public final /* synthetic */ void zzu(boolean z) {
        this.zzb = 1;
        this.zze = Boolean.valueOf(z);
    }

    public final /* synthetic */ void zzv(String str) {
        str.getClass();
        this.zzb = 2;
        this.zze = str;
    }

    public final /* synthetic */ void zzw(int i) {
        this.zzb = 3;
        this.zze = Integer.valueOf(i);
    }

    public final /* synthetic */ void zzx(int i) {
        this.zzb = 4;
        this.zze = Integer.valueOf(i);
    }

    public final /* synthetic */ void zzy(int i) {
        this.zzb = 5;
        this.zze = Integer.valueOf(i);
    }

    public final /* synthetic */ void zzz(long j) {
        this.zzb = 6;
        this.zze = Long.valueOf(j);
    }
}
