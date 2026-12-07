package com.oplus.aiunit.vision;

import android.net.Uri;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.CallSuper;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR*\u0010\"\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010%\u001a\n #*\u0004\u0018\u00010\u00170\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010'\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/sfp;", "Landroid/webkit/WebViewClient;", "<init>", "()V", "", Constants.KEY_WEB_URL, "Landroid/webkit/WebResourceResponse;", "c", "(Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "Landroid/webkit/WebView;", "view", "shouldInterceptRequest", "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "Landroid/webkit/WebResourceRequest;", "request", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "uri", "Lcom/oplus/aiunit/vision/kk2;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/kk2;", "cacheBean", "b", "(Lcom/oplus/aiunit/vision/kk2;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "Landroid/net/Uri;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Z", "Z", "hasInit", "value", "getCacheMacro", "()Z", "setCacheMacro", "(Z)V", "cacheMacro", "kotlin.jvm.PlatformType", "Landroid/net/Uri;", "srcUri", "e", "isconfig", "Ljava/lang/Object;", "f", "Ljava/lang/Object;", "synObj", "lib_webcache_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class sfp extends WebViewClient {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean hasInit;

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean cacheMacro;

    @NotNull
    public static final sfp a = new sfp();

    /* renamed from: d, reason: from kotlin metadata */
    public static Uri srcUri = Uri.parse("");

    /* renamed from: e, reason: from kotlin metadata */
    public static boolean isconfig = true;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static Object synObj = new Object();

    @CallSuper
    public final boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        srcUri = uri;
        if (!hasInit) {
            return false;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "srcUri.toString()");
        d(string);
        isconfig = false;
        return false;
    }

    public final WebResourceResponse b(kk2 cacheBean, String url) {
        if (!cacheMacro) {
            return null;
        }
        t1b.a("WebExtCache", "request " + url);
        t1b.a("WebExtCache", "没有配置信息 ");
        return null;
    }

    @Nullable
    public final WebResourceResponse c(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        a(Uri.parse(new URL(url).getHost()));
        return b(null, url);
    }

    @Nullable
    public final kk2 d(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        synchronized (this) {
            Intrinsics.throwUninitializedPropertyAccessException("mDbhelperforSearch");
            throw null;
        }
    }

    @Override // android.webkit.WebViewClient
    @CallSuper
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        return URLUtil.isNetworkUrl(url) ? c(url) : super.shouldInterceptRequest(view, url);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(21)
    @CallSuper
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        if (URLUtil.isNetworkUrl(request.getUrl().toString())) {
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            return c(string);
        }
        return super.shouldInterceptRequest(view, request);
    }
}
