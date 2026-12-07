package com.google.android.libraries.wear.companion.calling.service;

import android.telecom.Call;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzg extends Call.Callback {
    final /* synthetic */ BridgingInCallService zza;

    public zzg(BridgingInCallService bridgingInCallService) {
        this.zza = bridgingInCallService;
    }

    @Override // android.telecom.Call.Callback
    public final void onDetailsChanged(Call call, Call.Details details) {
        Intrinsics.checkNotNullParameter(call, "call");
        String str = zzj.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("callUpdateCallback onDetailsChanged", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        BridgingInCallService bridgingInCallService = this.zza;
        zzo zzoVar = (zzo) bridgingInCallService.getZzj().get(call);
        if (zzoVar != null) {
            zzoVar.zzk(true);
            zzoVar.zzn(bridgingInCallService.zzb().zza(call));
            bridgingInCallService.zza().zzc(zzoVar);
        }
    }

    @Override // android.telecom.Call.Callback
    public final void onStateChanged(Call call, int i) {
        Intrinsics.checkNotNullParameter(call, "call");
        String str = zzj.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
            sb.append("callUpdateCallback onStateChanged: ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        BridgingInCallService bridgingInCallService = this.zza;
        zzo zzoVar = (zzo) bridgingInCallService.getZzj().get(call);
        if (zzoVar != null) {
            zzoVar.zzk(false);
            zzoVar.zzn(bridgingInCallService.zzb().zza(call));
            bridgingInCallService.zza().zzc(zzoVar);
        }
    }
}
