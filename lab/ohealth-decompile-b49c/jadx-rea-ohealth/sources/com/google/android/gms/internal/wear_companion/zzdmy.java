package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.browser.trusted.sharing.ShareTarget;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdmy extends WebViewClient {
    final /* synthetic */ zzdnl zza;
    private final boolean zzb;
    private final String zzc;

    public zzdmy(zzdnl zzdnlVar, boolean z, String entitlementServerUrl) {
        Intrinsics.checkNotNullParameter(entitlementServerUrl, "entitlementServerUrl");
        this.zza = zzdnlVar;
        this.zzb = z;
        this.zzc = entitlementServerUrl;
    }

    private final void zza(String str) {
        if (!this.zzb) {
            CookieManager.getInstance().removeAllCookies(null);
        }
        String[] strArr = zzdnl.zzy;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("AuthenticationWebClient: finishAuthentication url: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzdnl.zzn(this.zza, new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzu(str));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null) {
            zzdnl zzdnlVar = this.zza;
            if (StringsKt.equals(ShareTarget.METHOD_GET, webResourceRequest.getMethod(), true)) {
                String string = webResourceRequest.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (zzdnlVar.zzf.zzd(string) != null) {
                    String[] strArr = zzdnl.zzy;
                    if (Log.isLoggable(strArr[0], 4)) {
                        for (String str : StringsKt.chunked("AuthenticationWebClient: ES URL Redirect after preflight request, finish authN with ".concat(String.valueOf(string)), (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                            sb.append(str2);
                            sb.append(" ");
                            sb.append(str);
                            Log.i(strArr[0], sb.toString());
                        }
                    }
                    zza(string);
                    return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[1]));
                }
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return shouldOverrideUrlLoading(view, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt.startsWith$default(url, this.zzc, false, 2, (Object) null)) {
            String[] strArr = zzdnl.zzy;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("AuthenticationWebClient: non-ES URL Redirect: ".concat(String.valueOf(url)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return false;
        }
        String[] strArr2 = zzdnl.zzy;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("AuthenticationWebClient: ES URL Redirect, finish authN with ".concat(String.valueOf(url)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        zza(url);
        return true;
    }
}
