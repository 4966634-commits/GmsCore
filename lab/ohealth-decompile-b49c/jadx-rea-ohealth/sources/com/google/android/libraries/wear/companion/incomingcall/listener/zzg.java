package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcjn;
import com.google.android.gms.internal.wear_companion.zzdrq;
import com.google.android.gms.internal.wear_companion.zzhh;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.incomingcall.service.IncomingCallService;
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
public final class zzg implements MessageClient.OnMessageReceivedListener {
    private static final zzf zza = new zzf(null);
    private static final String zzg;
    private final Context zzb;
    private final zzcjn zzc;
    private final zzdrq zzd;
    private final SmsManager zze;
    private final a zzf;

    static {
        String strZzb = zzbne.zzb("IncomingCallListener");
        zzbni.zzb(strZzb);
        zzg = strZzb;
    }

    public zzg(Context context, zzcjn serviceStarter, zzdrq telephony, SmsManager smsManager, a settingManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceStarter, "serviceStarter");
        Intrinsics.checkNotNullParameter(telephony, "telephony");
        Intrinsics.checkNotNullParameter(smsManager, "smsManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zzb = context;
        this.zzc = serviceStarter;
        this.zzd = telephony;
        this.zze = smsManager;
        this.zzf = settingManager;
    }

    private final void zzb() {
        String str = zzg;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("acceptCall", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.zzc();
    }

    private final void zzc(zzhh zzhhVar) {
        String strZzb = zzhhVar.zzb();
        if (strZzb == null || strZzb.length() == 0) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                new StringBuilder(zzhhVar.toString().length() + 36);
                zzhhVar.toString();
                Iterator<String> it = StringsKt.chunked("Didn't receive phone number in RPC: ".concat(zzhhVar.toString()), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String strZzc = zzhhVar.zzc();
        if (strZzc == null || strZzc.length() == 0) {
            String str2 = zzg;
            if (Log.isLoggable(str2, 5)) {
                new StringBuilder(zzhhVar.toString().length() + 36);
                zzhhVar.toString();
                Iterator<String> it2 = StringsKt.chunked("Didn't receive text message in RPC: ".concat(zzhhVar.toString()), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
                return;
            }
            return;
        }
        try {
            this.zze.sendTextMessage(strZzb, null, strZzc, null, null);
        } catch (Exception e) {
            String str3 = zzg;
            if (Log.isLoggable(str3, 5)) {
                new StringBuilder(e.toString().length() + 32);
                e.toString();
                Iterator<String> it3 = StringsKt.chunked("Failed to send a text message:  ".concat(e.toString()), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next());
                }
            }
        }
    }

    private final void zzd() {
        if (com.google.android.libraries.wear.companion.incomingcall.service.zzh.zza()) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Unable to end RINGING call while another call is OFFHOOK. Ignoring.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzg;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("endCall", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        this.zzd.zza();
    }

    private final void zze() {
        String str = zzg;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("silenceRinger", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.zzb();
        zzcjn zzcjnVar = this.zzc;
        Intent intent = new Intent(this.zzb, (Class<?>) IncomingCallService.class);
        intent.setAction("com.google.android.clockwork.companion.incomingcall.RINGER_SILENCED");
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zzcjnVar.zza(intent));
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Failed to start service", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next(), exc);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Unit zzf(MessageEvent messageEvent, zzg zzgVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        String path = messageEvent.getPath();
        if (path != null) {
            switch (path.hashCode()) {
                case 1694097062:
                    if (path.equals("/incomingcall/incoming_call/silence_ringer_action")) {
                        zzgVar.zze();
                        break;
                    }
                    break;
                case 1731730378:
                    if (path.equals("/incomingcall/incoming_call/answer_call_action")) {
                        zzgVar.zzb();
                        break;
                    }
                    break;
                case 1826972932:
                    if (path.equals("/incomingcall/incoming_call/quick_reply")) {
                        zzhh zzhhVarZza = zzhh.zza(messageEvent.getData());
                        Intrinsics.checkNotNullExpressionValue(zzhhVarZza, "fromByteArray(...)");
                        zzgVar.zzc(zzhhVarZza);
                        zzgVar.zzd();
                        break;
                    }
                    break;
                case 2024506923:
                    if (path.equals("/incomingcall/incoming_call/reject_call_action")) {
                        zzgVar.zzd();
                        break;
                    }
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(final MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzg;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 18);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        a aVar = this.zzf;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.incomingcall.listener.zze
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzg.zzf(messageEvent, this, (SettingResult) obj);
            }
        });
    }
}
