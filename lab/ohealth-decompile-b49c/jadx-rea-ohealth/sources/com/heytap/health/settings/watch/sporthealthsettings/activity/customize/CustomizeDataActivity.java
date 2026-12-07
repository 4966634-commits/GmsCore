package com.heytap.health.settings.watch.sporthealthsettings.activity.customize;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device_settings.impl.R$color;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$menu;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter.CustomizeDataAdapter;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model.CustomizeDataViewModel;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class CustomizeDataActivity extends BaseActivity implements View.OnClickListener, CustomizeDataAdapter.a {
    public CustomizeBean i;
    public List<CustomizeDataBean> j = new ArrayList();
    public List<CustomizeDataBean> k = new ArrayList();
    public Button l;
    public ItemTouchHelper m;
    public CustomizeDataAdapter n;
    public CustomizeDataViewModel o;
    public TextView p;
    public boolean q;
    public boolean r;
    public AlertDialog s;
    public boolean t;
    public int u;
    public String v;
    public String w;

    private void init() {
        try {
            this.i = (CustomizeBean) getIntent().getSerializableExtra("bundle_data");
            this.t = getIntent().getBooleanExtra("bundle_remove_unselect", true);
            this.u = getIntent().getIntExtra("bundle_max_add", 0);
            this.v = getIntent().getStringExtra("currentMac");
            this.w = getIntent().getStringExtra("bundle_titlename");
        } catch (Exception e) {
            f2b.f(e.getMessage());
        }
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        if (TextUtils.isEmpty(this.w)) {
            this.mToolbar.setTitle(getString(R$string.settings_customize_sport_adddata_new));
        } else {
            this.mToolbar.setTitle(this.w);
        }
        initToolbar(this.mToolbar, true);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(com.heytap.health.device_settings.impl.R$id.rv_customizedata_list);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.n = new CustomizeDataAdapter(this, this.u);
        this.m = new ItemTouchHelper(new CustomizeDataItemTouchHelperCallBack(this.n));
        cOUIRecyclerView.setAdapter(this.n);
        this.m.attachToRecyclerView(cOUIRecyclerView);
        this.p = (TextView) findViewById(com.heytap.health.device_settings.impl.R$id.tv_customizedata_toptip);
        Button button = (Button) findViewById(com.heytap.health.device_settings.impl.R$id.btn_customizedata_save);
        this.l = button;
        button.setOnClickListener(this);
        this.o = (CustomizeDataViewModel) ViewModelProviders.of(this).get(CustomizeDataViewModel.class);
    }

    private void j0() {
        if (this.s == null) {
            TextView textView = new TextView(this);
            textView.setGravity(17);
            textView.setTextColor(ContextCompat.getColor(this, R.color.black));
            int iA = bc6.a(this, 30.0f);
            textView.setPaddingRelative(iA, bc6.a(this, 24.0f), iA, bc6.a(this, 12.0f));
            textView.setTextSize(16.0f);
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView.setText(getString(R$string.settings_customize_sport_delete_tip));
            this.s = new COUIAlertDialogBuilder(this).setTitle("").setView(textView).setNegativeButton(getString(R$string.settings_customize_sport_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ug4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).setPositiveButton(getString(R$string.settings_customize_sport_delete), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vg4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.ta(dialogInterface, i);
                }
            }).setCancelable(false).create();
        }
        this.s.show();
    }

    private void ra() {
        List<CustomizeDataBean> customizeDataBeans = this.i.getCustomizeDataBeans();
        for (CustomizeDataBean customizeDataBean : customizeDataBeans) {
            if (customizeDataBean.isAdd()) {
                this.j.add(customizeDataBean);
            }
        }
        boolean z = false;
        if (!customizeDataBeans.get(0).isAdd()) {
            this.p.setVisibility(8);
            this.q = false;
        } else if (this.i.getIndex() != 1) {
            this.q = true;
        }
        if (this.i.getNormalSelectData() != null && !this.i.getNormalSelectData().isEmpty()) {
            z = true;
        }
        this.r = z;
        this.o.o(customizeDataBeans).observe(this, new Observer() { // from class: com.oplus.aiunit.vision.tg4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.sa((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sa(List list) {
        this.n.u(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ta(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (!lo4.managerApi.isConnected(this.v)) {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
        } else {
            setResult(CustomizeActivity.L);
            finish();
        }
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter.CustomizeDataAdapter.a
    public void Z8() {
        if (this.n.t().size() > 0) {
            this.p.setVisibility(this.n.t().get(0).isAdd() ? 0 : 8);
            this.k.clear();
            for (CustomizeDataBean customizeDataBean : this.n.t()) {
                if (customizeDataBean.isAdd() && !customizeDataBean.isTipType()) {
                    this.k.add(customizeDataBean);
                }
            }
            this.l.setEnabled(!this.k.equals(this.j));
        }
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter.CustomizeDataAdapter.a
    public void b(RecyclerView.ViewHolder viewHolder) {
        this.m.startDrag(viewHolder);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == com.heytap.health.device_settings.impl.R$id.btn_customizedata_save) {
            if (!lo4.managerApi.isConnected(this.v)) {
                iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
                return;
            }
            List<CustomizeDataBean> listT = this.n.t();
            Iterator<CustomizeDataBean> it = listT.iterator();
            while (it.hasNext()) {
                CustomizeDataBean next = it.next();
                if (next.isTipType()) {
                    it.remove();
                } else if (this.t && !next.isAdd()) {
                    it.remove();
                }
            }
            this.i.setCustomizeDataBeans(listT);
            Intent intent = new Intent();
            intent.putExtra("bundle_data", this.i);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_customizedata);
        init();
        initView();
        ra();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.q) {
            getMenuInflater().inflate(R$menu.settings_custiomize_title_delete, menu);
        } else if (this.r) {
            getMenuInflater().inflate(R$menu.settings_customize_title_reset, menu);
            MenuItem menuItemFindItem = menu.findItem(com.heytap.health.device_settings.impl.R$id.menu_reset);
            SpannableString spannableString = new SpannableString(menuItemFindItem.getTitle());
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R$color.settings_customize_settings_customize_blue)), 0, spannableString.length(), 0);
            menuItemFindItem.setTitle(spannableString);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.heytap.health.device_settings.impl.R$id.menu_delete) {
            f2b.c("CustomizeDataActivity", "delete customize");
            j0();
        } else if (menuItem.getItemId() == com.heytap.health.device_settings.impl.R$id.menu_reset) {
            f2b.c("CustomizeDataActivity", "reset customize");
            ua();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final void ua() {
        this.o.r(this.i);
        Z8();
    }
}
