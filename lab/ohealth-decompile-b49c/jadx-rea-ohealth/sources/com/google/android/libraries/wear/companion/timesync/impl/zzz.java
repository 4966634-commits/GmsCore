package com.google.android.libraries.wear.companion.timesync.impl;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.zzbz;
import com.google.android.clockwork.api.common.settings.zzcl;
import com.google.android.clockwork.api.common.settings.zzcm;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzhwi;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzz implements MessageClient.OnMessageReceivedListener {
    private final zzbkz zza;
    private final zzhwi zzb;
    private final zzb zzc;
    private final zzag zzd;
    private final zzdrl zze;

    public zzz(zzbkz messageClientReceiver, zzhwi timeSyncMessageClient, zzag timeZoneMessageClient, zzb timeRequestTimeoutJobsHandler, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(timeSyncMessageClient, "timeSyncMessageClient");
        Intrinsics.checkNotNullParameter(timeZoneMessageClient, "timeZoneMessageClient");
        Intrinsics.checkNotNullParameter(timeRequestTimeoutJobsHandler, "timeRequestTimeoutJobsHandler");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = messageClientReceiver;
        this.zzb = timeSyncMessageClient;
        this.zzd = timeZoneMessageClient;
        this.zzc = timeRequestTimeoutJobsHandler;
        this.zze = featureFlags;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        zzcm zzcmVarZzc = zzcm.zzc(messageEvent.getData());
        String sourceNodeId = messageEvent.getSourceNodeId();
        if (zzcmVarZzc.zze() == zzbz.zzb) {
            String str = zzaa.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(messageEvent).length() + 41 + String.valueOf(sourceNodeId).length());
                sb.append("got time sync update RPC with data ");
                sb.append(messageEvent);
                sb.append(" from ");
                sb.append(sourceNodeId);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            String str2 = zzaa.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(sourceNodeId).length() + 35);
                sb2.append("canceling timeout job for node id ");
                sb2.append(sourceNodeId);
                sb2.append(".");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            zzb zzbVar = this.zzc;
            Intrinsics.checkNotNull(sourceNodeId);
            zzbVar.zza(sourceNodeId);
            zzhwi zzhwiVar = this.zzb;
            Intrinsics.checkNotNull(sourceNodeId);
            zzcl zzclVarZzd = zzcmVarZzc.zzd();
            Intrinsics.checkNotNullExpressionValue(zzclVarZzd, "toBuilder(...)");
            zzhwiVar.zza(sourceNodeId, zzclVarZzd);
            this.zzd.zza(sourceNodeId);
        }
    }

    public final void zza() {
        String str = zzaa.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("initialize", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zza.zza("/settings/rpc", this);
    }
}
