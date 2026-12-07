package com.heytap.health.watch.music.transfer.manage;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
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
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.add.MusicEditListAdapter;
import com.heytap.health.watch.music.transfer.viewmodel.ChooseMusicViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ChooseMusicActivity extends BaseActivity implements MusicEditListAdapter.b {
    public TextView i;
    public COUIRecyclerView j;
    public View k;
    public COUINavigationView l;

    @Nullable
    public MenuItem m;

    @Nullable
    public MenuItem n;
    public MusicEditListAdapter o;
    public ChooseMusicViewModel p;
    public String q;
    public String r;

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.k = findViewById(com.heytap.health.watch.music.R$id.empty_layout);
        this.i = (TextView) findViewById(com.heytap.health.watch.music.R$id.music_select_title);
        this.j = (COUIRecyclerView) findViewById(com.heytap.health.watch.music.R$id.music_info_list_rv);
        COUINavigationView cOUINavigationView = (COUINavigationView) findViewById(com.heytap.health.watch.music.R$id.bottom_navigation_view);
        this.l = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_music_bottom_add_menu);
        this.m = this.l.getMenu().findItem(com.heytap.health.watch.music.R$id.bottom_add_menu);
        this.mToolbar.setTitle("");
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
        this.j.setLayoutManager(new LinearLayoutManager(this));
        MusicEditListAdapter musicEditListAdapter = new MusicEditListAdapter(this.r, false, this);
        this.o = musicEditListAdapter;
        this.j.setAdapter(musicEditListAdapter);
        this.l.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.b63
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.wa(menuItem);
            }
        });
    }

    private void sa() {
        this.p = (ChooseMusicViewModel) new ViewModelProvider(this, new ChooseMusicViewModel.ChooseMusicViewModelFactory(this.r)).get(ChooseMusicViewModel.class);
        jnc.G(this.r).j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.c63
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.ta((List) obj);
            }
        });
        jnc.G(this.r).k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.d63
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.ua((Map) obj);
            }
        });
        this.p.j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.e63
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.va((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ta(List list) {
        if (list == null) {
            return;
        }
        this.o.B(list);
        if (list.isEmpty()) {
            this.k.setVisibility(0);
            this.i.setVisibility(8);
            this.l.setVisibility(8);
            this.j.setVisibility(8);
        } else {
            this.k.setVisibility(8);
            this.i.setVisibility(0);
            this.l.setVisibility(0);
            this.j.setVisibility(0);
        }
        xa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void va(List list) {
        if (list != null) {
            this.o.C(list);
            xa();
        }
        if (list == null || list.isEmpty()) {
            MenuItem menuItem = this.m;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
            this.i.setText(getString(R$string.watch_music_select_song_title));
            return;
        }
        MenuItem menuItem2 = this.m;
        if (menuItem2 != null) {
            menuItem2.setEnabled(true);
        }
        this.i.setText(getResources().getQuantityString(R$plurals.watch_music_selected_song_title, list.size(), Integer.valueOf(list.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean wa(MenuItem menuItem) {
        if (menuItem.getItemId() != com.heytap.health.watch.music.R$id.bottom_add_menu || !ov5.b(this, this.r)) {
            return true;
        }
        jnc.G(this.r).q(this.q, this.o.z());
        finish();
        return true;
    }

    private void xa() {
        if (this.n == null) {
            return;
        }
        int size = this.o.y().size();
        int size2 = this.o.x().size();
        int size3 = this.o.z().size();
        if (size == 0 || size <= size2) {
            this.n.setEnabled(false);
            this.n.setTitle(getString(R$string.watch_music_choose_all));
            this.p.k = true;
            return;
        }
        this.n.setEnabled(true);
        if (size2 + size3 < size) {
            this.n.setTitle(getString(R$string.watch_music_choose_all));
            this.p.k = true;
        } else {
            this.n.setTitle(getString(R$string.watch_music_choose_none));
            this.p.k = false;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_second_list_activity);
        this.q = oea.h(getIntent(), "extra_playlist_name");
        this.r = oea.h(getIntent(), "currentMac");
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_edit_menu, menu);
        menu.findItem(com.heytap.health.watch.music.R$id.menu_cancel).setVisible(true);
        this.n = menu.findItem(com.heytap.health.watch.music.R$id.menu_edit);
        sa();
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
        this.p.p(this.o.y(), this.o.x(), this.p.k);
        return true;
    }

    @Override // com.heytap.health.watch.music.transfer.add.MusicEditListAdapter.b
    public void s(wmc wmcVar, boolean z) {
        this.p.s(wmcVar, z);
    }

    public final /* synthetic */ void ua(Map map) {
        if (map == null) {
            return;
        }
        if (map.containsKey(this.q)) {
            List<wmc> list = (List) map.get(this.q);
            if (list != null) {
                this.o.D(list);
            }
        } else {
            this.o.D(new ArrayList());
        }
        xa();
    }
}
