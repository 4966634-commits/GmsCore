package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcfn implements MessageClient.OnMessageReceivedListener {
    private static final zzcfm zza = new zzcfm(null);
    private static final String[] zzd = zzbng.zza.zza("CallActionRequestLstnr", "[calling]");
    private final zzcek zzb;
    private final a zzc;

    public zzcfn(zzcek callActionManager, a settingManager) {
        Intrinsics.checkNotNullParameter(callActionManager, "callActionManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zzb = callActionManager;
        this.zzc = settingManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzcfn zzcfnVar, zzfl zzflVar, MessageEvent messageEvent, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            zzcek zzcekVar = zzcfnVar.zzb;
            String strZza = zzflVar.zza();
            zzfi zzfiVarZzb = zzflVar.zzb();
            Intrinsics.checkNotNullExpressionValue(zzfiVarZzb, "getAction(...)");
            zzcekVar.zzb(strZza, zzfiVarZzb, messageEvent.getSourceNodeId());
            return Unit.INSTANCE;
        }
        String[] strArr = zzd;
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

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(final MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String[] strArr = zzd;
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
        a aVar = this.zzc;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzcfl
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzcfn.zzb(this.zza, zzflVarZzc, messageEvent, (SettingResult) obj);
            }
        });
    }
}
