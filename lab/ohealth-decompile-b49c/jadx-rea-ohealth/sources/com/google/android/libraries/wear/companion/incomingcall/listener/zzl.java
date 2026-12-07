package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzgb;
import com.google.android.gms.internal.wear_companion.zzgc;
import com.google.android.gms.internal.wear_companion.zzgd;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Deprecated(message = "To be removed when the new API is launched")
/* loaded from: classes4.dex */
public final class zzl implements MessageClient.OnMessageReceivedListener {
    private final zzbla zza;
    private final TelephonyManager zzb;
    private final a zzc;

    public zzl(zzbla messageClient, TelephonyManager telephonyManager, a settingManager) {
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = messageClient;
        this.zzb = telephonyManager;
        this.zzc = settingManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(MessageEvent messageEvent, zzl zzlVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String str = zzm.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual("/incomingcall/incoming_call/phone_status_request", messageEvent.getPath())) {
            zzgd zzgdVarZzc = zzgd.zzc(messageEvent.getData());
            String str2 = zzm.zza;
            if (Log.isLoggable(str2, 4)) {
                int callState = zzlVar.zzb.getCallState();
                StringBuilder sb = new StringBuilder(String.valueOf(callState).length() + 29);
                sb.append("telephony manager call state ");
                sb.append(callState);
                Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str2, it3.next());
                }
            }
            zzgc zzgcVarZzb = zzgd.zzb();
            zzgcVarZzb.zzb(zzgdVarZzc.zzd() ? zzgdVarZzc.zze() : 0);
            if (Intrinsics.areEqual("LGE", Build.MANUFACTURER) && zzlVar.zzb.getCallState() == 101) {
                zzgcVarZzb.zzc(zzgb.zzb);
            } else {
                int callState2 = zzlVar.zzb.getCallState();
                if (callState2 == 0) {
                    zzgcVarZzb.zzc(zzgb.zza);
                } else if (callState2 == 1) {
                    zzgcVarZzb.zzc(zzgb.zzb);
                } else if (callState2 == 2) {
                    zzgcVarZzb.zzc(zzgb.zzc);
                }
            }
            zzbla zzblaVar = zzlVar.zza;
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            byte[] bArrZza = zzgcVarZzb.zza().zza();
            Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
            zzbla.zzb(zzblaVar, sourceNodeId, "/incomingcall/incoming_call/phone_status_result", bArrZza, null, 8, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(final MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzm.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 18);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        a aVar = this.zzc;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.incomingcall.listener.zzk
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzl.zzb(messageEvent, this, (SettingResult) obj);
            }
        });
    }
}
