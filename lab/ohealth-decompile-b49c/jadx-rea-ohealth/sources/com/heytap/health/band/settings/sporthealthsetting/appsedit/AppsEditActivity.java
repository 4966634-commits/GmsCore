package com.heytap.health.band.settings.sporthealthsetting.appsedit;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.sporthealthsetting.appsedit.EditAppsAdapter;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.zg0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class AppsEditActivity extends BaseActivity implements EditAppsAdapter.d, EditAppsAdapter.e, zg0 {
    public RecyclerView i;
    public EditAppsAdapter j;
    public AppEditPresenter k;
    public ItemTouchHelper l;
    public String m;
    public boolean n;
    public String o;

    private void initView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_settings);
        this.i = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.i.setLayoutManager(new LinearLayoutManager(this));
        EditAppsAdapter editAppsAdapter = new EditAppsAdapter(this, this, this);
        this.j = editAppsAdapter;
        this.i.setAdapter(editAppsAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new AppItemTouchHelperCallBack(this.j));
        this.l = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.i);
    }

    private void oa() {
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Bundle bundleExtra = intent.getBundleExtra("settingsDeviceMacBundle");
                if (bundleExtra != null) {
                    this.m = bundleExtra.getString("settingsDeviceMac", "");
                    this.n = "OB19B3".equals(bundleExtra.getString("settingsDeviceMacType"));
                    this.o = bundleExtra.getString("settingsDeviceMacVersion", "");
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.heytap.health.band.settings.sporthealthsetting.appsedit.EditAppsAdapter.d
    public void b(RecyclerView.ViewHolder viewHolder) {
        this.l.startDrag(viewHolder);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_apps_edit);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_settings_apps));
        initToolbar(this.mToolbar, true);
        initView();
        oa();
        AppEditPresenter appEditPresenter = new AppEditPresenter(this, this.m, this.n, this.o);
        this.k = appEditPresenter;
        appEditPresenter.c0();
    }

    @Override // com.oplus.aiunit.vision.zg0
    public void p(ArrayList<AppEditBean> arrayList) {
        EditAppsAdapter editAppsAdapter = this.j;
        if (editAppsAdapter != null) {
            editAppsAdapter.z(arrayList);
        }
    }

    @Override // com.heytap.health.band.settings.sporthealthsetting.appsedit.EditAppsAdapter.e
    public void u(List<AppEditBean> list) {
        this.k.s0(list);
    }
}
