package com.heytap.health.watch.music.transfer.manage;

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
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.watch.music.R$array;
import com.heytap.health.watch.music.R$color;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.add.MusicAddActivity;
import com.heytap.health.watch.music.transfer.manage.MusicSongAdapter;
import com.heytap.health.watch.music.transfer.viewmodel.MusicManageViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.koc;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.ve0;
import com.oplus.aiunit.vision.voc;
import com.oplus.aiunit.vision.wmc;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class SongFragment extends BaseFragment implements MusicSongAdapter.a {
    public COUIRecyclerView n;
    public TextView o;
    public View p;
    public COUIButton q;
    public COUINavigationView r;
    public MenuItem s;
    public MenuItem t;
    public MusicSongAdapter u;
    public MusicManageViewModel v;
    public String w;
    public boolean x = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(List list) {
        if (list == null) {
            f2b.o("SongFragment", "watch music info is null");
            return;
        }
        this.u.D(list);
        if (list.isEmpty()) {
            this.p.setVisibility(0);
            MusicManageViewModel musicManageViewModel = this.v;
            musicManageViewModel.o(false, musicManageViewModel.l);
        } else {
            this.p.setVisibility(8);
            MusicManageViewModel musicManageViewModel2 = this.v;
            musicManageViewModel2.o(true, musicManageViewModel2.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(Boolean bool) {
        if (isResumed()) {
            this.u.C(bool.booleanValue());
            jnc.G(this.w).i.postValue(new ArrayList());
            if (bool.booleanValue()) {
                this.o.setVisibility(0);
                ve0.b(this.r, this.q);
            } else {
                this.o.setVisibility(8);
                ve0.a(this.r, this.q);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(Boolean bool) {
        if (bool != null) {
            this.u.G(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(View view) throws Resources.NotFoundException {
        if (koc.a()) {
            S0();
        } else {
            new HealthAlertDialogBuilder(this.i).setTitle(R$string.watch_music_charge_low_tip).setPositiveButton(R$string.watch_music_got_it, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gtj
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.L0(dialogInterface, i);
                }
            }).show();
            koc.c();
        }
    }

    public static SongFragment T0(String str) {
        SongFragment songFragment = new SongFragment();
        Bundle bundle = new Bundle();
        bundle.putString("currentMac", str);
        songFragment.setArguments(bundle);
        return songFragment;
    }

    public final /* synthetic */ void B0(List list) {
        if (isResumed()) {
            this.u.E(list);
            this.v.o(list.size() < this.u.w().size(), this.v.p);
            if (list.isEmpty()) {
                this.o.setText(getString(R$string.watch_music_select_song_title));
                MenuItem menuItem = this.s;
                if (menuItem != null) {
                    menuItem.setEnabled(false);
                    this.s.getIcon().setTint(ContextCompat.getColor(requireContext(), R$color.watch_music_icon_disable_tint));
                }
                MenuItem menuItem2 = this.t;
                if (menuItem2 != null) {
                    menuItem2.setEnabled(false);
                    this.t.getIcon().setTint(ContextCompat.getColor(requireContext(), R$color.watch_music_icon_disable_tint));
                    return;
                }
                return;
            }
            this.o.setText(getResources().getQuantityString(R$plurals.watch_music_selected_song_title, list.size(), Integer.valueOf(list.size())));
            MenuItem menuItem3 = this.s;
            if (menuItem3 != null) {
                menuItem3.setEnabled(true);
                this.s.getIcon().setTint(ViewCompat.MEASURED_STATE_MASK);
            }
            MenuItem menuItem4 = this.t;
            if (menuItem4 != null) {
                menuItem4.setEnabled(true);
                this.t.getIcon().setTint(ViewCompat.MEASURED_STATE_MASK);
            }
        }
    }

    public final /* synthetic */ void F0(Boolean bool) {
        if (isResumed()) {
            if (bool.booleanValue()) {
                jnc.G(this.w).i.postValue(new ArrayList(this.u.w()));
            } else {
                jnc.G(this.w).i.postValue(new ArrayList());
            }
        }
    }

    public final /* synthetic */ void G0(List list) {
        if (list == null || list.isEmpty()) {
            this.u.F(false, 0);
        } else {
            this.u.F(true, list.size());
        }
    }

    public final /* synthetic */ void I0(List list) {
        if (list == null || list.isEmpty()) {
            this.u.H(0);
        } else {
            this.u.H(list.size());
        }
    }

    public final /* synthetic */ void L0(DialogInterface dialogInterface, int i) {
        S0();
    }

    public final /* synthetic */ boolean P0(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.bottom_add_menu) {
            Intent intent = new Intent(this.i, (Class<?>) ChoosePlaylistActivity.class);
            intent.putExtra("currentMac", this.w);
            startActivity(intent);
            return true;
        }
        if (menuItem.getItemId() != R$id.bottom_delete_menu || !ov5.b(this.i, this.w)) {
            return true;
        }
        List<wmc> value = jnc.G(this.w).i.getValue();
        if (value != null) {
            voc.d(value);
        }
        this.v.n.postValue(Boolean.FALSE);
        return true;
    }

    public final /* synthetic */ void Q0(wmc wmcVar, DialogInterface dialogInterface, int i) {
        if (i != 0) {
            if (i == 1 && ov5.b(this.i, this.w)) {
                voc.c(wmcVar);
                dialogInterface.dismiss();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(wmcVar);
        jnc.G(this.w).i.postValue(arrayList);
        Intent intent = new Intent(this.i, (Class<?>) ChoosePlaylistActivity.class);
        intent.putExtra("currentMac", this.w);
        startActivity(intent);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void R0(DialogInterface dialogInterface) {
        this.x = false;
    }

    public final void S0() {
        List<wmc> value = jnc.G(this.w).e.getValue();
        if (value == null || value.isEmpty()) {
            MusicAddActivity.Ia((AppCompatActivity) requireActivity(), this.w);
        } else {
            iin.e(getString(R$string.watch_music_transferring));
        }
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicSongAdapter.a
    public void a7(final wmc wmcVar) {
        if (this.x) {
            f2b.o("SongFragment", "previous edit dialog is showing, return");
        } else {
            this.x = true;
            new COUIAlertDialogBuilder(this.i, R$style.COUIAlertDialog_Bottom).P(R$array.watch_music_edit_items, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ptj
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.Q0(wmcVar, dialogInterface, i);
                }
            }, getResources().getIntArray(R$array.watch_music_edit_items_color)).setNegativeButton(R$string.watch_music_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.etj
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.ftj
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.R0(dialogInterface);
                }
            }).show();
        }
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicSongAdapter.a
    public void e() {
        Intent intent = new Intent(this.i, (Class<?>) MusicTransferActivity.class);
        intent.putExtra("currentMac", this.w);
        startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.watch_music_manage_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.w = getArguments().getString("currentMac");
        this.v = (MusicManageViewModel) new ViewModelProvider(requireActivity(), new MusicManageViewModel.MusicManageViewModelFactory(this.w)).get(MusicManageViewModel.class);
        jnc.G(this.w).j.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.dtj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.A0((List) obj);
            }
        });
        jnc.G(this.w).i.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.htj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.B0((List) obj);
            }
        });
        this.v.n.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.itj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.D0((Boolean) obj);
            }
        });
        this.v.o.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.jtj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.F0((Boolean) obj);
            }
        });
        jnc.G(this.w).e.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.ktj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.G0((List) obj);
            }
        });
        jnc.G(this.w).g.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.ltj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.H0((Boolean) obj);
            }
        });
        jnc.G(this.w).f.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.mtj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.I0((List) obj);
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
        cOUINavigationView.f(R$menu.watch_music_bottom_song_menu);
        this.s = this.r.getMenu().findItem(R$id.bottom_add_menu);
        this.t = this.r.getMenu().findItem(R$id.bottom_delete_menu);
        this.n.setLayoutManager(new LinearLayoutManager(this.i));
        MusicSongAdapter musicSongAdapter = new MusicSongAdapter(this);
        this.u = musicSongAdapter;
        this.n.setAdapter(musicSongAdapter);
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ntj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                this.i.M0(view2);
            }
        });
        this.r.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.otj
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.P0(menuItem);
            }
        });
    }

    @Override // com.heytap.health.watch.music.transfer.manage.MusicSongAdapter.a
    public void s(wmc wmcVar, boolean z) {
        List<wmc> value = jnc.G(this.w).i.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (z) {
            value.add(wmcVar);
        } else {
            value.remove(wmcVar);
        }
        jnc.G(this.w).i.postValue(value);
    }
}
