package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcga implements MessageClient.OnMessageReceivedListener {
    private final AtomicReference zza = new AtomicReference("");

    private final void zzb(String str) {
        String str2 = zzcgb.zza;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            Object obj = this.zza.get();
            new StringBuilder(String.valueOf(obj).length() + 20);
            Objects.toString(obj);
            Iterator<String> it = StringsKt.chunked("updating number to: ".concat(String.valueOf(obj)), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        this.zza.set(str);
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzcgb.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 48);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived() called with: messageEvent = ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzgg zzggVarZzb = zzgg.zzb(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzggVarZzb, "parseFrom(...)");
        String strZza = zzggVarZzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getNumber(...)");
        String str2 = zzcgb.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("onMessageReceived() called with: number = ".concat(String.valueOf(strZza)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzb(strZza);
    }

    public final String zza() {
        Object obj = this.zza.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }
}
