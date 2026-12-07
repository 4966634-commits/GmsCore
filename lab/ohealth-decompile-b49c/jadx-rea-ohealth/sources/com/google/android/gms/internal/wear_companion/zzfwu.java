package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfwu implements MessageClient.OnMessageReceivedListener {
    public static final zzfws zza = new zzfws(null);
    private final Context zzb;
    private final zzfwx zzc;
    private final zzbla zzd;
    private final zzbmi zze;

    public zzfwu(Context context, zzfwx smsSender, zzbla messageClientSender, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smsSender, "smsSender");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzb = context;
        this.zzc = smsSender;
        this.zzd = messageClientSender;
        this.zze = mainCoroutineDispatcher;
    }

    private final void zzd(String str, String str2, Intent intent) {
        String str3 = zzfwv.zza;
        if (Log.isLoggable(str3, 4)) {
            new StringBuilder(intent.toString().length() + 13);
            intent.toString();
            Iterator<String> it = StringsKt.chunked("Sending SMS: ".concat(intent.toString()), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.i(str3, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.zza()), null, null, new zzfwt(this, intent.getData(), intent.getStringExtra("sms_body"), str, str2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(String str, String str2, int i, boolean z) {
        String str3 = zzfwv.zza;
        if (Log.isLoggable(str3, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29 + String.valueOf(z).length());
            sb.append("Send result to ");
            sb.append(str);
            sb.append(", successful: ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.d(str3, it.next());
            }
        }
        zzaeh zzaehVarZzb = zzaei.zzb();
        zzaehVarZzb.zzb(str2);
        zzaef zzaefVarZza = zzaeg.zza();
        zzaefVarZza.zzb(z);
        zzaefVarZza.zzc(i);
        zzaehVarZzb.zzc(zzaefVarZza.zza());
        zzaei zzaeiVarZza = zzaehVarZzb.zza();
        zzbla zzblaVar = this.zzd;
        byte[] bArrZza = zzaeiVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, str, "/le_remote_actions/result", bArrZza, null, 8, null);
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!Intrinsics.areEqual(messageEvent.getPath(), "/le_remote_actions/rpc")) {
            String str = zzfwv.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Unknown message event path: ".concat(String.valueOf(messageEvent.getPath())), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
                return;
            }
            return;
        }
        zzagc zzagcVarZzc = zzagc.zzc(messageEvent.getData());
        String sourceNodeId = messageEvent.getSourceNodeId();
        Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
        String strZzl = zzagcVarZzc.zzl();
        Intrinsics.checkNotNullExpressionValue(strZzl, "getInvocationId(...)");
        zzfxw zzfxwVar = zzfxw.zza;
        Intrinsics.checkNotNull(zzagcVarZzc);
        zza(sourceNodeId, strZzl, zzfxwVar.zza(zzagcVarZzc));
    }

    @VisibleForTesting
    public final void zza(String sourceNodeId, String invocationId, Intent intent) {
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        Intrinsics.checkNotNullParameter(invocationId, "invocationId");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.addFlags(268435456);
        if (Intrinsics.areEqual("com.google.android.wearable.action.SEND_SMS", intent.getAction())) {
            zzd(sourceNodeId, invocationId, intent);
            return;
        }
        Context context = this.zzb;
        if (context.getPackageManager().queryIntentActivities(intent, 0).isEmpty()) {
            String str = zzfwv.zza;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(intent.toString().length() + 24);
                intent.toString();
                Iterator<String> it = StringsKt.chunked("No Activity for intent: ".concat(intent.toString()), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            zze(sourceNodeId, invocationId, -1, false);
            return;
        }
        String str2 = zzfwv.zza;
        if (Log.isLoggable(str2, 4)) {
            new StringBuilder(intent.toString().length() + 31);
            intent.toString();
            Iterator<String> it2 = StringsKt.chunked("Starting Activity with intent: ".concat(intent.toString()), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzcos.zza.zza(context, zzfwv.zza);
        context.startActivity(intent);
        zze(sourceNodeId, invocationId, 0, true);
    }
}
