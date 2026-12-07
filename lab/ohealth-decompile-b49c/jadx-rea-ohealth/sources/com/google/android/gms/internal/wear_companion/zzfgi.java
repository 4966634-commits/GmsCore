package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.auth.oauth2.model.OAuth2Result;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenResponse;

/* loaded from: classes3.dex */
final class zzfgi implements zzjxu {
    final /* synthetic */ zzfgj zza;

    public zzfgi(zzfgj zzfgjVar) {
        this.zza = zzfgjVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("Ericsson - OAuth Token Response fail : " + zzkacVar.zzd());
                this.zza.sendMessageToAuthManager(34);
                return;
            }
            OAuth2Result.OAuth2ResultBuilder oAuth2ResultBuilderBuilder = OAuth2Result.builder();
            oAuth2ResultBuilderBuilder.accessToken(((OAuthTokenResponse) zzkacVar.zzh()).getAccessToken());
            zzfgj zzfgjVar = this.zza;
            oAuth2ResultBuilderBuilder.validity(zzfgjVar.getValidTime(String.valueOf(((OAuthTokenResponse) zzkacVar.zzh()).getExpiresIn())));
            oAuth2ResultBuilderBuilder.refreshToken(((OAuthTokenResponse) zzkacVar.zzh()).getRefreshToken());
            oAuth2ResultBuilderBuilder.tokenMessage(zzfgjVar.zzm(zzfgjVar.getDeviceId()));
            zzfgjVar.sendMessageToAuthManager(33, oAuth2ResultBuilderBuilder.build());
        } catch (Exception e) {
            OdsaLog.d("Ericsson - OAuth Token Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(34);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("Ericsson OAuth server connection failed");
        this.zza.sendMessageToAuthManager(34);
    }
}
