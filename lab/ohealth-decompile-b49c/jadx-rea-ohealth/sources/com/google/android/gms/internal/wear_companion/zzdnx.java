package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.JavascriptInterface;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzdnx implements Ts43JsInterface {
    final /* synthetic */ zzdny zza;

    public zzdnx(zzdny zzdnyVar) {
        this.zza = zzdnyVar;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void finish(int i) {
        String[] strArr = zzdny.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("finish callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void finishWithError(String str) {
        String[] strArr = zzdny.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str2 : StringsKt.chunked("finishWithError callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void profileAvailableWithActivationCode(String str) {
        String[] strArr = zzdny.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str2 : StringsKt.chunked("profileAvailableWithActivationCode callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void profileAvailableWithDefaultSmdp(String str, String str2) {
        String[] strArr = zzdny.zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("profileAvailableWithDefaultSmdp callback not supported.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void userAbort() {
        String[] strArr = zzdny.zze;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("userAbort", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdny zzdnyVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdnyVar.zzc, null, null, new zzdnw(zzdnyVar, null), 3, null);
    }
}
