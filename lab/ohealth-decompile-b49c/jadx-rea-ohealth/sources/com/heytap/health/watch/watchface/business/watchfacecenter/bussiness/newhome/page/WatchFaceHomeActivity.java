package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.MessageQueue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.core.webservice.Browser;
import com.heytap.health.core.webservice.BrowserView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyCenterActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeListAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.a;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.source.HomeDataSource;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.source.HomeItemDiff;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.aw4;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.fvo;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.luo;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.qop;
import com.oplus.aiunit.vision.rh1;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.yuo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Route(path = "/watch_face/main/WatchFaceHomeActivity")
/* loaded from: classes2.dex */
public class WatchFaceHomeActivity extends BaseWatchFaceActivity<luo, yuo> implements luo, aw4, hgd, HomeListAdapter.m {
    public DevicePageLayout l;
    public RecyclerView m;
    public GridLayoutManager n;
    public MenuItem o;
    public HomeListAdapter p;
    public HomeDataSource q;
    public boolean r = false;
    public GridLayoutManager.SpanSizeLookup s = new a();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (WatchFaceHomeActivity.this.p.P(i)) {
                return 1;
            }
            return WatchFaceHomeActivity.this.n.getSpanCount();
        }
    }

    public static void Pa(Context context, boolean z, String str) {
        boolean zB = bt.j().b(WatchFaceHomeActivity.class);
        boolean zB2 = bt.j().b(WatchFaceMyCenterActivity.class);
        if (!zB || zB2) {
            WatchFaceMyCenterActivity.ib(context, str);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) WatchFaceHomeActivity.class);
        intent.putExtra("is_skip_my_watch_face_page", true);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        context.startActivity(intent);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeListAdapter.m
    public void C1(int i, String str) {
        ((yuo) this.k).E(i, str);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeListAdapter.m
    public void C3(WatchFaceHomeCard.Item item) {
        ((yuo) this.k).I(item);
    }

    public final HomeListAdapter Da(u51 u51Var) {
        HomeListAdapter homeListAdapter = new HomeListAdapter(this, new HomeItemDiff());
        this.p = homeListAdapter;
        homeListAdapter.j0(u51Var.h());
        this.p.setOnItemClickListener(this);
        final GirdItemDecoration girdItemDecoration = new GirdItemDecoration(this, 0.0f);
        girdItemDecoration.c(false);
        this.m.addItemDecoration(girdItemDecoration);
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.juo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ga(girdItemDecoration, (NearUIConfig.Status) obj);
            }
        });
        return this.p;
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeListAdapter.m
    public void E2() {
        ((yuo) this.k).G();
    }

    @Override // com.oplus.aiunit.vision.luo
    public void E3() {
        getStore().clear();
    }

    public final void Ea() {
        final u51 u51VarK = onp.l().k(getDeviceMac());
        if (u51VarK == null) {
            hnp.g("WatchFaceHomeActivity", "[initPagingData] currentDataManager==null ");
            return;
        }
        if (this.q == null) {
            HomeDataSource homeDataSource = new HomeDataSource(u51VarK);
            this.q = homeDataSource;
            homeDataSource.u().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.huo
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.Ha((HomeDataSource.PageStatus) obj);
                }
            });
            com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.a.INSTANCE.a(new Function1() { // from class: com.oplus.aiunit.vision.iuo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.i.Ia(u51VarK, (a.C0428a) obj);
                }
            }).m();
        }
        S5();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    /* renamed from: Fa, reason: merged with bridge method [inline-methods] */
    public yuo sa() {
        return new yuo();
    }

    public final /* synthetic */ void Ga(GirdItemDecoration girdItemDecoration, NearUIConfig.Status status) {
        if (status == NearUIConfig.Status.FOLD) {
            this.n.setSpanCount(3);
            float fB = vd8.b(this, 16, 3, 0);
            girdItemDecoration.d(this, fB, 0.0f, 16 - fB);
            this.p.k0(false);
        } else {
            this.n.setSpanCount(6);
            float fB2 = vd8.b(this, 16, 6, 0);
            girdItemDecoration.d(this, fB2, 0.0f, 16 - fB2);
            this.p.k0(true);
        }
        this.p.notifyDataSetChanged();
    }

    public final /* synthetic */ void Ha(HomeDataSource.PageStatus pageStatus) {
        hnp.a("WatchFaceHomeActivity", "initPaging " + pageStatus);
        if (pageStatus == HomeDataSource.PageStatus.INIT_ERROR) {
            j();
        }
    }

    public final /* synthetic */ Unit Ia(u51 u51Var, a.C0428a c0428a) {
        c0428a.dataSource = this.q;
        if (this.p == null) {
            this.p = Da(u51Var);
        }
        c0428a.adapter = this.p;
        c0428a.recyclerView = this.m;
        c0428a.h(6);
        c0428a.g(10);
        return null;
    }

    public final /* synthetic */ void Ja(int i, rh1 rh1Var) {
        this.r = false;
        if (i == -1) {
            this.r = true;
            Oa();
            Ea();
            return;
        }
        if (i == 1) {
            e0();
            return;
        }
        if (i == 0) {
            j();
            return;
        }
        if (i == 3) {
            c();
            return;
        }
        if (i == 4) {
            this.l.setCurrentPageType(DevicePageType.DEVICE_SYNC_TIMEOUT);
            return;
        }
        if (i != 6) {
            W();
            return;
        }
        Na(true);
        this.l.setCurrentPageType(DevicePageType.LOADING);
        DevicePageLayout devicePageLayout = this.l;
        int i2 = R$string.watch_face_main_loading_resource;
        devicePageLayout.setLoadingTips(getString(i2));
        if (rh1Var instanceof qop) {
            qop qopVar = (qop) rh1Var;
            hnp.a("WatchFaceHomeActivity", "start loading WfProcessNotify" + qopVar);
            if (qopVar != null) {
                int iC = qopVar.c();
                this.l.setLoadingTips(getString(i2) + iC + "%");
            }
        }
    }

    public final /* synthetic */ boolean Ka() {
        Browser.with(this).setView(new BrowserView(this)).supportDarkMode(!xim.z()).build();
        return false;
    }

    public final void La() {
        getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.oplus.aiunit.vision.fuo
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return this.i.Ka();
            }
        });
    }

    public final void Ma() {
        u1o.a(1);
    }

    public final void Na(boolean z) {
        if (z) {
            this.l.setVisibility(0);
            this.m.setVisibility(8);
        } else {
            this.l.setVisibility(8);
            this.m.setVisibility(0);
        }
    }

    public void Oa() {
        MenuItem menuItem = this.o;
        if (menuItem == null || menuItem.isVisible()) {
            return;
        }
        this.o.setVisible(true);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeListAdapter.m
    public void R0(int i, String str) {
        ((yuo) this.k).F(str);
    }

    public void S5() {
        DevicePageType currentPageType = this.l.getCurrentPageType();
        DevicePageType devicePageType = DevicePageType.NORMAL;
        if (currentPageType != devicePageType) {
            this.l.setCurrentPageType(devicePageType);
            Na(false);
        }
    }

    @Override // com.oplus.aiunit.vision.luo
    public void W() {
        this.l.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
        Na(true);
    }

    @Override // com.oplus.aiunit.vision.luo
    public void c() {
        this.l.setCurrentPageType(tkp.a(((yuo) this.k).z()).a());
        Na(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        if (ml0.s()) {
            return;
        }
        String strA = fvo.a();
        List<BaseWatchFaceBean> listI = onp.l().i();
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        printWriter.println("============ Watchface base info: ===========");
        printWriter.println("\n>>connectWatchFaceMacAddress = " + strA);
        printWriter.println("\n>>currentFavorites = " + listI);
        printWriter.println("\n>>currentDeviceInfo = " + deviceInfoH);
    }

    @Override // com.oplus.aiunit.vision.luo
    public void e0() {
        this.l.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        Na(true);
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        ((yuo) this.k).K(false);
        return false;
    }

    @Override // com.oplus.aiunit.vision.aw4
    public String getDeviceMac() {
        return ((yuo) this.k).z();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void j() {
        this.l.setCurrentPageType(DevicePageType.SERVER_INTERNAL_ERROR);
        Na(true);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public View oa() {
        return View.inflate(this, R$layout.watch_face_activity_watch_face_home, null);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_menu_home_page, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_wf_home);
        this.o = menuItemFindItem;
        menuItemFindItem.setVisible(this.r);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        onp.l().r(this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((yuo) this.k).H(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() == R$id.menu_wf_home) {
            WatchFaceMyCenterActivity.ib(this, ((yuo) this.k).z());
            Ma();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        onp.l().o(this);
        super.ra(bundle);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(Bundle bundle) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_face_center_watch_face));
        initToolbar(this.mToolbar, true);
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.dpl_layout);
        this.l = devicePageLayout;
        devicePageLayout.setOnRetryListener(this);
        this.m = (RecyclerView) findViewById(R$id.rv_watch_face);
        ((RecyclerTopLineView) findViewById(R$id.v_top_line)).b(this, this.m);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        this.n = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.s);
        this.n.setInitialPrefetchItemCount(10);
        this.m.setItemViewCacheSize(20);
        this.m.setHasFixedSize(true);
        this.m.setNestedScrollingEnabled(false);
        this.m.setLayoutManager(this.n);
        La();
    }

    @Override // com.oplus.aiunit.vision.aw4
    public void v7(final rh1 rh1Var) {
        final int iB = rh1Var.b();
        hnp.d("WatchFaceHomeActivity", "[onDataChanged] --> status = " + iB + ",commandId = " + rh1Var.a());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.guo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ja(iB, rh1Var);
            }
        });
    }
}
