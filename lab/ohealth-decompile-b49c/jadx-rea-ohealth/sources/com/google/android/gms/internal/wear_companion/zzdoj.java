package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.JavascriptInterface;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzdoj implements Ts43V6JsInterface {
    final /* synthetic */ zzdok zza;

    public zzdoj(zzdok zzdokVar) {
        this.zza = zzdokVar;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void SelectionCompleted(String str, String str2) {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("SelectionCompleted callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void deleteToken() {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("deleteToken callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void dismissFlow() {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("dismissFlow", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdok zzdokVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdokVar.zzc, null, null, new zzdoi(zzdokVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void finishFlow() {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("finishFlow callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void profileReadyWithActivationCode(String str) {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str2 : StringsKt.chunked("profileReadyWithActivationCode callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void profileReadyWithDefaultSmdp(String str, String str2) {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("profileReadyWithDefaultSmdp callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void finishFlow(int i) {
        String[] strArr = zzdok.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("finishFlow callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }
}
