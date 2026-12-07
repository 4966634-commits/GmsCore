package com.google.android.gms.internal.wear_companion;

import java.io.InputStream;

/* loaded from: classes3.dex */
public abstract class zzjhd implements zzjlo {
    private static final zzjit zza;

    static {
        int i = zzjit.zzb;
        int i2 = zzjhf.zza;
        zza = zzjit.zza;
    }

    private final zzjlg zzd(zzjlg zzjlgVar) throws zzjkj {
        zzjmr zzjmrVar;
        if (zzjlgVar == null || zzjlgVar.zzaN()) {
            return zzjlgVar;
        }
        if (zzjlgVar instanceof zzjhb) {
            zzjmrVar = new zzjmr((zzjhb) zzjlgVar);
        } else {
            if (zzjlgVar instanceof zzjhc) {
                throw null;
            }
            zzjmrVar = new zzjmr(zzjlgVar);
        }
        zzjkj zzjkjVarZza = zzjmrVar.zza();
        zzjkjVarZza.zza(zzjlgVar);
        throw zzjkjVarZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlo
    public final /* synthetic */ Object zza(InputStream inputStream, zzjit zzjitVar) throws zzjkj {
        zzjib zzjibVarZzF = zzjib.zzF(inputStream, 4096);
        zzjlg zzjlgVar = (zzjlg) zzc(zzjibVarZzF, zzjitVar);
        try {
            zzjibVarZzF.zzb(0);
            zzd(zzjlgVar);
            return zzjlgVar;
        } catch (zzjkj e) {
            e.zza(zzjlgVar);
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlo
    public final /* synthetic */ Object zzb(zzjib zzjibVar, zzjit zzjitVar) throws zzjkj {
        zzjlg zzjlgVar = (zzjlg) zzc(zzjibVar, zzjitVar);
        zzd(zzjlgVar);
        return zzjlgVar;
    }
}
