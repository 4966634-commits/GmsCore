package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.Objects;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzdfs implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdft zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zzdfs(String str, zzdft zzdftVar, CancellableContinuation cancellableContinuation) {
        this.zza = str;
        this.zzb = zzdftVar;
        this.zzc = cancellableContinuation;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String[] strArr = zzdft.zzk;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(messageEvent).length() + 25);
            Objects.toString(messageEvent);
            for (String str2 : StringsKt.chunked("message client received: ".concat(String.valueOf(messageEvent)), length)) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzbcr zzbcrVar = zznc.zzm;
        if (Intrinsics.areEqual(zzbcrVar.zza(), messageEvent.getPath())) {
            String str4 = this.zza;
            if (Intrinsics.areEqual(str4, messageEvent.getSourceNodeId())) {
                String[] strArr2 = zzdft.zzk;
                String str5 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    for (String str6 : StringsKt.chunked("profile_download_response received: peerId=".concat(String.valueOf(str4)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str7 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb2.append(str7);
                        sb2.append(" ");
                        sb2.append(str6);
                        Log.d(strArr2[0], sb2.toString());
                    }
                }
                zzbkz zzbkzVar = this.zzb.zzf;
                String strZza = zzbcrVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                zzbkzVar.zzb(strZza, this);
                this.zzc.resumeWith(Result.m4889constructorimpl(messageEvent.getData()));
            }
        }
    }
}
