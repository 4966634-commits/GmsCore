package com.heytap.webview.extension.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.heytap.webview.extension.R$id;
import com.heytap.webview.extension.R$layout;
import com.heytap.webview.extension.activity.DebugStyleFragment;
import com.oplus.aiunit.vision.nlo;
import com.oplus.aiunit.vision.zql;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@zql
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/webview/extension/activity/DebugStyleFragment;", "Lcom/heytap/webview/extension/activity/BaseStyleFragment;", "<init>", "()V", "", "n0", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Lcom/oplus/aiunit/vision/nlo;", "receiver", "onCreateView", "(Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/oplus/aiunit/vision/nlo;)V", "Landroid/widget/EditText;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/EditText;", "editText", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/button/COUIButton;", "confirmBtn", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DebugStyleFragment extends BaseStyleFragment {

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public EditText editText;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public COUIButton confirmBtn;

    private final void n0() {
        COUIButton cOUIButton = this.confirmBtn;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v75
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DebugStyleFragment.o0(this.i, view);
                }
            });
        }
    }

    public static final void o0(DebugStyleFragment this$0, View view) {
        WebView webView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.editText;
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        if (TextUtils.isEmpty(strValueOf) || (webView = this$0.getWebView(WebView.class)) == null) {
            return;
        }
        webView.loadUrl(strValueOf);
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment
    public void onCreateView(@Nullable ViewGroup container, @Nullable Bundle savedInstanceState, @NotNull nlo receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        View root = LayoutInflater.from(getActivity()).inflate(R$layout.fragment_debug_style_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(root, "root");
        WebView webViewReplaceWithSafeWebView = replaceWithSafeWebView(root, R$id.webext_webview);
        ViewGroup statusLayer = (ViewGroup) root.findViewById(R$id.debug_status_Layer);
        this.editText = (EditText) root.findViewById(R$id.debug_style_url_input);
        this.confirmBtn = (COUIButton) root.findViewById(R$id.debug_style_confirm);
        nlo nloVarF = receiver.d(root).f(webViewReplaceWithSafeWebView);
        Intrinsics.checkNotNullExpressionValue(statusLayer, "statusLayer");
        nloVarF.e(statusLayer);
        k0(true);
        n0();
    }
}
