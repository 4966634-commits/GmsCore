package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/upc;", "Lcom/oplus/aiunit/vision/bgp;", "Landroid/webkit/WebView;", "webView", "<init>", "(Landroid/webkit/WebView;)V", "", "obj", "", "interfaceName", "", "c", "(Ljava/lang/Object;Ljava/lang/String;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "color", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "script", "Lkotlin/Function0;", "resultCallback", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "allow", "b", "(Z)V", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "lib_webtheme_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class upc implements bgp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WebView webView;

    public upc(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
    }

    public static final void f(String str) {
    }

    @Override // com.oplus.aiunit.vision.bgp
    public void a(int color) {
        this.webView.setBackgroundColor(color);
    }

    @Override // com.oplus.aiunit.vision.bgp
    public void b(boolean allow) {
        this.webView.setForceDarkAllowed(allow);
    }

    @Override // com.oplus.aiunit.vision.bgp
    @SuppressLint({"JavascriptInterface"})
    public void c(@NotNull Object obj, @NotNull String interfaceName) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        this.webView.addJavascriptInterface(obj, interfaceName);
    }

    @Override // com.oplus.aiunit.vision.bgp
    public void d(@Nullable String script, @NotNull Function0<Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        this.webView.evaluateJavascript(script, new ValueCallback() { // from class: com.oplus.aiunit.vision.tpc
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                upc.f((String) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bgp
    @NotNull
    public Context getContext() {
        Context context = this.webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "webView.context");
        return context;
    }
}
