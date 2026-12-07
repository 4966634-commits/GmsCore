package com.heytap.health.settings.watch.sporthealthsettings.activity.customize;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.permission.b;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$plurals;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter.CustomizeListAdapter;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeNameBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model.CustomizeListViewModel;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.sok;
import com.oplus.aiunit.vision.ufd;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.zg4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

@Route(path = "/device_settings_impl/CustomizeListActivity")
/* loaded from: classes11.dex */
public class CustomizeListActivity extends BaseActivity implements ufd<CustomizeNameBean>, up4.a {
    public CustomizeListAdapter i;
    public CustomizeListViewModel j;
    public b k;
    public String l;
    public String m;
    public String n;
    public AlertDialog o;
    public TextView p;
    public boolean q;

    public class a implements Observer<List<CustomizeNameBean>> {
        public final /* synthetic */ LiveData i;

        public a(LiveData liveData) {
            this.i = liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<CustomizeNameBean> list) {
            if (CustomizeListActivity.this.isDestroyed()) {
                this.i.removeObserver(this);
                return;
            }
            CustomizeListActivity.this.h();
            CustomizeListActivity.this.Ca(list);
            CustomizeListActivity.this.i.v(list);
        }
    }

    private void initView() {
        this.k = new b(getSupportFragmentManager());
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar.setTitle(ua() ? getString(R$string.settings_sports_data_item_set_new) : getString(R$string.settings_customize_sport_title_phone));
        initToolbar(this.mToolbar, true);
        TextView textView = (TextView) findViewById(com.heytap.health.device_settings.impl.R$id.tv_customizelist_toptip);
        this.p = textView;
        textView.setVisibility(8);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(com.heytap.health.device_settings.impl.R$id.rv_customizelist);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        CustomizeListAdapter customizeListAdapter = new CustomizeListAdapter(this.l);
        this.i = customizeListAdapter;
        cOUIRecyclerView.setAdapter(customizeListAdapter);
        this.i.setOnItemClickListener(this);
        View viewFindViewById = findViewById(com.heytap.health.device_settings.impl.R$id.btn_customizelist_add);
        if (ua()) {
            viewFindViewById.setVisibility(8);
        } else {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fh4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.lambda$initView$0(view);
                }
            });
        }
        this.j = (CustomizeListViewModel) ViewModelProviders.of(this, new CustomizeListViewModel.CustomizeListViewModelFactory(this.m)).get(CustomizeListViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        if (this.i.getJ() >= 10) {
            iin.e(getResources().getQuantityString(R$plurals.settings_customize_sport_max_sport, 10, 10));
        } else {
            Da(-1, null);
        }
    }

    private void wa() {
        n2(getString(R$string.settings_customize_sport_getdataing));
        LiveData<List<CustomizeNameBean>> liveDataA = this.j.A(ua() ? 1 : 2);
        liveDataA.observeForever(new a(liveDataA));
    }

    public final /* synthetic */ void Aa(int i, CustomizeNameBean customizeNameBean, Map map) {
        h();
        xa(i, customizeNameBean);
    }

    @Override // com.oplus.aiunit.vision.ufd
    /* renamed from: Ba, reason: merged with bridge method [inline-methods] */
    public void V8(int i, CustomizeNameBean customizeNameBean) {
        Da(i, customizeNameBean);
    }

    public final void Ca(List<CustomizeNameBean> list) {
        this.p.setVisibility(((!bwa.a(list) && list.get(0).isEmpty()) || ua()) ? 8 : 0);
    }

    public final void Da(final int i, final CustomizeNameBean customizeNameBean) {
        if (!lo4.managerApi.isConnected(this.m)) {
            iin.d(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
        } else if (ua()) {
            xa(i, customizeNameBean);
        } else {
            n2(getString(R$string.settings_customize_sport_getdataing));
            ch4.g().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.gh4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.Aa(i, customizeNameBean, (Map) obj);
                }
            });
        }
    }

    public void h() {
        AlertDialog alertDialog = this.o;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.o.dismiss();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void n2(String str) {
        f2b.c("CustomizeListActivity", "showLoading-->" + str);
        AlertDialog alertDialog = this.o;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialogC = af2.a.c(this, str);
        this.o = alertDialogC;
        alertDialogC.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.eh4
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.i.za(dialogInterface, i, keyEvent);
            }
        });
        ed0.a(this.o);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        va();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_customizelist);
        try {
            String stringExtra = getIntent().getStringExtra("bundle_from");
            this.l = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                va();
                return;
            }
            this.m = getIntent().getStringExtra("currentMac");
            this.n = getIntent().getStringExtra("settingsDeviceMacType");
            initView();
            lo4.devicePrimary.nodeApi.h(this);
            wa();
        } catch (Exception e) {
            f2b.f(e.getMessage());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h();
        lo4.devicePrimary.nodeApi.e(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        va();
        return true;
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        f2b.c("CustomizeListActivity", "onConnect: ");
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(Node node) {
        f2b.c("CustomizeListActivity", "onDisconnect: ");
        va();
    }

    public final boolean ua() {
        return "data_from_watch".equals(this.l);
    }

    public final void va() {
        if (this.q) {
            return;
        }
        zg4.a();
        finish();
    }

    public final void xa(final int i, final CustomizeNameBean customizeNameBean) {
        int i2;
        Class<?> cls;
        Intent intent = new Intent();
        intent.putExtra("currentMac", this.m);
        if (ua()) {
            if (customizeNameBean != null) {
                if (customizeNameBean.getCustomizeBeans().isEmpty()) {
                    f2b.g("CustomizeListActivity", "startCustomize-->data.getCustomizeBeans().isEmpty()");
                    return;
                }
                intent.putExtra("bundle_data", customizeNameBean.getCustomizeBeans().get(0));
                intent.putExtra("bundle_customize_sport_type", customizeNameBean.getStyle());
                intent.putExtra("bundle_remove_unselect", false);
                intent.putExtra("bundle_max_add", customizeNameBean.getMaxSelect());
                String name = customizeNameBean.getName();
                if (ch4.m(name)) {
                    String strA = sok.a(customizeNameBean.getStyle());
                    if (!TextUtils.isEmpty(strA)) {
                        name = strA;
                    }
                }
                intent.putExtra("bundle_titlename", name);
            }
            cls = CustomizeDataActivity.class;
            i2 = 100;
        } else {
            if (customizeNameBean != null) {
                intent.putExtra("bundle_data", customizeNameBean);
                intent.putExtra("bundle_max_add", customizeNameBean.getMaxSelect());
            }
            intent.putExtra("settingsDeviceMacType", this.n);
            i2 = 101;
            cls = CustomizeActivity.class;
        }
        intent.setClass(this, cls);
        this.q = true;
        this.k.d(intent, i2, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.hh4
            @Override // com.heytap.health.base.permission.b.InterfaceC0321b
            public final void d(int i3, int i4, Intent intent2) {
                this.a.ya(customizeNameBean, i, i3, i4, intent2);
            }
        });
    }

    public final /* synthetic */ void ya(CustomizeNameBean customizeNameBean, int i, int i2, int i3, Intent intent) {
        if (i3 == -1) {
            if (i2 == 100) {
                try {
                    CustomizeBean customizeBean = (CustomizeBean) intent.getSerializableExtra("bundle_data");
                    if (customizeNameBean != null) {
                        List<CustomizeBean> customizeBeans = customizeNameBean.getCustomizeBeans();
                        customizeBeans.clear();
                        customizeBeans.add(customizeBean);
                        this.j.B(i, this.i, customizeNameBean);
                    }
                    f2b.c("CustomizeListActivity", "RESULT_OK-->" + customizeBean + "    requestCode:" + i2);
                } catch (Exception e) {
                    f2b.f(e.getMessage());
                }
            } else {
                try {
                    CustomizeNameBean customizeNameBean2 = (CustomizeNameBean) intent.getSerializableExtra("bundle_data");
                    this.j.B(i, this.i, customizeNameBean2);
                    iin.e(getString(R$string.settings_customize_sync_done));
                    f2b.c("CustomizeListActivity", "RESULT_OK-->" + customizeNameBean2 + "    requestCode:" + i2);
                } catch (Exception e2) {
                    f2b.f(e2.getMessage());
                }
            }
        } else if (i3 == CustomizeActivity.L) {
            this.j.G(i, this.i);
            iin.e(getString(R$string.settings_customize_delete_success));
            f2b.c("CustomizeListActivity", "RESULT_DELETE-->" + i);
        }
        this.q = false;
        Ca(this.i.t());
        int iC = f46.a(lo4.managerApi.getCurrentConnectId()).C(false);
        if (iC != -1) {
            iin.e(getString(iC));
            va();
        }
    }

    public final /* synthetic */ boolean za(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return true;
        }
        dialogInterface.dismiss();
        va();
        return true;
    }
}
