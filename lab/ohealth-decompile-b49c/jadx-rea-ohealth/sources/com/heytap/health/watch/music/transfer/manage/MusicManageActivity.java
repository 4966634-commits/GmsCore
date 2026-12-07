package com.heytap.health.watch.music.transfer.manage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.a;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.heytap.health.base.R$id;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.device.ota.viewmodel.ConnectionStatusViewModel;
import com.heytap.health.watch.music.BaseMusicActivity;
import com.heytap.health.watch.music.R$drawable;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.viewmodel.MusicManageViewModel;
import com.heytap.health.watch.music.transfer.watch2.Song2Fragment;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ulc;
import java.util.List;
import java.util.Map;

@Route(path = "/watch_music/MusicManageActivity")
/* loaded from: classes2.dex */
public class MusicManageActivity extends BaseMusicActivity implements hgd {
    public DevicePageLayout l;
    public COUITabLayout m;
    public COUIViewPager2 n;
    public MenuItem o;
    public MenuItem p;
    public MenuItem q;
    public MenuItem r;
    public MenuItem s;
    public boolean t;
    public String[] u = null;
    public com.coui.appcompat.tablayout.a v;
    public MusicManageViewModel w;
    public ConnectionStatusViewModel x;

    public class a implements COUITabLayout.c {
        public a() {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void a(fh2 fh2Var) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void b(fh2 fh2Var) {
            MusicManageActivity.this.w.t(fh2Var.d());
            MusicManageActivity.this.invalidateOptionsMenu();
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void c(fh2 fh2Var) {
        }
    }

    public class b extends COUIFragmentStateAdapter {
        public b(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
        @NonNull
        public Fragment createFragment(int i) {
            return i == 1 ? PlaylistFragment.G0(MusicManageActivity.this.getMMac()) : SongFragment.T0(MusicManageActivity.this.getMMac());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return MusicManageActivity.this.u.length;
        }
    }

    public class c extends COUIFragmentStateAdapter {
        public c(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
        @NonNull
        public Fragment createFragment(int i) {
            return Song2Fragment.M0(MusicManageActivity.this.getMMac());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return 1;
        }
    }

    private void Ka() {
        jnc.G(getMMac()).n.postValue(Boolean.TRUE);
        MusicManageViewModel musicManageViewModel = this.w;
        musicManageViewModel.o(false, musicManageViewModel.n);
        this.x.u().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.qnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.La((String) obj);
            }
        });
        this.w.n.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.rnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ma((Boolean) obj);
            }
        });
        this.w.p.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.snc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Na((Boolean) obj);
            }
        });
        jnc.G(getMMac()).n.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.tnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Oa((Boolean) obj);
            }
        });
        jnc.G(getMMac()).j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.unc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Pa((List) obj);
            }
        });
        jnc.G(getMMac()).k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.vnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Qa((Map) obj);
            }
        });
        this.w.l.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.wnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ra((Boolean) obj);
            }
        });
        this.w.m.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.xnc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Sa((Boolean) obj);
            }
        });
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.l = (DevicePageLayout) findViewById(com.heytap.health.watch.music.R$id.dpl_layout);
        this.m = (COUITabLayout) findViewById(com.heytap.health.watch.music.R$id.music_tabLayout);
        this.n = (COUIViewPager2) findViewById(com.heytap.health.watch.music.R$id.music_viewpager2);
        this.mToolbar.setTitle(getString(R$string.watch_music_manage));
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this, this.mToolbar, true);
        if (!ulc.a(getMMac()).z4()) {
            this.m.setVisibility(8);
            this.n.setAdapter(new c(this));
            return;
        }
        this.m.setVisibility(0);
        this.u = new String[]{getString(R$string.watch_music_song), getString(R$string.watch_music_playlist)};
        this.m.addOnTabSelectedListener(new a());
        this.n.setAdapter(new b(this));
        com.coui.appcompat.tablayout.a aVar = new com.coui.appcompat.tablayout.a(this.m, this.n, new a.InterfaceC0183a() { // from class: com.oplus.aiunit.vision.pnc
            @Override // com.coui.appcompat.tablayout.a.InterfaceC0183a
            public final void a(fh2 fh2Var, int i) {
                this.a.Ta(fh2Var, i);
            }
        });
        this.v = aVar;
        aVar.a();
    }

    public final /* synthetic */ void La(String str) {
        if (TextUtils.equals("status_disconnection_mode", str)) {
            this.t = false;
            this.l.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            jnc.G(getMMac()).n.postValue(Boolean.FALSE);
        } else if (TextUtils.equals("status_low_smart_mode", str)) {
            this.t = false;
            this.l.setCurrentPageType(DevicePageType.LITTLE_SMART_MODULE);
            jnc.G(getMMac()).n.postValue(Boolean.FALSE);
        } else if (TextUtils.equals("status_stub_mode", str)) {
            this.t = false;
            this.l.setCurrentPageType(DevicePageType.ON_STUB_MODULE);
            jnc.G(getMMac()).n.postValue(Boolean.FALSE);
        } else {
            jnc.G(getMMac()).n.postValue(Boolean.TRUE);
            qa();
        }
        invalidateOptionsMenu();
    }

    public final /* synthetic */ void Ma(Boolean bool) {
        if (bool.booleanValue()) {
            this.mToolbar.setIsTitleCenterStyle(true);
            this.mToolbar.setTitle("");
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            }
            this.m.setVisibility(8);
            this.n.setUserInputEnabled(false);
        } else {
            this.mToolbar.setIsTitleCenterStyle(false);
            this.mToolbar.setTitle(getString(R$string.watch_music_manage));
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
            if (ulc.a(getMMac()).z4()) {
                this.m.setVisibility(0);
            }
            this.n.setUserInputEnabled(true);
        }
        invalidateOptionsMenu();
    }

    public final /* synthetic */ void Na(Boolean bool) {
        invalidateOptionsMenu();
    }

    public final /* synthetic */ void Oa(Boolean bool) {
        if (bool.booleanValue()) {
            this.l.setCurrentPageType(DevicePageType.LOADING);
        } else if (this.l.getCurrentPageType() == DevicePageType.LOADING) {
            this.l.setCurrentPageType(DevicePageType.NORMAL);
        }
    }

    public final /* synthetic */ void Pa(List list) {
        fh2 fh2VarU = this.m.U(0);
        if (fh2VarU == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            fh2VarU.q(getString(R$string.watch_music_song));
        } else {
            fh2VarU.q(getString(R$string.watch_music_song_with_number, Integer.valueOf(list.size())));
        }
    }

    public final /* synthetic */ void Qa(Map map) {
        fh2 fh2VarU = this.m.U(1);
        if (fh2VarU == null) {
            return;
        }
        if (map == null || map.isEmpty()) {
            fh2VarU.q(getString(R$string.watch_music_playlist));
        } else {
            fh2VarU.q(getString(R$string.watch_music_playlist_with_number, Integer.valueOf(map.size())));
        }
    }

    public final /* synthetic */ void Ra(Boolean bool) {
        if (this.m.getSelectedTabPosition() != 0) {
            return;
        }
        if (!bool.booleanValue()) {
            MusicManageViewModel musicManageViewModel = this.w;
            musicManageViewModel.o(false, musicManageViewModel.n);
        }
        invalidateOptionsMenu();
    }

    public final /* synthetic */ void Sa(Boolean bool) {
        if (this.m.getSelectedTabPosition() != 1) {
            return;
        }
        if (!bool.booleanValue()) {
            MusicManageViewModel musicManageViewModel = this.w;
            musicManageViewModel.o(false, musicManageViewModel.n);
        }
        invalidateOptionsMenu();
    }

    public final /* synthetic */ void Ta(fh2 fh2Var, int i) {
        fh2Var.q(this.u[i]);
    }

    public final /* synthetic */ void Ua(boolean z) {
        if (z) {
            jnc.G(getMMac()).n.postValue(Boolean.TRUE);
            pa();
            invalidateOptionsMenu();
        } else {
            if (this.l.getCurrentPageType() == DevicePageType.DEVICE_CONNECT_ERROR || this.l.getCurrentPageType() == DevicePageType.LITTLE_SMART_MODULE || this.l.getCurrentPageType() == DevicePageType.ON_STUB_MODULE) {
                return;
            }
            this.t = false;
            this.l.setCurrentPageType(DevicePageType.CUSTOM);
            this.l.setExceptionImage(R$drawable.watch_music_empty_song);
            this.l.setExceptionTitle(getString(ulc.a(getMMac()).T4()));
            this.l.setExceptionTips(getString(ulc.a(getMMac()).X4()));
            this.l.setRetryBtnVisibility(false);
            jnc.G(getMMac()).n.postValue(Boolean.FALSE);
            invalidateOptionsMenu();
        }
    }

    public final /* synthetic */ void Va(boolean z) {
        if (z) {
            this.t = true;
            this.w.s();
            invalidateOptionsMenu();
        } else {
            if (this.l.getCurrentPageType() == DevicePageType.DEVICE_CONNECT_ERROR || this.l.getCurrentPageType() == DevicePageType.LITTLE_SMART_MODULE || this.l.getCurrentPageType() == DevicePageType.ON_STUB_MODULE) {
                return;
            }
            this.t = true;
            this.l.setCurrentPageType(DevicePageType.CUSTOM);
            this.l.setExceptionImage(R$drawable.watch_music_empty_song);
            this.l.setExceptionTitle(getString(ulc.a(getMMac()).o1()));
            this.l.setExceptionTips(getString(ulc.a(getMMac()).d4()));
            this.l.setRetryBtnVisibility(true);
            this.l.setOnRetryListener(this);
            jnc.G(getMMac()).n.postValue(Boolean.FALSE);
            invalidateOptionsMenu();
        }
    }

    public final void Wa() {
        this.o.setVisible(false);
        this.q.setVisible(false);
        this.p.setVisible(false);
        this.s.setVisible(false);
        this.r.setVisible(ulc.a(getMMac()).O1());
        if (this.w.p() == 0) {
            Boolean value = this.w.l.getValue();
            if (value == null || !value.booleanValue()) {
                return;
            }
        } else if (this.w.p() == 1) {
            Boolean value2 = this.w.m.getValue();
            if (value2 == null || !value2.booleanValue()) {
                return;
            }
        } else {
            f2b.v("MusicManageActivity", "error index: " + this.w.p());
        }
        Boolean value3 = this.w.n.getValue();
        if (value3 == null) {
            return;
        }
        if (!value3.booleanValue()) {
            if (this.t) {
                if (ulc.a(getMMac()).O1()) {
                    this.s.setVisible(true);
                    return;
                } else {
                    this.p.setVisible(true);
                    return;
                }
            }
            return;
        }
        if (!this.t) {
            this.w.n.postValue(Boolean.FALSE);
            return;
        }
        Boolean value4 = this.w.p.getValue();
        if (value4 == null) {
            return;
        }
        this.q.setVisible(true);
        this.o.setVisible(true);
        this.r.setVisible(false);
        if (value4.booleanValue()) {
            this.q.setTitle(getString(R$string.watch_music_choose_all));
        } else {
            this.q.setTitle(getString(R$string.watch_music_choose_none));
        }
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        jnc.G(getMMac()).n.postValue(Boolean.TRUE);
        pa();
        invalidateOptionsMenu();
        return false;
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.w.n.getValue() == null || !this.w.n.getValue().booleanValue()) {
            super.onBackPressed();
        } else {
            this.w.n.postValue(Boolean.FALSE);
        }
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_manage_activity);
        this.w = (MusicManageViewModel) new ViewModelProvider(this, new MusicManageViewModel.MusicManageViewModelFactory(getMMac())).get(MusicManageViewModel.class);
        this.x = (ConnectionStatusViewModel) new ViewModelProvider(this, new ConnectionStatusViewModel.ConnectionStatusViewModelFactory(getMMac(), oea.h(getIntent(), "settingsDeviceBleMac"))).get(ConnectionStatusViewModel.class);
        initView();
        Ka();
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_manage, menu);
        this.o = menu.findItem(com.heytap.health.watch.music.R$id.menu_cancel);
        this.p = menu.findItem(com.heytap.health.watch.music.R$id.menu_edit);
        this.q = menu.findItem(com.heytap.health.watch.music.R$id.menu_choose);
        this.r = menu.findItem(com.heytap.health.watch.music.R$id.menu_guide);
        this.s = menu.findItem(com.heytap.health.watch.music.R$id.menu_manage);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        com.coui.appcompat.tablayout.a aVar = this.v;
        if (aVar != null) {
            aVar.b();
        }
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.heytap.health.watch.music.R$id.menu_cancel) {
            this.w.n.postValue(Boolean.FALSE);
            return true;
        }
        if (menuItem.getItemId() == com.heytap.health.watch.music.R$id.menu_choose) {
            this.w.r();
            return true;
        }
        if (menuItem.getItemId() == com.heytap.health.watch.music.R$id.menu_manage || menuItem.getItemId() == com.heytap.health.watch.music.R$id.menu_edit) {
            this.w.n.postValue(Boolean.TRUE);
            return true;
        }
        if (menuItem.getItemId() != com.heytap.health.watch.music.R$id.menu_guide) {
            return super.onOptionsItemSelected(menuItem);
        }
        u1.c().a("/operation/report/OperationWebViewActivity").withString("jumpUrl", "WatchMusicUploadGuide/index.html").navigation();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Wa();
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity
    public void sa(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nnc
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ua(z);
            }
        });
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity
    public void ta(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.onc
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Va(z);
            }
        });
    }
}
