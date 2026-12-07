package com.heytap.health.core.webservice.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;

/* loaded from: classes10.dex */
public class WebViewSoftKeyboardHeightFixer {
    private ViewGroup.LayoutParams layoutParams;
    private View webView;
    private int webViewHeightPrevious;
    private int windowPaddingTop;

    private WebViewSoftKeyboardHeightFixer(WebView webView, int i) {
        this.webView = webView;
        this.windowPaddingTop = i;
        webView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.oplus.aiunit.vision.cgp
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.i.lambda$new$0();
            }
        });
        this.layoutParams = webView.getLayoutParams();
    }

    public static void assist(WebView webView, int i) {
        new WebViewSoftKeyboardHeightFixer(webView, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: possiblyResizeChildOfContent, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        Rect rect = new Rect();
        this.webView.getWindowVisibleDisplayFrame(rect);
        int top = (rect.bottom - this.webView.getTop()) - this.windowPaddingTop;
        if (top != this.webViewHeightPrevious) {
            this.layoutParams.height = top;
            this.webView.requestLayout();
            this.webViewHeightPrevious = top;
        }
    }

    public static void assist(WebView webView) {
        new WebViewSoftKeyboardHeightFixer(webView, 0);
    }
}
