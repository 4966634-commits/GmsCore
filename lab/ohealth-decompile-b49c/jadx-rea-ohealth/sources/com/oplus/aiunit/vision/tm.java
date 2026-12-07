package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.webview.extension.fragment.WebExtFragment;
import java.util.Date;

/* loaded from: classes12.dex */
public class tm extends zfp {
    public tm(@NonNull WebExtFragment webExtFragment) {
        super(webExtFragment);
    }

    @Override // com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
    public void onReceivedSslError(@NonNull WebView webView, @NonNull SslErrorHandler sslErrorHandler, @NonNull SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        int primaryError = sslError.getPrimaryError();
        if (4 != primaryError) {
            if (3 == primaryError) {
                lm.b("AccountWebViewClient", "onReceivedSslError The certificate authority is not trusted");
                return;
            }
            return;
        }
        if (sslError.getCertificate() != null) {
            lm.b("AccountWebViewClient", "onReceivedSslError now = " + new Date());
            if (sslError.getCertificate().getValidNotBeforeDate() != null) {
                lm.b("AccountWebViewClient", "onReceivedSslError getValidNotBeforeDate = " + sslError.getCertificate().getValidNotBeforeDate().toString());
            }
            if (sslError.getCertificate().getValidNotAfterDate() != null) {
                lm.b("AccountWebViewClient", "onReceivedSslError getValidNotAfterDate = " + sslError.getCertificate().getValidNotAfterDate().toString());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@NonNull WebView webView, @Nullable String str) {
        if (str == null || !(str.endsWith(".apk") || str.contains(".apk?"))) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return true;
    }
}
