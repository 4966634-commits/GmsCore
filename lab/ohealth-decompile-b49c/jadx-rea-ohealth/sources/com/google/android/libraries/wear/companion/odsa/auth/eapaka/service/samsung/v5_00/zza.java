package com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v5_00;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapRelayPacket;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes4.dex */
final class zza implements zzjxu {
    final /* synthetic */ SamsungEapAkaService zza;

    public zza(SamsungEapAkaService samsungEapAkaService) {
        this.zza = samsungEapAkaService;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                this.zza.sendMessageToAuthManager(11, ((EapRelayPacket) zzkacVar.zzh()).getEapRelayPacket());
                return;
            }
            OdsaLog.d("SAMSUNG - initialAuthN failed : " + zzkacVar.zzd());
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - initialAuthN Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(13);
        } catch (NullPointerException unused) {
            Objects.toString(zzkacVar);
            OdsaLog.e("Failed to parse EapRelayPacket via Gson : ".concat(zzkacVar.toString()));
            this.zza.authErrorHandle(zzjxrVar, this, zzkacVar);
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
