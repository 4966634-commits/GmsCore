package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.wificonnection.WifiScanningFailureReason;
import com.google.android.libraries.wear.companion.wificonnection.WifiScanningState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzimr implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ zzimv zza;

    public zzimr(zzimv zzimvVar) {
        this.zza = zzimvVar;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        zzimv zzimvVar = this.zza;
        synchronized (zzimvVar.zzj) {
            try {
                String[] strArr = zzimvVar.zzi;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(messageEvent).length() + 39);
                    sb.append("messageEvent received to get wifi list ");
                    sb.append(messageEvent);
                    for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                        String str3 = strArr[1];
                        Log.d(strArr[0], zzime.zza(String.valueOf(str3).length(), true, str2, " ", str3));
                    }
                }
                if (!Intrinsics.areEqual(messageEvent.getPath(), zzbbn.zzd.zza())) {
                    String[] strArr2 = zzimvVar.zzi;
                    if (Log.isLoggable(strArr2[0], 5)) {
                        for (String str4 : StringsKt.chunked("messageEvent not valid", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str5 = strArr2[1];
                            Log.w(strArr2[0], zzime.zza(String.valueOf(str5).length(), true, str4, " ", str5));
                        }
                    }
                    return;
                }
                if (zzimvVar.zzl.zza() instanceof WifiScanningState.NotScanning) {
                    String[] strArr3 = zzimvVar.zzi;
                    if (Log.isLoggable(strArr3[0], 5)) {
                        for (String str6 : StringsKt.chunked("Received a scanning status update but internal scanning state is Not Scanning", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str7 = strArr3[1];
                            Log.w(strArr3[0], zzime.zza(String.valueOf(str7).length(), true, str6, " ", str7));
                        }
                    }
                    return;
                }
                List listZzw = zzimvVar.zzw(messageEvent);
                if (listZzw != null) {
                    zzimvVar.zzl.zzb(new WifiScanningState.ScanComplete(listZzw));
                } else {
                    String[] strArr4 = zzimvVar.zzi;
                    if (Log.isLoggable(strArr4[0], 5)) {
                        for (String str8 : StringsKt.chunked("Failed to fetch access points : null", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                            String str9 = strArr4[1];
                            Log.w(strArr4[0], zzime.zza(String.valueOf(str9).length(), true, str8, " ", str9));
                        }
                    }
                    zzimvVar.zzl.zzb(new WifiScanningState.Failure(WifiScanningFailureReason.FETCH_ACCESS_POINTS_FAILED));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
