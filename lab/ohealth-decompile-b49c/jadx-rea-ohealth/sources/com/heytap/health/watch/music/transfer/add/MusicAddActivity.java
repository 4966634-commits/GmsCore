package com.heytap.health.watch.music.transfer.add;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.a;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.heytap.health.base.R$id;
import com.heytap.health.watch.music.BaseMusicActivity;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.viewmodel.MusicAddViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.zde;

/* loaded from: classes2.dex */
public class MusicAddActivity extends BaseMusicActivity {
    public COUITabLayout l;
    public COUIViewPager2 m;

    @Nullable
    public MenuItem n;
    public String[] o = null;
    public com.coui.appcompat.tablayout.a p;
    public MusicAddViewModel q;

    public class a implements zde.f {
        public final /* synthetic */ AppCompatActivity a;
        public final /* synthetic */ String b;

        public a(AppCompatActivity appCompatActivity, String str) {
            this.a = appCompatActivity;
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            this.a.startActivity(MusicAddActivity.Ca(this.a, this.b));
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public class b implements COUITabLayout.c {
        public b() {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void a(fh2 fh2Var) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void b(fh2 fh2Var) {
            MusicAddActivity.this.q.o(fh2Var.d());
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void c(fh2 fh2Var) {
        }
    }

    public class c extends COUIFragmentStateAdapter {
        public c(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
        @NonNull
        public Fragment createFragment(int i) {
            return MusicAddFragment.A0(i, MusicAddActivity.this.getMMac());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return MusicAddActivity.this.o.length;
        }
    }

    public class d implements zde.f {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            jnc.G(MusicAddActivity.this.getMMac()).f0();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            MusicAddActivity.this.finish();
        }
    }

    public static Intent Ca(AppCompatActivity appCompatActivity, String str) {
        Intent intent = new Intent(appCompatActivity, (Class<?>) MusicAddActivity.class);
        intent.putExtra("currentMac", str);
        return intent;
    }

    private void Ea() {
        this.q.j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.vlc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Fa((Boolean) obj);
            }
        });
        this.q.k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.wlc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ga((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fa(Boolean bool) {
        Ja();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ga(Boolean bool) {
        Ja();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ha(fh2 fh2Var, int i) {
        fh2Var.q(this.o[i]);
    }

    public static void Ia(AppCompatActivity appCompatActivity, String str) {
        String str2 = rj8.c;
        if (zde.j(14, str2)) {
            appCompatActivity.startActivity(Ca(appCompatActivity, str));
        } else {
            new zde.d(appCompatActivity, 14).o(new String[]{str2}).n(new a(appCompatActivity, str)).t();
        }
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.l = (COUITabLayout) findViewById(com.heytap.health.watch.music.R$id.music_tabLayout);
        this.m = (COUIViewPager2) findViewById(com.heytap.health.watch.music.R$id.music_viewpager2);
        this.mToolbar.setTitle(getString(R$string.watch_music_add_song));
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
        this.o = new String[]{getString(R$string.watch_music_song), getString(R$string.watch_music_artist), getString(R$string.watch_music_album), getString(R$string.watch_music_folder)};
        this.l.addOnTabSelectedListener(new b());
        this.m.setAdapter(new c(this));
        this.m.setOffscreenPageLimit(this.o.length - 1);
        com.coui.appcompat.tablayout.a aVar = new com.coui.appcompat.tablayout.a(this.l, this.m, new a.InterfaceC0183a() { // from class: com.oplus.aiunit.vision.xlc
            @Override // com.coui.appcompat.tablayout.a.InterfaceC0183a
            public final void a(fh2 fh2Var, int i) {
                this.a.Ha(fh2Var, i);
            }
        });
        this.p = aVar;
        aVar.a();
    }

    public final void Da() {
        String str = rj8.c;
        if (zde.j(14, str)) {
            jnc.G(getMMac()).f0();
        } else {
            new zde.d(this, 14).o(new String[]{str}).n(new d()).t();
        }
    }

    public final void Ja() {
        Boolean value;
        if (this.n == null || (value = this.q.j.getValue()) == null) {
            return;
        }
        if (!value.booleanValue()) {
            this.n.setTitle("");
            this.n.setEnabled(false);
            return;
        }
        Boolean value2 = this.q.k.getValue();
        if (value2 == null) {
            return;
        }
        if (value2.booleanValue()) {
            this.n.setTitle(getString(R$string.watch_music_choose_all));
        } else {
            this.n.setTitle(getString(R$string.watch_music_choose_none));
        }
        this.n.setEnabled(this.q.o);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        if (i == 1 && i2 == -1) {
            finish();
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_activity);
        this.q = (MusicAddViewModel) new ViewModelProvider(this, new MusicAddViewModel.MusicAddViewModelFactory(getMMac())).get(MusicAddViewModel.class);
        initView();
        Ea();
        Da();
        qa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_edit_menu, menu);
        menu.findItem(com.heytap.health.watch.music.R$id.menu_cancel).setVisible(true);
        this.n = menu.findItem(com.heytap.health.watch.music.R$id.menu_edit);
        Ea();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.p.b();
        super.onDestroy();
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
        if (this.q.k.getValue() == null || !this.q.k.getValue().booleanValue()) {
            this.q.l.postValue(Boolean.FALSE);
        } else {
            this.q.l.postValue(Boolean.TRUE);
        }
        return true;
    }

    @Override // com.heytap.health.watch.music.BaseMusicActivity
    public void sa(boolean z) {
        if (z) {
            return;
        }
        f2b.c("MusicAddActivity", "finish because music is uninstalled");
        finish();
    }
}
