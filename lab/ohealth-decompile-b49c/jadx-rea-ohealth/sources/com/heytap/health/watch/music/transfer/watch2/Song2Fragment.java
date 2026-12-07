package com.heytap.health.watch.music.transfer.watch2;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.watch.music.R$color;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.add.MusicAddActivity;
import com.heytap.health.watch.music.transfer.manage.MusicTransferActivity;
import com.heytap.health.watch.music.transfer.viewmodel.MusicManageViewModel;
import com.heytap.health.watch.music.transfer.watch2.MusicSong2Adapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.koc;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ve0;
import com.oplus.aiunit.vision.voc;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class Song2Fragment extends BaseFragment implements MusicSong2Adapter.a {
    public COUIRecyclerView n;
    public TextView o;
    public View p;
    public COUIButton q;
    public COUINavigationView r;
    public MenuItem s;
    public MusicSong2Adapter t;
    public MusicManageViewModel u;
    public String v;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(Boolean bool) {
        if (bool.booleanValue()) {
            jnc.G(this.v).i.postValue(new ArrayList(this.t.w()));
        } else {
            jnc.G(this.v).i.postValue(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(List list) {
        if (list != null && !list.isEmpty()) {
            this.t.K(list.size());
            return;
        }
        int iH = jnc.G(this.v).H();
        if (koc.b() || iH <= 0) {
            this.t.I();
        } else {
            this.t.J(iH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(Boolean bool) {
        if (bool != null) {
            this.t.G(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(List list) {
        if (list == null || list.isEmpty()) {
            this.t.H(0);
        } else {
            this.t.H(list.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(DialogInterface dialogInterface, int i) {
        L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(View view) throws Resources.NotFoundException {
        if (koc.a()) {
            L0();
        } else {
            new HealthAlertDialogBuilder(this.i).setTitle(R$string.watch_music_charge_low_tip).setPositiveButton(R$string.watch_music_got_it, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ctj
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.G0(dialogInterface, i);
                }
            }).show();
            koc.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I0(MenuItem menuItem) {
        List<wmc> value;
        if (menuItem.getItemId() != R$id.bottom_delete_menu) {
            return true;
        }
        if (ov5.b(this.i, this.v) && (value = jnc.G(this.v).i.getValue()) != null) {
            voc.d(value);
            jnc.G(this.v).P(value.size());
        }
        this.u.n.postValue(Boolean.FALSE);
        return true;
    }

    private void L0() {
        List<wmc> value = jnc.G(this.v).e.getValue();
        if (value == null || value.isEmpty()) {
            MusicAddActivity.Ia((AppCompatActivity) requireActivity(), this.v);
        } else {
            iin.e(getString(R$string.watch_music_transferring));
        }
    }

    public static Song2Fragment M0(String str) {
        Song2Fragment song2Fragment = new Song2Fragment();
        Bundle bundle = new Bundle();
        bundle.putString("currentMac", str);
        song2Fragment.setArguments(bundle);
        return song2Fragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(List list) {
        if (list == null) {
            f2b.o("Song2Fragment", "watch music info is null");
            return;
        }
        this.t.E(list);
        if (list.isEmpty()) {
            this.p.setVisibility(0);
            MusicManageViewModel musicManageViewModel = this.u;
            musicManageViewModel.o(false, musicManageViewModel.l);
        } else {
            this.p.setVisibility(8);
            MusicManageViewModel musicManageViewModel2 = this.u;
            musicManageViewModel2.o(true, musicManageViewModel2.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(List list) {
        this.t.F(list);
        this.u.o(list.size() < this.t.w().size(), this.u.p);
        if (list.isEmpty()) {
            this.o.setText(getString(R$string.watch_music_select_song_title));
            MenuItem menuItem = this.s;
            if (menuItem != null) {
                menuItem.setEnabled(false);
                this.s.getIcon().setTint(ContextCompat.getColor(requireContext(), R$color.watch_music_icon_disable_tint));
                return;
            }
            return;
        }
        this.o.setText(getResources().getQuantityString(R$plurals.watch_music_selected_song_title, list.size(), Integer.valueOf(list.size())));
        MenuItem menuItem2 = this.s;
        if (menuItem2 != null) {
            menuItem2.setEnabled(true);
            this.s.getIcon().setTint(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(Boolean bool) {
        this.t.D(bool.booleanValue());
        jnc.G(this.v).i.postValue(new ArrayList());
        if (bool.booleanValue()) {
            this.o.setVisibility(0);
            ve0.b(this.r, this.q);
        } else {
            this.o.setVisibility(8);
            ve0.a(this.r, this.q);
        }
    }

    @Override // com.heytap.health.watch.music.transfer.watch2.MusicSong2Adapter.a
    public void c0() {
        u1.c().a("/operation/report/OperationWebViewActivity").withString("jumpUrl", "WatchMusicUploadGuide/index.html").navigation();
        koc.d();
        this.t.I();
    }

    @Override // com.heytap.health.watch.music.transfer.watch2.MusicSong2Adapter.a
    public void e() {
        Intent intent = new Intent(this.i, (Class<?>) MusicTransferActivity.class);
        intent.putExtra("currentMac", this.v);
        startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.watch_music_manage_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.v = getArguments().getString("currentMac");
        this.u = (MusicManageViewModel) new ViewModelProvider(requireActivity(), new MusicManageViewModel.MusicManageViewModelFactory(this.v)).get(MusicManageViewModel.class);
        jnc.G(this.v).j.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.tsj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.w0((List) obj);
            }
        });
        jnc.G(this.v).i.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.usj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.x0((List) obj);
            }
        });
        this.u.n.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.vsj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.y0((Boolean) obj);
            }
        });
        this.u.o.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.wsj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.A0((Boolean) obj);
            }
        });
        jnc.G(this.v).e.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.xsj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.B0((List) obj);
            }
        });
        jnc.G(this.v).g.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.ysj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.D0((Boolean) obj);
            }
        });
        jnc.G(this.v).f.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.zsj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.F0((List) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.n = (COUIRecyclerView) view.findViewById(R$id.music_info_list_rv);
        this.o = (TextView) view.findViewById(R$id.music_select_title);
        this.p = view.findViewById(R$id.empty_layout);
        this.q = (COUIButton) view.findViewById(R$id.add_music_button);
        COUINavigationView cOUINavigationView = (COUINavigationView) view.findViewById(R$id.bottom_navigation_view);
        this.r = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_music_bottom_song2_menu);
        this.s = this.r.getMenu().findItem(R$id.bottom_delete_menu);
        this.n.setLayoutManager(new LinearLayoutManager(this.i));
        MusicSong2Adapter musicSong2Adapter = new MusicSong2Adapter(this);
        this.t = musicSong2Adapter;
        this.n.setAdapter(musicSong2Adapter);
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.atj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                this.i.H0(view2);
            }
        });
        this.r.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.btj
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.I0(menuItem);
            }
        });
    }

    @Override // com.heytap.health.watch.music.transfer.watch2.MusicSong2Adapter.a
    public void s(wmc wmcVar, boolean z) {
        List<wmc> value = jnc.G(this.v).i.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (z) {
            value.add(wmcVar);
        } else {
            value.remove(wmcVar);
        }
        jnc.G(this.v).i.postValue(value);
    }
}
