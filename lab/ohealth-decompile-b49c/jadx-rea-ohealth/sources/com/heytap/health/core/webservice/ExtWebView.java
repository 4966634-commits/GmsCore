package com.heytap.health.core.webservice;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.heytap.health.core.webservice.ExtWebView;
import com.oplus.aiunit.vision.ml0;

/* loaded from: classes10.dex */
public class ExtWebView extends WebView {
    public ExtWebView(Context context) {
        super(context);
        initWebView(context);
    }

    private void darkModeCompat() {
        if (ml0.o(getContext())) {
            if (isForceDarkAllowed()) {
                setBackgroundColor(0);
            } else {
                setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                setAlpha(0.0f);
            }
        }
    }

    private void hideOverScrollFade() {
        setOverScrollMode(2);
        setHorizontalFadingEdgeEnabled(false);
        setVerticalFadingEdgeEnabled(false);
    }

    private void initWebView(Context context) {
        hideOverScrollFade();
        setBackgroundColor(0);
        darkModeCompat();
        setLongClickable(false);
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.gc7
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ExtWebView.j(view);
            }
        });
    }

    private boolean isOnMainThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static /* synthetic */ boolean j(View view) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addJavascriptInterface$1(Object obj, String str) {
        super.addJavascriptInterface(obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$evaluateJavascript$3(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$goBack$9() {
        super.goBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadData$5(String str, String str2, String str3) {
        super.loadData(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadDataWithBaseURL$6(String str, String str2, String str3, String str4, String str5) {
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadUrl$4(String str) {
        super.loadUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reload$8() {
        super.reload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeJavascriptInterface$2(String str) {
        super.removeJavascriptInterface(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopLoading$7() {
        super.stopLoading();
    }

    private final void runOnUiThread(Runnable runnable) {
        if (isOnMainThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.webkit.WebView
    @SuppressLint({"JavascriptInterface"})
    public void addJavascriptInterface(final Object obj, final String str) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fc7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$addJavascriptInterface$1(obj, str);
            }
        });
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(final String str, @Nullable final ValueCallback<String> valueCallback) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ec7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$evaluateJavascript$3(str, valueCallback);
            }
        });
    }

    @Override // android.webkit.WebView
    public void goBack() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.yb7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$goBack$9();
            }
        });
    }

    @Override // android.webkit.WebView
    public void loadData(final String str, @Nullable final String str2, @Nullable final String str3) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zb7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$loadData$5(str, str2, str3);
            }
        });
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(@Nullable final String str, final String str2, @Nullable final String str3, @Nullable final String str4, @Nullable final String str5) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dc7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$loadDataWithBaseURL$6(str, str2, str3, str4, str5);
            }
        });
    }

    @Override // android.webkit.WebView
    public void loadUrl(final String str) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ac7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$loadUrl$4(str);
            }
        });
    }

    @Override // android.webkit.WebView
    public void reload() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cc7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$reload$8();
            }
        });
    }

    @Override // android.webkit.WebView
    @SuppressLint({"JavascriptInterface"})
    public void removeJavascriptInterface(final String str) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.bc7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$removeJavascriptInterface$2(str);
            }
        });
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hc7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$stopLoading$7();
            }
        });
    }

    public ExtWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initWebView(context);
    }

    public ExtWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initWebView(context);
    }
}
