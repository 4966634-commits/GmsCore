package com.oplus.aiunit.vision;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.Toast;
import com.platform.account.webview.fragment.BaseWebViewFragment;
import com.platform.account.webview.util.WebViewDownloadManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes11.dex */
public class ai extends BaseWebViewFragment.b {
    public ai(@NotNull BaseWebViewFragment baseWebViewFragment) {
        super(baseWebViewFragment);
    }

    public static /* synthetic */ void a(Activity activity, boolean z, String str) {
        if (activity.isFinishing()) {
            lm.f("AcOpenWebViewClient", "download error activity==null");
        } else if (z) {
            Toast.makeText(activity, activity.getString(com.oplus.accountsdk.open.R$string.webview_download_success, str), 1).show();
        } else {
            Toast.makeText(activity, com.oplus.accountsdk.open.R$string.webview_download_failed, 0).show();
        }
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment.b, com.oplus.aiunit.vision.tm, com.oplus.aiunit.vision.zfp, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@NotNull WebView webView, @Nullable String str) {
        if (!ti.g(str)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        boolean zD = utc.d(webView.getContext());
        lm.b("AcOpenWebViewClient", "onStartDownload connectNet: " + zD);
        if (!zD) {
            Toast.makeText(webView.getContext(), com.oplus.accountsdk.open.R$string.network_status_tips_no_connect, 0).show();
            return true;
        }
        if (!(webView.getContext() instanceof Activity)) {
            Toast.makeText(webView.getContext(), com.oplus.accountsdk.open.R$string.webview_download_failed, 0).show();
            return true;
        }
        final Activity activity = (Activity) webView.getContext();
        Toast.makeText(activity, com.oplus.accountsdk.open.R$string.webview_downloading, 0).show();
        WebViewDownloadManager.c(activity, str, new WebViewDownloadManager.b() { // from class: com.oplus.aiunit.vision.zh
            @Override // com.platform.account.webview.util.WebViewDownloadManager.b
            public final void a(boolean z, String str2) {
                ai.a(activity, z, str2);
            }
        });
        return true;
    }
}
