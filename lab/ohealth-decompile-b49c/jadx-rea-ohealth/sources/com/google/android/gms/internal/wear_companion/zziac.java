package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zziac implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ String zza;
    final /* synthetic */ zziaq zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zziac(String str, zziaq zziaqVar, CancellableContinuation cancellableContinuation) {
        this.zza = str;
        this.zzb = zziaqVar;
        this.zzc = cancellableContinuation;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zziar.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 25);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("message client received: ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzbcr zzbcrVar = zzawf.zzg;
        if (Intrinsics.areEqual(zzbcrVar.zza(), messageEvent.getPath())) {
            String str2 = this.zza;
            if (Intrinsics.areEqual(str2, messageEvent.getSourceNodeId())) {
                String str3 = zziar.zza;
                if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("favorites_operation_response received: peerId=".concat(String.valueOf(str2)), 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str3, it2.next());
                    }
                }
                zzbkz zzbkzVar = this.zzb.zzg;
                String strZza = zzbcrVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                zzbkzVar.zzb(strZza, this);
                this.zzc.resumeWith(Result.m4889constructorimpl(messageEvent.getData()));
            }
        }
    }
}
