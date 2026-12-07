package com.google.android.libraries.wear.companion.calling.service;

import android.telecom.Call;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzf extends Call.Callback {
    final /* synthetic */ BridgingInCallService zza;

    public zzf(BridgingInCallService bridgingInCallService) {
        this.zza = bridgingInCallService;
    }

    @Override // android.telecom.Call.Callback
    public final void onStateChanged(Call call, int i) {
        String str = zzj.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
            sb.append("callSuppressCallback onStateChanged: ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (call != null) {
            BridgingInCallService bridgingInCallService = this.zza;
            zzk zzkVarZza = bridgingInCallService.zzb().zza(call);
            if (bridgingInCallService.zzl(zzkVarZza)) {
                return;
            }
            zzkVarZza.zzd(this);
            bridgingInCallService.onCallAdded(call);
        }
    }
}
