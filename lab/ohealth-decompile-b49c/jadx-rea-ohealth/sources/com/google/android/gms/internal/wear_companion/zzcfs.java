package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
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

/* loaded from: classes3.dex */
public final class zzcfs implements MessageClient.OnMessageReceivedListener {
    private final a zza;
    private final zzcek zzb;

    public zzcfs(a settingManager, zzcek callActionManager) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(callActionManager, "callActionManager");
        this.zza = settingManager;
        this.zzb = callActionManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(String str, zzcfs zzcfsVar, zzha zzhaVar, String str2, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            if (str.length() == 0) {
                zzcfsVar.zzb.zzc();
            } else {
                zzcfsVar.zzb.zza(str, zzhaVar, str2);
            }
            return Unit.INSTANCE;
        }
        String str3 = zzcft.zza;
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
        String str = zzcft.zza;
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
        final zzha zzhaVarZzb = zzhdVarZzd.zzb();
        Intrinsics.checkNotNullExpressionValue(zzhaVarZzb, "getReason(...)");
        final String strZzc = zzhdVarZzd.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getTextMessage(...)");
        String str2 = zzcft.zza;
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
        a aVar = this.zza;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzcfr
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzcfs.zzb(strZza, this, zzhaVarZzb, strZzc, (SettingResult) obj);
            }
        });
    }
}
