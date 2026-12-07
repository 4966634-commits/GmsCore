package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.JavascriptInterface;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzdof implements Ts43JsInterface {
    final /* synthetic */ zzdog zza;

    public zzdof(zzdog zzdogVar) {
        this.zza = zzdogVar;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void finish(int i) {
        String[] strArr = zzdog.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 7);
            sb.append("finish ");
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
        zzdog zzdogVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdogVar.zzc, null, null, new zzdoa(i, zzdogVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void finishWithError(String str) {
        String[] strArr = zzdog.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18);
            sb.append("finishWithError (");
            sb.append(str);
            sb.append(")");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzdog zzdogVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdogVar.zzc, null, null, new zzdob(zzdogVar, str, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void profileAvailableWithActivationCode(String str) {
        String[] strArr = zzdog.zzf;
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
        zzdog zzdogVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdogVar.zzc, null, null, new zzdoc(str, zzdogVar, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void profileAvailableWithDefaultSmdp(String str, String str2) {
        String[] strArr = zzdog.zzf;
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
        zzdog zzdogVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdogVar.zzc, null, null, new zzdod(str, zzdogVar, str2, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface
    @JavascriptInterface
    public final void userAbort() {
        String[] strArr = zzdog.zzf;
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
        zzdog zzdogVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzdogVar.zzc, null, null, new zzdoe(zzdogVar, null), 3, null);
    }
}
