package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.wificonnection.ConnectionError;
import com.google.android.libraries.wear.companion.wificonnection.Security;
import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import java.util.Objects;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzimo implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ zzimv zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zzimo(zzimv zzimvVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzimvVar;
        this.zzb = cancellableContinuation;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        char c;
        zzbbr zzbbrVarZza;
        int iZzd;
        Security security;
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        zzimv zzimvVar = this.zza;
        String[] strArr = zzimvVar.zzi;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            c = 0;
            new StringBuilder(String.valueOf(messageEvent).length() + 38);
            Objects.toString(messageEvent);
            for (String str2 : StringsKt.chunked("messageEvent received for add network ".concat(String.valueOf(messageEvent)), length)) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        } else {
            c = 0;
        }
        try {
            if (!Intrinsics.areEqual(messageEvent.getPath(), zzbbn.zzg.zza())) {
                String[] strArr2 = zzimvVar.zzi;
                if (Log.isLoggable(strArr2[c], 5)) {
                    for (String str4 : StringsKt.chunked("messageEvent not valid", (4063 - strArr2[1].length()) - strArr2[c].length())) {
                        String str5 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb2.append(str5);
                        sb2.append(" ");
                        sb2.append(str4);
                        Log.w(strArr2[c], sb2.toString());
                    }
                    return;
                }
                return;
            }
            try {
                zzbbrVarZza = zzbbr.zza(messageEvent.getData());
                iZzd = zzbbrVarZza.zzd();
            } catch (IllegalArgumentException e) {
                String[] strArr3 = this.zza.zzi;
                if (Log.isLoggable(strArr3[c], 5)) {
                    int length2 = (4063 - strArr3[1].length()) - strArr3[c].length();
                    StringBuilder sb3 = new StringBuilder(e.toString().length() + 46);
                    sb3.append("Something went wrong while parsing data item: ");
                    sb3.append(e);
                    for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                        String str7 = strArr3[1];
                        Log.w(strArr3[c], zzime.zza(String.valueOf(str7).length(), true, str6, " ", str7));
                    }
                }
                CancellableContinuation cancellableContinuation = this.zzb;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.WIFI_CONNECTION_FAILURE)));
            }
            if (iZzd != 0) {
                int i = zzimn.zzb[iZzd - 1];
                if (i == 1) {
                    String[] strArr4 = zzimvVar.zzi;
                    if (Log.isLoggable(strArr4[c], 4)) {
                        int length3 = (4063 - strArr4[1].length()) - strArr4[c].length();
                        String strZzb = zzbbrVarZza.zzb();
                        StringBuilder sb4 = new StringBuilder(String.valueOf(strZzb).length() + 29);
                        sb4.append("Added network successfully:  ");
                        sb4.append(strZzb);
                        for (String str8 : StringsKt.chunked(sb4.toString(), length3)) {
                            String str9 = strArr4[1];
                            Log.i(strArr4[c], zzime.zza(String.valueOf(str9).length(), true, str8, " ", str9));
                        }
                    }
                    String strZzb2 = zzbbrVarZza.zzb();
                    Intrinsics.checkNotNullExpressionValue(strZzb2, "getSsid(...)");
                    zzbax zzbaxVarZzc = zzbbrVarZza.zzc();
                    Intrinsics.checkNotNullExpressionValue(zzbaxVarZzc, "getSecurityType(...)");
                    switch (zzimf.zzc[zzbaxVarZzc.ordinal()]) {
                        case 1:
                            security = Security.WEP;
                            break;
                        case 2:
                            security = Security.PSK;
                            break;
                        case 3:
                            security = Security.EAP;
                            break;
                        case 4:
                            security = Security.NONE;
                            break;
                        case 5:
                            security = Security.OWE;
                            break;
                        case 6:
                            security = Security.SAE;
                            break;
                        default:
                            security = Security.NONE;
                            break;
                    }
                    WifiNetworkInfo wifiNetworkInfo = new WifiNetworkInfo(strZzb2, security, false, 4, null);
                    CancellableContinuation cancellableContinuation2 = this.zzb;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Added(wifiNetworkInfo)));
                } else if (i == 2) {
                    int iZze = zzbbrVarZza.zze();
                    if (iZze != 0) {
                        int i2 = zzimn.zza[iZze - 1];
                        if (i2 == 1) {
                            String[] strArr5 = zzimvVar.zzi;
                            if (Log.isLoggable(strArr5[c], 5)) {
                                for (String str10 : StringsKt.chunked("Failed to add network - Authorization error", (4063 - strArr5[1].length()) - strArr5[c].length())) {
                                    String str11 = strArr5[1];
                                    Log.w(strArr5[c], zzime.zza(String.valueOf(str11).length(), true, str10, " ", str11));
                                }
                            }
                            CancellableContinuation cancellableContinuation3 = this.zzb;
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation3.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.WIFI_CONNECTION_AUTH_ERROR)));
                        } else if (i2 == 2) {
                            String[] strArr6 = zzimvVar.zzi;
                            if (Log.isLoggable(strArr6[c], 5)) {
                                for (String str12 : StringsKt.chunked("Failed to add network - Generic error", (4063 - strArr6[1].length()) - strArr6[c].length())) {
                                    String str13 = strArr6[1];
                                    Log.w(strArr6[c], zzime.zza(String.valueOf(str13).length(), true, str12, " ", str13));
                                }
                            }
                            CancellableContinuation cancellableContinuation4 = this.zzb;
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation4.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.WIFI_CONNECTION_FAILURE)));
                        } else if (i2 == 3) {
                            String[] strArr7 = zzimvVar.zzi;
                            if (Log.isLoggable(strArr7[c], 6)) {
                                for (String str14 : StringsKt.chunked("Failed to add network - Invalid SSID or password", (4063 - strArr7[1].length()) - strArr7[c].length())) {
                                    String str15 = strArr7[1];
                                    Log.e(strArr7[c], zzime.zza(String.valueOf(str15).length(), true, str14, " ", str15));
                                }
                            }
                            CancellableContinuation cancellableContinuation5 = this.zzb;
                            Result.Companion companion5 = Result.INSTANCE;
                            cancellableContinuation5.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.INVALID_CONFIGURATION_ERROR)));
                        }
                    }
                    String[] strArr8 = zzimvVar.zzi;
                    if (Log.isLoggable(strArr8[c], 5)) {
                        int length4 = (4063 - strArr8[1].length()) - strArr8[c].length();
                        int iZze2 = zzbbrVarZza.zze();
                        String strZza = zzbbp.zza(iZze2);
                        if (iZze2 == 0) {
                            throw null;
                        }
                        StringBuilder sb5 = new StringBuilder(String.valueOf(strZza).length() + 38);
                        sb5.append("Failed to add network - Unknown error ");
                        sb5.append(strZza);
                        for (String str16 : StringsKt.chunked(sb5.toString(), length4)) {
                            String str17 = strArr8[1];
                            Log.w(strArr8[c], zzime.zza(String.valueOf(str17).length(), true, str16, " ", str17));
                        }
                    }
                    CancellableContinuation cancellableContinuation6 = this.zzb;
                    Result.Companion companion6 = Result.INSTANCE;
                    cancellableContinuation6.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.WIFI_CONNECTION_FAILURE)));
                }
                zzbkz zzbkzVarZzc = this.zza.zzc();
                String strZza2 = zzbbn.zzg.zza();
                Intrinsics.checkNotNullExpressionValue(strZza2, "getPath(...)");
                zzbkzVarZzc.zzb(strZza2, this);
            }
            String[] strArr9 = zzimvVar.zzi;
            if (Log.isLoggable(strArr9[c], 5)) {
                int length5 = (4063 - strArr9[1].length()) - strArr9[c].length();
                int iZzd2 = zzbbrVarZza.zzd();
                String strZza3 = zzbbq.zza(iZzd2);
                if (iZzd2 == 0) {
                    throw null;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(strZza3).length() + 41);
                sb6.append("Failed to add network - Unknown response ");
                sb6.append(strZza3);
                for (String str18 : StringsKt.chunked(sb6.toString(), length5)) {
                    String str19 = strArr9[1];
                    Log.w(strArr9[c], zzime.zza(String.valueOf(str19).length(), true, str18, " ", str19));
                }
            }
            CancellableContinuation cancellableContinuation7 = this.zzb;
            Result.Companion companion7 = Result.INSTANCE;
            cancellableContinuation7.resumeWith(Result.m4889constructorimpl(new WifiAddingState.Failure(ConnectionError.COMMUNICATION_ERROR)));
            zzbkz zzbkzVarZzc2 = this.zza.zzc();
            String strZza22 = zzbbn.zzg.zza();
            Intrinsics.checkNotNullExpressionValue(strZza22, "getPath(...)");
            zzbkzVarZzc2.zzb(strZza22, this);
        } catch (Throwable th) {
            zzbkz zzbkzVarZzc3 = this.zza.zzc();
            String strZza4 = zzbbn.zzg.zza();
            Intrinsics.checkNotNullExpressionValue(strZza4, "getPath(...)");
            zzbkzVarZzc3.zzb(strZza4, this);
            throw th;
        }
    }
}
