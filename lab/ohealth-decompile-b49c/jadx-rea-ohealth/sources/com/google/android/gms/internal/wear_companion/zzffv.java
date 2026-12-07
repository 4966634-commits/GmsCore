package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialResponse;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
final class zzffv implements zzjxu {
    final /* synthetic */ zzffx zza;

    public zzffv(zzffx zzffxVar) {
        this.zza = zzffxVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) throws Exception {
        try {
            if (zzkacVar.zzg() && ((List) zzkacVar.zzh()).size() > 0) {
                InitialResponse initialResponse = (InitialResponse) ((List) zzkacVar.zzh()).get(0);
                if (initialResponse.getResponseCode() == 1003) {
                    zzffx zzffxVar = this.zza;
                    if (zzffxVar.zzm().equals(zzffp.OAUTH2) && initialResponse.getAppMetaData() != null) {
                        String str = new String(zzfkj.zzc(initialResponse.getAppMetaData()));
                        OdsaLog.s("appMetaData : " + str);
                        zzfit.zzr(str);
                        throw new Exception("NextAuthFlow is OAUTH2");
                    }
                    zzffxVar.sendMessageToAuthManager(11, initialResponse.getAkaChallenge());
                    return;
                }
            }
            OdsaLog.d("Ericsson - initialAuthN failed");
            this.zza.zzo(zzjxrVar, this, zzkacVar);
        } catch (Exception e) {
            OdsaLog.d("Ericsson - InitialResponse is not correct : ".concat(String.valueOf(e.getMessage())));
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
