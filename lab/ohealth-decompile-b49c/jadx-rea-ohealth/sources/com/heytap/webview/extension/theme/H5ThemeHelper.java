package com.heytap.webview.extension.theme;

import android.app.Activity;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.provider.Settings;
import android.webkit.WebView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.heytap.webview.extension.theme.H5ThemeHelper$darkModeListener$2;
import com.oplus.aiunit.vision.bgp;
import com.oplus.aiunit.vision.upc;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0006*\u0001)\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0003R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b%\u0010,¨\u0006."}, d2 = {"Lcom/heytap/webview/extension/theme/H5ThemeHelper;", "", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "", "needBackground", "", "f", "(Landroid/webkit/WebView;Z)V", "Lcom/oplus/aiunit/vision/bgp;", "webViewInterface", "d", "(Lcom/oplus/aiunit/vision/bgp;Z)V", "Landroid/content/res/Configuration;", "configuration", "g", "(Landroid/content/res/Configuration;)Z", "Landroid/app/Activity;", "activity", "night", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/app/Activity;Z)V", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/app/Activity;Landroid/content/res/Configuration;)V", "Lcom/heytap/webview/extension/theme/ThemeObject;", "themeObject", "j", "(Lcom/heytap/webview/extension/theme/ThemeObject;)V", "k", "(Lcom/oplus/aiunit/vision/bgp;)V", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/WeakHashMap;", "b", "Ljava/util/WeakHashMap;", "themeObjects", "c", "Z", "globalNight", "isSetNightMode", "com/heytap/webview/extension/theme/H5ThemeHelper$darkModeListener$2$a", "e", "Lkotlin/Lazy;", "()Lcom/heytap/webview/extension/theme/H5ThemeHelper$darkModeListener$2$a;", "darkModeListener", "lib_webtheme_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class H5ThemeHelper {

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean globalNight;

    /* renamed from: d, reason: from kotlin metadata */
    public static boolean isSetNightMode;

    @NotNull
    public static final H5ThemeHelper a = new H5ThemeHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final WeakHashMap<ThemeObject, Boolean> themeObjects = new WeakHashMap<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy darkModeListener = LazyKt.lazy(new Function0<H5ThemeHelper$darkModeListener$2.a>() { // from class: com.heytap.webview.extension.theme.H5ThemeHelper$darkModeListener$2

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/webview/extension/theme/H5ThemeHelper$darkModeListener$2$a", "Landroid/database/ContentObserver;", "", "selfChange", "", "onChange", "(Z)V", "lib_webtheme_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends ContentObserver {
            public a() {
                super(null);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                super.onChange(selfChange);
                H5ThemeHelper.a.l();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final a invoke() {
            return new a();
        }
    });

    @JvmStatic
    public static final void d(@NotNull final bgp webViewInterface, boolean needBackground) {
        boolean zG;
        Intrinsics.checkNotNullParameter(webViewInterface, "webViewInterface");
        if (isSetNightMode) {
            zG = globalNight;
        } else {
            Configuration configuration = webViewInterface.getContext().getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "webViewInterface.getCont…).resources.configuration");
            zG = g(configuration);
        }
        ThemeObject themeObject = new ThemeObject(webViewInterface, needBackground, zG);
        webViewInterface.c(themeObject, "HeytapTheme");
        webViewInterface.b(false);
        a.j(themeObject);
        new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.il8
            @Override // java.lang.Runnable
            public final void run() {
                H5ThemeHelper.e(webViewInterface);
            }
        }).start();
    }

    public static final void e(bgp webViewInterface) {
        Intrinsics.checkNotNullParameter(webViewInterface, "$webViewInterface");
        a.k(webViewInterface);
    }

    @JvmStatic
    public static final void f(@NotNull WebView webView, boolean needBackground) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        d(new upc(webView), needBackground);
    }

    @JvmStatic
    public static final boolean g(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return 32 == (configuration.uiMode & 48);
    }

    @JvmStatic
    public static final void h(@NotNull Activity activity, @NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        i(activity, g(configuration));
    }

    @JvmStatic
    public static final void i(@NotNull Activity activity, boolean night) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (ThemeObject themeObject : themeObjects.keySet()) {
            if (activity == themeObject.b()) {
                themeObject.e(night);
            }
        }
    }

    public final H5ThemeHelper$darkModeListener$2.a c() {
        return (H5ThemeHelper$darkModeListener$2.a) darkModeListener.getValue();
    }

    public final void j(ThemeObject themeObject) {
        themeObjects.put(themeObject, Boolean.TRUE);
    }

    public final void k(bgp webView) {
        webView.getContext().getApplicationContext().getContentResolver().registerContentObserver(Settings.Global.getUriFor("DarkMode_BackgroundMaxL"), true, c());
    }

    public final void l() {
        Iterator<ThemeObject> it = themeObjects.keySet().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }
}
