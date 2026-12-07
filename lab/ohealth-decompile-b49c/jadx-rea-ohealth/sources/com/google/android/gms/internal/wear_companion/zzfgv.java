package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
final class zzfgv implements zzjxu {
    final /* synthetic */ zzfgx zza;

    public zzfgv(zzfgx zzfgxVar) {
        this.zza = zzfgxVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                OdsaLog.d("SAMSUNG - SMS OTP Initial Request success");
                zzffn.zza zzaVarZza = zzffn.zza();
                zzaVarZza.zza(zzffo.SMS_OTP_CODE_REQUIRED);
                this.zza.sendMessageToAuthManager(53, zzaVarZza.zze());
                return;
            }
            if (zzkacVar.zzd() == 403) {
                zzffn.zza zzaVarZza2 = zzffn.zza();
                zzaVarZza2.zza(zzffo.SMS_OTP_MSISDN_ERROR);
                this.zza.sendMessageToAuthManager(51, zzaVarZza2.zze());
                return;
            }
            OdsaLog.d("SAMSUNG - SMS OTP Initial response failed : " + zzkacVar.zzd());
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        } catch (NullPointerException e) {
            OdsaLog.d("SAMSUNG - SMS OTP Initial response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("SAMSUNG - SMS OTP server connection failed");
        if (th.getCause() instanceof XmlPullParserException) {
            this.zza.sendMessageToAuthManager(56);
        } else {
            this.zza.zzm(zzjxrVar, this, null);
        }
    }
}
