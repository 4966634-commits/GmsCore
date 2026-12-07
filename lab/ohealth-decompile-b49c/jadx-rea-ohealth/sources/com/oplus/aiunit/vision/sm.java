package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.heytap.webview.extension.fragment.WebChromeClient;
import com.heytap.webview.extension.fragment.WebExtFragment;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes12.dex */
public class sm extends WebChromeClient {
    public final WeakReference<WebExtFragment> c;

    public class a extends WebViewClient {
        public final /* synthetic */ WebView a;

        public a(WebView webView) {
            this.a = webView;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (!URLUtil.isNetworkUrl(str)) {
                return sm.this.F(webView, str, this.a);
            }
            this.a.loadUrl(str);
            return true;
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public sm(@NotNull WebExtFragment webExtFragment) {
        super(webExtFragment);
        this.c = new WeakReference<>(webExtFragment);
    }

    @Nullable
    public final Context E() {
        WebExtFragment webExtFragment = this.c.get();
        if (webExtFragment != null) {
            return webExtFragment.getContext();
        }
        return null;
    }

    public final boolean F(WebView webView, String str, WebView webView2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (!webView.getContext().getPackageManager().queryIntentActivities(intent, 0).isEmpty() && webView2 != null) {
            try {
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                webView2.getContext().startActivity(intent);
                return true;
            } catch (Exception e) {
                lm.c("AccountWebChromeClient", "onBlankStartActivity failed! " + e.getMessage());
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    @Nullable
    public Bitmap getDefaultVideoPoster() {
        if (super.getDefaultVideoPoster() != null) {
            return super.getDefaultVideoPoster();
        }
        Context contextE = E();
        if (contextE == null) {
            lm.l("AccountWebChromeClient", "getDefaultVideoPoster: context is null (Fragment may not be attached), returning null");
            return null;
        }
        try {
            return BitmapFactory.decodeResource(contextE.getResources(), com.platform.account.webview.R$drawable.icon_empty);
        } catch (Exception e) {
            lm.c("AccountWebChromeClient", "getDefaultVideoPoster: failed to decode resource" + e.getMessage());
            return null;
        }
    }

    @Override // com.heytap.webview.extension.fragment.WebChromeClient, android.webkit.WebChromeClient
    public boolean onConsoleMessage(@NotNull ConsoleMessage consoleMessage) {
        try {
            super.onConsoleMessage(consoleMessage);
        } catch (Exception e) {
            Log.e("AccountWebChromeClient", "onConsoleMessage error ----- BuildConfig.DEBUG = false");
            Log.e("AccountWebChromeClient", e.getMessage());
        }
        int i = b.a[consoleMessage.messageLevel().ordinal()];
        if (i == 1) {
            lm.l("AccountWebChromeClient", consoleMessage.message());
        } else if (i == 2) {
            lm.c("AccountWebChromeClient", consoleMessage.message());
        } else if (i != 3) {
            lm.f("AccountWebChromeClient", consoleMessage.message());
        } else {
            lm.b("AccountWebChromeClient", consoleMessage.message());
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        webView2.getSettings().setAllowContentAccess(false);
        webView2.getSettings().setAllowFileAccess(false);
        webView2.setWebViewClient(new a(webView));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
