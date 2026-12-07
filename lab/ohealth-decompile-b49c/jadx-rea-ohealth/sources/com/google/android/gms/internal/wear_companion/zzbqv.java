package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbqv implements MessageClient.OnMessageReceivedListener {
    public static final zzbqt zza = new zzbqt(null);
    private static final String zze;
    private final zzbkz zzb;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzc zzc;
    private final zzbmi zzd;

    static {
        String strZzb = zzbne.zzb("AccountsMessageListener");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzbqv(zzbkz messageClientReceiver, com.google.android.libraries.wear.companion.accounts.internal.zzc accountsTransferController, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(accountsTransferController, "accountsTransferController");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzb = messageClientReceiver;
        this.zzc = accountsTransferController;
        this.zzd = mainCoroutineDispatcher;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (Intrinsics.areEqual(messageEvent.getPath(), "/accounts/start_host_activity")) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd.zza()), null, null, new zzbqu(messageEvent, this, null), 3, null);
            return;
        }
        String str = zze;
        if (Log.isLoggable(str, 5)) {
            String path = messageEvent.getPath();
            StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 48);
            sb.append("Message path not recognized: ");
            sb.append(path);
            sb.append(". Skipping transfer");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
    }

    public final void zza() {
        this.zzb.zza("/accounts/start_host_activity", this);
    }
}
