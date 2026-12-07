package com.platform.account.webview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.emptyview.EmptyStateAnimView;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.aiunit.vision.ac6;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.utc;
import com.platform.account.webview.R$color;
import com.platform.account.webview.R$drawable;
import com.platform.account.webview.R$id;
import com.platform.account.webview.R$layout;
import com.platform.account.webview.R$raw;
import com.platform.account.webview.R$string;

/* loaded from: classes12.dex */
public class NetStatusErrorView extends RelativeLayout {
    public COUIEmptyStateView i;
    public LinearLayout j;
    public LottieAnimationView k;

    public NetStatusErrorView(Context context) {
        super(context);
        e();
    }

    public void a() {
        b(true, -1);
    }

    public void b(boolean z, int i) {
        c(z, i, "");
    }

    public void c(boolean z, int i, String str) {
        this.k.u();
        if (z) {
            setClickable(false);
            setVisibility(8);
            return;
        }
        setBackgroundResource(R$color.web_sdk_navigation_bar_color);
        if (i == 3 || i == 1) {
            i = utc.c(getContext()).booleanValue() ? 0 : 3;
        }
        d(i, str);
    }

    @Override // android.view.View
    public void clearAnimation() {
        this.i.b();
    }

    public final void d(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            str = utc.b(getContext(), i);
        }
        if (TextUtils.isEmpty(str)) {
            this.i.setTitleText(R$string.network_status_tips_no_connect);
        } else {
            this.i.setTitleText(str);
        }
        setClickable(true);
        setVisibility(0);
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        g(i);
    }

    public final void e() {
        View.inflate(getContext(), R$layout.layout_net_status_error_view, this);
        this.i = (COUIEmptyStateView) findViewById(R$id.coui_empty_state_view);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.error_loading_view);
        this.j = linearLayout;
        this.k = (LottieAnimationView) linearLayout.findViewById(R$id.error_loading_progress_anim);
        this.j.setClickable(false);
        this.k.setVisibility(0);
        if (H5ThemeHelper.g(getContext().getResources().getConfiguration())) {
            this.k.setAnimation(R$raw.nx_loading_night);
        } else {
            this.k.setAnimation(R$raw.nx_loading);
        }
    }

    public boolean f() {
        return getVisibility() == 0 && this.j.getVisibility() == 0;
    }

    public final void g(int i) {
        clearAnimation();
        EmptyStateAnimView emptyStateAnimView = (EmptyStateAnimView) this.i.findViewById(R$id.empty_view_anim);
        if (emptyStateAnimView == null) {
            lm.f("NetStatusErrorView", "showErrorImgOrAnim animView is null");
            return;
        }
        if (4 != i && -2 != i && 5 != i && 6 != i) {
            emptyStateAnimView.setAnimation(ac6.a(getContext()) ? "nx_no_network_light.json" : "nx_no_network_dark.json");
            emptyStateAnimView.u();
        } else if (ac6.a(getContext())) {
            emptyStateAnimView.setImageResource(R$drawable.ac_world_clocks);
        } else {
            emptyStateAnimView.setImageResource(R$drawable.ac_world_clocks_night);
        }
    }

    public void h() {
        if (this.j.getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        setClickable(false);
        this.i.setVisibility(8);
        this.j.setVisibility(0);
        this.k.v();
    }

    public NetStatusErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }
}
