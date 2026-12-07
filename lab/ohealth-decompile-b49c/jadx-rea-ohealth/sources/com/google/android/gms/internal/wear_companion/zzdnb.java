package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.common.collect.ImmutableSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdnb extends zzbhi {
    final /* synthetic */ zzdnl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdnb(zzdnl zzdnlVar, ImmutableSet allowlist) {
        super(new zzdna(zzdnlVar, allowlist));
        Intrinsics.checkNotNullParameter(allowlist, "allowlist");
        this.zza = zzdnlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhh
    public final boolean zza(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        zzdnl zzdnlVar = this.zza;
        if (!zzdnlVar.zzf.zzf(url, zzdnlVar.zzj)) {
            return false;
        }
        zzdnl.zzn(zzdnlVar, new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzs(url));
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhh
    public final boolean zzb(WebView webview, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(request, "request");
        if (!StringsKt.equals(ShareTarget.METHOD_GET, request.getMethod(), true)) {
            return false;
        }
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return zza(webview, string);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhh
    public final boolean zzc(WebView webview, String url) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        String[] strArr = zzdnl.zzy;
        if (Log.isLoggable(strArr[0], 5)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(url).length() + 26);
            sb.append("Loading of ");
            sb.append(url);
            sb.append(" is not allowed");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.w(strArr[0], sb2.toString());
            }
        }
        zzdnl zzdnlVar = this.zza;
        if (zzdnlVar.zzf.zzf(url, zzdnlVar.zzj)) {
            zzdnl.zzn(zzdnlVar, new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzs(url));
            return true;
        }
        zzdnl.zzn(zzdnlVar, new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzt(url));
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhh
    public final boolean zzd(WebView webview, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return zzc(webview, string);
    }
}
