package com.platform.account.webview.activity;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.heytap.webview.extension.activity.WebExtActivity;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.mj5;
import com.oplus.aiunit.vision.ubo;
import com.oplus.aiunit.vision.xpc;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.platform.account.webview.R$anim;
import com.platform.account.webview.R$drawable;
import com.platform.account.webview.R$id;
import com.platform.account.webview.R$layout;
import com.platform.account.webview.activity.BaseWebViewActivity;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.fragment.BaseWebViewFragment;
import java.lang.reflect.InvocationTargetException;

@Keep
/* loaded from: classes12.dex */
public abstract class BaseWebViewActivity<T extends BaseWebViewFragment> extends WebExtActivity {
    private static final String TAG = "BaseWebViewActivity";
    private boolean mIsPanel = false;
    private ResultReceiver mResultReceiver;
    private View mRootView;

    private void fixKeyboardOcclusion(final View view) {
        if (view == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.jh1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseWebViewActivity.ma(this.i, view, view2, windowInsetsCompat);
            }
        });
    }

    public static /* synthetic */ WindowInsetsCompat ma(BaseWebViewActivity baseWebViewActivity, View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        baseWebViewActivity.getClass();
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        if (!xpc.d(baseWebViewActivity) && (i = i - windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom) < 0) {
            i = 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
            view.setLayoutParams(layoutParams);
        }
        return windowInsetsCompat;
    }

    public static /* synthetic */ WindowInsetsCompat na(BaseWebViewActivity baseWebViewActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        baseWebViewActivity.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
        int i = insets.bottom;
        if (xpc.d(baseWebViewActivity)) {
            i = (!AppFeatureProviderUtils.g(baseWebViewActivity.getContentResolver(), "com.android.launcher.TASKBAR_ENABLE") || i < mj5.b(baseWebViewActivity, 30)) ? 0 : insets.bottom;
        }
        view.setPadding(insets.left, insets.top, insets.right, i);
        return windowInsetsCompat;
    }

    private void parseParams() {
        this.mIsPanel = getIntent().getBooleanExtra(Constants.KEY_IS_PANEL, false);
        this.mResultReceiver = (ResultReceiver) getIntent().getParcelableExtra(Constants.KEY_RESULT_RECEIVER);
    }

    private void setNavigationStyle() {
        if (ubo.f()) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
    }

    public abstract void applyThemeOverlays();

    @Override // android.app.Activity
    public void finish() {
        if (getResultReceiver() != null) {
            getResultReceiver().send(0, new Bundle());
        } else {
            lm.c(TAG, "finish, getResultReceiver() is null");
        }
        super.finish();
    }

    public ResultReceiver getResultReceiver() {
        return this.mResultReceiver;
    }

    public abstract T getWebViewFragment();

    public boolean isPanel() {
        return this.mIsPanel;
    }

    @Override // com.heytap.webview.extension.activity.AbstractWebExtActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setNavigationStyle();
        parseParams();
        applyThemeOverlays();
        if (isPanel()) {
            getWindow().setBackgroundDrawable(ContextCompat.getDrawable(this, R$drawable.web_sdk_transparent));
            showPanelFragment(getSupportFragmentManager(), getIntent().getExtras());
            return;
        }
        setContentView(R$layout.activity_base_webview);
        int i = R$id.fragment_container_view;
        View viewFindViewById = findViewById(i);
        this.mRootView = findViewById(R$id.root_view);
        if (bundle == null) {
            showWebViewFragment(getSupportFragmentManager(), i, getIntent().getExtras());
        }
        fixKeyboardOcclusion(viewFindViewById);
        setMainContentViewPadding();
    }

    public void setMainContentViewPadding() {
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.ih1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseWebViewActivity.na(this.i, view2, windowInsetsCompat);
            }
        });
    }

    public abstract void showPanelFragment(FragmentManager fragmentManager, Bundle bundle);

    public void showWebViewFragment(FragmentManager fragmentManager, Bundle bundle) {
        showWebViewFragment(fragmentManager, getWebViewFragment(), R$id.fragment_container_view, bundle, true);
    }

    public void showWebViewFragment(FragmentManager fragmentManager, int i, Bundle bundle) {
        showWebViewFragment(fragmentManager, getWebViewFragment(), i, bundle, true);
    }

    private void showWebViewFragment(FragmentManager fragmentManager, Fragment fragment, int i, Bundle bundle, boolean z) {
        if (fragment != null) {
            if (bundle != null) {
                fragment.setArguments(bundle);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            if (z) {
                try {
                    fragmentTransactionBeginTransaction.setCustomAnimations(0, R$anim.webview_slide_in_left, 0, R$anim.webview_slide_out_right);
                } catch (Exception unused) {
                    return;
                }
            }
            fragmentTransactionBeginTransaction.add(i, fragment).addToBackStack(null);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
