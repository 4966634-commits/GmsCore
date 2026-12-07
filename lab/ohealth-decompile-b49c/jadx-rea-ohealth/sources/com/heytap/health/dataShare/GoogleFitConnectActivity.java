package com.heytap.health.dataShare;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$string;

@Route(path = "/health/GoogleFitConnectActivity")
/* loaded from: classes10.dex */
public class GoogleFitConnectActivity extends BaseActivity {
    private static final String TAG = "GoogleFitConnectActivity";

    private void initView() {
        initToolbar();
        ((Button) findViewById(R$id.health_go_hc_auth)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vh8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        this.mContext.startActivity(new Intent(this.mContext, (Class<?>) HealthConnectActivity.class));
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ boolean allowViewSizeControl() {
        return super.allowViewSizeControl();
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ MaterialContainerTransform buildTransition(View view, Boolean bool, int i) {
        return super.buildTransition(view, bool, i);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void changeStatusBarStyle(BaseActivity baseActivity, int i) {
        super.changeStatusBarStyle(baseActivity, i);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void configActivityTransition(Activity activity) {
        super.configActivityTransition(activity);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ void configDensity(BaseActivity baseActivity) {
        super.configDensity(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ void configOrientationByScreen(BaseActivity baseActivity) {
        super.configOrientationByScreen(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void configStatusBar(BaseActivity baseActivity) {
        super.configStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ boolean enableCardTransition() {
        return super.enableCardTransition();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity) {
        super.fitStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBarColor(BaseActivity baseActivity, boolean z) {
        super.fitStatusBarColor(baseActivity, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ Resources getCustomResources(Resources resources, BaseActivity baseActivity) {
        return super.getCustomResources(resources, baseActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.w31
    public /* bridge */ /* synthetic */ void initToolbar(BaseActivity baseActivity, COUIToolbar cOUIToolbar, boolean z) {
        super.initToolbar(baseActivity, cOUIToolbar, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ boolean isDisableDisplayDpiChange() {
        return super.isDisableDisplayDpiChange();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreen() {
        return super.isFullScreen();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreenWithNavigationBar() {
        return super.isFullScreenWithNavigationBar();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetLandscape() {
        return super.isNeedSetLandscape();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetPortrait() {
        return super.isNeedSetPortrait();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isStatusBarLight(BaseActivity baseActivity) {
        return super.isStatusBarLight(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: observeConfigOrientation */
    public /* bridge */ /* synthetic */ void K4(BaseActivity baseActivity) {
        super.K4(baseActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_google_fit_layout);
        initView();
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void onEnterActivityTransitionEnd() {
        super.onEnterActivityTransitionEnd();
    }

    @Override // com.oplus.aiunit.vision.x31
    public /* bridge */ /* synthetic */ void reportAppStartDeep() {
        super.reportAppStartDeep();
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: setOrientationByScreen */
    public /* bridge */ /* synthetic */ void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
        super.P3(baseActivity, status);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void setTransitionTargetView(@NonNull Activity activity, View view) {
        super.setTransitionTargetView(activity, view);
    }

    private void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.health_toolbar);
        cOUIToolbar.setTitle(R$string.health_google_fit_title);
        initToolbar(cOUIToolbar, true);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity, boolean z, boolean z2) {
        super.fitStatusBar(baseActivity, z, z2);
    }
}
