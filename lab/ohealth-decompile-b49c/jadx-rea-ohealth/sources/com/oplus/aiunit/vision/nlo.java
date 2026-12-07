package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R$\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/nlo;", "", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "f", "(Landroid/webkit/WebView;)Lcom/oplus/aiunit/vision/nlo;", "Landroid/view/View;", "root", "d", "(Landroid/view/View;)Lcom/oplus/aiunit/vision/nlo;", "Landroid/view/ViewGroup;", "statusLayer", "e", "(Landroid/view/ViewGroup;)Lcom/oplus/aiunit/vision/nlo;", "<set-?>", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/webkit/WebView;", "c", "()Landroid/webkit/WebView;", "b", "Landroid/view/View;", "()Landroid/view/View;", "Landroid/view/ViewGroup;", "()Landroid/view/ViewGroup;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class nlo {

    /* renamed from: a, reason: from kotlin metadata */
    public WebView webView;

    /* renamed from: b, reason: from kotlin metadata */
    public View root;

    /* renamed from: c, reason: from kotlin metadata */
    public ViewGroup statusLayer;

    @NotNull
    public final View a() {
        View view = this.root;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @NotNull
    public final ViewGroup b() {
        ViewGroup viewGroup = this.statusLayer;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusLayer");
        return null;
    }

    @NotNull
    public final WebView c() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webView");
        return null;
    }

    @NotNull
    public final nlo d(@NotNull View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        return this;
    }

    @NotNull
    public final nlo e(@NotNull ViewGroup statusLayer) {
        Intrinsics.checkNotNullParameter(statusLayer, "statusLayer");
        this.statusLayer = statusLayer;
        return this;
    }

    @NotNull
    public final nlo f(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
        return this;
    }
}
