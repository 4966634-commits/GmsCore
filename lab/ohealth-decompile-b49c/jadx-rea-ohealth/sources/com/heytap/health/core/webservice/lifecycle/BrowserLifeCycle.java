package com.heytap.health.core.webservice.lifecycle;

import android.os.Handler;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;

/* loaded from: classes10.dex */
public final class BrowserLifeCycle implements LifecycleObserver {
    private boolean enableCache;
    private Handler handler;
    private WebView webView;

    public BrowserLifeCycle(WebView webView, Handler handler, boolean z) {
        this.handler = handler;
        this.webView = webView;
        this.enableCache = z;
    }

    private void notifyJsEvent(Lifecycle.Event event) {
        WebView webView = this.webView;
        if (webView != null) {
            if (event == Lifecycle.Event.ON_START) {
                webView.evaluateJavascript("javascript:if(window.App.lifeCycle){window.App.lifeCycle.onPageStart();}", null);
                return;
            }
            if (event == Lifecycle.Event.ON_STOP) {
                webView.evaluateJavascript("javascript:if(window.App.lifeCycle){window.App.lifeCycle.onPageStop();}", null);
            } else if (event == Lifecycle.Event.ON_RESUME) {
                webView.evaluateJavascript("javascript:if(window.App.lifeCycle){window.App.lifeCycle.onPageResume();}", null);
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                webView.evaluateJavascript("javascript:if(window.App.lifeCycle){window.App.lifeCycle.onPagePause();}", null);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestory() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.handler = null;
        }
        WebView webView = this.webView;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.webView);
            }
            this.webView.getSettings().setJavaScriptEnabled(false);
            if (!this.enableCache) {
                this.webView.clearCache(true);
            }
            this.webView.clearHistory();
            this.webView.removeAllViews();
            this.webView.destroy();
            this.webView = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        if (this.webView != null) {
            notifyJsEvent(Lifecycle.Event.ON_PAUSE);
            this.webView.onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.webView != null) {
            notifyJsEvent(Lifecycle.Event.ON_RESUME);
            this.webView.onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        notifyJsEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        notifyJsEvent(Lifecycle.Event.ON_STOP);
    }
}
