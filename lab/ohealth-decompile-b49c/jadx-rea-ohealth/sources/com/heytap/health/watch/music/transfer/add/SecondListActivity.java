package com.heytap.health.watch.music.transfer.add;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.watch.music.BaseMusicActivity;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.add.MusicEditListAdapter;
import com.heytap.health.watch.music.transfer.manage.MusicTransferActivity;
import com.heytap.health.watch.music.transfer.viewmodel.SecondListViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.wmc;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class SecondListActivity extends BaseMusicActivity implements MusicEditListAdapter.b {
    public COUIRecyclerView l;
    public View m;
    public COUINavigationView n;

    @Nullable
    public MenuItem o;

    @Nullable
    public MenuItem p;
    public MusicEditListAdapter q;
    public int r;
    public String s;
    public SecondListViewModel t;

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.m = findViewById(com.heytap.health.watch.music.R$id.empty_layout);
        this.l = (COUIRecyclerView) findViewById(com.heytap.health.watch.music.R$id.music_info_list_rv);
        COUINavigationView cOUINavigationView = (COUINavigationView) findViewById(com.heytap.health.watch.music.R$id.bottom_navigation_view);
        this.n = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_music_bottom_add_menu);
        this.o = this.n.getMenu().findItem(com.heytap.health.watch.music.R$id.bottom_add_menu);
        this.mToolbar.setTitle(this.s);
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
        this.l.setLayoutManager(new LinearLayoutManager(this));
        MusicEditListAdapter musicEditListAdapter = new MusicEditListAdapter(getMMac(), false, this);
        this.q = musicEditListAdapter;
        this.l.setAdapter(musicEditListAdapter);
        this.n.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.puh
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.Ca(menuItem);
            }
        });
    }

    private void ya() {
        SecondListViewModel secondListViewModel = (SecondListViewModel) new ViewModelProvider(this, new SecondListViewModel.SecondListViewModelFactory(this.r, this.s, getMMac())).get(SecondListViewModel.class);
        this.t = secondListViewModel;
        secondListViewModel.k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.muh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.za((List) obj);
            }
        });
        jnc.G(getMMac()).h.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.nuh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Aa((List) obj);
            }
        });
        jnc.G(getMMac()).j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ouh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ba((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void za(List list) {
        if (list == null) {
            return;
        }
        this.q.B(list);
        if (list.isEmpty()) {
            this.n.setVisibility(8);
            this.m.setVisibility(0);
            this.l.setVisibility(8);
        } else {
            this.n.setVisibility(0);
            this.m.setVisibility(8);
            this.l.setVisibility(0);
        }
        Ea();
    }

    public final /* synthetic */ void Aa(List list) {
        if (list != null) {
            this.q.C(list);
            Ea();
        }
        if (list == null || list.isEmpty()) {
            MenuItem menuItem = this.o;
            if (menuItem != null) {
                menuItem.setEnabled(false);
                return;
            }
            return;
        }
        MenuItem menuItem2 = this.o;
        if (menuItem2 != null) {
            menuItem2.setEnabled(true);
        }
    }

    public final /* synthetic */ void Ba(List list) {
        if (list != null) {
            this.q.D(list);
            Ea();
        }
    }

    public final /* synthetic */ boolean Ca(MenuItem menuItem) {
        if (menuItem.getItemId() != com.heytap.health.watch.music.R$id.bottom_add_menu || !ov5.c(this, getMMac()) || !ov5.a(this, getMMac())) {
            return true;
        }
        Da();
        return true;
    }

    public final void Da() {
        jnc.G(getMMac()).V();
        Intent intent = new Intent(this, (Class<?>) MusicTransferActivity.class);
        intent.putExtra("currentMac", getMMac());
        startActivity(intent);
        setResult(-1);
        finish();
    }

    public final void Ea() {
        if (this.p == null) {
            return;
        }
        List<wmc> listY = this.q.y();
        HashSet hashSet = new HashSet(this.q.x());
        HashSet hashSet2 = new HashSet(this.q.z());
        int size = listY.size();
        int i = 0;
        int i2 = 0;
        for (wmc wmcVar : listY) {
            if (hashSet.contains(wmcVar)) {
                i++;
            } else if (hashSet2.contains(wmcVar)) {
                i2++;
            }
        }
        if (size == 0 || size <= i) {
            this.p.setEnabled(false);
            this.p.setTitle(getString(R$string.watch_music_choose_all));
            this.t.l = true;
            return;
        }
        this.p.setEnabled(true);
        if (i + i2 < size) {
            this.p.setTitle(getString(R$string.watch_music_choose_all));
            this.t.l = true;
        } else {
            this.p.setTitle(getString(R$string.watch_music_choose_none));
            this.t.l = false;
        }
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_second_list_activity);
        Intent intent = getIntent();
        this.r = oea.e(intent, "extra_type", 0);
        this.s = oea.h(intent, "extra_title");
        initView();
        ya();
        qa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_edit_menu, menu);
        this.p = menu.findItem(com.heytap.health.watch.music.R$id.menu_edit);
        ya();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.heytap.health.watch.music.R$id.menu_cancel) {
            finish();
            return true;
        }
        if (menuItem.getItemId() != com.heytap.health.watch.music.R$id.menu_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        jnc.G(getMMac()).y(this.q.y(), this.t.l);
        return true;
    }

    @Override // com.heytap.health.watch.music.transfer.add.MusicEditListAdapter.b
    public void s(wmc wmcVar, boolean z) {
        jnc.G(getMMac()).T(wmcVar, z);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity
    public void sa(boolean z) {
        if (z) {
            return;
        }
        f2b.c("SecondListActivity", "finish because music is uninstalled");
        finish();
    }
}
