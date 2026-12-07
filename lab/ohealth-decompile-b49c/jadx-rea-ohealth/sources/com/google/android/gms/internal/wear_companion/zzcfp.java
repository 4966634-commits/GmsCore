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
public final class zzcfp implements MessageClient.OnMessageReceivedListener {
    private final zzcec zza;
    private final a zzb;

    public zzcfp(zzcec callClient, a settingManager) {
        Intrinsics.checkNotNullParameter(callClient, "callClient");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = callClient;
        this.zzb = settingManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzgr zzgrVar, zzcfp zzcfpVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String str = zzcfq.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (zzgrVar.zzb().length() == 1) {
            zzcec zzcecVar = zzcfpVar.zza;
            String strZza = zzgrVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCallId(...)");
            zzcecVar.zzf(strZza, zzgrVar.zzb().charAt(0));
            return Unit.INSTANCE;
        }
        String str2 = zzcfq.zza;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it3 = StringsKt.chunked("DTMF codes must be one character", 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.w(str2, it3.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzcfq.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 48);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived() called with: messageEvent = ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzgr zzgrVarZzc = zzgr.zzc(messageEvent.getData());
        Intrinsics.checkNotNullExpressionValue(zzgrVarZzc, "parseFrom(...)");
        String str2 = zzcfq.zza;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zzgrVarZzc).length() + 51);
            sb.append("onMessageReceived() called with: callId = {");
            sb.append(zzgrVarZzc);
            sb.append(".callId}");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        a aVar = this.zzb;
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzcfo
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzcfp.zzb(zzgrVarZzc, this, (SettingResult) obj);
            }
        });
    }
}
