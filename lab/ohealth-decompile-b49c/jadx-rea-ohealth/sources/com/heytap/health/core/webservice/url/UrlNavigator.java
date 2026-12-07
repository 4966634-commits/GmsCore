package com.heytap.health.core.webservice.url;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.listener.OnPageLoadListener;
import com.heytap.health.core.webservice.listener.PageLoadListenerWrapper;
import com.heytap.health.core.webservice.url.matcher.IMatcher;
import com.heytap.health.core.webservice.utils.HideStrUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lse;
import com.oplus.aiunit.vision.wrc;
import com.platform.account.webview.constant.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public class UrlNavigator {
    private Browser browser;
    private Handler mainHandler;
    private PageLoadListenerWrapper pageLoadListenerWrapper;
    private int timeOut;
    private UrlTree urlTree;
    private WebView webView;
    private IMatcher whiteListMatcher;
    private final String TAG = "UrlNavigator";
    private final int MIN_LOADING_TIMEOUT_PROGRSS = 80;
    private Runnable timeOutRunnable = new Runnable() { // from class: com.heytap.health.core.webservice.url.UrlNavigator.1
        @Override // java.lang.Runnable
        public void run() {
            if (UrlNavigator.this.getProgress() < 80) {
                UrlNavigator urlNavigator = UrlNavigator.this;
                urlNavigator.onReceivedError(urlNavigator.webView, UrlNavigator.this.webView.getUrl(), -1, "loading timeout!!!");
            }
        }
    };

    @SuppressLint({"RestrictedApi"})
    public UrlNavigator(Browser browser, IMatcher iMatcher, int i) {
        lse.b(browser);
        lse.b(browser.getWebView());
        this.browser = browser;
        this.webView = browser.getWebView();
        this.urlTree = new UrlTree();
        this.whiteListMatcher = iMatcher;
        this.timeOut = i;
        this.pageLoadListenerWrapper = new PageLoadListenerWrapper();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    private String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    private boolean canLoad(String str) {
        f2b.c("UrlNavigator", "canLoad, url: " + HideStrUtils.getHideStr(str));
        IMatcher iMatcher = this.whiteListMatcher;
        if (iMatcher != null && !iMatcher.match(str)) {
            f2b.c("UrlNavigator", "url: " + HideStrUtils.getHideStr(str) + " can not load, which is not in whiteList!!!");
            return false;
        }
        if (isUrlValid(str)) {
            return true;
        }
        f2b.c("UrlNavigator", "canLoad, " + HideStrUtils.getHideStr(str) + " is not valid!!!");
        return false;
    }

    private String generateSHA1(String str) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(str.getBytes());
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            bArrDigest = null;
        }
        return bytesToHexString(bArrDigest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPageStarted$1() {
        f2b.c("UrlNavigator", "onPageStarted refresh webViewUrl:" + this.webView.getUrl());
        hnh.l().B("web_view_currentUrl", this.webView.getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$shouldOverrideUrlLoading$0() {
        f2b.c("UrlNavigator", "shouldOverrideUrlLoading refreshUrl webViewUrl:" + HideStrUtils.getHideStr(this.webView.getUrl()));
        hnh.l().B("web_view_currentUrl", this.webView.getUrl());
    }

    private void loadNetworkUrl(String str, boolean z) {
        f2b.c("UrlNavigator", "loadNetworkUrl: " + HideStrUtils.getHideStr(str) + ", isWebResourceAvailable: " + z);
        if (wrc.e() && z) {
            loadUrlInternal(str);
            return;
        }
        this.webView.setTag(str);
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onReceivedError(this.browser, str, -1, "");
        }
    }

    private void refreshTimeOut() {
        f2b.c("UrlNavigator", "refreshTimeOut");
        if (this.timeOut > 0) {
            this.browser.getHandler().removeCallbacks(this.timeOutRunnable);
            this.browser.getHandler().postDelayed(this.timeOutRunnable, this.timeOut * 1000);
        }
    }

    private void removeTimeOut() {
        f2b.c("UrlNavigator", "removeTimeOut");
        if (this.timeOut > 0) {
            this.browser.getHandler().removeCallbacks(this.timeOutRunnable);
        }
    }

    public void addOnPageLoadListener(OnPageLoadListener onPageLoadListener) {
        this.pageLoadListenerWrapper.addOnPageLoadListener(onPageLoadListener);
    }

    public void back() {
        f2b.o("UrlNavigator", "back");
        this.urlTree.pre();
        this.browser.getWebView().goBack();
    }

    public boolean canGoBack() {
        if (this.browser.getWebView() != null) {
            return this.browser.getWebView().canGoBack();
        }
        return false;
    }

    public void forword() {
        f2b.o("UrlNavigator", "forword");
        if (this.browser.getWebView().canGoForward()) {
            this.urlTree.next();
            this.browser.getWebView().goForward();
        }
    }

    public UrlInfo getCurrentUrlInfo() {
        return this.urlTree.getCurrentUrlInfo();
    }

    public int getProgress() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.getProgress();
        }
        return 0;
    }

    public boolean handleSslError(SslErrorHandler sslErrorHandler, SslError sslError) {
        f2b.o("UrlNavigator", "handleSslError: " + sslError.toString());
        sslErrorHandler.cancel();
        return false;
    }

    public boolean isUrlValid(String str) {
        f2b.o("UrlNavigator", "isUrlValid");
        return URLUtil.isValidUrl(str);
    }

    public void loadData(String str, String str2, String str3) {
        if (this.webView != null) {
            this.urlTree.push(new UrlInfo(null, 100, generateSHA1(str)));
            this.webView.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        f2b.c("UrlNavigator", "loadDataWithBaseURL：" + HideStrUtils.getHideStr(str));
        if (this.browser.getWebView() != null) {
            this.urlTree.push(new UrlInfo(str, 100, generateSHA1(str2)));
            this.browser.getWebView().loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        f2b.c("UrlNavigator", "loadUrl: " + HideStrUtils.getHideStr(str));
        if (URLUtil.isNetworkUrl(str)) {
            loadNetworkUrl(str, true);
        } else {
            loadUrlInternal(str);
        }
    }

    public void loadUrlInternal(String str) {
        f2b.c("UrlNavigator", "loadUrlInternal: " + HideStrUtils.getHideStr(str));
        if (canLoad(str)) {
            this.urlTree.push(new UrlInfo(str));
            this.webView.loadUrl(str);
            this.webView.setTag(null);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        f2b.c("UrlNavigator", "onPageFinished: " + str);
        removeTimeOut();
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onPageFinished(this.browser, str);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        f2b.c("UrlNavigator", "onPageStarted: " + HideStrUtils.getHideStr(str));
        refreshTimeOut();
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onPageStart(this.browser, str, bitmap);
        }
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.o4o
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$onPageStarted$1();
            }
        });
    }

    public void onProgressChanged(WebView webView, int i) {
        f2b.c("UrlNavigator", "onProgressChanged: " + HideStrUtils.getHideStr(webView.getUrl()) + " newProgress: " + i);
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onLoadProgress(this.browser, i);
        }
    }

    public void onReceivedError(WebView webView, String str, int i, String str2) {
        f2b.c("UrlNavigator", "onReceivedError: " + webView.getUrl() + ",failingUrl: " + str + ",errorCode: " + i + ",description: " + str2);
        removeTimeOut();
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onReceivedError(this.browser, str, i, str2);
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest == null || webResourceRequest.getUrl() == null || !Browser.isSameUrl(webView.getUrl(), webResourceRequest.getUrl().toString())) {
            return;
        }
        f2b.c("UrlNavigator", "onReceivedHttpError---url: " + HideStrUtils.getHideStr(webView.getUrl()) + ",requestUrl: " + HideStrUtils.getHideStr(webResourceRequest.getUrl().toString()) + ",getStatusCode: " + webResourceResponse.getStatusCode());
        removeTimeOut();
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onReceivedError(this.browser, webResourceRequest.getUrl().toString(), -13, webResourceResponse.getReasonPhrase());
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (handleSslError(sslErrorHandler, sslError)) {
            return;
        }
        onReceivedError(webView, sslError.getUrl(), -100, sslError.toString());
    }

    public void onReceivedTitle(WebView webView, String str) {
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onReceivedTitle(this.browser, str);
        }
    }

    public void refresh() {
        f2b.o("UrlNavigator", Constants.JsbConstants.METHOD_REFRESH);
        PageLoadListenerWrapper pageLoadListenerWrapper = this.pageLoadListenerWrapper;
        if (pageLoadListenerWrapper != null) {
            pageLoadListenerWrapper.onRefresh(this.browser);
        }
        if (!wrc.e()) {
            String url = this.webView.getUrl() == null ? (String) this.webView.getTag() : this.webView.getUrl();
            PageLoadListenerWrapper pageLoadListenerWrapper2 = this.pageLoadListenerWrapper;
            if (pageLoadListenerWrapper2 != null) {
                pageLoadListenerWrapper2.onReceivedError(this.browser, url, -1, "");
                return;
            }
            return;
        }
        String url2 = this.webView.getUrl();
        Object tag = this.webView.getTag();
        if (url2 != null) {
            this.webView.reload();
        } else if (tag != null) {
            loadUrl((String) tag);
        }
    }

    public void removeOnPageLoadListener(OnPageLoadListener onPageLoadListener) {
        this.pageLoadListenerWrapper.removeOnPageLoadListener(onPageLoadListener);
    }

    public boolean shouldOverrideUrlLoading(String str, WebView webView, boolean z) {
        WebView.HitTestResult hitTestResult = webView.getHitTestResult();
        boolean zCanLoad = canLoad(str);
        boolean z2 = !zCanLoad;
        if (zCanLoad) {
            this.urlTree.push(new UrlInfo(str, hitTestResult.getType(), hitTestResult.getExtra()));
        }
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.n4o
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$shouldOverrideUrlLoading$0();
            }
        });
        f2b.c("UrlNavigator", "shouldOverrideUrlLoading---getExtra: " + hitTestResult.getExtra() + ",getType " + hitTestResult.getType() + ", shouldOverrideLoadUrl: " + z2);
        return z2;
    }
}
