package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationResponse;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfig extends zzjse {
    final /* synthetic */ zzfik zza;

    public zzfig(zzfik zzfikVar) {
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
            AcquireConfigurationResponse acquireConfigurationResponse = (AcquireConfigurationResponse) new AcquireConfigurationResponse().fromJson(str);
            OdsaLog.d(acquireConfigurationResponse.toString());
            zzfikVar.obtainMessage(10, acquireConfigurationResponse).sendToTarget();
        } catch (zzjba unused) {
            OdsaLog.e("Invalid json response received...");
            this.zza.obtainMessage(10, null).sendToTarget();
        }
    }
}
