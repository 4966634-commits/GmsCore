package com.heytap.health.core.webservice;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsRegistry;
import com.heytap.health.core.webservice.js.JsScheduler;
import com.heytap.health.core.webservice.lifecycle.BrowserLifeCycle;
import com.heytap.health.core.webservice.lifecycle.UiStatusObserver;
import com.heytap.health.core.webservice.listener.OnJsActionListener;
import com.heytap.health.core.webservice.listener.OnPageLoadListener;
import com.heytap.health.core.webservice.presentation.FullScreenPresentation;
import com.heytap.health.core.webservice.presentation.NormalPresentation;
import com.heytap.health.core.webservice.presentation.Presentation;
import com.heytap.health.core.webservice.presentation.ScreenPresentation;
import com.heytap.health.core.webservice.uiObserver.EcgEventObserver;
import com.heytap.health.core.webservice.url.IUrlInterceptor;
import com.heytap.health.core.webservice.url.UrlDispatcher;
import com.heytap.health.core.webservice.url.UrlInfo;
import com.heytap.health.core.webservice.url.UrlNavigator;
import com.heytap.health.core.webservice.url.matcher.IMatcher;
import com.heytap.health.core.webservice.url.matcher.UrlMatcher;
import com.heytap.health.core.webservice.utils.HideStrUtils;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ojo;
import com.oplus.aiunit.vision.tg0;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes10.dex */
public class Browser {
    public static final int BROWSER_FILE_CHOOSER_REQUSET_CODE = 10000;
    private static final List<Class<? extends IJsExecutor>> DefaultJsExecutorList = new ArrayList();
    private static String DefaultSafeDomain = null;
    public static final String TAG = "Browser";
    private final int DEFAULT_TIMEOUT;
    private ValueCallback<Uri[]> filePathCallback;
    private JsRegistry jsRegistry;
    private JsScheduler jsScheduler;
    private ExtWebViewClient mExtWebViewClient;
    public final WebChromeClient mWebChromeClient;
    private Handler mainHandler;
    private OnJsActionListener onJsActionListener;
    private Presentation presentation;
    private UrlDispatcher urlDispatcher;
    private UrlNavigator urlNavigator;
    private WebView webView;

    public static class Builder {
        private boolean allowFileAccess;
        private BrowserView browserView;
        private Context context;
        private List<IJsExecutor> jsExecutorList;
        private IMatcher matcher;
        private OnJsActionListener onJsActionListener;
        private OnPageLoadListener onPageLoadListener;
        private boolean openJavaScriptLog;
        private Presentation presentation;
        private IUrlInterceptor[] urlInterceptors;
        private List<String> whiteList;
        private String title = null;
        private int whiteResId = 0;
        private List<Object> javascriptInterfaceList = new ArrayList();
        private boolean enableHttpProxy = false;
        private boolean adoptScreen = true;
        private boolean supportZoom = true;
        private boolean supportDarkMode = true;
        private boolean enableJavaScript = true;
        private boolean enableCache = true;
        private int timeOut = 0;
        private int theme = 0;
        private int cacheMode = -1;

        public Builder(Context context) {
            this.context = context;
        }

        public Builder addJavaScriptExecutor(IJsExecutor iJsExecutor) {
            if (this.jsExecutorList == null) {
                this.jsExecutorList = new ArrayList();
            }
            if (!this.jsExecutorList.contains(iJsExecutor)) {
                this.jsExecutorList.add(iJsExecutor);
            }
            return this;
        }

        public Builder addJavaScriptInterfaces(Object... objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (!this.javascriptInterfaceList.contains(obj)) {
                        this.javascriptInterfaceList.add(obj);
                    }
                }
            }
            return this;
        }

        public Builder adoptScreen(boolean z) {
            this.adoptScreen = z;
            return this;
        }

        public Builder allowFileAccess(boolean z) {
            this.allowFileAccess = z;
            return this;
        }

        public Browser build() {
            return new Browser(this);
        }

        public Builder cache(boolean z) {
            this.enableCache = z;
            return this;
        }

        public Builder enableHttpProxy(boolean z) {
            this.enableHttpProxy = z;
            return this;
        }

        public Builder enableJavaScript(boolean z) {
            this.enableJavaScript = z;
            return this;
        }

        public Builder openJavaScriptLog() {
            this.openJavaScriptLog = true;
            return this;
        }

        public Builder presentation(Presentation presentation) {
            this.presentation = presentation;
            return this;
        }

        public Builder registerUrlInterceptor(IUrlInterceptor... iUrlInterceptorArr) {
            this.urlInterceptors = iUrlInterceptorArr;
            return this;
        }

        public Builder setCacheMode(int i) {
            this.cacheMode = i;
            return this;
        }

        public Builder setOnJsActionListener(OnJsActionListener onJsActionListener) {
            this.onJsActionListener = onJsActionListener;
            return this;
        }

        public Builder setOnPageLoadListener(OnPageLoadListener onPageLoadListener) {
            this.onPageLoadListener = onPageLoadListener;
            return this;
        }

        public Builder setView(BrowserView browserView) {
            this.browserView = browserView;
            return this;
        }

        public Builder supportDarkMode(boolean z) {
            this.supportDarkMode = z;
            return this;
        }

        public Builder supportZoom(boolean z) {
            this.supportZoom = z;
            return this;
        }

        public Builder theme(int i) {
            this.theme = i;
            return this;
        }

        public Builder timeOut(int i) {
            this.timeOut = i;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder whiteList(List<String> list) {
            this.whiteList = list;
            return this;
        }

        public Builder title(int i) {
            this.title = this.context.getString(i);
            return this;
        }

        public Builder whiteList(String[] strArr) {
            if (strArr != null) {
                this.whiteList = Arrays.asList(strArr);
            }
            return this;
        }

        public Builder whiteList(int i) {
            this.whiteResId = i;
            return this;
        }

        public Builder whiteList(IMatcher iMatcher) {
            this.matcher = iMatcher;
            return this;
        }
    }

    public static class MyDownloadListener implements DownloadListener {
        WeakReference<Context> contextWeakReference;

        public MyDownloadListener(Context context) {
            this.contextWeakReference = new WeakReference<>(context);
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            f2b.o(Browser.TAG, "onDownloadStart");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            Context context = this.contextWeakReference.get();
            if (context == null || intent.resolveActivity(context.getPackageManager()) == null) {
                return;
            }
            context.startActivity(intent);
        }
    }

    public static final class Theme {
        public static final int FULL_SCREEN = 1;
        public static final int NORMAL = 0;
        public static final int SCREEN = 2;
    }

    private boolean acceptImageType(String[] strArr) {
        return strArr.length == 1 && strArr[0].contains("image");
    }

    private IMatcher buildWhiteListMatcher(Builder builder) {
        List listAsList;
        f2b.o(TAG, "setupWhiteList---resId: " + builder.whiteResId);
        if (builder.matcher != null) {
            return builder.matcher;
        }
        if (builder.whiteList != null) {
            listAsList = builder.whiteList;
        } else if (builder.whiteResId != 0) {
            try {
                listAsList = Arrays.asList(builder.context.getResources().getStringArray(builder.whiteResId));
            } catch (Exception unused) {
                f2b.v(TAG, "setupWhiteList---Unable to find resource: " + builder.whiteResId);
            }
        } else {
            listAsList = null;
        }
        if (listAsList == null || listAsList.size() <= 0) {
            return null;
        }
        return new UrlMatcher(listAsList);
    }

    public static String checkIfNeedUrlDecode(String str) {
        f2b.c(TAG, "checkIfNeedUrlDecode: " + str);
        try {
            str = URLDecoder.decode(str);
        } catch (Exception e) {
            f2b.c(TAG, "Exception: " + e.getMessage());
        }
        f2b.c(TAG, "checkIfNeedUrlDecode---after: " + str);
        return str;
    }

    public static void clearCache(Context context) {
        if (context == null || !c0f.b(context)) {
            return;
        }
        WebStorage.getInstance().deleteAllData();
        CookieManager.getInstance().removeAllCookies(null);
        CookieManager.getInstance().flush();
    }

    private Presentation createPresentation(int i, Context context, String str) {
        String strCheckIfNeedUrlDecode = checkIfNeedUrlDecode(str);
        return i == 0 ? new NormalPresentation(context, strCheckIfNeedUrlDecode) : i == 1 ? new FullScreenPresentation(context, strCheckIfNeedUrlDecode) : i == 2 ? new ScreenPresentation(context, strCheckIfNeedUrlDecode) : new NormalPresentation(context, strCheckIfNeedUrlDecode);
    }

    public static void init(Context context, String str, List<Class<? extends IJsExecutor>> list) {
        DefaultSafeDomain = str;
        DefaultJsExecutorList.addAll(list);
        setUpDataDirSuffix(context);
    }

    public static boolean isSameUrl(String str, String str2) {
        try {
            if (URLUtil.isNetworkUrl(str) && URLUtil.isNetworkUrl(str2)) {
                URI uri = new URI(str);
                URI uri2 = new URI(str2);
                return (uri.getScheme() + uri.getHost() + uri.getPath() + uri.getFragment() + uri.getQuery()).equalsIgnoreCase(uri2.getScheme() + uri2.getHost() + uri2.getPath() + uri2.getFragment() + uri2.getQuery());
            }
            return false;
        } catch (URISyntaxException e) {
            f2b.c(TAG, "isSameUrl---Exception: " + e.getMessage());
            return false;
        }
    }

    public static boolean isUrlSameDomain(String str, String str2) {
        if (!URLUtil.isValidUrl(str2) || !str2.startsWith("https://")) {
            return false;
        }
        try {
            URI uri = new URI(str);
            URI uri2 = new URI(str2);
            f2b.c(TAG, "isUrlSameDomain uriHost: " + uri2.getHost());
            return uri.getHost().equalsIgnoreCase(uri2.getHost());
        } catch (URISyntaxException e) {
            f2b.o(TAG, "isUrlSameDomain Exception: " + e.getMessage());
            return false;
        }
    }

    public static Boolean isWebResourceAvailable(String str) {
        f2b.c(TAG, "checkIfWebResourceAvailable: " + str);
        try {
            Response responseExecute = new OkHttpClient.Builder().build().newCall(new Request.Builder().url(str).build()).execute();
            f2b.c(TAG, "checkIfWebResourceAvailable: " + responseExecute.toString());
            boolean z = responseExecute.isRedirect() || responseExecute.isSuccessful();
            responseExecute.close();
            return Boolean.valueOf(z);
        } catch (IOException unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openFileChooser(WebChromeClient.FileChooserParams fileChooserParams) {
        String[] acceptTypes;
        if (fileChooserParams == null || (acceptTypes = fileChooserParams.getAcceptTypes()) == null || acceptTypes.length == 0) {
            return false;
        }
        int mode = fileChooserParams.getMode();
        String str = acceptImageType(acceptTypes) ? "image/*" : "*/*";
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", mode == 1);
        intent.setType(str);
        ((ComponentActivity) getWebView().getContext()).startActivityForResult(intent, 10000);
        return true;
    }

    private void setAdoptScreen(boolean z) {
        this.webView.getSettings().setUseWideViewPort(z);
        this.webView.getSettings().setLoadWithOverviewMode(z);
    }

    private void setAllowUniversalAccessFromFileURLs(WebView webView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = webView.getSettings().getClass().getMethod("setAllowUniversalAccessFromFileURLs", Boolean.TYPE);
            if (method != null) {
                method.invoke(webView.getSettings(), Boolean.TRUE);
            }
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    private void setJavaScriptEnabled(boolean z) {
        this.webView.getSettings().setJavaScriptEnabled(z);
    }

    private void setSupportZoom(boolean z) {
        this.webView.getSettings().setSupportZoom(z);
    }

    private static void setUpDataDirSuffix(Context context) {
        String strA = c0f.a();
        String packageName = context.getPackageName();
        f2b.c(TAG, "setUpDataDirSuffix processName ： " + strA);
        if (TextUtils.isEmpty(strA) || packageName.equals(strA)) {
            return;
        }
        try {
            WebView.setDataDirectorySuffix(strA);
        } catch (Exception e) {
            f2b.g(TAG, "setUpDataDirSuffix Exception:" + e.getMessage());
        }
    }

    private void setWebViewCache(int i) {
        this.webView.getSettings().setCacheMode(i);
    }

    private void setupWebView(WebView webView, Builder builder) {
        f2b.c(TAG, "setupWebView");
        if (webView != null) {
            setJavaScriptEnabled(builder.enableJavaScript);
            setAdoptScreen(builder.adoptScreen);
            setSupportZoom(builder.supportZoom);
            setWebViewCache(builder.cacheMode);
            webView.setDrawingCacheEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setAllowContentAccess(false);
            webView.getSettings().setTextZoom(100);
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setAllowFileAccess(builder.allowFileAccess);
            webView.getSettings().setAllowFileAccessFromFileURLs(false);
            webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
            webView.setWebChromeClient(this.mWebChromeClient);
            webView.setWebViewClient(this.mExtWebViewClient);
            webView.setDownloadListener(new MyDownloadListener(builder.context));
            this.jsRegistry.enableJsLog(builder.openJavaScriptLog);
            this.jsRegistry.registerJsInterfaces(builder.javascriptInterfaceList);
            this.jsRegistry.enableHttpProxy(builder.enableHttpProxy);
            webView.getSettings().setMixedContentMode(1);
            String str = "Manufacturer/" + Build.MANUFACTURER.toLowerCase() + " HeytapHealthInternational/" + tg0.n + " Locale/" + bra.m();
            String userAgentString = webView.getSettings().getUserAgentString();
            webView.getSettings().setUserAgentString(userAgentString + " " + str);
            WebView.setWebContentsDebuggingEnabled(ml0.s() ^ true);
            webView.setForceDarkAllowed(builder.supportDarkMode);
        }
    }

    public static Builder with(Context context) {
        f2b.c(TAG, "withContext");
        return new Builder(context);
    }

    public void addJavascriptExecutor(IJsExecutor iJsExecutor) {
        this.jsScheduler.addJsExecutor(iJsExecutor);
    }

    public void addJavascriptInterface(Object obj) {
        this.jsRegistry.registerJsInterface(obj);
    }

    public void addJsHandler(IUrlInterceptor iUrlInterceptor) {
        UrlDispatcher urlDispatcher = this.urlDispatcher;
        if (urlDispatcher != null) {
            urlDispatcher.addJsHandler(iUrlInterceptor);
        }
    }

    public boolean canGoBack() {
        f2b.o(TAG, "canGoBack");
        return this.urlNavigator.canGoBack();
    }

    public void evaluteJs(String str, ValueCallback valueCallback) {
        f2b.o(TAG, "evaluteJs: " + HideStrUtils.getHideStr(str));
        this.webView.evaluateJavascript(str, valueCallback);
    }

    public String getCurrentUrl() {
        UrlInfo currentUrlInfo = this.urlNavigator.getCurrentUrlInfo();
        return currentUrlInfo != null ? currentUrlInfo.getUrl() : "";
    }

    public UrlInfo getCurrentUrlInfo() {
        return this.urlNavigator.getCurrentUrlInfo();
    }

    public Handler getHandler() {
        return this.mainHandler;
    }

    public Presentation getPresentation() {
        f2b.c(TAG, "getPresentation");
        return this.presentation;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public void go(String str) {
        f2b.c(TAG, "go---url: " + HideStrUtils.getHideStr(str));
        this.urlNavigator.loadUrl(str);
    }

    public void goBack() {
        f2b.o(TAG, Constants.JsbConstants.METHOD_GO_BACK);
        this.urlNavigator.back();
    }

    public void goForword() {
        f2b.o(TAG, "goForword");
        this.urlNavigator.forword();
    }

    public void loadData(String str, String str2, String str3) {
        this.urlNavigator.loadData(str, str2, str3);
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.urlNavigator.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public void notifyThemeChanged(@NonNull Configuration configuration) {
        this.jsRegistry.getHeyTapTheme().notifyThemeChanged(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        Uri[] uriArr;
        if (i == 10000) {
            if (i2 == -1) {
                String dataString = intent.getDataString();
                ClipData clipData = intent.getClipData();
                if (clipData != null) {
                    uriArr = new Uri[clipData.getItemCount()];
                    for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                        uriArr[i3] = clipData.getItemAt(i3).getUri();
                    }
                } else {
                    uriArr = !TextUtils.isEmpty(dataString) ? new Uri[]{Uri.parse(dataString)} : null;
                }
            }
            ValueCallback<Uri[]> valueCallback = this.filePathCallback;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(uriArr);
                this.filePathCallback = null;
            }
        }
    }

    public void refresh() {
        f2b.o(TAG, Constants.JsbConstants.METHOD_REFRESH);
        this.urlNavigator.refresh();
    }

    public void removeJavascriptInterface(Object obj) {
        this.jsRegistry.unRegisterJsInterface(obj);
    }

    public void removeJsHandler(IUrlInterceptor iUrlInterceptor) {
        UrlDispatcher urlDispatcher = this.urlDispatcher;
        if (urlDispatcher != null) {
            urlDispatcher.removeJsHandler(iUrlInterceptor);
        }
    }

    public void setDefaultSafeDomain(String str) {
        JsScheduler jsScheduler = this.jsScheduler;
        if (jsScheduler != null) {
            jsScheduler.setDefaultSafeDomain(str);
        }
    }

    public void setTitle(String str) {
        f2b.o(TAG, "setTitle: " + str);
        this.presentation.setTitle(str);
    }

    public ojo.c withCapturer() {
        return new ojo.c(this.webView);
    }

    public final class ExtWebViewClient extends WebViewClient {
        public static final int ERROR_INVALID_URL = -100;

        public ExtWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            f2b.c(Browser.TAG, "onPageFinished---url: " + HideStrUtils.getHideStr(str));
            f2b.o(Browser.TAG, "onPageFinished");
            Browser.this.urlNavigator.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            f2b.c(Browser.TAG, "onPageStarted---url: " + HideStrUtils.getHideStr(str));
            Browser.this.urlNavigator.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            onReceivedError(webView, str2, i, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            f2b.c(Browser.TAG, "onReceivedHttpError---url: " + webView.getUrl() + ",requestUrl: " + webResourceRequest.getUrl() + ",originalUrl: " + webView.getOriginalUrl());
            Browser.this.urlNavigator.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            f2b.c(Browser.TAG, "onReceivedSslError---error: " + sslError.toString());
            Browser.this.urlNavigator.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            f2b.c(Browser.TAG, "shouldOverrideUrlLoading---url: " + HideStrUtils.getHideStr(webResourceRequest.getUrl().toString()));
            f2b.c(Browser.TAG, "shouldOverrideUrlLoading---isRedirect: " + webResourceRequest.isRedirect());
            return shouldOverrideUrlLoading(webResourceRequest.getUrl().toString(), webView, webResourceRequest.isRedirect());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            onReceivedError(webView, webResourceRequest.getUrl().toString(), webResourceError.getErrorCode(), webResourceError.getDescription().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            f2b.c(Browser.TAG, "shouldOverrideUrlLoading---url: " + HideStrUtils.getHideStr(str));
            return shouldOverrideUrlLoading(str, webView, false);
        }

        private void onReceivedError(WebView webView, String str, int i, String str2) {
            f2b.c(Browser.TAG, "onReceivedError---failingUrl: " + str + ",url: " + HideStrUtils.getHideStr(webView.getUrl()) + ",originalUrl: " + HideStrUtils.getHideStr(webView.getOriginalUrl()));
            Browser.this.urlNavigator.onReceivedError(webView, str, i, str2);
        }

        private boolean shouldOverrideUrlLoading(String str, WebView webView, boolean z) {
            boolean zDispatch = Browser.this.urlDispatcher.dispatch(Browser.this.webView, str);
            f2b.o(Browser.TAG, "canHandle: " + zDispatch);
            if (zDispatch) {
                return true;
            }
            return Browser.this.urlNavigator.shouldOverrideUrlLoading(str, webView, z);
        }
    }

    private Browser(Builder builder) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.DEFAULT_TIMEOUT = 10;
        this.mWebChromeClient = new WebChromeClient() { // from class: com.heytap.health.core.webservice.Browser.1
            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                super.onHideCustomView();
                if (Browser.this.presentation != null) {
                    Browser.this.presentation.onHideCustomView();
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                f2b.c(Browser.TAG, "onJsAlert");
                if (Browser.this.onJsActionListener != null) {
                    Browser.this.onJsActionListener.onJsAlert(Browser.this, str, str2, jsResult);
                }
                return super.onJsAlert(webView, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
                f2b.c(Browser.TAG, "onJsConfirm---url: " + str + ", message: " + str2);
                if (Browser.this.onJsActionListener != null) {
                    Browser.this.onJsActionListener.onJsConfirm(Browser.this, str, str2, jsResult);
                }
                return super.onJsConfirm(webView, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                f2b.c(Browser.TAG, "onJsPrompt---url: " + str + ", message: " + str2 + ", defaultValue: " + str3);
                if (Browser.this.onJsActionListener != null) {
                    Browser.this.onJsActionListener.onJsPrompt(Browser.this, str, str2, str3, jsPromptResult);
                }
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                f2b.c(Browser.TAG, "onProgressChanged---newProgress: " + i + ",url: " + HideStrUtils.getHideStr(webView.getUrl()));
                Browser.this.urlNavigator.onProgressChanged(webView, i);
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                f2b.o(Browser.TAG, "onReceivedTitle---title: " + str);
                Browser.this.urlNavigator.onReceivedTitle(webView, str);
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
                if (Browser.this.presentation != null) {
                    Browser.this.presentation.onShowCustomView(view, customViewCallback);
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                f2b.c(Browser.TAG, "onShowFileChooser");
                Browser.this.filePathCallback = valueCallback;
                return Browser.this.openFileChooser(fileChooserParams);
            }
        };
        this.mExtWebViewClient = new ExtWebViewClient();
        f2b.c(TAG, TAG);
        this.presentation = builder.presentation == null ? createPresentation(builder.theme, builder.context, builder.title) : builder.presentation;
        builder.browserView.addView(this.presentation.getView());
        this.webView = this.presentation.getWebView();
        this.jsRegistry = new JsRegistry(this);
        this.jsScheduler = new JsScheduler(this, DefaultSafeDomain, DefaultJsExecutorList, builder.jsExecutorList);
        this.urlNavigator = new UrlNavigator(this, buildWhiteListMatcher(builder), builder.timeOut != 0 ? builder.timeOut : 10);
        this.urlDispatcher = new UrlDispatcher(builder.urlInterceptors);
        new EcgEventObserver(builder.context, this.webView);
        this.urlNavigator.addOnPageLoadListener(this.presentation);
        gua.b(((ComponentActivity) builder.context).getLifecycle(), new BrowserLifeCycle(this.webView, this.mainHandler, builder.enableCache));
        if (builder.onPageLoadListener != null) {
            this.urlNavigator.addOnPageLoadListener(builder.onPageLoadListener);
        }
        this.onJsActionListener = builder.onJsActionListener;
        this.jsRegistry.registerJsInterface(this.jsScheduler);
        new UiStatusObserver(builder.context, this.webView);
        setupWebView(this.webView, builder);
        if (ml0.s()) {
            return;
        }
        setAllowUniversalAccessFromFileURLs(this.webView);
    }

    public void evaluteJs(String str) {
        f2b.o(TAG, "evaluteJs---js: " + HideStrUtils.getHideStr(str));
        this.webView.loadUrl(str);
    }
}
