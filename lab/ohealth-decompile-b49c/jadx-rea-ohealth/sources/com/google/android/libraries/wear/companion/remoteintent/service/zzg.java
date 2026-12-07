package com.google.android.libraries.wear.companion.remoteintent.service;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzagg;
import com.google.android.gms.internal.wear_companion.zzbmb;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes4.dex */
public final class zzg implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ String zza;
    final /* synthetic */ OpenRemoteIntentService zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zzg(String str, OpenRemoteIntentService openRemoteIntentService, CancellableContinuation cancellableContinuation) {
        this.zza = str;
        this.zzb = openRemoteIntentService;
        this.zzc = cancellableContinuation;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = this.zza;
        if (Intrinsics.areEqual(str, messageEvent.getSourceNodeId())) {
            this.zzb.zza().zzb("/remote_intent/result", this);
            zzagg zzaggVarZzc = zzagg.zzc(messageEvent.getData());
            String str2 = OpenRemoteIntentService.zzg;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
                sb.append("RemoteIntent sent to ");
                sb.append(str);
                sb.append(" successfully");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzbmb.zzc(this.zzc, Boolean.valueOf(zzaggVarZzc.zzd().zzb()));
        }
    }
}
