package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
final class zzffk implements zzjxu {
    final /* synthetic */ zzffl zza;

    public zzffk(zzffl zzfflVar) {
        this.zza = zzfflVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        try {
            if (zzkacVar.zzg()) {
                zzffl zzfflVar = this.zza;
                zzfflVar.sendMessageToAuthManager(42, zzfflVar.zzl(((Rcc14Response) zzkacVar.zzh()).getCharacteristics()));
                return;
            }
            OdsaLog.d("SAMSUNG - CNB Second response failed : " + zzkacVar.zzd());
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        } catch (IllegalArgumentException e) {
            OdsaLog.d("SAMSUNG - CNB Second response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.sendMessageToAuthManager(43);
        } catch (NullPointerException unused) {
            this.zza.zzm(zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("SAMSUNG - CNB server connection failed : ".concat(String.valueOf(th.getMessage())));
        if (th.getCause() instanceof XmlPullParserException) {
            this.zza.sendMessageToAuthManager(43);
        } else {
            this.zza.zzm(zzjxrVar, this, null);
        }
    }
}
