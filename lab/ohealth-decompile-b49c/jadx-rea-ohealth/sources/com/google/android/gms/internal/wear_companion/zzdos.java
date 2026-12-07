package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.JavascriptInterface;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzdos implements Ts43V6JsInterface {
    final /* synthetic */ zzdot zza;

    public zzdos(zzdot zzdotVar) {
        this.zza = zzdotVar;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void SelectionCompleted(String str, String str2) {
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void deleteToken() {
        String[] strArr = zzdot.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("deleteToken", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdot zzdotVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdotVar.zzc, null, null, new zzdom(zzdotVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void dismissFlow() {
        String[] strArr = zzdot.zzf;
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
        zzdot zzdotVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdotVar.zzc, null, null, new zzdon(zzdotVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void finishFlow() {
        String[] strArr = zzdot.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("finishFlow", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdot zzdotVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdotVar.zzc, null, null, new zzdoo(zzdotVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void profileReadyWithActivationCode(String str) {
        String[] strArr = zzdot.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("profileAvailableWithActivationCode", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdot zzdotVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdotVar.zzc, null, null, new zzdoq(str, zzdotVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void profileReadyWithDefaultSmdp(String str, String str2) {
        String[] strArr = zzdot.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str3 : StringsKt.chunked("profileAvailableWithDefaultSmdp", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdot zzdotVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdotVar.zzc, null, null, new zzdor(str, zzdotVar, str2, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface
    @JavascriptInterface
    public final void finishFlow(int i) {
        String[] strArr = zzdot.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 11);
            sb.append("finishFlow ");
            sb.append(i);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzdot zzdotVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdotVar.zzc, null, null, new zzdop(i, zzdotVar, null), 3, null);
    }
}
