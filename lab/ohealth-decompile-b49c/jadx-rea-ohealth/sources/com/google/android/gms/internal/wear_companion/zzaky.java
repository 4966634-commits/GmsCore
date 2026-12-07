package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaky extends zzjjo implements zzjlh {
    private static final zzjkd zzg = new zzakf();
    private static final zzjkd zzl = new zzakg();
    private static final zzaky zzn;
    private static volatile zzjlo zzo;
    private int zzb;
    private int zze;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzm;
    private zzjkc zzf = zzjjo.zzaz();
    private zzjkc zzk = zzjjo.zzaz();

    static {
        zzaky zzakyVar = new zzaky();
        zzn = zzakyVar;
        zzjjo.zzaw(zzaky.class, zzakyVar);
    }

    private zzaky() {
    }

    public static zzaky zzb() {
        return zzn;
    }

    public final List zza() {
        return new zzjke(this.zzk, zzl);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzakh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaky();
            case 2:
                return new zzaki(bArr);
            case 3:
                int i2 = zzakx.zza;
                zzjka zzjkaVar = zzakw.zza;
                zzakl zzaklVar = zzakl.CAPABILITY_UNKNOWN;
                zzjka zzjkaVar2 = zzakk.zza;
                int i3 = zzako.zza;
                zzjka zzjkaVar3 = zzakn.zza;
                zzakr zzakrVar = zzakr.SETUP_CAPABILITY_UNKNOWN;
                zzjka zzjkaVar4 = zzakq.zza;
                int i4 = zzaku.zza;
                return zzjjo.zzax(zzn, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ࠞ\u0003᠌\u0001\u0004င\u0002\u0005င\u0003\u0006ࠬ\u0007᠌\u0004", new Object[]{"zzb", "zze", zzjkaVar, "zzf", zzjkaVar2, "zzh", zzjkaVar3, "zzi", "zzj", "zzk", zzjkaVar4, "zzm", zzakt.zza});
            case 4:
                return zzn;
            case 5:
                zzjlo zzjloVar = zzo;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaky.class) {
                    try {
                        zzjjjVar = zzo;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzn);
                            zzo = zzjjjVar;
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

    public final int zzd() {
        int iZzc = zzakx.zzc(this.zze);
        return iZzc == 0 ? zzakx.zza : iZzc;
    }

    public final int zze() {
        int iZzc = zzaku.zzc(this.zzm);
        return iZzc == 0 ? zzaku.zza : iZzc;
    }
}
