package com.google.android.libraries.wear.companion.oauth;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzady;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzd implements zzdsr, MessageClient.OnMessageReceivedListener {
    private final Context zza;
    private final zzbkz zzb;

    public zzd(Context context, zzbkz messageClientReceiver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        this.zza = context;
        this.zzb = messageClientReceiver;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zze.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Received OAuth request", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Context context = this.zza;
        Intent intent = new Intent(context, (Class<?>) OAuthActivity.class);
        zzady zzadyVarZza = zzady.zza(messageEvent.getData());
        if (!zzadyVarZza.zzd()) {
            String str2 = zze.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("request ID missing", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
                return;
            }
            return;
        }
        if (!zzadyVarZza.zzf()) {
            String str3 = zze.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("package name missing", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
                return;
            }
            return;
        }
        if (!zzadyVarZza.zzb()) {
            String str4 = zze.zza;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it4 = StringsKt.chunked("request URL missing", 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str4, it4.next());
                }
                return;
            }
            return;
        }
        int iZze = zzadyVarZza.zze();
        String strZzc = zzadyVarZza.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getAuthRequestUrl(...)");
        String strZzg = zzadyVarZza.zzg();
        Intrinsics.checkNotNullExpressionValue(strZzg, "getAuthRequestPackageName(...)");
        String sourceNodeId = messageEvent.getSourceNodeId();
        Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
        intent.putExtra("EXTRA_AUTH_REQUEST", new zzm(iZze, strZzc, strZzg, sourceNodeId));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        this.zzb.zza("/authentication/3p_oauth", this);
    }
}
