package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/l9n;", "", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "Landroid/os/Bundle;", "bundle", "", "b", "(Landroid/webkit/WebView;Landroid/os/Bundle;)V", "c", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "<set-?>", "Z", "isNight", "Landroid/webkit/WebView;", "Landroid/os/Bundle;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class l9n {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isNight;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public WebView webView;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Bundle bundle;

    public final boolean a() {
        Bundle bundle = this.bundle;
        if (bundle != null) {
            return bundle.getBoolean("$webext_enable_dark_model", true);
        }
        return true;
    }

    public final void b(@NotNull WebView webView, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.bundle = bundle;
        if (a()) {
            this.webView = webView;
            Configuration configuration = webView.getContext().getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "webView.context.resources.configuration");
            this.isNight = H5ThemeHelper.g(configuration);
            H5ThemeHelper.f(webView, false);
        }
    }

    public final void c() {
        this.webView = null;
    }
}
