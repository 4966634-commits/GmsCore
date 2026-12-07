package com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_12;

import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzc implements zzjxu {
    final /* synthetic */ SamsungOpenIdService zza;

    public zzc(SamsungOpenIdService samsungOpenIdService) {
        this.zza = samsungOpenIdService;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                SamsungOpenIdService samsungOpenIdService = this.zza;
                String strExtractToken = samsungOpenIdService.extractToken(((Rcc14Response) zzkacVar.zzh()).getCharacteristics());
                if (!TextUtils.isEmpty(strExtractToken)) {
                    samsungOpenIdService.sendMessageToAuthManager(24, strExtractToken);
                    return;
                } else {
                    OdsaLog.d("SAMSUNG - OpenId successful but token is empty");
                    samsungOpenIdService.sendMessageToAuthManager(25);
                    return;
                }
            }
            if (zzkacVar.zzd() == 302) {
                this.zza.handleOpenIdRedirect(zzkacVar);
                return;
            }
            OdsaLog.d("SAMSUNG - OpenId Token Response fail : " + zzkacVar.zzd());
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - OpenId Token Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(25);
        } catch (NullPointerException unused) {
            Objects.toString(zzkacVar);
            OdsaLog.e("Failed to parse Rcc14Response via Gson : ".concat(zzkacVar.toString()));
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("SAMSUNG - OpenId server connection failed");
        this.zza.authErrorHandle(zzjxrVar, this, null);
    }
}
