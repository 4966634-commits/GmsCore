package com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
final class zzb implements zzjxu {
    final /* synthetic */ SamsungEapAkaService zza;

    public zzb(SamsungEapAkaService samsungEapAkaService) {
        this.zza = samsungEapAkaService;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("SAMSUNG - eapPayloadAuthN failed : " + zzkacVar.zzd());
                this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
                return;
            }
            SamsungEapAkaService samsungEapAkaService = this.zza;
            EapAkaResult eapAkaResultExtractAuthResult = samsungEapAkaService.extractAuthResult(((Rcc14Response) zzkacVar.zzh()).getCharacteristics());
            if (eapAkaResultExtractAuthResult.hasAkaChallenge()) {
                samsungEapAkaService.sendMessageToAuthManager(11, eapAkaResultExtractAuthResult.getAkaChallenge());
            } else {
                samsungEapAkaService.sendMessageToAuthManager(14, eapAkaResultExtractAuthResult);
            }
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - eapPayloadAuthN Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(13);
        } catch (NullPointerException unused) {
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("SAMSUNG - EapAka server connection failed. error : ".concat(String.valueOf(th.getMessage())));
        if (th.getCause() instanceof XmlPullParserException) {
            this.zza.sendMessageToAuthManager(13);
        } else {
            this.zza.authErrorHandle(zzjxrVar, this, null);
        }
    }
}
