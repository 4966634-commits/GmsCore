package com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_13;

import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
final class zza implements zzjxu {
    final /* synthetic */ SamsungOpenIdService zza;

    public zza(SamsungOpenIdService samsungOpenIdService) {
        this.zza = samsungOpenIdService;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                SamsungOpenIdService samsungOpenIdService = this.zza;
                samsungOpenIdService.sendMessageToAuthManager(24, samsungOpenIdService.extractToken(((Rcc14Response) zzkacVar.zzh()).getCharacteristics()));
            } else {
                if (zzkacVar.zzd() == 302) {
                    this.zza.handleOpenIdRedirect(zzkacVar);
                    return;
                }
                OdsaLog.d("SAMSUNG - OpenId AccessToken Response fail : " + zzkacVar.zzd());
                this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
            }
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - OpenId AccessToken Response is not correct : ".concat(String.valueOf(e.getMessage())));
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
        if (th.getCause() instanceof XmlPullParserException) {
            this.zza.sendMessageToAuthManager(25);
        } else {
            this.zza.authErrorHandle(zzjxrVar, this, null);
        }
    }
}
