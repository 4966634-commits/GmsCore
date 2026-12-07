package com.heytap.health.base.base;

import android.R;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$string;
import com.heytap.health.base.crosscountry.ShareInterceptor;
import com.heytap.health.base.resposiveui.config.a;
import com.oplus.aiunit.vision.aei;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hf2;
import com.oplus.aiunit.vision.lj5;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.r31;
import com.oplus.aiunit.vision.u31;
import com.oplus.aiunit.vision.v31;
import com.oplus.aiunit.vision.w31;
import com.oplus.aiunit.vision.x31;
import com.oplus.aiunit.vision.y31;

/* loaded from: classes8.dex */
public abstract class BaseActivity extends AppCompatActivity implements BaseViewSizeControl, v31, w31, r31, x31, u31, y31 {
    public static final int SYSTEM_UI_FLAG_OP_STATUS_BAR_TINT = 16;
    public static boolean isExpanded = false;
    protected Context mContext;
    private AlertDialog mLoadingDialog;

    @Deprecated
    protected COUIToolbar mToolbar;
    protected boolean mFullScreen = false;
    private final ThreadLocal<Boolean> mResolvingResources = new ThreadLocal<>();

    /* JADX INFO: Access modifiers changed from: private */
    public void adaptSystemBars() {
        try {
            setupWindowInsets();
            f2b.c("SystemBarAdaptation", "System bar adaptation applied for: " + getClass().getSimpleName());
        } catch (Exception e) {
            f2b.g("SystemBarAdaptation", "Failed to adapt system bars: " + e.getMessage());
        }
    }

    private boolean hasSystemNavigationBar() {
        try {
            boolean z = (getWindow().getDecorView().getSystemUiVisibility() & 2) == 0;
            f2b.c("SystemNavigationBar", "hasNavigationBar: " + z);
            return z;
        } catch (Exception e) {
            f2b.g("SystemNavigationBar", "Failed to check navigation bar: " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsetsCompat lambda$setupWindowInsets$0(View view, WindowInsetsCompat windowInsetsCompat) {
        int systemWindowInsetBottom = Build.VERSION.SDK_INT >= 30 ? windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom : windowInsetsCompat.getSystemWindowInsetBottom();
        f2b.c("WindowInsets", "Activity: " + getClass().getSimpleName() + ", bottomInset: " + systemWindowInsetBottom);
        if (systemWindowInsetBottom > 0) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), systemWindowInsetBottom);
            f2b.c("WindowInsets", "Applied bottom padding: " + systemWindowInsetBottom);
        }
        return windowInsetsCompat.consumeSystemWindowInsets();
    }

    private void setupSystemBarAdaptation() {
        getWindow().getDecorView().post(new Runnable() { // from class: com.oplus.aiunit.vision.p31
            @Override // java.lang.Runnable
            public final void run() {
                this.i.adaptSystemBars();
            }
        });
    }

    private void setupWindowInsets() {
        View viewFindViewById = findViewById(R.id.content);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.q31
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return this.i.lambda$setupWindowInsets$0(view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(viewFindViewById);
        }
    }

    public boolean canBeHorizontal() {
        return false;
    }

    public void changeFullScreenState(boolean z) {
        this.mFullScreen = z;
    }

    public void changeStatusBarStyle(int i) {
        changeStatusBarStyle(this, i);
    }

    public void closeDialogLoading() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            try {
                if (alertDialog.isShowing()) {
                    try {
                        try {
                            this.mLoadingDialog.dismiss();
                        } catch (IllegalArgumentException e) {
                            f2b.g("closeDialogLoading", "IllegalArgumentException: " + e.getMessage());
                        }
                    } catch (Exception e2) {
                        f2b.g("closeDialogLoading", "Exception: " + e2.getMessage());
                    }
                }
            } finally {
                this.mLoadingDialog = null;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        reportAppStartDeep();
        return super.dispatchTouchEvent(motionEvent);
    }

    public void fitStatusBar(boolean z, boolean z2) {
        fitStatusBar(this, z, z2);
    }

    public float getDisplayDensityScale() {
        if (!isInMultiWindowMode() || oth.b() == 0) {
            return 1.0f;
        }
        return Math.min((oth.e(getBaseContext()) * 1.0f) / (oth.b() * 0.6f), 1.0f);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        ThreadLocal<Boolean> threadLocal = this.mResolvingResources;
        if (threadLocal != null) {
            Boolean bool = Boolean.TRUE;
            if (!bool.equals(threadLocal.get())) {
                this.mResolvingResources.set(bool);
                try {
                    if (isScaleDisplayDensity()) {
                        scaleDisplayDensity(resources);
                    } else {
                        resources = getCustomResources(resources, this);
                    }
                    return resources;
                } finally {
                    this.mResolvingResources.remove();
                }
            }
        }
        return resources;
    }

    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Deprecated
    public void initToolbar(COUIToolbar cOUIToolbar, boolean z) {
        initToolbar(this, cOUIToolbar, z);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return false;
    }

    public boolean isScaleDisplayDensity() {
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a.m(this).u(configuration);
        if (canBeHorizontal()) {
            return;
        }
        configOrientationByScreen(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        f2b.o(getClass().getSimpleName(), "onCreate()");
        this.mContext = this;
        configStatusBar(this);
        configDensity(this);
        configOrientationByScreen(this);
        configActivityTransition(this);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        if (!hasSystemNavigationBar() || Build.VERSION.SDK_INT <= 34) {
            return;
        }
        setupSystemBarAdaptation();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f2b.o(getClass().getSimpleName(), "onDestroy()");
        this.mContext = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        f2b.o(getClass().getSimpleName(), "onNewIntent()");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (enableCardTransition()) {
            onBackPressed();
            return true;
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        f2b.o(getClass().getSimpleName(), "onPause()");
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(@NonNull Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        f2b.o(getClass().getSimpleName(), "onRestoreInstanceState()");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        f2b.o(getClass().getSimpleName(), "onResume()");
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        f2b.o(getClass().getSimpleName(), "onSaveInstanceState()");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        f2b.o(getClass().getSimpleName(), "onStart()");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        f2b.o(getClass().getSimpleName(), "onStop()");
    }

    public void scaleDisplayDensity(Resources resources) {
        if (resources != null) {
            Configuration configuration = resources.getConfiguration();
            if (lj5.e(resources.getDisplayMetrics().widthPixels, configuration, this, (int) (lj5.b() * getDisplayDensityScale()))) {
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        View viewInflate = LayoutInflater.from(this).inflate(i, (ViewGroup) null);
        handleContentView(viewInflate);
        setTransitionTargetView(this, viewInflate);
        super.setContentView(viewInflate);
    }

    public void showDialogLoading() {
        showDialogLoading(getString(R$string.lib_common_loading));
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        super.startActivity(intent);
    }

    @Override // android.app.Activity
    public void startActivityFromFragment(@NonNull Fragment fragment, Intent intent, int i, @Nullable Bundle bundle) {
        if (ShareInterceptor.J2(intent)) {
            return;
        }
        super.startActivityFromFragment(fragment, intent, i, bundle);
    }

    public void showDialogLoading(String str) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mLoadingDialog.dismiss();
        }
        AlertDialog alertDialogI = new hf2(this, str).i();
        this.mLoadingDialog = alertDialogI;
        ed0.a(alertDialogI);
    }

    public void startActivity(Class<? extends Activity> cls) {
        startActivity(new Intent(this, cls));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        handleContentView(view);
        setTransitionTargetView(this, view);
        super.setContentView(view);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, @Nullable Bundle bundle) {
        if (!ShareInterceptor.J2(intent)) {
            super.startActivity(intent, bundle);
        } else {
            aei.a(null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        handleContentView(view);
        setTransitionTargetView(this, view);
        super.setContentView(view, layoutParams);
    }
}
