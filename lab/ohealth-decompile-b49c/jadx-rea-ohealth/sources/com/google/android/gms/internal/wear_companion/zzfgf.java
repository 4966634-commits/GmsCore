package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthResponse;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
final class zzfgf implements zzjxu {
    final /* synthetic */ zzfgg zza;

    public zzfgf(zzfgg zzfggVar) {
        this.zza = zzfggVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg() && ((IpAuthResponse) ((List) zzkacVar.zzh()).get(0)).getResponseCode() == 1000) {
                zzfgg zzfggVar = this.zza;
                zzfggVar.sendMessageToAuthManager(61, zzfggVar.zzj((IpAuthResponse) ((List) zzkacVar.zzh()).get(0), zzfggVar.getDeviceId()));
                return;
            }
            OdsaLog.d("Ericsson - IP Auth Response is not successful : " + ((IpAuthResponse) ((List) zzkacVar.zzh()).get(0)).getResponseCode());
            this.zza.zzk(zzjxrVar, this, zzkacVar);
        } catch (Exception e) {
            OdsaLog.d("Ericsson - IP Auth Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(62);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("Ericsson IP Auth server connection failed");
        if (th.getCause() instanceof XmlPullParserException) {
            this.zza.sendMessageToAuthManager(62);
        } else {
            this.zza.zzk(zzjxrVar, this, null);
        }
    }
}
