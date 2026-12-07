package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbng;
import com.google.android.gms.internal.wear_companion.zzcjn;
import com.google.android.gms.internal.wear_companion.zzdrq;
import com.google.android.gms.internal.wear_companion.zzfi;
import com.google.android.gms.internal.wear_companion.zzfl;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.incomingcall.service.IncomingCallService;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzd implements MessageClient.OnMessageReceivedListener {
    private static final zzb zza = new zzb(null);
    private static final String[] zzf = zzbng.zza.zza("CallActionRequestLstnr", "[incomingcall]");
    private final Context zzb;
    private final zzdrq zzc;
    private final zzcjn zzd;
    private final a zze;

    public zzd(Context context, zzdrq telephony, zzcjn serviceStarter, a settingManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(telephony, "telephony");
        Intrinsics.checkNotNullParameter(serviceStarter, "serviceStarter");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zzb = context;
        this.zzc = telephony;
        this.zzd = serviceStarter;
        this.zze = settingManager;
    }

    private final void zzb() {
        String[] strArr = zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("acceptCall", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzc.zzc();
    }

    private final void zzc() {
        String[] strArr = zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("silenceRinger", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzc.zzb();
        zzcjn zzcjnVar = this.zzd;
        Intent intent = new Intent(this.zzb, (Class<?>) IncomingCallService.class);
        intent.setAction("com.google.android.clockwork.companion.incomingcall.RINGER_SILENCED");
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zzcjnVar.zza(intent));
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("Failed to start service", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr[0], sb2.toString(), exc);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzd(zzfl zzflVar, zzd zzdVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String[] strArr = zzf;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("SETTING_CALL_SYNC disabled", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return Unit.INSTANCE;
        }
        int i = zzc.zza[zzflVar.zzb().ordinal()];
        if (i == 1) {
            zzdVar.zzb();
        } else if (i != 2) {
            String[] strArr2 = zzf;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str3 : StringsKt.chunked("action not supported: ".concat(String.valueOf(zzflVar.zzb().name())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr2[0], sb2.toString());
                }
            }
        } else {
            zzdVar.zzc();
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String[] strArr = zzf;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(messageEvent).length() + 48);
            Objects.toString(messageEvent);
            for (String str2 : StringsKt.chunked("onMessageReceived() called with: messageEvent = ".concat(String.valueOf(messageEvent)), length)) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        final zzfl zzflVarZzc = zzfl.zzc(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzflVarZzc, "parseFrom(...)");
        if (Log.isLoggable(strArr[0], 4)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            zzfi zzfiVarZzb = zzflVarZzc.zzb();
            String strZza = zzflVarZzc.zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(zzfiVarZzb).length() + 38 + String.valueOf(strZza).length() + 1);
            sb2.append("onMessageReceived(action = ");
            sb2.append(zzfiVarZzb);
            sb2.append(", callId = ");
            sb2.append(strZza);
            sb2.append(")");
            for (String str4 : StringsKt.chunked(sb2.toString(), length2)) {
                String str5 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.i(strArr[0], sb3.toString());
            }
        }
        a aVar = this.zze;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.incomingcall.listener.zza
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzd.zzd(zzflVarZzc, this, (SettingResult) obj);
            }
        });
    }
}
