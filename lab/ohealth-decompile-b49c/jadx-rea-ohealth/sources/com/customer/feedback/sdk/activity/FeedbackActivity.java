package com.customer.feedback.sdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.customer.feedback.sdk.FeedbackThirdWebManager;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.customer.feedback.sdk.util.NetworkUtil;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.aiunit.vision.a7q;
import com.oplus.aiunit.vision.a8q;
import com.oplus.aiunit.vision.b8q;
import com.oplus.aiunit.vision.c7q;
import com.oplus.aiunit.vision.c8q;
import com.oplus.aiunit.vision.e8q;
import com.oplus.aiunit.vision.f7q;
import com.oplus.aiunit.vision.g7q;
import com.oplus.aiunit.vision.h8q;
import com.oplus.aiunit.vision.i8q;
import com.oplus.aiunit.vision.j7q;
import com.oplus.aiunit.vision.j8q;
import com.oplus.aiunit.vision.m7q;
import com.oplus.aiunit.vision.q7q;
import com.oplus.aiunit.vision.r7q;
import com.oplus.aiunit.vision.w7q;
import com.oplus.aiunit.vision.y7q;
import com.oplus.aiunit.vision.z6q;
import com.platform.account.webview.constant.Constants;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import ol0.d;

/* loaded from: classes9.dex */
public class FeedbackActivity extends Activity {
    public static String o;
    public feedbackg.feedbacke a;
    public WebView feedbacka;
    public WebSettings feedbackb;
    public Context feedbackc;
    public Map<String, String> feedbackd;
    public q7q feedbacke;
    public j8q feedbackf;

    /* renamed from: feedbackg, reason: collision with root package name */
    public String f105feedbackg;
    public boolean feedbackh;
    public String feedbacki;
    public ContainerView feedbackj;
    public int feedbackk;
    public ValueCallback<Uri[]> feedbackl;
    public ValueCallback<Uri[]> feedbackm;
    public h8q feedbackn;
    public boolean feedbacko;
    public z6q.d feedbacks;
    public z6q.c feedbackt;
    public boolean feedbacku;
    public FrameLayout feedbackv;
    public boolean feedbackw;
    public boolean feedbackx;
    public int feedbacky;
    public feedbackg.feedbacke feedbackz;
    public ContainerView l;
    public WebView m;
    public String n;
    public boolean feedbackp = false;
    public boolean feedbackq = false;
    public Handler feedbackr = new feedbackn(this, null);
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public ContentObserver e = new feedbacke(null);
    public z6q.e f = new feedbackg();
    public WebChromeClient g = new feedbackl();
    public boolean h = false;
    public WebViewClient i = new feedbackm();
    public boolean[] j = new boolean[2];
    public boolean k = false;

    public class feedbacka {
        public feedbacka() {
        }

        @JavascriptInterface
        public String isNight() {
            return FeedbackActivity.this.feedbacku + "";
        }
    }

    public class feedbackb implements View.OnClickListener {
        public feedbackb() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackActivity.this.l.feedbacka(0);
            WebView webView = FeedbackActivity.this.m;
            webView.loadUrl(webView.getUrl());
        }
    }

    public class feedbackc implements View.OnClickListener {
        public feedbackc() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackActivity.this.onBackPressed();
        }
    }

    public class feedbackd extends WebViewClient {
        public feedbackd() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void feedbacka() {
            ContainerView containerView = FeedbackActivity.this.l;
            if (containerView != null) {
                containerView.feedbacka(1);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            LogUtil.d("FeedbackActivity", "Notice onPageFinished,loadFailForNoNetwork=" + FeedbackActivity.this.k + ",progress=" + webView.getProgress());
            super.onPageFinished(webView, str);
            if (FeedbackActivity.this.k) {
                LogUtil.e("FeedbackActivity", "Notice onPageFinished, loadFailForNoNetwork is true");
                FeedbackActivity.this.l.feedbacka(2);
            } else if (webView.getProgress() == 100) {
                ContainerView containerView = FeedbackActivity.this.l;
                if (containerView == null) {
                    LogUtil.e("FeedbackActivity", "Notice onPageFinished, mNoticeContainerView is null");
                } else {
                    containerView.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.zj7
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.feedbacka();
                        }
                    }, 100L);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            String str2 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", "Notice onPageStarted=" + str);
            super.onPageStarted(webView, str, bitmap);
            FeedbackActivity.this.k = false;
            Arrays.fill(FeedbackActivity.this.j, false);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.j[0] = true;
            feedbackActivity.l.feedbacka(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            String str3 = "Notice onReceivedError,errorCode:" + i + " ;description:" + str + ";failingData=" + str2;
            String str4 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", str3);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            synchronized (feedbackActivity) {
                if (!feedbackActivity.k) {
                    feedbackActivity.k = true;
                    feedbackActivity.l.feedbacka(2);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebView webView2 = FeedbackActivity.this.m;
            if (webView2 == null) {
                return false;
            }
            ((ViewGroup) webView2.getParent()).removeView(FeedbackActivity.this.m);
            FeedbackActivity.this.m.destroy();
            FeedbackActivity.this.m = null;
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", "Notice shouldOverrideUrlLoading=" + str);
            if (str.startsWith("http://") || str.startsWith("https://")) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (str.startsWith("fat://fb/main")) {
                    intent.setPackage(FeedbackActivity.this.getPackageName());
                } else {
                    intent.addFlags(268435456);
                }
                FeedbackActivity.this.startActivity(intent);
                return true;
            } catch (Exception e) {
                LogUtil.e("FeedbackActivity", "shouldOverrideUrlLoading: " + e.getMessage());
                return true;
            }
        }
    }

    public class feedbacke extends ContentObserver {
        public feedbacke(Handler handler) {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            FeedbackActivity.this.feedbackg();
        }
    }

    public class feedbackf extends WebChromeClient {
        public feedbackf() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            String str2 = FeedbackActivity.o;
            if (!feedbackActivity.feedbacke() || str.startsWith("http://") || str.startsWith("https://")) {
                return;
            }
            FeedbackActivity.this.l.feedbackm.setVisibility(0);
            FeedbackActivity.this.l.setTitle(str);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) throws PackageManager.NameNotFoundException {
            LogUtil.d("FeedbackActivity", " onShowFileChooser");
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.feedbackm = valueCallback;
            String strM = d.m(feedbackActivity.feedbackc);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setPackage(strM);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            Intent intentCreateChooser = Intent.createChooser(intent, "");
            try {
                LogUtil.d("FeedbackActivity", "onShowFileChooser ->noticeWebView DocPackageName:" + strM);
                FeedbackActivity.this.startActivityForResult(intentCreateChooser, 3);
                return true;
            } catch (SecurityException e) {
                LogUtil.e("FeedbackActivity", "onShowFileChooser ->noticeWebView startActivity error:" + e);
                return true;
            }
        }
    }

    public class feedbackg implements z6q.e {
        public feedbackg() {
        }
    }

    public class feedbackh implements View.OnClickListener {
        public feedbackh() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NetworkUtil.isMobileDataConnected(FeedbackActivity.this.feedbackc) || NetworkUtil.isWifiConnected(FeedbackActivity.this.feedbackc)) {
                FeedbackActivity.this.h = false;
                FeedbackActivity.this.feedbackp = false;
            }
            FeedbackActivity.this.feedbackd();
        }
    }

    public class feedbacki implements View.OnClickListener {
        public feedbacki() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackActivity.this.onBackPressed();
        }
    }

    public class feedbackj implements h8q.a {
        public feedbackj() {
        }
    }

    public class feedbackk implements View.OnLongClickListener {
        public feedbackk(FeedbackActivity feedbackActivity) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return true;
        }
    }

    public class feedbackl extends WebChromeClient {
        public feedbackl() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String str = consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId();
            String str2 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", str);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) throws PackageManager.NameNotFoundException {
            LogUtil.d("FeedbackActivity", " onShowFileChooser");
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.feedbackl = valueCallback;
            String strM = d.m(feedbackActivity.feedbackc);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setPackage(strM);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("image/*");
            Intent intentCreateChooser = Intent.createChooser(intent, "");
            try {
                LogUtil.d("FeedbackActivity", "onShowFileChooser -> DocPackageName:" + strM);
                FeedbackActivity.this.startActivityForResult(intentCreateChooser, 2);
                return true;
            } catch (SecurityException e) {
                LogUtil.e("FeedbackActivity", "onShowFileChooser -> startActivity error:" + e);
                return true;
            }
        }
    }

    public class feedbackm extends WebViewClient {
        public feedbackm() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            String str2 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", "onPageFinished");
            super.onPageFinished(webView, str);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            if (!feedbackActivity.h && !feedbackActivity.feedbackp) {
                if (feedbackActivity.feedbacko) {
                    feedbackActivity.feedbacko = false;
                }
            } else {
                feedbackActivity.h = false;
                FeedbackActivity feedbackActivity2 = FeedbackActivity.this;
                if (feedbackActivity2.feedbackp) {
                    feedbackActivity2.feedbackj.feedbacka(1);
                    FeedbackActivity.this.feedbackp = false;
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String str2 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", "onPageStarted url=" + str);
            webView.resumeTimers();
            FeedbackActivity.this.feedbacko = true;
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            if (!feedbackActivity.feedbackq) {
                feedbackActivity.feedbackj.feedbacka(0);
                return;
            }
            feedbackActivity.feedbackq = false;
            FeedbackActivity feedbackActivity2 = FeedbackActivity.this;
            if (feedbackActivity2.feedbackp) {
                feedbackActivity2.feedbackj.feedbacka(0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            String str3 = "onReceivedError,errcode=" + i + " description=" + str;
            String str4 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", str3);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.f105feedbackg = str2;
            feedbackActivity.h = true;
            FeedbackActivity.this.feedbackr.sendEmptyMessage(112);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) throws Resources.NotFoundException {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            FeedbackActivity.this.feedbackj.feedbacka(2);
            LogUtil.d("FeedbackActivity", "onReceivedSslError:" + sslError.toString());
            FeedbackActivity.this.h = true;
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            if (feedbackActivity.a == null) {
                String string = feedbackActivity.getString(R.string.color_runtime_sslverify_title);
                String string2 = feedbackActivity.getString(R.string.color_runtime_sslverify_msg);
                String string3 = feedbackActivity.getString(R.string.color_runtime_sslverify_continue);
                String string4 = feedbackActivity.getString(R.string.color_runtime_sslverify_cancel);
                g7q g7qVar = new g7q(feedbackActivity);
                a7q a7qVar = new a7q(feedbackActivity);
                b8q b8qVar = new b8q(feedbackActivity);
                feedbackg.feedbacke feedbackeVar = new feedbackg.feedbacke(feedbackActivity);
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(string)) {
                    bundle.putString("TITLE", string);
                }
                if (!TextUtils.isEmpty(string2)) {
                    bundle.putString("MESSAGE", string2);
                }
                if (!TextUtils.isEmpty(string3)) {
                    bundle.putString("POSITIVE", string3);
                }
                if (!TextUtils.isEmpty(string4)) {
                    bundle.putString("NEGATIVE", string4);
                }
                feedbackeVar.i = bundle;
                feedbackeVar.k = a7qVar;
                feedbackeVar.j = g7qVar;
                feedbackeVar.l = b8qVar;
                feedbackActivity.a = feedbackeVar;
            }
            feedbackActivity.a.show();
            feedbackActivity.a.b(feedbackActivity.feedbacku);
            feedbackActivity.a.a(feedbackActivity);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebView webView2 = FeedbackActivity.this.feedbacka;
            if (webView2 == null) {
                return false;
            }
            ((ViewGroup) webView2.getParent()).removeView(FeedbackActivity.this.feedbacka);
            FeedbackActivity.this.feedbacka.destroy();
            FeedbackActivity.this.feedbacka = null;
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = FeedbackActivity.o;
            LogUtil.d("FeedbackActivity", "shouldOverrideUrlLoading url=" + str);
            return false;
        }
    }

    public static class feedbackn extends Handler {
        public WeakReference<FeedbackActivity> feedbacka;

        public class feedbacka implements ValueCallback<String> {
            public final /* synthetic */ FeedbackActivity feedbacka;

            public feedbacka(feedbackn feedbacknVar, FeedbackActivity feedbackActivity) {
                this.feedbacka = feedbackActivity;
            }

            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
                if (!"FALSE".equalsIgnoreCase(str)) {
                    this.feedbacka.finish();
                    return;
                }
                FeedbackActivity feedbackActivity = this.feedbacka;
                if (!feedbackActivity.feedbackh) {
                    feedbackActivity.feedbackq = true;
                }
                this.feedbacka.feedbacka.evaluateJavascript("javascript:h5Route()", new com.customer.feedback.sdk.activity.feedbacka(this));
            }
        }

        public /* synthetic */ feedbackn(FeedbackActivity feedbackActivity, feedbacke feedbackeVar) {
            this(feedbackActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ContainerView containerView;
            ContainerView containerView2;
            super.handleMessage(message);
            int i = message.what;
            WeakReference<FeedbackActivity> weakReference = this.feedbacka;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            FeedbackActivity feedbackActivity = this.feedbacka.get();
            if (i == 0) {
                if (feedbackActivity == null || (containerView = feedbackActivity.feedbackj) == null) {
                    return;
                }
                containerView.feedbacka(0);
                return;
            }
            if (i == 1) {
                if (feedbackActivity == null || (containerView2 = feedbackActivity.feedbackj) == null) {
                    return;
                }
                containerView2.feedbacka(1);
                return;
            }
            if (i == 116) {
                if (feedbackActivity != null) {
                    boolean zO = d.o();
                    ArrayList<Integer> arrayList = (ArrayList) message.obj;
                    String str = FeedbackActivity.o;
                    feedbackActivity.feedbacka(zO, arrayList);
                    return;
                }
                return;
            }
            if (i != 1010) {
                if (i == 1011) {
                    feedbackActivity.feedbackx = !((Boolean) message.obj).booleanValue();
                    feedbackActivity.feedbackw = true;
                    if (feedbackActivity.feedbackw) {
                        feedbackActivity.feedbackw = false;
                        if (!feedbackActivity.feedbackh && feedbackActivity.feedbackx) {
                            feedbackActivity.feedbackh = true;
                        }
                        feedbackActivity.feedbackr.sendEmptyMessage(1010);
                    }
                    LogUtil.d("FeedbackActivity", "openFeedbackRedirect=" + feedbackActivity.feedbackx);
                    return;
                }
                switch (i) {
                    case 112:
                        feedbackActivity.getString(R.string.no_network_connect_str);
                        String str2 = FeedbackActivity.o;
                        LogUtil.d("FeedbackActivity", "showNoNetworkView");
                        ContainerView containerView3 = feedbackActivity.feedbackj;
                        if (containerView3 != null) {
                            containerView3.feedbacka(2);
                            break;
                        }
                        break;
                    case 113:
                        String str3 = (String) message.obj;
                        if (feedbackActivity.l == null) {
                            feedbackActivity.feedbacka(str3);
                            if (!TextUtils.isEmpty(str3)) {
                                feedbackActivity.m.loadUrl(str3);
                                if (!TextUtils.isEmpty(z6q.b()) && !str3.startsWith(z6q.b())) {
                                    d.j(d.o(), feedbackActivity.m);
                                }
                            }
                            if (feedbackActivity.c) {
                                feedbackActivity.feedbackj.setVisibility(8);
                                break;
                            }
                        }
                        break;
                    case 114:
                        WebView webView = feedbackActivity.feedbacka;
                        if (webView != null) {
                            webView.evaluateJavascript("javascript:isHome()", new feedbacka(this, feedbackActivity));
                            break;
                        }
                        break;
                }
                return;
            }
            WebView webView2 = feedbackActivity.feedbacka;
            if (webView2 != null) {
                feedbackActivity.feedbackb = webView2.getSettings();
                feedbackActivity.feedbackd = HeaderInfoHelper.getHeader(feedbackActivity.feedbackc);
                feedbackActivity.feedbacke = new q7q(feedbackActivity);
            }
            feedbackActivity.feedbacka(feedbackActivity.feedbackb);
            WebView webView3 = feedbackActivity.feedbacka;
            if (webView3 != null) {
                webView3.setFocusableInTouchMode(true);
                feedbackActivity.feedbacka.setFocusable(true);
                feedbackActivity.feedbacka.requestFocus();
                feedbackActivity.feedbacka.addJavascriptInterface(feedbackActivity.feedbacke, "android_feedback");
                feedbackActivity.feedbacka.setWebChromeClient(feedbackActivity.g);
                feedbackActivity.feedbacka.setWebViewClient(feedbackActivity.i);
                feedbackActivity.feedbacka.setScrollBarStyle(0);
                feedbackActivity.feedbacka.setForceDarkAllowed(false);
                feedbackActivity.feedbacka.setOverScrollMode(2);
            }
            if (d.k(feedbackActivity.getIntent(), "isOpen", false)) {
                int intExtra = 100;
                try {
                    intExtra = feedbackActivity.getIntent().getIntExtra("bright", 100);
                } catch (Exception e) {
                    LogUtil.e("FbUtils", " getIntFromIntent error " + e.getMessage());
                }
                Window window = feedbackActivity.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.screenBrightness = intExtra / 255.0f;
                window.setAttributes(attributes);
            }
            LogUtil.d("FeedbackActivity", "mRedirect=" + feedbackActivity.feedbackh);
            if (d.k(feedbackActivity.getIntent(), "fromNotification", false)) {
                String str4 = c7q.a + c7q.d;
                WebView webView4 = feedbackActivity.feedbacka;
                if (webView4 != null) {
                    webView4.loadUrl(str4, feedbackActivity.feedbackd);
                    return;
                }
                return;
            }
            if (!feedbackActivity.feedbackh) {
                WebView webView5 = feedbackActivity.feedbacka;
                if (webView5 != null) {
                    webView5.loadUrl(FeedbackActivity.o, feedbackActivity.feedbackd);
                    return;
                }
                return;
            }
            if (feedbackActivity.feedbacka != null) {
                String str5 = feedbackActivity.feedbacki;
                String str6 = c7q.a;
                if (TextUtils.isEmpty(str5)) {
                    str5 = "/feedback?homeNull=true";
                }
                String str7 = c7q.a + str5;
                LogUtil.d("FeedbackActivity", "redirect url -> " + str7);
                feedbackActivity.feedbacka.loadUrl(str7, feedbackActivity.feedbackd);
            }
        }

        public feedbackn(FeedbackActivity feedbackActivity) {
            this.feedbacka = new WeakReference<>(feedbackActivity);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Locale localeF = d.f();
        Locale.setDefault(localeF);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeF);
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        h8q h8qVar;
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            return;
        }
        if (i == 2) {
            if (this.feedbackl == null) {
                return;
            }
            this.feedbackl.onReceiveValue((intent == null || i2 != -1 || intent.getData() == null) ? null : new Uri[]{intent.getData()});
            this.feedbackl = null;
            return;
        }
        if (i == 3) {
            if (this.feedbackm == null) {
                return;
            }
            this.feedbackm.onReceiveValue((intent == null || i2 != -1 || intent.getData() == null) ? null : new Uri[]{intent.getData()});
            this.feedbackm = null;
            return;
        }
        if (i != 1002 || (h8qVar = this.feedbackn) == null || this.b) {
            return;
        }
        h8qVar.a();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.c) {
            finish();
        }
        if (feedbackf()) {
            return;
        }
        try {
            WebView webView = this.feedbacka;
            String url = webView == null ? "" : webView.getUrl();
            if (!TextUtils.isEmpty(url) && !"file:///android_asset/feedback_html/err.html".equalsIgnoreCase(url) && url.startsWith(o)) {
                if (this.feedbackj.getCurrentShowViewType() == 2) {
                    this.feedbackp = true;
                }
                this.feedbackr.sendEmptyMessage(114);
                return;
            }
            if (hasWindowFocus()) {
                super.onBackPressed();
            } else {
                finish();
            }
        } catch (Exception e) {
            LogUtil.e("FeedbackActivity", "exceptionInfo：" + e);
            finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        feedbackg.feedbacke feedbackeVar;
        super.onConfigurationChanged(configuration);
        LogUtil.d("FeedbackActivity", "onConfigurationChanged");
        int i = z6q.j;
        LogUtil.d("FbUtils", " isNightMode ,mode = " + i);
        boolean zB = i != 0 ? i != 1 ? f7q.b(configuration) : false : true;
        if (this.feedbacku ^ zB) {
            feedbackg.feedbacke feedbackeVar2 = this.feedbackz;
            if (feedbackeVar2 != null) {
                feedbackeVar2.b(zB);
            }
            h8q h8qVar = this.feedbackn;
            if (h8qVar != null && (feedbackeVar = h8qVar.c) != null) {
                feedbackeVar.b(zB);
            }
            feedbackg.feedbacke feedbackeVar3 = this.a;
            if (feedbackeVar3 != null) {
                feedbackeVar3.b(zB);
            }
        }
        if (this.feedbacka != null && zB != this.feedbacku) {
            LogUtil.d("FeedbackActivity", "javascript:setWebNightMode()");
            this.feedbacka.evaluateJavascript("javascript:setWebNightMode()", null);
            feedbacka(zB, (ArrayList<Integer>) null);
            this.feedbackj.feedbacka(zB);
            ContainerView containerView = this.l;
            if (containerView != null) {
                containerView.feedbacka(zB);
            }
            this.feedbacku = zB;
            this.feedbackv.setBackgroundColor(zB ? this.feedbacky : this.feedbackk);
            if (!feedbacke() || this.m == null) {
                d.j(this.feedbacku, this.m);
            } else {
                feedbacka();
                this.m.reload();
            }
        }
        feedbackg.feedbacke feedbackeVar4 = this.feedbackz;
        if (feedbackeVar4 != null) {
            feedbackeVar4.a(this);
        }
        feedbackg.feedbacke feedbackeVar5 = this.a;
        if (feedbackeVar5 != null) {
            feedbackeVar5.a(this);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.feedbackc = getApplicationContext();
        feedbackg();
        getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, this.e);
        LogUtil.d("FeedbackActivity", "onCreate");
        this.feedbacku = d.o();
        setContentView(R.layout.feedback_activity);
        this.feedbackk = getResources().getColor(R.color.feedback_background_color);
        feedbacka(this.feedbacku, (ArrayList<Integer>) null);
        WebView.setWebContentsDebuggingEnabled(false);
        this.feedbackv = (FrameLayout) findViewById(R.id.container);
        ContainerView containerView = (ContainerView) findViewById(R.id.containerview);
        this.feedbackj = containerView;
        this.feedbacka = containerView.getContentView();
        this.feedbackj.feedbacka(this.feedbacku);
        int i = Build.VERSION.SDK_INT;
        getWindow().getDecorView().setForceDarkAllowed(false);
        this.feedbackv.setBackgroundColor(this.feedbacku ? ViewCompat.MEASURED_STATE_MASK : this.feedbackk);
        this.feedbackj.setReloadListener(new feedbackh());
        this.feedbackj.f106feedbackg.setOnClickListener(new feedbacki());
        if (i > 29) {
            h8q h8qVar = new h8q(this, new feedbackj());
            this.feedbackn = h8qVar;
            if (!this.b) {
                h8qVar.a();
            }
        } else {
            feedbackc();
        }
        if (i >= 30) {
            getWindow().getDecorView().findViewById(android.R.id.content).setOnApplyWindowInsetsListener(new j7q(this));
        }
        z6q.E = this.f;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        feedbackg.feedbacke feedbackeVar;
        LogUtil.d("FeedbackActivity", "onDestroy");
        super.onDestroy();
        feedbackg.feedbacke feedbackeVar2 = this.feedbackz;
        if (feedbackeVar2 != null) {
            feedbackeVar2.cancel();
        }
        feedbackg.feedbacke feedbackeVar3 = this.a;
        if (feedbackeVar3 != null) {
            feedbackeVar3.cancel();
        }
        h8q h8qVar = this.feedbackn;
        if (h8qVar != null && (feedbackeVar = h8qVar.c) != null) {
            feedbackeVar.cancel();
        }
        HeaderInfoHelper.setAppCode(null);
        try {
            WebView webView = this.feedbacka;
            if (webView != null) {
                webView.stopLoading();
                this.feedbacka.setWebChromeClient(null);
                this.feedbacka.setWebViewClient(null);
                this.feedbacka.clearFormData();
                this.feedbacka.clearHistory();
                this.feedbacka.clearFocus();
                ContainerView containerView = this.feedbackj;
                containerView.removeView(containerView.feedbackk);
                this.feedbacka.destroy();
            }
            feedbackb();
            this.feedbackn = null;
            this.feedbacka = null;
            this.feedbackb = null;
            this.feedbacke = null;
            this.feedbackf = null;
            this.feedbackj = null;
            this.feedbacks = null;
        } catch (Exception e) {
            LogUtil.e("FeedbackActivity", "exceptionInfo：" + e);
        }
        getContentResolver().unregisterContentObserver(this.e);
        z6q.E = null;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        h8q h8qVar = this.feedbackn;
        if (h8qVar != null) {
            ArrayList arrayList = new ArrayList();
            if (1001 == i) {
                boolean z = true;
                int i2 = 0;
                for (int i3 : iArr) {
                    if (i3 != 0 && h8q.d.containsKey(strArr[i2])) {
                        if (!h8qVar.a.shouldShowRequestPermissionRationale(strArr[i2])) {
                            arrayList.add(strArr[i2]);
                        }
                        z = false;
                    }
                    i2++;
                }
                if (z) {
                    h8q.a aVar = h8qVar.b;
                    if (aVar != null) {
                        FeedbackActivity.this.feedbackc();
                    }
                } else if (arrayList.isEmpty()) {
                    h8qVar.a.finish();
                } else {
                    LogUtil.d("PermissionUtils", "showGuideSettingsDialog");
                    StringBuilder sb = new StringBuilder();
                    String string = h8qVar.a.getString(R.string.caesura_sign);
                    int size = arrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        HashMap<String, Integer> map = h8q.d;
                        if (map.get(arrayList.get(i4)) != null) {
                            sb.append(h8qVar.a.getString(map.get(arrayList.get(i4)).intValue()));
                            if (i4 != size - 1) {
                                sb.append(string);
                            }
                        }
                    }
                    if (h8qVar.c == null) {
                        String strB = d.b(h8qVar.a.getApplicationContext());
                        FeedbackActivity feedbackActivity = h8qVar.a;
                        String string2 = feedbackActivity.getString(R.string.color_runtime_warning_dialog_title, strB);
                        FeedbackActivity feedbackActivity2 = h8qVar.a;
                        String string3 = feedbackActivity2.getString(R.string.color_runtime_warning_dialog_disc, feedbackActivity2.getString(R.string.feedback_app_name), sb.toString());
                        String string4 = feedbackActivity.getString(R.string.color_runtime_warning_dialog_ok);
                        String string5 = feedbackActivity.getString(R.string.color_runtime_warning_dialog_cancel);
                        e8q e8qVar = new e8q(h8qVar);
                        c8q c8qVar = new c8q(h8qVar);
                        a8q a8qVar = new a8q(h8qVar);
                        feedbackg.feedbacke feedbackeVar = new feedbackg.feedbacke(feedbackActivity);
                        Bundle bundle = new Bundle();
                        if (!TextUtils.isEmpty(string2)) {
                            bundle.putString("TITLE", string2);
                        }
                        if (!TextUtils.isEmpty(string3)) {
                            bundle.putString("MESSAGE", string3);
                        }
                        if (!TextUtils.isEmpty(string4)) {
                            bundle.putString("POSITIVE", string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            bundle.putString("NEGATIVE", string5);
                        }
                        feedbackeVar.i = bundle;
                        feedbackeVar.k = c8qVar;
                        feedbackeVar.j = e8qVar;
                        feedbackeVar.l = a8qVar;
                        h8qVar.c = feedbackeVar;
                    }
                    h8qVar.c.show();
                }
            }
        }
        this.b = false;
    }

    @Override // android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        feedbackg.feedbacke feedbackeVar;
        LogUtil.d("FeedbackActivity", Constants.JS_ACTION_ON_RESUME);
        super.onResume();
        boolean zO = d.o();
        this.feedbacku = zO;
        feedbackg.feedbacke feedbackeVar2 = this.feedbackz;
        if (feedbackeVar2 != null) {
            feedbackeVar2.b(zO);
        }
        feedbackg.feedbacke feedbackeVar3 = this.a;
        if (feedbackeVar3 != null) {
            feedbackeVar3.b(zO);
        }
        h8q h8qVar = this.feedbackn;
        if (h8qVar != null && (feedbackeVar = h8qVar.c) != null) {
            feedbackeVar.b(zO);
        }
        boolean z = this.feedbacku;
        if (this.feedbackj.feedbackw ^ z) {
            this.feedbackv.setBackgroundColor(z ? this.feedbacky : this.feedbackk);
            this.feedbackj.feedbacka(this.feedbacku);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        super.setRequestedOrientation(i);
    }

    public final void feedbacka(boolean z, ArrayList<Integer> arrayList) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        this.feedbacky = z6q.e();
        if (arrayList == null || arrayList.size() != 4) {
            iIntValue = this.feedbackk;
            iIntValue2 = this.feedbacky;
            iIntValue3 = iIntValue;
            iIntValue4 = iIntValue2;
        } else {
            iIntValue = arrayList.get(0).intValue();
            iIntValue2 = arrayList.get(1).intValue();
            iIntValue3 = arrayList.get(2).intValue();
            iIntValue4 = arrayList.get(3).intValue();
        }
        LogUtil.d("FeedbackActivity", "setStatusBar");
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        if (z) {
            iIntValue = iIntValue2;
        }
        if (!z) {
            iIntValue4 = iIntValue3;
        }
        int i = d.p(this) ? 5888 : 1280;
        window.setNavigationBarColor(iIntValue4);
        window.setStatusBarColor(iIntValue);
        window.getDecorView().setSystemUiVisibility(z ? i & (-8193) : i | 8192);
    }

    public final void feedbackb() {
        WebView webView = this.m;
        if (webView != null) {
            webView.clearFormData();
            this.m.clearHistory();
            this.m.clearFocus();
            this.m.destroy();
            ContainerView containerView = this.l;
            if (containerView != null) {
                containerView.removeView(containerView.feedbackk);
                this.feedbackv.removeView(this.l);
            }
            this.m = null;
            this.l = null;
            this.n = null;
        }
    }

    public void feedbackc() {
        if (d.n() && !z6q.o) {
            LogUtil.d("FeedbackActivity", "isExpVersion");
            feedbackd();
            return;
        }
        boolean z = z6q.m;
        boolean z2 = z6q.n;
        char c = 0;
        boolean zB = i8q.b(this, "key_privacy_behavior_agree", false);
        LogUtil.d("FeedbackActivity", "hasInternetPermission: " + z + ", hasImageAccessPermission: " + z2 + ", hasInnerAccess: " + zB);
        if ((z && z2) || zB) {
            feedbackd();
            return;
        }
        if (z) {
            c = 2;
        } else if (z2) {
            c = 1;
        }
        SoftReference<z6q.d> softReference = z6q.f(this).b;
        this.feedbacks = softReference != null ? softReference.get() : null;
        SoftReference<z6q.c> softReference2 = z6q.f(this).c;
        this.feedbackt = softReference2 != null ? softReference2.get() : null;
        if (this.feedbackz == null) {
            String strB = d.b(this);
            String string = getString(R.string.dialog_permission_internet_and_image, strB);
            if (c == 1) {
                string = getString(R.string.dialog_permission_internet, strB);
            } else if (c == 2) {
                string = getString(R.string.dialog_permission_image, strB);
            }
            String string2 = getString(R.string.dialog_permission_title);
            String string3 = getString(R.string.dialog_confirm);
            String string4 = getString(R.string.color_runtime_sslverify_cancel);
            w7q w7qVar = new w7q(this);
            r7q r7qVar = new r7q(this);
            m7q m7qVar = new m7q(this);
            feedbackg.feedbacke feedbackeVar = new feedbackg.feedbacke(this);
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(string2)) {
                bundle.putString("TITLE", string2);
            }
            if (!TextUtils.isEmpty(string)) {
                bundle.putString("MESSAGE", string);
            }
            if (!TextUtils.isEmpty(string3)) {
                bundle.putString("POSITIVE", string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                bundle.putString("NEGATIVE", string4);
            }
            feedbackeVar.i = bundle;
            feedbackeVar.k = r7qVar;
            feedbackeVar.j = w7qVar;
            feedbackeVar.l = m7qVar;
            this.feedbackz = feedbackeVar;
        }
        this.feedbackz.show();
        this.feedbackz.a(this);
    }

    public final void feedbackd() {
        this.feedbackj.feedbacka(0);
        if (!NetworkUtil.hasNetworkConnect(this.feedbackc)) {
            this.feedbackr.sendEmptyMessageDelayed(112, 1000L);
            return;
        }
        Intent intent = getIntent();
        String strC = "";
        try {
            strC = d.c(intent, "AppCode");
            this.feedbackh = d.k(intent, "redirect_to_feedback", false);
            this.feedbacki = d.c(intent, "target_page");
            d.c(intent, "intent_app_version");
            if (getIntent().getData() != null) {
                String queryParameter = getIntent().getData().getQueryParameter(TypedValues.AttributesType.S_TARGET);
                LogUtil.d("FeedbackActivity", "targetPage -> " + queryParameter);
                if ("feedback".equals(queryParameter)) {
                    this.feedbackh = true;
                    String str = c7q.a;
                    this.feedbacki = "/feedback?homeNull=true&ignoreOnlineService=true";
                }
            }
        } catch (Exception e) {
            LogUtil.e("FeedbackActivity", "exceptionInfo：" + e);
        }
        HeaderInfoHelper.setAppCode(strC);
        LogUtil.d("FeedbackActivity", "initParam AppCode = " + strC);
        o = c7q.a;
        new Thread(new y7q(getApplicationContext(), this.feedbackr)).start();
    }

    public final boolean feedbacke() {
        return (TextUtils.isEmpty(this.n) || TextUtils.isEmpty(z6q.b()) || !this.n.startsWith(z6q.b())) ? false : true;
    }

    public final boolean feedbackf() {
        WebView webView = this.m;
        if (webView == null) {
            return false;
        }
        if (webView.canGoBack()) {
            this.m.goBack();
            return true;
        }
        feedbackb();
        return true;
    }

    public void feedbackg() {
        z6q z6qVarF = z6q.f(this.feedbackc);
        if (Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", 0) == 1) {
            setRequestedOrientation(z6qVarF.e);
        } else {
            setRequestedOrientation(z6qVarF.d);
        }
    }

    public final void feedbacka(WebSettings webSettings) {
        if (webSettings != null) {
            String version = HeaderInfoHelper.getVersion();
            Context context = z6q.f;
            String str = "/FB-OS " + version + "/FB-SDK-VERSION 14.0.6";
            LogUtil.d("FeedbackActivity", "ua -> " + str);
            webSettings.setUserAgentString(webSettings.getUserAgentString() + str);
            webSettings.setJavaScriptEnabled(true);
            webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
            webSettings.setSaveFormData(true);
            webSettings.setCacheMode(-1);
            webSettings.setAllowContentAccess(false);
            webSettings.setAllowFileAccess(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setTextSize(WebSettings.TextSize.NORMAL);
            webSettings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        }
    }

    public final void feedbacka() {
        if (feedbacke()) {
            if (this.feedbacku) {
                this.m.addJavascriptInterface(new feedbacka(), "HeytapTheme");
            } else {
                this.m.removeJavascriptInterface("HeytapTheme");
            }
        }
    }

    public final void feedbacka(String str) {
        this.n = str;
        if (this.m != null) {
            feedbackf();
        }
        ContainerView containerView = new ContainerView(this);
        this.l = containerView;
        WebView contentView = containerView.getContentView();
        this.m = contentView;
        feedbacka(contentView.getSettings());
        this.feedbackf = new j8q();
        this.m.getSettings().setDomStorageEnabled(z6q.x);
        this.m.setOverScrollMode(2);
        feedbacka();
        this.m.addJavascriptInterface(this.feedbackf, FeedbackThirdWebManager.getInstance().getThirdWebInterfaceName());
        this.l.feedbacka(this.feedbacku);
        this.l.setBackClick(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yj7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.feedbacka(view);
            }
        });
        this.l.setReloadListener(new feedbackb());
        ContainerView containerView2 = this.l;
        containerView2.f106feedbackg.setOnClickListener(new feedbackc());
        this.m.setWebViewClient(new feedbackd());
        this.m.setWebChromeClient(new feedbackf());
        this.feedbackv.addView(this.l, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void feedbacka(View view) {
        onBackPressed();
    }
}
