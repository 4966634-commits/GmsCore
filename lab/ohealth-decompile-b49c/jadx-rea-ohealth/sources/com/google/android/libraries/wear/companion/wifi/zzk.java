package com.google.android.libraries.wear.companion.wifi;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbax;
import com.google.android.gms.internal.wear_companion.zzbbo;
import com.google.android.gms.internal.wear_companion.zzbbq;
import com.google.android.gms.internal.wear_companion.zzbbr;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzk implements zzdsr, MessageClient.OnMessageReceivedListener {
    private final Context zza;
    private final zzbkz zzb;
    private boolean zzc;

    public zzk(Context context, zzbkz messageClientReceiver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        this.zza = context;
        this.zzb = messageClientReceiver;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        zzq zzqVar;
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Received message with path ".concat(String.valueOf(messageEvent.getPath())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Context context = this.zza;
        Intent intent = new Intent(context, (Class<?>) WifiEntryActivity.class);
        intent.setFlags(268435456);
        String path = messageEvent.getPath();
        if (Intrinsics.areEqual(path, "/wifi/wifi_manual_entry")) {
            this.zzc = true;
            zzbbo zzbboVarZza = zzbbo.zza(messageEvent.getData());
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            String strZzb = zzbboVarZza.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getSsid(...)");
            zzbax zzbaxVarZzd = zzbboVarZza.zzd();
            Intrinsics.checkNotNullExpressionValue(zzbaxVarZzd, "getSecurityType(...)");
            zzqVar = new zzq(sourceNodeId, strZzb, zzbaxVarZzd, zzbboVarZza.zzc(), false);
        } else {
            zzqVar = null;
            if (Intrinsics.areEqual(path, "/wifi/wifi_report_setting_result")) {
                zzbbr zzbbrVarZza = zzbbr.zza(messageEvent.getData());
                if (zzbbrVarZza.zzd() == zzbbq.zzc && this.zzc) {
                    this.zzc = false;
                    String sourceNodeId2 = messageEvent.getSourceNodeId();
                    Intrinsics.checkNotNullExpressionValue(sourceNodeId2, "getSourceNodeId(...)");
                    String strZzb2 = zzbbrVarZza.zzb();
                    Intrinsics.checkNotNullExpressionValue(strZzb2, "getSsid(...)");
                    zzbax zzbaxVarZzc = zzbbrVarZza.zzc();
                    Intrinsics.checkNotNullExpressionValue(zzbaxVarZzc, "getSecurityType(...)");
                    zzqVar = new zzq(sourceNodeId2, strZzb2, zzbaxVarZzc, false, true);
                } else if (!this.zzc) {
                    String str2 = zzl.zza;
                    if (Log.isLoggable(str2, 5)) {
                        Iterator<String> it2 = StringsKt.chunked("Received unexpected WIFI_ENTRY_RESULT message", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str2, it2.next());
                        }
                    }
                }
            } else {
                String str3 = zzl.zza;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("Received message on unsupported path", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str3, it3.next());
                    }
                }
            }
        }
        if (zzqVar != null) {
            intent.putExtra("WIFI_ENTRY_REQUEST", zzqVar);
            context.startActivity(intent);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Registering wifi entry message listener", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzb.zza("/wifi", this);
    }
}
