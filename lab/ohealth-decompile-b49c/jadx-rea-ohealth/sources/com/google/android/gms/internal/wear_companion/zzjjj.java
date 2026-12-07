package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class zzjjj extends zzjhd {
    private final zzjjo zza;

    public zzjjj(zzjjo zzjjoVar) {
        this.zza = zzjjoVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlo
    public final /* synthetic */ Object zzc(zzjib zzjibVar, zzjit zzjitVar) throws zzjkj {
        int i = zzjjo.zzd;
        zzjjo zzjjoVarZzao = this.zza.zzao();
        try {
            zzjlz zzjlzVarZzb = zzjlr.zza().zzb(zzjjoVarZzao.getClass());
            zzjlzVarZzb.zzg(zzjjoVarZzao, zzjid.zza(zzjibVar), zzjitVar);
            zzjlzVarZzb.zzk(zzjjoVarZzao);
            return zzjjoVarZzao;
        } catch (zzjkj e) {
            e = e;
            if (e.zzc()) {
                e = new zzjkj(e);
            }
            e.zza(zzjjoVarZzao);
            throw e;
        } catch (zzjmr e2) {
            zzjkj zzjkjVarZza = e2.zza();
            zzjkjVarZza.zza(zzjjoVarZzao);
            throw zzjkjVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzjkj) {
                throw ((zzjkj) e3.getCause());
            }
            zzjkj zzjkjVar = new zzjkj(e3);
            zzjkjVar.zza(zzjjoVarZzao);
            throw zzjkjVar;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzjkj) {
                throw ((zzjkj) e4.getCause());
            }
            throw e4;
        }
    }
}
