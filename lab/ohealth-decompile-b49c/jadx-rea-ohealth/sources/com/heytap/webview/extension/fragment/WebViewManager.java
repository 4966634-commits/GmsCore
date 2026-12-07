package com.heytap.webview.extension.fragment;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.webview.extension.jsapi.JsApiManager;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.ufp;
import com.oplus.aiunit.vision.uvc;
import com.oplus.aiunit.vision.ybn;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.bm.Languages;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001-B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0087\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0013J)\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001cJ\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u001cJ\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u001cJ'\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0001H\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b+\u0010,R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/heytap/webview/extension/fragment/WebViewManager;", "", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "<init>", "(Lcom/oplus/aiunit/vision/ls9;)V", "", "methodName", "arguments", "callbackId", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "batch", "", "invokeBatch", "(Ljava/lang/String;)V", "broadcast", "registerBroadcastReceiver", "(Ljava/lang/String;Ljava/lang/String;)V", "removeBroadcastReceiver", "Landroid/webkit/WebView;", "webView", "Landroid/os/Bundle;", "savedInstanceState", "j", "(Landroid/webkit/WebView;Landroid/os/Bundle;Landroid/os/Bundle;)V", CmcdData.STREAM_TYPE_LIVE, "()V", "outState", "o", "(Landroid/os/Bundle;)V", "n", CmcdData.OBJECT_TYPE_MANIFEST, "k", "", "instanceId", Languages.ANY, CmcdData.STREAMING_FORMAT_HLS, "(JLjava/lang/String;Ljava/lang/Object;)V", "Lorg/json/JSONArray;", TtmlNode.TAG_P, "(Lorg/json/JSONArray;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/os/Bundle;Landroid/os/Bundle;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ls9;", "b", "Landroid/webkit/WebView;", "c", "J", "Lcom/heytap/webview/extension/jsapi/JsApiManager;", "d", "Lcom/heytap/webview/extension/jsapi/JsApiManager;", "jsApiManager", "", "e", "Ljava/util/Map;", "broadcastReceivers", "f", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebViewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewManager.kt\ncom/heytap/webview/extension/fragment/WebViewManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: classes7.dex */
public final class WebViewManager {

    @NotNull
    public static final List<WebViewManager> g = new ArrayList();

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ls9 fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public WebView webView;

    /* renamed from: c, reason: from kotlin metadata */
    public long instanceId;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public JsApiManager jsApiManager;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> broadcastReceivers;

    public WebViewManager(@Nullable ls9 ls9Var) {
        this.fragment = ls9Var;
        this.jsApiManager = ls9Var != null ? new JsApiManager(ls9Var) : null;
        this.broadcastReceivers = new LinkedHashMap();
    }

    @JavascriptInterface
    public final void broadcast(@NotNull final String broadcast, @NotNull final String arguments) {
        Intrinsics.checkNotNullParameter(broadcast, "broadcast");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        ybn.n(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebViewManager.broadcast.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (ufp.a.a()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("url: ");
                    WebView webView = WebViewManager.this.webView;
                    sb.append(webView != null ? webView.getUrl() : null);
                    sb.append(" \n send broadcast: ");
                    sb.append(broadcast);
                    sb.append(" \n arguments: ");
                    sb.append(arguments);
                    Log.d("JSAPI-Broadcast", sb.toString());
                }
                for (WebViewManager webViewManager : WebViewManager.g) {
                    String str = (String) webViewManager.broadcastReceivers.get(broadcast);
                    if (str != null) {
                        WebViewManager webViewManager2 = WebViewManager.this;
                        String str2 = broadcast;
                        String str3 = arguments;
                        if (ufp.a.a()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("url: ");
                            WebView webView2 = webViewManager2.webView;
                            sb2.append(webView2 != null ? webView2.getUrl() : null);
                            sb2.append(" \n receive broadcast: ");
                            sb2.append(str2);
                            sb2.append(" \n arguments: ");
                            sb2.append(str3);
                            Log.d("JSAPI-Broadcast", sb2.toString());
                        }
                        String str4 = "window.HeytapJsApi.broadcastReceiver('" + str + "', " + str3 + ");";
                        WebView webView3 = webViewManager.webView;
                        if (webView3 != null) {
                            webView3.evaluateJavascript(str4, null);
                        }
                    }
                }
            }
        }, 1, null);
    }

    public final void h(long instanceId, @NotNull String callbackId, @NotNull Object any) {
        WebView webView;
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(any, "any");
        if (instanceId != this.instanceId || (webView = this.webView) == null) {
            return;
        }
        webView.evaluateJavascript("window.HeytapJsApi.callback('" + callbackId + "', " + any + ");", null);
    }

    public final void i(Bundle arguments, Bundle savedInstanceState) {
        Uri uri;
        WebView webView;
        WebView webView2;
        if (savedInstanceState != null && (webView2 = this.webView) != null) {
            webView2.restoreState(savedInstanceState);
        }
        if (arguments == null || (uri = (Uri) arguments.getParcelable("$webext_fragment_uri")) == null || (webView = this.webView) == null) {
            return;
        }
        webView.loadUrl(uri.toString());
    }

    @JavascriptInterface
    public final boolean invoke(@Nullable final String methodName, @Nullable final String arguments, @Nullable final String callbackId) {
        ybn.n(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebViewManager.invoke.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                js9 uvcVar;
                if (ufp.a.a()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("url: ");
                    WebView webView = WebViewManager.this.webView;
                    sb.append(webView != null ? webView.getUrl() : null);
                    sb.append(" \n method: ");
                    sb.append(methodName);
                    sb.append(" \n arguments: ");
                    sb.append(arguments);
                    Log.d("JSAPI-Executor", sb.toString());
                }
                String str = callbackId;
                if (str != null) {
                    WebViewManager webViewManager = WebViewManager.this;
                    uvcVar = new SimpleCallback(webViewManager.instanceId, str, webViewManager, methodName);
                } else {
                    uvcVar = new uvc();
                }
                JsApiManager jsApiManager = WebViewManager.this.jsApiManager;
                if (jsApiManager != null) {
                    jsApiManager.b(methodName, arguments, uvcVar);
                }
            }
        }, 1, null);
        return true;
    }

    @JavascriptInterface
    public final void invokeBatch(@Nullable final String batch) {
        if (batch != null) {
            ybn.a.q(new Function0<JSONArray>() { // from class: com.heytap.webview.extension.fragment.WebViewManager$invokeBatch$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final JSONArray invoke() {
                    return new JSONArray(batch);
                }
            }, new Function1<JSONArray, Unit>() { // from class: com.heytap.webview.extension.fragment.WebViewManager$invokeBatch$1$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JSONArray jSONArray) {
                    invoke2(jSONArray);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable JSONArray jSONArray) {
                    WebViewManager webViewManager;
                    ls9 ls9Var;
                    FragmentActivity activity;
                    if (jSONArray == null || (ls9Var = (webViewManager = this.this$0).fragment) == null || (activity = ls9Var.getActivity()) == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(activity, "activity");
                    webViewManager.p(jSONArray);
                }
            });
        }
    }

    public final void j(@NotNull WebView webView, @Nullable Bundle arguments, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
        this.instanceId = 0L;
        this.broadcastReceivers.clear();
        webView.addJavascriptInterface(this, "HeytapNativeApi");
        i(arguments, savedInstanceState);
        g.add(this);
    }

    public final void k() {
        try {
            this.instanceId = 0L;
            g.remove(this);
            this.broadcastReceivers.clear();
            WebView webView = this.webView;
            if (webView != null) {
                webView.removeJavascriptInterface("HeytapNativeApi");
                webView.stopLoading();
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.clearHistory();
                webView.destroy();
            }
            this.webView = null;
            this.jsApiManager = null;
            this.fragment = null;
            Log.d("JSAPI-Executor", "内存泄漏逻辑验证");
        } catch (Throwable unused) {
        }
    }

    public final void l() {
        if (this.webView != null) {
            this.instanceId = SystemClock.uptimeMillis();
            this.broadcastReceivers.clear();
        }
    }

    public final void m() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.onPause();
        }
    }

    public final void n() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.onResume();
        }
    }

    public final void o(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        WebView webView = this.webView;
        if (webView != null) {
            webView.saveState(outState);
        }
    }

    public final void p(JSONArray batch) {
        WebViewManager webViewManager;
        js9 uvcVar;
        try {
            int length = batch.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObjectOptJSONObject = batch.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(HttpHeaders.METHOD) : null;
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("arguments") : null;
                String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("callback_id") : null;
                if (strOptString2 != null) {
                    webViewManager = this;
                    uvcVar = new SimpleCallback(this.instanceId, strOptString2, webViewManager, strOptString);
                } else {
                    webViewManager = this;
                    uvcVar = new uvc();
                }
                if (ufp.a.a()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("url: ");
                    WebView webView = webViewManager.webView;
                    sb.append(webView != null ? webView.getUrl() : null);
                    sb.append(" \n method: ");
                    sb.append(strOptString);
                    sb.append(" \n arguments: ");
                    sb.append(jSONObjectOptJSONObject2);
                    Log.d("JSAPI-Executor", sb.toString());
                }
                JsApiManager jsApiManager = webViewManager.jsApiManager;
                if (jsApiManager != null) {
                    jsApiManager.d(strOptString, jSONObjectOptJSONObject2, uvcVar);
                }
                i++;
                this = webViewManager;
            }
        } catch (Exception unused) {
            Log.e("JSAPI-Executor", "processBatch error ...");
        }
    }

    @JavascriptInterface
    public final void registerBroadcastReceiver(@NotNull final String broadcast, @NotNull final String callbackId) {
        Intrinsics.checkNotNullParameter(broadcast, "broadcast");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        ybn.n(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebViewManager.registerBroadcastReceiver.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (ufp.a.a()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("url: ");
                    WebView webView = WebViewManager.this.webView;
                    sb.append(webView != null ? webView.getUrl() : null);
                    sb.append(" \n register broadcast: ");
                    sb.append(broadcast);
                    Log.d("JSAPI-Broadcast", sb.toString());
                }
                WebViewManager.this.broadcastReceivers.put(broadcast, callbackId);
            }
        }, 1, null);
    }

    @JavascriptInterface
    public final void removeBroadcastReceiver(@NotNull final String broadcast) {
        Intrinsics.checkNotNullParameter(broadcast, "broadcast");
        ybn.n(ybn.a, false, new Function0<Unit>() { // from class: com.heytap.webview.extension.fragment.WebViewManager.removeBroadcastReceiver.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (ufp.a.a()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("url: ");
                    WebView webView = WebViewManager.this.webView;
                    sb.append(webView != null ? webView.getUrl() : null);
                    sb.append(" \n remove broadcast: ");
                    sb.append(broadcast);
                    Log.d("JSAPI-Broadcast", sb.toString());
                }
                WebViewManager.this.broadcastReceivers.remove(broadcast);
            }
        }, 1, null);
    }
}
