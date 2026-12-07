package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;

/* loaded from: classes3.dex */
final class zzfgw implements zzjxu {
    final /* synthetic */ zzfgx zza;

    public zzfgw(zzfgx zzfgxVar) {
        this.zza = zzfgxVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                zzfgx zzfgxVar = this.zza;
                zzfgxVar.sendMessageToAuthManager(55, zzfgxVar.zzl(((Rcc14Response) zzkacVar.zzh()).getCharacteristics()));
                return;
            }
            if (zzkacVar.zzd() != 511) {
                OdsaLog.d("SAMSUNG - SMS OTP Second response failed : " + zzkacVar.zzd());
                this.zza.zzm(zzjxrVar, this, zzkacVar);
                return;
            }
            OdsaLog.d("SAMSUNG - SMS OTP secondRequest failed : " + zzkacVar.zzd());
            zzffn.zza zzaVarZza = zzffn.zza();
            zzaVarZza.zza(zzffo.SMS_OTP_CODE_ERROR);
            this.zza.sendMessageToAuthManager(53, zzaVarZza.zze());
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - SMS OTP Second response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(56);
        } catch (NullPointerException unused) {
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("SAMSUNG - SMS OTP server connection failed");
        this.zza.zzm(zzjxrVar, this, null);
    }
}
