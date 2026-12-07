package com.oplus.aiunit.vision;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.heytap.health.base.base.BaseActivity;

/* loaded from: classes8.dex */
public interface v31 {
    default void changeStatusBarStyle(BaseActivity baseActivity, int i) {
        ViewGroup viewGroup = (ViewGroup) baseActivity.getWindow().getDecorView();
        View view = new View(baseActivity);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, oth.g());
        view.setBackgroundColor(i);
        viewGroup.addView(view, layoutParams);
    }

    default void configStatusBar(BaseActivity baseActivity) {
        fitStatusBar(baseActivity);
        changeStatusBarStyle(baseActivity, 0);
    }

    default void fitStatusBar(BaseActivity baseActivity) {
        fitStatusBar(baseActivity, isStatusBarLight(baseActivity), isFullScreen());
    }

    default void fitStatusBarColor(BaseActivity baseActivity, boolean z) {
        Window window = baseActivity.getWindow();
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility | 9472 : (systemUiVisibility | 1280) & (-8193));
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        if (isNavigationBarColorTransparent()) {
            window.setNavigationBarContrastEnforced(false);
            window.setNavigationBarColor(0);
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }

    default boolean isFullScreen() {
        return false;
    }

    default boolean isFullScreenWithNavigationBar() {
        return false;
    }

    default boolean isNavigationBarColorTransparent() {
        return false;
    }

    default boolean isStatusBarLight(BaseActivity baseActivity) {
        return !ml0.o(baseActivity);
    }

    default void fitStatusBar(BaseActivity baseActivity, boolean z, boolean z2) {
        fitStatusBarColor(baseActivity, z);
        if (z2) {
            return;
        }
        ((ViewGroup) baseActivity.getWindow().getDecorView().findViewById(R.id.content)).setPadding(0, oth.g(), 0, 0);
    }
}
