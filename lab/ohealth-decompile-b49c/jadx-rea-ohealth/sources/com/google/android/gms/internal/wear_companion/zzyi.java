package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzyi extends zzjjo implements zzjlh {
    private static final zzjkd zzq = new zzye();
    private static final zzjkd zzs = new zzyf();
    private static final zzyi zzv;
    private static volatile zzjlo zzw;
    private int zzb;
    private int zze;
    private boolean zzi;
    private boolean zzj;
    private boolean zzt;
    private zzuv zzu;
    private String zzf = "";
    private zzjkg zzg = zzjjo.zzaF();
    private zzjkg zzh = zzjjo.zzaF();
    private zzjkg zzk = zzjjo.zzaF();
    private zzjkg zzl = zzjjo.zzaF();
    private zzjkg zzm = zzjjo.zzaF();
    private zzjkg zzn = zzjjo.zzaF();
    private zzjkg zzo = zzjjo.zzaF();
    private zzjkc zzp = zzjjo.zzaz();
    private zzjkc zzr = zzjjo.zzaz();

    static {
        zzyi zzyiVar = new zzyi();
        zzv = zzyiVar;
        zzjjo.zzaw(zzyi.class, zzyiVar);
    }

    private zzyi() {
    }

    public static zzyi zzA() {
        return zzv;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzyg.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzyi();
            case 2:
                return new zzyh(bArr);
            case 3:
                zzwr zzwrVar = zzwr.STATE_UNSPECIFIED;
                zzjka zzjkaVar = zzwq.zza;
                zzwu zzwuVar = zzwu.PLAYBACK_TYPE_UNSPECIFIED;
                return zzjjo.zzax(zzv, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\t\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001a\u0004\u001a\u0005ဇ\u0002\u0006ဇ\u0003\u0007\u001b\b\u001b\t\u001b\n\u001a\u000b\u001a\fࠞ\rࠞ\u000eဇ\u0004\u000fဉ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzyi.class, "zzl", zzyi.class, "zzm", zzyi.class, "zzn", "zzo", "zzp", zzjkaVar, "zzr", zzwt.zza, "zzt", "zzu"});
            case 4:
                return zzv;
            case 5:
                zzjlo zzjloVar = zzw;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzyi.class) {
                    try {
                        zzjjjVar = zzw;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzv);
                            zzw = zzjjjVar;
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

    public final int zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }

    public final int zzg() {
        return this.zzg.size();
    }

    public final List zzh() {
        return this.zzh;
    }

    public final boolean zzi() {
        return (this.zzb & 4) != 0;
    }

    public final boolean zzj() {
        return this.zzi;
    }

    public final boolean zzk() {
        return (this.zzb & 8) != 0;
    }

    public final boolean zzl() {
        return this.zzj;
    }

    public final List zzm() {
        return this.zzk;
    }

    public final List zzn() {
        return this.zzl;
    }

    public final List zzo() {
        return this.zzm;
    }

    public final List zzp() {
        return this.zzn;
    }

    public final int zzq() {
        return this.zzn.size();
    }

    public final List zzr() {
        return this.zzo;
    }

    public final List zzs() {
        return new zzjke(this.zzp, zzq);
    }

    public final int zzt() {
        return this.zzp.size();
    }

    public final List zzu() {
        return new zzjke(this.zzr, zzs);
    }

    public final int zzv() {
        return this.zzr.size();
    }

    public final boolean zzw() {
        return (this.zzb & 16) != 0;
    }

    public final boolean zzx() {
        return this.zzt;
    }

    public final boolean zzy() {
        return (this.zzb & 32) != 0;
    }

    public final zzuv zzz() {
        zzuv zzuvVar = this.zzu;
        return zzuvVar == null ? zzuv.zzh() : zzuvVar;
    }
}
