package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldResponse;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
final class zzffw implements zzjxu {
    final /* synthetic */ zzffx zza;

    public zzffw(zzffx zzffxVar) {
        this.zza = zzffxVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg() && ((EapPayldResponse) ((List) zzkacVar.zzh()).get(0)).getResponseCode() == 1000) {
                zzffx zzffxVar = this.zza;
                String strZzn = zzffxVar.zzn((EapPayldResponse) ((List) zzkacVar.zzh()).get(0), zzffxVar.mTelephonyManagerWrapper.zzh(), zzffxVar.getDeviceId());
                EapAkaResult eapAkaResult = new EapAkaResult();
                eapAkaResult.setAccessToken(strZzn);
                zzffxVar.sendMessageToAuthManager(14, eapAkaResult);
                return;
            }
            if (((EapPayldResponse) ((List) zzkacVar.zzh()).get(0)).getResponseCode() == 1003) {
                this.zza.sendMessageToAuthManager(11, ((EapPayldResponse) ((List) zzkacVar.zzh()).get(0)).getAkaChallenge());
            } else {
                OdsaLog.d("Ericsson - eapPayloadAuthN failed");
                this.zza.zzo(zzjxrVar, this, zzkacVar);
            }
        } catch (Exception e) {
            OdsaLog.d("Ericsson - EapPayldResponse is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("Eirccson EapAka server connection failed. error : ".concat(String.valueOf(th.getMessage())));
        if (th.getCause() instanceof XmlPullParserException) {
            this.zza.sendMessageToAuthManager(13);
        } else {
            this.zza.zzo(zzjxrVar, this, null);
        }
    }
}
