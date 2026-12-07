package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzfqx implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ zzfrd zza;
    final /* synthetic */ ProducerScope zzb;

    public zzfqx(zzfrd zzfrdVar, ProducerScope producerScope) {
        this.zza = zzfrdVar;
        this.zzb = producerScope;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        zzfrd zzfrdVar = this.zza;
        String[] strArr = zzfrdVar.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(messageEvent).length() + 17);
            Objects.toString(messageEvent);
            for (String str : StringsKt.chunked("received message ".concat(String.valueOf(messageEvent)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (Intrinsics.areEqual(messageEvent.getPath(), zzagy.zzb.zza())) {
            ChannelsKt.trySendBlocking(this.zzb, zzahg.zzb(messageEvent.getData()).zza());
            return;
        }
        String[] strArr2 = zzfrdVar.zzq;
        if (Log.isLoggable(strArr2[0], 6)) {
            for (String str3 : StringsKt.chunked("Unknown message event path: ".concat(String.valueOf(messageEvent.getPath())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.e(strArr2[0], sb2.toString());
            }
        }
    }
}
