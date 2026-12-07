package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzfyd implements MessageClient.OnMessageReceivedListener {
    private static final zzfxz zza = new zzfxz(null);
    private static final String zzf;
    private final Context zzb;
    private final zzbla zzc;
    private final CompletableJob zzd;
    private final CoroutineScope zze;

    static {
        String strZzb = zzbne.zzb("RmIntentMsgListener");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzfyd(Context context, zzbla messageClientSender, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzb = context;
        this.zzc = messageClientSender;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzd = completableJobJob$default;
        this.zze = CoroutineScopeKt.CoroutineScope(mainDispatcher.plus(completableJobJob$default));
    }

    private final void zze(String str, zzagc zzagcVar) {
        String str2 = zzf;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("handleRemoteIntentUri", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        JobKt__JobKt.cancelChildren$default((Job) this.zzd, (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzfyc(zzagcVar, this, str, null), 3, null);
    }

    private final boolean zzf(zzagc zzagcVar) {
        zzagh zzaghVarZzp = zzagcVar.zzp();
        if (zzaghVarZzp != null) {
            int i = zzfya.zza[zzaghVarZzp.ordinal()];
            if (i == 1) {
                return zzg(zzfxw.zza.zza(zzagcVar), zzagcVar.zzo(), false);
            }
            if (i == 2) {
                Intent intentZza = zzfxw.zza.zza(zzagcVar);
                String str = zzf;
                if (Log.isLoggable(str, 3)) {
                    new StringBuilder(intentZza.toString().length() + 15);
                    intentZza.toString();
                    Iterator<String> it = StringsKt.chunked("sendBroadcast: ".concat(intentZza.toString()), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                this.zzb.sendBroadcast(intentZza);
                return true;
            }
            if (i == 3) {
                Intent intentZza2 = zzfxw.zza.zza(zzagcVar);
                String str2 = zzf;
                if (Log.isLoggable(str2, 3)) {
                    new StringBuilder(intentZza2.toString().length() + 14);
                    intentZza2.toString();
                    Iterator<String> it2 = StringsKt.chunked("startService: ".concat(intentZza2.toString()), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str2, it2.next());
                    }
                }
                try {
                    this.zzb.startService(intentZza2);
                    return true;
                } catch (IllegalStateException e) {
                    String str3 = zzf;
                    if (Log.isLoggable(str3, 6)) {
                        new StringBuilder(intentZza2.toString().length() + 40);
                        intentZza2.toString();
                        Iterator<String> it3 = StringsKt.chunked("Cannot start service for remote intent: ".concat(intentZza2.toString()), 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.e(str3, it3.next(), e);
                        }
                    }
                    return false;
                } catch (SecurityException e2) {
                    String str4 = zzf;
                    if (Log.isLoggable(str4, 6)) {
                        new StringBuilder(intentZza2.toString().length() + 40);
                        intentZza2.toString();
                        Iterator<String> it4 = StringsKt.chunked("Cannot start service for remote intent: ".concat(intentZza2.toString()), 4064 - str4.length()).iterator();
                        while (it4.hasNext()) {
                            Log.e(str4, it4.next(), e2);
                        }
                    }
                    return false;
                }
            }
            if (i == 4) {
                String str5 = zzf;
                if (Log.isLoggable(str5, 5)) {
                    Iterator<String> it5 = StringsKt.chunked("Webview start mode not yet supported", 4064 - str5.length()).iterator();
                    while (it5.hasNext()) {
                        Log.w(str5, it5.next());
                    }
                }
                return false;
            }
            if (i == 5) {
                return zzh(zzfxw.zza.zza(zzagcVar));
            }
        }
        String str6 = zzf;
        if (Log.isLoggable(str6, 6)) {
            Iterator<String> it6 = StringsKt.chunked("Cannot launch remote intent: start mode is unknown.", 4064 - str6.length()).iterator();
            while (it6.hasNext()) {
                Log.e(str6, it6.next());
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzg(Intent intent, zzafx zzafxVar, boolean z) {
        intent.addFlags(268435456);
        String str = zzf;
        if (Log.isLoggable(str, 3)) {
            new StringBuilder(intent.toString().length() + 15);
            intent.toString();
            Iterator<String> it = StringsKt.chunked("startActivity: ".concat(intent.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        boolean zZzc = zzafxVar.zzc();
        zzafw zzafwVarZzb = zzafxVar.zzb();
        zzafwVarZzb.zzb();
        boolean zZzi = zzi(intent, DataMap.fromByteArray(zzafwVarZzb.zza().zza()).toBundle(), false);
        if (zZzc) {
            zzcos.zza.zza(this.zzb, "RmIntentMsgListener");
        }
        return zZzi;
    }

    private final boolean zzh(Intent intent) {
        intent.addFlags(268435456);
        String str = zzf;
        if (Log.isLoggable(str, 3)) {
            new StringBuilder(intent.toString().length() + 25);
            intent.toString();
            Iterator<String> it = StringsKt.chunked("startActivityThirdParty: ".concat(intent.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        boolean zZzi = zzi(intent, null, false);
        zzcos.zza.zza(this.zzb, "RmIntentMsgListener");
        return zZzi;
    }

    private final boolean zzi(Intent intent, Bundle bundle, boolean z) {
        try {
            this.zzb.startActivity(intent, bundle);
            return true;
        } catch (ActivityNotFoundException e) {
            String str = zzf;
            if (!Log.isLoggable(str, 6)) {
                return false;
            }
            new StringBuilder(intent.toString().length() + 41);
            intent.toString();
            Iterator<String> it = StringsKt.chunked("Cannot start activity for remote intent: ".concat(intent.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), e);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(String str, boolean z, String str2) {
        zzagf zzagfVarZzb = zzagg.zzb();
        zzagfVarZzb.zzb(str2);
        zzagd zzagdVarZza = zzage.zza();
        zzagdVarZza.zzb(z);
        zzagdVarZza.zzc(1);
        zzagfVarZzb.zzc(zzagdVarZza.zza());
        byte[] bArrZza = zzagfVarZzb.zza().zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(this.zzc, str, "/remote_intent/result", bArrZza, null, 8, null);
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!Intrinsics.areEqual(messageEvent.getPath(), "/remote_intent/rpc")) {
            String str = zzf;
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
        if (zzagcVarZzc.zzf() && zzagcVarZzc.zzp() == zzagh.ACTIVITY) {
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            Intrinsics.checkNotNull(zzagcVarZzc);
            zze(sourceNodeId, zzagcVarZzc);
            return;
        }
        Intrinsics.checkNotNull(zzagcVarZzc);
        boolean zZzf = zzf(zzagcVarZzc);
        String sourceNodeId2 = messageEvent.getSourceNodeId();
        Intrinsics.checkNotNullExpressionValue(sourceNodeId2, "getSourceNodeId(...)");
        String strZzl = zzagcVarZzc.zzl();
        Intrinsics.checkNotNullExpressionValue(strZzl, "getInvocationId(...)");
        zzj(sourceNodeId2, zZzf, strZzl);
    }
}
