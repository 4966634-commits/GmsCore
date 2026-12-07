package com.heytap.health.settings.watch.preferences.quickcenter;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$menu;
import com.heytap.health.settings.watch.preferences.dragutils.DragItemAdapter;
import com.heytap.health.settings.watch.preferences.dragutils.DragItemBean;
import com.heytap.health.settings.watch.preferences.dragutils.DragItemTouchHelperCallBack;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lha;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nk6;
import com.oplus.aiunit.vision.ok6;
import com.oplus.aiunit.vision.ur5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class QuickCenterActivity extends BaseActivity implements DragItemAdapter.d, View.OnClickListener {
    public QuickCenterViewModel i;
    public RecyclerView j;
    public DragItemAdapter k;
    public ItemTouchHelper l;
    public DevicePageLayout m;
    public Button n;
    public String o;
    public List<ok6> p;
    public List<ok6> q;
    public Observer<nk6> r = new b();
    public Observer<Integer> s = new c();

    public class a implements hgd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.hgd
        public boolean e3(DevicePageLayout devicePageLayout) {
            QuickCenterActivity.this.Da();
            return true;
        }
    }

    public class b implements Observer<nk6> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(nk6 nk6Var) {
            f2b.c("QuickCenterActivity", "queryQuickCenterList:" + nk6Var);
            if (nk6Var == null || nk6Var.b() != 100000) {
                QuickCenterActivity.this.Ha(DevicePageType.DEVICE_CONNECT_ERROR);
                return;
            }
            QuickCenterActivity quickCenterActivity = QuickCenterActivity.this;
            quickCenterActivity.p = quickCenterActivity.Ka(nk6Var.a());
            QuickCenterActivity quickCenterActivity2 = QuickCenterActivity.this;
            quickCenterActivity2.q = quickCenterActivity2.Ka(quickCenterActivity2.i.n());
            QuickCenterActivity.this.k.y(QuickCenterActivity.this.p);
            QuickCenterActivity.this.Ca();
        }
    }

    public class c implements Observer<Integer> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            f2b.c("QuickCenterActivity", "updateQuickCenterList:" + num);
            if (num.intValue() != 100000) {
                iin.e(QuickCenterActivity.this.getResources().getString(R$string.lib_base_retry_later));
                return;
            }
            QuickCenterViewModel quickCenterViewModel = QuickCenterActivity.this.i;
            QuickCenterActivity quickCenterActivity = QuickCenterActivity.this;
            quickCenterViewModel.r(quickCenterActivity.Ja(quickCenterActivity.p));
            QuickCenterActivity quickCenterActivity2 = QuickCenterActivity.this;
            quickCenterActivity2.q = quickCenterActivity2.Ka(quickCenterActivity2.i.n());
            QuickCenterActivity.this.k.y(QuickCenterActivity.this.p);
            QuickCenterActivity.this.n.setEnabled(false);
            QuickCenterActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ca() {
        this.m.setVisibility(8);
        this.n.setVisibility(0);
        this.j.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Da() {
        this.p = new ArrayList();
        this.i.p().observe(this, this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ea(DialogInterface dialogInterface, int i) {
        if (lo4.managerApi.isCurrentConnected()) {
            dialogInterface.dismiss();
            La();
        } else {
            iin.e(getResources().getString(R$string.lib_base_device_disconnected_retry_later));
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fa(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    private void Ga() {
        if (getIntent() == null) {
            f2b.v("QuickCenterActivity", "mBundle is null");
            finish();
        } else {
            this.o = getIntent().getBundleExtra("settingsDeviceMacBundle").getString("settingsDeviceMac");
            QuickCenterViewModel quickCenterViewModel = (QuickCenterViewModel) ViewModelProviders.of(this).get(QuickCenterViewModel.class);
            this.i = quickCenterViewModel;
            quickCenterViewModel.o(this.o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ha(DevicePageType devicePageType) {
        this.m.setVisibility(0);
        this.m.setCurrentPageType(devicePageType);
        this.n.setVisibility(4);
        this.j.setVisibility(4);
    }

    private void Ia() {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        cOUIAlertDialogBuilder.setTitle(R$string.lib_base_dialog_save_edit);
        cOUIAlertDialogBuilder.setPositiveButton(com.heytap.health.settings.R$string.settings_save, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i6f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ea(dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.j6f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Fa(dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<DragItemBean> Ja(List<ok6> list) {
        if (bwa.a(list)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ok6 ok6Var : list) {
            if (ok6Var.b() == 2) {
                arrayList.add(ok6Var.a());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ok6> Ka(List<DragItemBean> list) {
        ArrayList arrayList = new ArrayList();
        if (!bwa.a(list)) {
            arrayList.add(new ok6(3));
            arrayList.add(new ok6(1));
            Iterator<DragItemBean> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ok6(2, it.next()));
            }
        }
        return arrayList;
    }

    private void R() {
        List<ok6> list;
        List<ok6> list2 = this.p;
        if (list2 == null || (list = this.q) == null || list2.equals(list)) {
            finish();
        } else {
            Ia();
        }
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(com.heytap.health.settings.R$string.settings_quick_center));
        initToolbar(this.mToolbar, true);
        Button button = (Button) findViewById(R$id.button_ensure);
        this.n = button;
        button.setOnClickListener(this);
        this.n.setEnabled(false);
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.error_page);
        this.m = devicePageLayout;
        devicePageLayout.setOnRetryListener(new a());
        RecyclerView recyclerView = (RecyclerView) findViewById(com.heytap.health.band.R$id.rv_settings);
        this.j = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.j.setLayoutManager(new LinearLayoutManager(this));
        DragItemAdapter dragItemAdapter = new DragItemAdapter(this, ((Boolean) ur5.d(this.o).a(new Function1() { // from class: com.oplus.aiunit.vision.k6f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).I7());
            }
        })).booleanValue());
        this.k = dragItemAdapter;
        this.j.setAdapter(dragItemAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new DragItemTouchHelperCallBack(this.k));
        this.l = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.j);
        Ha(DevicePageType.LOADING);
    }

    @Override // com.heytap.health.settings.watch.preferences.dragutils.DragItemAdapter.d
    public boolean A1() {
        if (lo4.managerApi.isCurrentConnected()) {
            return true;
        }
        iin.e(getResources().getString(R$string.lib_base_device_disconnected_retry_later));
        return false;
    }

    public final void La() {
        List<ok6> list = this.p;
        if (list == null) {
            f2b.v("QuickCenterActivity", "mTmpDragItemBeans is null");
        } else {
            this.i.s(Ja(list)).observe(this, this.s);
        }
    }

    @Override // com.heytap.health.settings.watch.preferences.dragutils.DragItemAdapter.d
    public void b(RecyclerView.ViewHolder viewHolder) {
        this.l.startDrag(viewHolder);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        R();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_ensure) {
            if (lo4.managerApi.isCurrentConnected()) {
                La();
            } else {
                iin.e(getResources().getString(R$string.lib_base_device_disconnected_retry_later));
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        lha.a.b();
        setContentView(R$layout.settings_activity_control_center);
        Ga();
        initView();
        Da();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.settings_control_center, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.refresh) {
            List<ok6> listKa = Ka(this.i.n());
            this.p = listKa;
            this.k.y(listKa);
            this.n.setEnabled(false);
        } else if (menuItem.getItemId() == 16908332) {
            R();
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.settings.watch.preferences.dragutils.DragItemAdapter.d
    public void u(List<ok6> list) {
        this.p = list;
        if (list.equals(this.q)) {
            this.n.setEnabled(false);
        } else {
            this.n.setEnabled(true);
        }
    }
}
