package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzir;
import com.google.android.gms.internal.wear_companion.zzis;
import com.google.android.gms.internal.wear_companion.zziy;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzcx implements MessageClient.OnMessageReceivedListener {
    private final zzbkz zza;
    private final zzcxc zzb;
    private final CoroutineDispatcher zzc;

    public zzcx(zzbkz messageClientReceiver, zzcxc contactsSyncer, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(contactsSyncer, "contactsSyncer");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zza = messageClientReceiver;
        this.zzb = contactsSyncer;
        this.zzc = backgroundDispatcher;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!Intrinsics.areEqual(messageEvent.getPath(), zziy.zza.zza())) {
            String str = zzcy.zza;
            if (Log.isLoggable(str, 5)) {
                String path = messageEvent.getPath();
                StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 45);
                sb.append("Message path not recognized: ");
                sb.append(path);
                sb.append(". Skipping event");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        zzis zzisVarZzc = zzis.zzc(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzisVarZzc, "parseFrom(...)");
        String str2 = zzcy.zza;
        if (Log.isLoggable(str2, 4)) {
            String path2 = messageEvent.getPath();
            zzir zzirVarZza = zzisVarZzc.zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(path2).length() + 47 + String.valueOf(zzirVarZza).length());
            sb2.append("Message received from path: ");
            sb2.append(path2);
            sb2.append(" and request type: ");
            sb2.append(zzirVarZza);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzcw(zzisVarZzc, this, null), 3, null);
    }

    public final void zza() {
        String strZza = zziy.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zza.zza(strZza, this);
    }

    public final void zzb() {
        String strZza = zziy.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zza.zzb(strZza, this);
    }
}
