package com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_12;

import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;

/* loaded from: classes4.dex */
final class zzb implements zzjxu {
    final /* synthetic */ SamsungOpenIdService zza;

    public zzb(SamsungOpenIdService samsungOpenIdService) {
        this.zza = samsungOpenIdService;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                SamsungOpenIdService samsungOpenIdService = this.zza;
                samsungOpenIdService.requestToken(samsungOpenIdService.extractAccessToken(((Rcc14Response) zzkacVar.zzh()).getCharacteristics()));
                return;
            }
            OdsaLog.d("SAMSUNG - OpenId AccessToken Response fail : " + zzkacVar.zzd());
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - OpenId AccessToken Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(25);
        } catch (NullPointerException unused) {
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("SAMSUNG - OpenId server connection failed");
        this.zza.authErrorHandle(zzjxrVar, this, null);
    }
}
