package com.heytap.sporthealth.blib.basic.ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.base.crosscountry.ShareInterceptor;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.R$string;
import com.heytap.health.ui.R$style;
import com.heytap.sporthealth.blib.basic.BasicViewModel;
import com.heytap.sporthealth.blib.basic.ParamVewModelFactory;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.aei;
import com.oplus.aiunit.vision.c7l;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mxn;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.x31;
import com.oplus.aiunit.vision.y31;

/* loaded from: classes10.dex */
public abstract class BasicActivity<VM extends BasicViewModel<DA>, DA> extends AppCompatActivity implements OnStateClickListener, MessageQueue.IdleHandler, x31, BaseViewSizeControl, y31 {
    public VM i;
    public MultiStateLayout j;
    public Toolbar k;
    public kq3 l = new kq3();
    public boolean m;
    public TextView n;

    public class a implements View.OnApplyWindowInsetsListener {
        public a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            view.setPaddingRelative(view.getPaddingStart(), windowInsets.getSystemWindowInsetTop(), view.getPaddingEnd(), view.getPaddingBottom());
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    private void La(Class<VM> cls) {
        if (ab()) {
            this.i = (VM) ViewModelProviders.of(this, new ParamVewModelFactory(Na())).get(cls);
        } else {
            this.i = (VM) ViewModelProviders.of(this).get(cls);
        }
    }

    public int Aa() {
        return R$style.FitPluginTheme;
    }

    public void Ba(Toolbar toolbar) {
    }

    public String Ca(int i) {
        return getResources().getString(i);
    }

    public String Da(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public boolean Ea() {
        return true;
    }

    @SuppressLint({"AutoDispose", "CheckResult"})
    public final void Fa(View view) {
        if (view == null) {
            setContentView(Ra());
        } else {
            setContentView(view);
        }
        Za();
        MultiStateLayout multiStateLayout = (MultiStateLayout) findViewById(R$id.mstate);
        this.j = multiStateLayout;
        if (multiStateLayout == null) {
            Ma();
            return;
        }
        multiStateLayout.m(this);
        final int iQa = Qa();
        if (iQa == 0) {
            Ma();
            return;
        }
        ocd ocdVarE0 = ocd.d0(0).e0(new g98() { // from class: com.oplus.aiunit.vision.uh1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.Ja(iQa, (Integer) obj);
            }
        });
        if (Ea()) {
            ocdVarE0 = ocdVarE0.D0(mqh.e()).h0(oc0.b());
        }
        ua(ocdVarE0.b(new a04() { // from class: com.oplus.aiunit.vision.vh1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Ka((View) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.wh1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                iha.i((Throwable) obj);
            }
        }));
    }

    public void Ga() {
        this.i.p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.xh1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.qa((NetResult) obj);
            }
        });
    }

    public void Ha() {
    }

    public boolean Ia() {
        MultiStateLayout multiStateLayout = this.j;
        if (multiStateLayout != null) {
            return multiStateLayout.j();
        }
        return false;
    }

    public final /* synthetic */ View Ja(int i, Integer num) throws Throwable {
        return LayoutInflater.from(this).inflate(i, (ViewGroup) this.j, false);
    }

    public final /* synthetic */ void Ka(View view) throws Throwable {
        this.j.addView(view, -1, -1);
        Ma();
        if (ya()) {
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).topToTop = 0;
            }
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
    public void L6() {
    }

    public final void Ma() {
        Za();
        initView();
        Looper.myQueue().addIdleHandler(this);
    }

    public Object Na() {
        return "";
    }

    public abstract Class<VM> Oa();

    public void Pa() {
        VM vm = this.i;
        if (vm != null) {
            vm.s(Na());
        } else {
            Wa(null);
        }
    }

    public abstract int Qa();

    public int Ra() {
        return xa() ? R$layout.fit_basic_title_state_layout : R$layout.fit_state_basic_layout;
    }

    public void Sa(NetResult<DA> netResult) {
        if (this.j != null) {
            if (TextUtils.isEmpty(netResult.message)) {
                this.j.setEmptyTips(getString(R$string.fit_no_message));
            } else {
                this.j.setEmptyTips(netResult.message);
            }
            T6();
        }
    }

    public void T6() {
        MultiStateLayout multiStateLayout = this.j;
        if (multiStateLayout != null) {
            multiStateLayout.n();
        }
    }

    public void Ta() {
        MultiStateLayout multiStateLayout = this.j;
        if (multiStateLayout != null) {
            multiStateLayout.o();
        }
    }

    public final void Ua(int i) {
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(i);
            Ta();
            return;
        }
        Ta();
        TextView textView2 = (TextView) this.j.findViewById(R$id.fit_tv_error_desc);
        this.n = textView2;
        if (textView2 != null) {
            textView2.setText(i);
        }
    }

    public void Va(NetResult<DA> netResult) {
        if (this.j != null) {
            iha.c(netResult.message);
            if (wrc.e()) {
                this.j.setErrorTips(getString(com.heytap.health.base.R$string.lib_base_server_error));
                Ua(com.heytap.health.base.R$string.lib_base_server_error_tips);
            } else {
                this.j.setErrorTips(getString(com.heytap.health.base.R$string.lib_base_network_error));
                Ua(com.heytap.health.base.R$string.lib_base_network_error_tips);
            }
        }
    }

    @CallSuper
    public void Wa(DA da) {
        setTitle(Xa());
        MultiStateLayout multiStateLayout = this.j;
        if (multiStateLayout != null) {
            multiStateLayout.s();
        }
    }

    public CharSequence Xa() {
        return "";
    }

    public boolean Ya() {
        return true;
    }

    public final void Za() {
        if (this.k == null) {
            Toolbar toolbar = (Toolbar) findViewById(va());
            this.k = toolbar;
            if (toolbar != null) {
                setTitle(Xa());
                Ba(this.k);
                setSupportActionBar(this.k);
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                if (allowViewSizeControl()) {
                    rlo.f(this, this.k);
                }
            }
        }
    }

    public boolean ab() {
        return false;
    }

    public final void adaptSystemBars() {
        try {
            setupWindowInsets();
            f2b.c("SystemBarAdaptation", "System bar adaptation applied for: " + getClass().getSimpleName());
        } catch (Exception e) {
            f2b.g("SystemBarAdaptation", "Failed to adapt system bars: " + e.getMessage());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        reportAppStartDeep();
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (!Ya()) {
            return super.getResources();
        }
        Resources resources = super.getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (configuration.fontScale == 1.0f) {
            return resources;
        }
        configuration.fontScale = 1.0f;
        Resources resources2 = createConfigurationContext(configuration).getResources();
        displayMetrics.scaledDensity = displayMetrics.density * configuration.fontScale;
        return resources2;
    }

    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final boolean hasSystemNavigationBar() {
        try {
            boolean z = (getWindow().getDecorView().getSystemUiVisibility() & 2) == 0;
            f2b.c("SystemNavigationBar", "hasNavigationBar: " + z);
            return z;
        } catch (Exception e) {
            f2b.g("SystemNavigationBar", "Failed to check navigation bar: " + e.getMessage());
            return false;
        }
    }

    public abstract void initView();

    public void l() {
        MultiStateLayout multiStateLayout = this.j;
        if (multiStateLayout != null) {
            multiStateLayout.r();
        }
    }

    public final /* synthetic */ WindowInsetsCompat lambda$setupWindowInsets$0(View view, WindowInsetsCompat windowInsetsCompat) {
        int systemWindowInsetBottom = Build.VERSION.SDK_INT >= 30 ? windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom : windowInsetsCompat.getSystemWindowInsetBottom();
        f2b.c("WindowInsets", "Activity: " + getClass().getSimpleName() + ", bottomInset: " + systemWindowInsetBottom);
        if (systemWindowInsetBottom > 0) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), systemWindowInsetBottom);
            f2b.c("WindowInsets", "Applied bottom padding: " + systemWindowInsetBottom);
        }
        return windowInsetsCompat.consumeSystemWindowInsets();
    }

    @Override // com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
    public void o2(int i) {
        Pa();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        com.heytap.health.base.resposiveui.config.a.m(this).u(configuration);
        mxn.e(this);
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        mxn.e(this);
        int iAa = Aa();
        if (iAa != 0) {
            setTheme(iAa);
        }
        ra(getIntent());
        Window window = getWindow();
        View decorView = window.getDecorView();
        boolean zWa = wa();
        this.m = zWa;
        if (zWa) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            window.setStatusBarColor(0);
        }
        if (za()) {
            c7l.d(window);
        }
        super.onCreate(bundle);
        Class<VM> clsOa = Oa();
        if (clsOa != null) {
            La(clsOa);
        }
        configActivityTransition(this);
        Ha();
        Fa(null);
        jh2.i().b(this);
        if (!hasSystemNavigationBar() || Build.VERSION.SDK_INT <= 34) {
            return;
        }
        setupSystemBarAdaptation();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ta();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void qa(NetResult<DA> netResult) {
        if (netResult.isSucceed()) {
            Wa(netResult.body);
            return;
        }
        if (netResult.isShowLoading()) {
            l();
        } else if (netResult.isEmpty()) {
            Sa(netResult);
        } else {
            Va(netResult);
        }
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        if (!sa()) {
            return false;
        }
        if (this.i == null) {
            Wa(null);
            return false;
        }
        Ga();
        if (ab() || Ia()) {
            return false;
        }
        Pa();
        return false;
    }

    public void ra(@Nullable Intent intent) {
    }

    public boolean sa() {
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        handleContentView(view);
        setTransitionTargetView(this, view);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        Toolbar toolbar = this.k;
        if (toolbar == null) {
            super.setTitle(charSequence);
        } else {
            toolbar.setTitle(charSequence);
        }
    }

    public final void setupSystemBarAdaptation() {
        getWindow().getDecorView().post(new Runnable() { // from class: com.oplus.aiunit.vision.yh1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.adaptSystemBars();
            }
        });
    }

    public void setupWindowInsets() {
        View viewFindViewById = findViewById(R.id.content);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.zh1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return this.i.lambda$setupWindowInsets$0(view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(viewFindViewById);
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, @Nullable Bundle bundle) {
        if (ShareInterceptor.J2(intent)) {
            aei.a(null);
        } else {
            super.startActivity(intent, bundle);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, @Nullable Bundle bundle) {
        if (ShareInterceptor.J2(intent)) {
            aei.a(null);
        } else {
            super.startActivityForResult(intent, i, bundle);
        }
    }

    public void ta() {
        this.l.d();
    }

    public void ua(io.reactivex.rxjava3.disposables.a aVar) {
        this.l.a(aVar);
    }

    public int va() {
        return R$id.fit_toolbar;
    }

    public boolean wa() {
        return true;
    }

    public boolean xa() {
        return true;
    }

    public boolean ya() {
        return false;
    }

    public boolean za() {
        return !cc2.a(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        handleContentView(view);
        setTransitionTargetView(this, view);
        super.setContentView(view, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        View viewInflate = LayoutInflater.from(this).inflate(i, (ViewGroup) null);
        handleContentView(viewInflate);
        if (viewInflate.getFitsSystemWindows()) {
            viewInflate.setOnApplyWindowInsetsListener(new a());
        }
        setTransitionTargetView(this, viewInflate);
        f2b.c("BasicActivity", "setContentView() class:" + getLocalClassName() + "; allowViewSizeControl=" + allowViewSizeControl() + "; view=" + viewInflate);
        super.setContentView(viewInflate);
    }
}
