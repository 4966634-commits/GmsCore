package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.telephony.SmsManager;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdrq;
import com.google.android.gms.internal.wear_companion.zzha;
import com.google.android.gms.internal.wear_companion.zzhd;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzi implements MessageClient.OnMessageReceivedListener {
    private final zzdrq zza;
    private final SmsManager zzb;
    private final a zzc;

    public zzi(zzdrq telephony, SmsManager smsManager, a settingManager) {
        Intrinsics.checkNotNullParameter(telephony, "telephony");
        Intrinsics.checkNotNullParameter(smsManager, "smsManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = telephony;
        this.zzb = smsManager;
        this.zzc = settingManager;
    }

    private final void zzb() {
        if (com.google.android.libraries.wear.companion.incomingcall.service.zzh.zza()) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Unable to end RINGING call while another call is OFFHOOK. Ignoring.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzj.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("endCall", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        this.zza.zza();
    }

    private final void zzc(String str, String str2) {
        String str3 = zzj.zza;
        if (Log.isLoggable(str3, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31 + String.valueOf(str2).length());
            sb.append("sendText: phoneNumber: ");
            sb.append(str);
            sb.append(", text: ");
            sb.append(str2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.i(str3, it.next());
            }
        }
        if (str == null || str.length() == 0) {
            String str4 = zzj.zza;
            if (Log.isLoggable(str4, 5)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 57 + String.valueOf(str2).length());
                sb2.append("Didn't receive phone number in RPC, phoneNumber: ");
                sb2.append(str);
                sb2.append(", text: ");
                sb2.append(str2);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str4, it2.next());
                }
                return;
            }
            return;
        }
        if (str2 != null && str2.length() != 0) {
            try {
                this.zzb.sendTextMessage(str, null, str2, null, null);
                return;
            } catch (Exception e) {
                String str5 = zzj.zza;
                if (Log.isLoggable(str5, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("Failed to send a text message", 4064 - str5.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str5, it3.next(), e);
                    }
                    return;
                }
                return;
            }
        }
        String str6 = zzj.zza;
        if (Log.isLoggable(str6, 5)) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 57 + String.valueOf(str2).length());
            sb3.append("Didn't receive text message in RPC, phoneNumber: ");
            sb3.append(str);
            sb3.append(", text: ");
            sb3.append(str2);
            Iterator<String> it4 = StringsKt.chunked(sb3.toString(), 4064 - str6.length()).iterator();
            while (it4.hasNext()) {
                Log.w(str6, it4.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzd(zzi zziVar, String str, String str2, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            zziVar.zzb();
            if (str.length() > 0) {
                zziVar.zzc(str2, str);
            }
            return Unit.INSTANCE;
        }
        String str3 = zzj.zza;
        if (Log.isLoggable(str3, 5)) {
            Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str3, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzj.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 48);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived() called with: messageEvent = ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzhd zzhdVarZzd = zzhd.zzd(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzhdVarZzd, "parseFrom(...)");
        final String strZza = zzhdVarZzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCallId(...)");
        zzha zzhaVarZzb = zzhdVarZzd.zzb();
        Intrinsics.checkNotNullExpressionValue(zzhaVarZzb, "getReason(...)");
        final String strZzc = zzhdVarZzd.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getTextMessage(...)");
        String str2 = zzj.zza;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 49 + String.valueOf(zzhaVarZzb).length() + 15 + String.valueOf(strZzc).length());
            sb.append("onMessageReceived() called with: callId:");
            sb.append(strZza);
            sb.append(", reason:");
            sb.append(zzhaVarZzb);
            sb.append(", textMessage: ");
            sb.append(strZzc);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        a aVar = this.zzc;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.incomingcall.listener.zzh
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzi.zzd(this.zza, strZzc, strZza, (SettingResult) obj);
            }
        });
    }
}
