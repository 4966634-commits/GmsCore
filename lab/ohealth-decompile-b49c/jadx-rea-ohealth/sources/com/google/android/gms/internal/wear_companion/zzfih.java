package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.ManageSubscriptionResponse;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfih extends zzjse {
    final /* synthetic */ zzfik zza;

    public zzfih(zzfik zzfikVar) {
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
            ManageSubscriptionResponse manageSubscriptionResponse = (ManageSubscriptionResponse) new ManageSubscriptionResponse().fromJson(str);
            OdsaLog.d(manageSubscriptionResponse.toString());
            zzfikVar.obtainMessage(12, manageSubscriptionResponse).sendToTarget();
        } catch (zzjba unused) {
            OdsaLog.e("Invalid json response received...");
            this.zza.obtainMessage(12, null).sendToTarget();
        }
    }
}
