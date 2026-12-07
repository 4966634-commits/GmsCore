package com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v5_00;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzfgc;
import com.google.android.gms.internal.wear_companion.zzjal;
import com.google.android.gms.internal.wear_companion.zzjba;
import com.google.android.gms.internal.wear_companion.zzjgu;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapRelayPacket;
import java.io.IOException;
import okhttp3.ResponseBody;
import org.json.JSONException;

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
            String strString = ((ResponseBody) zzkacVar.zzh()).string();
            if (zzkacVar.zzc().body().get$contentType().subtype().contains("xml")) {
                EapAkaResult eapAkaResultZza = new zzfgc().zza(strString);
                if (eapAkaResultZza == null) {
                    OdsaLog.d("eapPayloadAuthN : Xml parsing error. FAIL_EAP_AKA");
                    this.zza.sendMessageToAuthManager(13);
                    return;
                } else if (eapAkaResultZza.hasToken()) {
                    this.zza.sendMessageToAuthManager(14, eapAkaResultZza);
                    return;
                } else {
                    OdsaLog.d("eapPayloadAuthN Response is not correct : xml has no token");
                    this.zza.sendMessageToAuthManager(13);
                    return;
                }
            }
            EapRelayPacket eapRelayPacket = (EapRelayPacket) new zzjal().zzi(strString, zzjgu.zzd(EapRelayPacket.class));
            if (eapRelayPacket != null && !TextUtils.isEmpty(eapRelayPacket.getEapRelayPacket())) {
                OdsaLog.d("eapPayloadAuthN received JSON. check eap-relay-packet : " + eapRelayPacket.getEapRelayPacket());
                this.zza.sendMessageToAuthManager(11, eapRelayPacket.getEapRelayPacket());
                return;
            }
            OdsaLog.d("SAMSUNG - eapPayloadAuthN Response Content Type is not correct : " + zzkacVar.zzc().body().get$contentType().subtype());
            this.zza.sendMessageToAuthManager(13);
        } catch (zzjba e) {
            OdsaLog.d("SAMSUNG - eapPayloadAuthN Response is not correct : JsonSyntaxException : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(13);
        } catch (IOException e2) {
            OdsaLog.d("SAMSUNG - eapPayloadAuthN Response is not correct : IOException : ".concat(String.valueOf(e2.getMessage())));
            this.zza.sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("SAMSUNG - EapAka server connection failed. error : ".concat(String.valueOf(th.getMessage())));
        if (th.getCause() instanceof JSONException) {
            this.zza.sendMessageToAuthManager(13);
        } else {
            this.zza.authErrorHandle(zzjxrVar, this, null);
        }
    }
}
