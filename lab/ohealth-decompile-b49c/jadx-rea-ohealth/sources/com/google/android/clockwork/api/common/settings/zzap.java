package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjka;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzap extends zzjjo implements zzjlh {
    private static final zzap zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private String zze = "";
    private int zzf;
    private int zzg;

    static {
        zzap zzapVar = new zzap();
        zzh = zzapVar;
        zzjjo.zzaw(zzap.class, zzapVar);
    }

    private zzap() {
    }

    public static zzal zzd() {
        return (zzal) zzh.zzar();
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzag.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzap();
            case 2:
                return new zzal(bArr);
            case 3:
                zzao zzaoVar = zzao.TYPE_UNKNOWN;
                zzjka zzjkaVar = zzan.zza;
                zzak zzakVar = zzak.BLOCKING_STATUS_UNKNOWN;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", "zzf", zzjkaVar, "zzg", zzaj.zza});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzap.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    public final zzao zzb() {
        zzao zzaoVarZzb = zzao.zzb(this.zzf);
        return zzaoVarZzb == null ? zzao.TYPE_UNKNOWN : zzaoVarZzb;
    }

    public final zzak zzc() {
        zzak zzakVarZzb = zzak.zzb(this.zzg);
        return zzakVarZzb == null ? zzak.BLOCKING_STATUS_UNKNOWN : zzakVarZzb;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzg(zzao zzaoVar) {
        this.zzf = zzaoVar.zza();
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzh(zzak zzakVar) {
        this.zzg = zzakVar.zza();
        this.zzb |= 4;
    }
}
