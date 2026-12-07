package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Deprecated(message = "Use CallDialRequestListener with the new API")
/* loaded from: classes3.dex */
public final class zzfny implements MessageClient.OnMessageReceivedListener {
    private final Context zza;
    private final a zzb;

    public zzfny(Context context, a settingManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = context;
        this.zzb = settingManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(MessageEvent messageEvent, zzfny zzfnyVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String str = zzfnz.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        zzgu zzguVarZza = zzgu.zza(messageEvent.getData());
        if (zzguVarZza.zzb() == 3) {
            Intent flags = new Intent("android.intent.action.CALL").setData(Uri.fromParts("tel", zzguVarZza.zzc(), null)).setFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(flags, "setFlags(...)");
            zzfnyVar.zza.startActivity(flags);
        } else {
            String str2 = zzfnz.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Unable to start activity with data from watch message", 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str2, it3.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    @TargetApi(23)
    public final void onMessageReceived(final MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (this.zza.checkSelfPermission("android.permission.CALL_PHONE") == 0) {
            a aVar = this.zzb;
            SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
            Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
            aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfnx
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzfny.zzb(messageEvent, this, (SettingResult) obj);
                }
            });
            return;
        }
        String str = zzfnz.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Need CALL_PHONE permission to make calls.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
    }
}
