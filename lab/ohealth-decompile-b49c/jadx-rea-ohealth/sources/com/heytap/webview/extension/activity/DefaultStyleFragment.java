package com.heytap.webview.extension.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.webview.extension.R$id;
import com.heytap.webview.extension.R$layout;
import com.heytap.webview.extension.activity.DefaultStyleFragment;
import com.oplus.aiunit.vision.nlo;
import com.oplus.aiunit.vision.zql;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@zql
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/webview/extension/activity/DefaultStyleFragment;", "Lcom/heytap/webview/extension/activity/BaseStyleFragment;", "<init>", "()V", "Landroid/view/View;", "root", "", "initView", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Lcom/oplus/aiunit/vision/nlo;", "receiver", "onCreateView", "(Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/oplus/aiunit/vision/nlo;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DefaultStyleFragment extends BaseStyleFragment {
    private final void initView(View root) {
        COUIToolbar cOUIToolbar = (COUIToolbar) root.findViewById(R$id.default_style_toolbar);
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qf5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultStyleFragment.n0(this.i, view);
            }
        });
        Bundle arguments = getArguments();
        cOUIToolbar.setTitle(arguments != null ? arguments.getString("DefaultStyle.title") : null);
        setToolbar(cOUIToolbar);
        l0(true);
    }

    public static final void n0(DefaultStyleFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.j0().pop(this$0);
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        l0(true);
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment
    public void onCreateView(@Nullable ViewGroup container, @Nullable Bundle savedInstanceState, @NotNull nlo receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        View root = LayoutInflater.from(getActivity()).inflate(R$layout.fragment_default_style_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(root, "root");
        WebView webViewReplaceWithSafeWebView = replaceWithSafeWebView(root, R$id.webext_webview);
        ViewGroup statusLayer = (ViewGroup) root.findViewById(R$id.default_status_Layer);
        nlo nloVarF = receiver.d(root).f(webViewReplaceWithSafeWebView);
        Intrinsics.checkNotNullExpressionValue(statusLayer, "statusLayer");
        nloVarF.e(statusLayer);
        initView(root);
        k0(true);
    }
}
