package com.heytap.health.band.settings.preference;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.preference.PreferenceAdapter;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.BaseNearAlertDialog;
import com.oplus.aiunit.vision.ave;
import com.oplus.aiunit.vision.blb;
import com.oplus.aiunit.vision.bve;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gve;
import com.oplus.aiunit.vision.zue;
import java.util.List;

/* loaded from: classes8.dex */
public class PreferenceActivity extends BaseActivity implements PreferenceAdapter.c, bve {
    public RecyclerView i;
    public PreferenceAdapter j;
    public ave k;
    public Bundle l;

    @Override // com.oplus.aiunit.vision.bve
    public void D1() {
        new BaseNearAlertDialog.Builder(this).setTitle(R$string.band_setting_wear).setSingleChoiceItems(new CharSequence[]{getResources().getString(R$string.band_settings_wear_left), getResources().getString(R$string.band_settings_wear_right)}, this.k.Q(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tue
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.ra(dialogInterface, i);
            }
        }).setCancelable(true).create().show();
    }

    @Override // com.heytap.health.band.settings.preference.PreferenceAdapter.c
    public void a(int i) {
        this.k.a(i);
    }

    @Override // com.oplus.aiunit.vision.bve
    public void f7(List<zue> list) {
        this.j.v(list);
    }

    @Override // com.heytap.health.band.settings.preference.PreferenceAdapter.c
    public void g(int i, boolean z) {
        this.k.g(i, z);
    }

    @Override // com.oplus.aiunit.vision.bve
    public Activity getContext() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.bve
    public void h7(boolean z, zue zueVar) {
        if (z) {
            this.j.w(zueVar);
        } else {
            f2b.v("PreferenceActivity", "send wear result: false");
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.k.d(i, i2, intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_sport_health_settings);
        if (!qa()) {
            finish();
            return;
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.band_settings_band_preference));
        initToolbar(this.mToolbar, true);
        this.i = (RecyclerView) findViewById(R$id.rv_settings);
        PreferenceAdapter preferenceAdapter = new PreferenceAdapter();
        this.j = preferenceAdapter;
        preferenceAdapter.setOnItemClickListener(this);
        this.i.setLayoutManager(new COUILinearLayoutManager(this.mContext, 1, false));
        this.i.setAdapter(this.j);
        gve gveVar = new gve(this, this.l);
        this.k = gveVar;
        gveVar.c0();
    }

    public final boolean qa() {
        Intent intent = getIntent();
        if (intent != null) {
            this.l = intent.getBundleExtra("settingsDeviceMacBundle");
        }
        return this.l != null;
    }

    public final /* synthetic */ void ra(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
        this.k.L(i);
        dxg.h(blb.c, String.valueOf(i));
    }

    public final /* synthetic */ void sa(zue zueVar) {
        this.j.w(zueVar);
    }

    @Override // com.oplus.aiunit.vision.bve
    public void t4(final zue zueVar) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sue
            @Override // java.lang.Runnable
            public final void run() {
                this.i.sa(zueVar);
            }
        });
    }
}
