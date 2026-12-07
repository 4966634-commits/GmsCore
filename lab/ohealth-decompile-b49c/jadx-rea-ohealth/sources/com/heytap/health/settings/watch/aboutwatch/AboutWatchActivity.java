package com.heytap.health.settings.watch.aboutwatch;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.aboutwatch.AboutWatchAdapter;
import com.heytap.health.settings.watch.aboutwatch.law.LawInfoActivity;
import com.heytap.health.settings.watch.psi.PsiListActivity;
import com.heytap.health.settings.watch.psi.UserManaulActivity;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.o5;
import com.oplus.aiunit.vision.p5;
import com.support.dialog.R$style;

@Route(path = "/settings/device/AboutWatchActivity")
/* loaded from: classes11.dex */
public class AboutWatchActivity extends BaseActivity implements p5, AboutWatchAdapter.e {
    public RecyclerView i;
    public AboutWatchAdapter j;
    public AlertDialog k;
    public String l;
    public String m;
    public Bundle n;
    public a o;

    private void qa() {
        Intent intent = getIntent();
        if (intent != null) {
            Bundle bundleExtra = intent.getBundleExtra("settingsDeviceMacBundle");
            this.n = bundleExtra;
            this.m = bundleExtra.getString("settingsDeviceMacType");
            String string = this.n.getString("settingsDeviceMac");
            this.l = string;
            if (TextUtils.isEmpty(string)) {
                finish();
                return;
            }
            f2b.c("AboutWatchActivity", "mBtMac:" + this.l + ", deviceModel:" + this.m);
        }
    }

    @Override // com.oplus.aiunit.vision.p5
    public void X3(final o5 o5Var) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j5
            @Override // java.lang.Runnable
            public final void run() {
                this.i.pa(o5Var);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p5
    public void Y() {
        f2b.c("AboutWatchActivity", " showUnbindingDialog");
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setTitle(R$string.settings_about_watch_loading).setCancelable(false).create();
        this.k = alertDialogCreate;
        ed0.a(alertDialogCreate);
    }

    @Override // com.oplus.aiunit.vision.p5
    public void a0() {
        f2b.c("AboutWatchActivity", " cancelLoadingDialog");
        AlertDialog alertDialog = this.k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.k.cancel();
    }

    @Override // com.heytap.health.settings.watch.aboutwatch.AboutWatchAdapter.e
    public void d9(int i) {
        Intent intent = new Intent(this, (Class<?>) LawInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("settingsDeviceMac", this.l);
        bundle.putInt("WatchRegion", this.j.x(hnh.l().t(this.l)));
        intent.putExtra("settingsDeviceMacBundle", bundle);
        startActivity(intent);
        dxg.f("630402");
    }

    @Override // com.heytap.health.settings.watch.aboutwatch.AboutWatchAdapter.e
    public void h5(int i) {
        this.mContext.startActivity(new Intent(this.mContext, (Class<?>) UserManaulActivity.class));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_about_watch);
        qa();
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(com.heytap.health.band.R$string.band_settings_about_device));
        initToolbar(this.mToolbar, true);
        this.o = new a(this, this.n);
        this.i = (RecyclerView) findViewById(R$id.rv_about_watch);
        this.j = new AboutWatchAdapter(this.m, this.o.N());
        this.i.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.i.setAdapter(this.j);
        this.j.setOnLawItemClickListener(this);
        this.o.w0();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.o.f0();
        super.onDestroy();
    }

    public final /* synthetic */ void pa(o5 o5Var) {
        this.j.B(o5Var);
    }

    @Override // com.heytap.health.settings.watch.aboutwatch.AboutWatchAdapter.e
    public void x4(int i) {
        this.mContext.startActivity(new Intent(this.mContext, (Class<?>) PsiListActivity.class));
    }
}
