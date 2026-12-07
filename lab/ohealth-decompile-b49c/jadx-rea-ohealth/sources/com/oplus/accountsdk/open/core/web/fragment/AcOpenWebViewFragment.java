package com.oplus.accountsdk.open.core.web.fragment;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.webview.extension.R$attr;
import com.heytap.webview.extension.fragment.WebChromeClient;
import com.oplus.accountsdk.open.R$layout;
import com.oplus.aiunit.vision.ac6;
import com.oplus.aiunit.vision.ai;
import com.oplus.aiunit.vision.bf;
import com.oplus.aiunit.vision.fin;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.nlo;
import com.oplus.aiunit.vision.th;
import com.oplus.aiunit.vision.xtn;
import com.oplus.aiunit.vision.zb2;
import com.oplus.aiunit.vision.zfp;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.fragment.BaseWebViewFragment;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class AcOpenWebViewFragment extends BaseWebViewFragment {
    public COUIToolbar i;
    public bf j;
    public ai k;

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment
    @NonNull
    public ArrayMap<String, Integer> getAppColorAttrs() {
        ArrayMap<String, Integer> arrayMap = new ArrayMap<>();
        arrayMap.put("themeTextColor", Integer.valueOf(R$attr.couiColorLabelTheme));
        return arrayMap;
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment
    public int getColorPrimaryAttr() {
        return R$attr.couiColorContainerTheme;
    }

    public void m0(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            lm.l("AccountWebViewFragment", "loadUrl: url is empty, ignore");
        } else if (getMWebView() != null) {
            getMWebView().loadUrl(str);
        } else {
            lm.l("AccountWebViewFragment", "loadUrl: WebView is null, ignore");
        }
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment, com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration configuration) {
        Drawable navigationIcon;
        super.onConfigurationChanged(configuration);
        xtn.e(getActivity(), ac6.a(requireContext()));
        COUIToolbar cOUIToolbar = this.i;
        if (cOUIToolbar == null || (navigationIcon = cOUIToolbar.getNavigationIcon()) == null) {
            return;
        }
        fin.a(navigationIcon, this.i.getCOUITitleTextView().getCurrentTextColor());
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment, com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.j = new bf(this);
        this.k = new ai(this);
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment, com.heytap.webview.extension.fragment.WebExtFragment
    public void onCreateView(ViewGroup viewGroup, Bundle bundle, @NonNull nlo nloVar) {
        super.onCreateView(viewGroup, bundle, nloVar);
        th.a().j(getMWebView(), requireContext());
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment, com.heytap.webview.extension.fragment.WebExtFragment
    @NotNull
    public WebChromeClient onCreateWebChromeClient() {
        return this.j;
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment, com.heytap.webview.extension.fragment.WebExtFragment
    @NotNull
    public zfp onCreateWebViewClient() {
        return this.k;
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        setErrorViewBackground(zb2.a(view.getContext(), com.oplus.accountsdk.open.R$attr.couiColorBackgroundWithCard));
        if (bundle != null) {
            String stringExtra = requireActivity().getIntent().getStringExtra(Constants.KEY_WEB_URL);
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            m0(stringExtra);
        }
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment
    public void setIsTitleCenterStyle(boolean z) {
        COUIToolbar cOUIToolbar = this.i;
        if (cOUIToolbar != null) {
            cOUIToolbar.setIsTitleCenterStyle(z);
        }
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment
    public void setTextTitleSize(float f) {
        COUIToolbar cOUIToolbar = this.i;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitleTextSize(f);
        }
    }

    @Override // com.platform.account.webview.fragment.BaseWebViewFragment
    @Nullable
    public COUIToolbar getToolbar() {
        this.i = (COUIToolbar) LayoutInflater.from(getActivity()).inflate(R$layout.ac_layout_fragment_res_webview_toolbar, (ViewGroup) null);
        if (getMIsPanel()) {
            this.i.setNavigationIcon((Drawable) null);
        }
        return this.i;
    }
}
