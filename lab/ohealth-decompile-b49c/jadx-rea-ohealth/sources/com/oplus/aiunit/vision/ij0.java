package com.oplus.aiunit.vision;

import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.device_app_store.impl.appstore.business.store.js.AbsJsInterface;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/device_app_store/impl/appstore/business/store/js/AbsJsInterface;", "", HttpHeaders.METHOD, "param", "", "waitResult", "", "c", "(Lcom/heytap/health/device_app_store/impl/appstore/business/store/js/AbsJsInterface;Ljava/lang/String;Ljava/lang/String;Z)V", "device_app_store_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ij0 {
    public static final void c(@NotNull AbsJsInterface absJsInterface, @NotNull String method, @NotNull final String param, boolean z) {
        Intrinsics.checkNotNullParameter(absJsInterface, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        final WebView webView = absJsInterface.getWebView();
        if (webView == null || webView.getContext() == null) {
            if (z) {
                di0.a.d();
                return;
            }
            return;
        }
        Object context = webView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        if (((LifecycleOwner) context).getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            cro.g(AbsJsInterface.TAG, "[evaluateJavascript] webview is destoried and not call.");
            if (z) {
                di0.a.d();
                return;
            }
            return;
        }
        cro.a(AbsJsInterface.TAG, "[evaluateJavascript] method: " + method + ",param: " + param + ",waitResult: " + z);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("App.");
        sb.append(method);
        String str = String.format("if(%s) { %s('%s')}", Arrays.copyOf(new Object[]{sb.toString(), "App." + method, param}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        final String str2 = String.format("javascript:%s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        final ValueCallback<String> valueCallback = z ? new ValueCallback() { // from class: com.oplus.aiunit.vision.gj0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                ij0.d(param, (String) obj);
            }
        } : null;
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            webView.evaluateJavascript(str2, valueCallback);
        } else {
            webView.post(new Runnable() { // from class: com.oplus.aiunit.vision.hj0
                @Override // java.lang.Runnable
                public final void run() {
                    ij0.e(webView, str2, valueCallback);
                }
            });
        }
    }

    public static final void d(String str, String str2) {
        cro.a(AbsJsInterface.TAG, "[evaluateJavascript] onReceiveValue param:" + str);
        di0.a.d();
    }

    public static final void e(WebView webView, String str, ValueCallback valueCallback) {
        webView.evaluateJavascript(str, valueCallback);
    }
}
