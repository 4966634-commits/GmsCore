package com.heytap.health.band.settings.about;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.about.AboutBandAdapter;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.e5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f5;

/* loaded from: classes8.dex */
public class AboutBandActivity extends BaseActivity implements f5, AboutBandAdapter.c {
    public RecyclerView i;
    public AboutBandAdapter j;
    public AlertDialog k;
    public String l;
    public a m;
    public Bundle n;
    public String o = AboutBandActivity.class.getSimpleName();

    @Override // com.oplus.aiunit.vision.f5
    public void H7(final e5 e5Var) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b5
            @Override // java.lang.Runnable
            public final void run() {
                this.i.qa(e5Var);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.f5
    public void a0() {
        AlertDialog alertDialog = this.k;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.k.cancel();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_settings);
        pa();
        if (TextUtils.isEmpty(this.l)) {
            finish();
            f2b.g(this.o, "deviceMac is empty");
            return;
        }
        this.m = new a(this, this.l);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_settings_sport_about));
        initToolbar(this.mToolbar, true);
        this.i = (RecyclerView) findViewById(R$id.rv_more_settings);
        this.j = new AboutBandAdapter(this.m.N());
        this.i.setLayoutManager(new COUILinearLayoutManager(this.mContext, 1, false));
        this.i.setAdapter(this.j);
        this.j.setOnLawItemClickListener(this);
        this.m.s0();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.m.f0();
        super.onDestroy();
    }

    public final void pa() {
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Bundle bundleExtra = intent.getBundleExtra("settingsDeviceMacBundle");
                this.n = bundleExtra;
                if (bundleExtra != null) {
                    this.l = bundleExtra.getString("settingsDeviceMac", "");
                }
            } catch (Exception unused) {
            }
        }
    }

    public final /* synthetic */ void qa(e5 e5Var) {
        this.j.y(e5Var);
    }
}
