package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingStatus;
import java.util.Objects;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzfqg implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ zzfrd zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zzfqg(zzfrd zzfrdVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzfrdVar;
        this.zzb = cancellableContinuation;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        zzfrd zzfrdVar = this.zza;
        String[] strArr = zzfrdVar.zzq;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(messageEvent).length() + 17);
            Objects.toString(messageEvent);
            for (String str : StringsKt.chunked("received message ".concat(String.valueOf(messageEvent)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (!Intrinsics.areEqual(messageEvent.getSourceNodeId(), zzfrdVar.zzp)) {
            String[] strArr2 = zzfrdVar.zzq;
            String str3 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                for (String str4 : StringsKt.chunked("Received cancellation message for other node: ".concat(String.valueOf(zzfrdVar.zzp)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.d(strArr2[0], sb2.toString());
                }
                return;
            }
            return;
        }
        String path = messageEvent.getPath();
        zzbcr zzbcrVar = zzahh.zzc;
        if (!Intrinsics.areEqual(path, zzbcrVar.zza())) {
            String[] strArr3 = zzfrdVar.zzq;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str6 : StringsKt.chunked("Unknown message event path: ".concat(String.valueOf(messageEvent.getPath())), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str7 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb3.append(str7);
                    sb3.append(" ");
                    sb3.append(str6);
                    Log.e(strArr3[0], sb3.toString());
                }
                return;
            }
            return;
        }
        CancellableContinuation cancellableContinuation = this.zzb;
        if (cancellableContinuation.isActive()) {
            zzbkz zzbkzVarZzc = zzfrdVar.zzc();
            String strZza = zzbcrVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbkzVarZzc.zzb(strZza, this);
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(PhoneSwitchingStatus.ABORTED));
            return;
        }
        String[] strArr4 = zzfrdVar.zzq;
        if (Log.isLoggable(strArr4[0], 5)) {
            for (String str8 : StringsKt.chunked("Job cancelled, ignoring message.", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                String str9 = strArr4[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                sb4.append(str9);
                sb4.append(" ");
                sb4.append(str8);
                Log.w(strArr4[0], sb4.toString());
            }
        }
    }
}
