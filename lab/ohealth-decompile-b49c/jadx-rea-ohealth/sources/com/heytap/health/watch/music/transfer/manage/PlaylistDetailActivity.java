package com.heytap.health.watch.music.transfer.manage;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.music.R$array;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.manage.MusicSongAdapter;
import com.heytap.health.watch.music.transfer.viewmodel.PlaylistDetailViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.ve0;
import com.oplus.aiunit.vision.wmc;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class PlaylistDetailActivity extends BaseActivity implements MusicSongAdapter.a {
    public TextView i;
    public COUIRecyclerView j;
    public View k;
    public COUINavigationView l;
    public MenuItem m;

    @Nullable
    public MenuItem n;

    @Nullable
    public MenuItem o;
    public String p;
    public String q;
    public MusicSongAdapter r;
    public PlaylistDetailViewModel s;
    public boolean t = false;

    private void Ca() {
        Boolean value = this.s.l.getValue();
        if (value == null) {
            return;
        }
        if (!value.booleanValue()) {
            this.mToolbar.setTitle(this.p);
            this.mToolbar.setIsTitleCenterStyle(false);
            ActionBar supportActionBar = getSupportActionBar();
            Objects.requireNonNull(supportActionBar);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            this.mToolbar.getMenu().clear();
            this.mToolbar.inflateMenu(R$menu.watch_music_playlist_menu);
            MenuItem menuItemFindItem = this.mToolbar.getMenu().findItem(R$id.menu_edit_icon);
            this.n = menuItemFindItem;
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(!this.s.s());
            }
            this.o = null;
            return;
        }
        this.mToolbar.setTitle("");
        this.mToolbar.setIsTitleCenterStyle(true);
        ActionBar supportActionBar2 = getSupportActionBar();
        Objects.requireNonNull(supportActionBar2);
        supportActionBar2.setDisplayHomeAsUpEnabled(false);
        this.mToolbar.getMenu().clear();
        this.mToolbar.inflateMenu(R$menu.watch_music_edit_menu);
        this.mToolbar.getMenu().findItem(R$id.menu_cancel).setVisible(true);
        MenuItem menuItemFindItem2 = this.mToolbar.getMenu().findItem(R$id.menu_edit);
        this.o = menuItemFindItem2;
        if (menuItemFindItem2 != null) {
            if (this.s.o) {
                menuItemFindItem2.setTitle(getString(R$string.watch_music_choose_all));
            } else {
                menuItemFindItem2.setTitle(getString(R$string.watch_music_choose_none));
            }
        }
        this.n = null;
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.i = (TextView) findViewById(R$id.music_select_title);
        this.j = (COUIRecyclerView) findViewById(R$id.music_info_list_rv);
        this.k = findViewById(R$id.empty_layout);
        COUINavigationView cOUINavigationView = (COUINavigationView) findViewById(R$id.bottom_navigation_view);
        this.l = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_music_bottom_remove_menu);
        this.m = this.l.getMenu().findItem(R$id.bottom_remove_menu);
        this.mToolbar.setTitle(this.p);
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
        this.j.setLayoutManager(new LinearLayoutManager(this));
        MusicSongAdapter musicSongAdapter = new MusicSongAdapter(this);
        this.r = musicSongAdapter;
        this.j.setAdapter(musicSongAdapter);
        this.l.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.rpe
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.za(menuItem);
            }
        });
    }

    private void va() {
        PlaylistDetailViewModel playlistDetailViewModel = (PlaylistDetailViewModel) new ViewModelProvider(this, new PlaylistDetailViewModel.PlaylistDetailViewModelFactory(this.p, this.q)).get(PlaylistDetailViewModel.class);
        this.s = playlistDetailViewModel;
        playlistDetailViewModel.l.postValue(Boolean.FALSE);
        this.s.j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ope
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.wa((List) obj);
            }
        });
        this.s.k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ppe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.xa((List) obj);
            }
        });
        this.s.l.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.qpe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.ya((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wa(List list) {
        if (list == null) {
            return;
        }
        this.r.D(list);
        if (list.isEmpty()) {
            this.k.setVisibility(0);
            this.j.setVisibility(8);
            if (this.s.l.getValue() != null && this.s.l.getValue().booleanValue()) {
                this.s.l.postValue(Boolean.FALSE);
                return;
            }
        } else {
            this.k.setVisibility(8);
            this.j.setVisibility(0);
        }
        Ca();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xa(List list) {
        this.r.E(list);
        this.s.o = list.size() < this.r.getJ();
        if (list.isEmpty()) {
            MenuItem menuItem = this.m;
            if (menuItem != null) {
                menuItem.setEnabled(false);
            }
            this.i.setText(getString(R$string.watch_music_select_song_title));
        } else {
            MenuItem menuItem2 = this.m;
            if (menuItem2 != null) {
                menuItem2.setEnabled(true);
            }
            this.i.setText(getResources().getQuantityString(R$plurals.watch_music_selected_song_title, list.size(), Integer.valueOf(list.size())));
        }
        Ca();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ya(Boolean bool) {
        this.r.C(bool.booleanValue());
        if (bool.booleanValue()) {
            ve0.b(this.l, null);
            this.i.setVisibility(0);
        } else {
            ve0.a(this.l, null);
            this.i.setVisibility(8);
            this.s.k.postValue(new ArrayList());
        }
        Ca();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean za(MenuItem menuItem) {
        if (!ov5.b(this, this.q)) {
            return true;
        }
        jnc.G(this.q).b0(this.p, this.s.k.getValue());
        this.s.l.postValue(Boolean.FALSE);
        return true;
    }

    public final /* synthetic */ void Aa(wmc wmcVar, DialogInterface dialogInterface, int i) {
        if (i == 0 && ov5.b(this, this.q)) {
            jnc.G(this.q).a0(this.p, wmcVar);
            dialogInterface.dismiss();
        }
    }

    public final /* synthetic */ void Ba(DialogInterface dialogInterface) {
        this.t = false;
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicSongAdapter.a
    public void a7(final wmc wmcVar) {
        if (this.t) {
            f2b.o("PlaylistDetailActivity", "previous edit dialog is showing, return");
        } else {
            this.t = true;
            new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Bottom).setItems(getResources().getTextArray(R$array.watch_music_playlist_edit_items), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.spe
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.Aa(wmcVar, dialogInterface, i);
                }
            }).setNegativeButton(R$string.watch_music_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tpe
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.upe
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.Ba(dialogInterface);
                }
            }).create().show();
        }
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicSongAdapter.a
    public void e() {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.s.l.getValue() == null || !this.s.l.getValue().booleanValue()) {
            super.onBackPressed();
        } else {
            this.s.l.postValue(Boolean.FALSE);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_second_list_activity);
        if (getIntent() != null) {
            this.p = oea.h(getIntent(), "extra_playlist_name");
            this.q = oea.h(getIntent(), "currentMac");
        }
        if (!TextUtils.isEmpty(this.p)) {
            initView();
        } else {
            f2b.v("PlaylistDetailActivity", "playlist name is empty or null, finish and return");
            finish();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_playlist_menu, menu);
        this.n = menu.findItem(R$id.menu_edit_icon);
        va();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_add) {
            List<wmc> value = jnc.G(this.q).j.getValue();
            if (value == null || value.isEmpty()) {
                iin.e(getString(R$string.watch_music_list_empty));
                return true;
            }
            Intent intent = new Intent(this, (Class<?>) ChooseMusicActivity.class);
            intent.putExtra("extra_playlist_name", this.p);
            intent.putExtra("currentMac", this.q);
            startActivity(intent);
            return true;
        }
        if (menuItem.getItemId() == R$id.menu_edit) {
            PlaylistDetailViewModel playlistDetailViewModel = this.s;
            if (playlistDetailViewModel.o) {
                playlistDetailViewModel.k.postValue(new ArrayList(this.r.w()));
            } else {
                playlistDetailViewModel.k.postValue(new ArrayList());
            }
            return true;
        }
        if (menuItem.getItemId() == R$id.menu_cancel) {
            this.s.l.postValue(Boolean.FALSE);
            return true;
        }
        if (menuItem.getItemId() != R$id.menu_edit_icon) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.s.l.getValue() == null || !this.s.l.getValue().booleanValue()) {
            this.s.l.postValue(Boolean.TRUE);
        }
        return true;
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicSongAdapter.a
    public void s(wmc wmcVar, boolean z) {
        this.s.v(wmcVar, z);
    }
}
