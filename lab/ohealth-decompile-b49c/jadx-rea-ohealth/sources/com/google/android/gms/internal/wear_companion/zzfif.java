package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityResponse;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfif extends zzjse {
    final /* synthetic */ zzfik zza;

    public zzfif(zzfik zzfikVar) {
        this.zza = zzfikVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjsf
    public final void zza(String str) {
        zzfik zzfikVar = this.zza;
        zzfikVar.removeMessages(100);
        if (zzfikVar.zzt == zzfii.CANCELED) {
            OdsaLog.e("Response received after timeout. Ignore");
            return;
        }
        try {
            CheckEligibilityResponse checkEligibilityResponse = (CheckEligibilityResponse) new CheckEligibilityResponse().fromJson(str);
            OdsaLog.d(checkEligibilityResponse.toString());
            zzfikVar.obtainMessage(8, checkEligibilityResponse).sendToTarget();
        } catch (zzjba unused) {
            OdsaLog.e("Invalid json response received...");
            this.zza.obtainMessage(8, null).sendToTarget();
        }
    }
}
