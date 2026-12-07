package com.heytap.health.watch.music.transfer.manage;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.heytap.health.watch.music.transfer.manage.PlaylistAdapter;
import com.heytap.health.watch.music.transfer.viewmodel.MusicManageViewModel;
import com.heytap.health.watch.music.transfer.viewmodel.PlaylistFragmentViewModel;
import com.oplus.aiunit.vision.b96;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.koc;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.ve0;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PlaylistFragment extends BaseFragment implements PlaylistAdapter.a, b96.b {
    public COUIRecyclerView n;
    public TextView o;
    public COUIButton p;
    public COUINavigationView q;
    public MenuItem r;
    public MenuItem s;
    public PlaylistAdapter t;
    public MusicManageViewModel u;
    public PlaylistFragmentViewModel v;
    public String w;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(DialogInterface dialogInterface, int i) {
        F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(View view) {
        if (koc.a()) {
            F0();
        } else {
            new HealthAlertDialogBuilder(this.i).setTitle(R$string.watch_music_charge_low_tip).setPositiveButton(R$string.watch_music_got_it, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.eqe
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.A0(dialogInterface, i);
                }
            }).create().show();
            koc.c();
        }
    }

    private void F0() {
        List<wmc> value = jnc.G(this.w).e.getValue();
        if (value == null || value.isEmpty()) {
            MusicAddActivity.Ia((AppCompatActivity) requireActivity(), this.w);
        } else {
            iin.e(getString(R$string.watch_music_transferring));
        }
    }

    public static PlaylistFragment G0(String str) {
        PlaylistFragment playlistFragment = new PlaylistFragment();
        Bundle bundle = new Bundle();
        bundle.putString("currentMac", str);
        playlistFragment.setArguments(bundle);
        return playlistFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(List list) {
        if (list != null) {
            this.t.B(list);
            this.u.o(!list.isEmpty(), this.u.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(List list) {
        if (isResumed() && list != null) {
            this.t.C(list);
            this.u.o(list.size() < this.t.w().size(), this.u.p);
            if (list.isEmpty()) {
                this.o.setText(getString(R$string.watch_music_select_playlist_title));
                MenuItem menuItem = this.r;
                if (menuItem != null) {
                    menuItem.setEnabled(false);
                    this.r.getIcon().setTint(ContextCompat.getColor(requireContext(), R$color.watch_music_icon_disable_tint));
                }
                MenuItem menuItem2 = this.s;
                if (menuItem2 != null) {
                    menuItem2.setEnabled(false);
                    this.s.getIcon().setTint(ContextCompat.getColor(requireContext(), R$color.watch_music_icon_disable_tint));
                    return;
                }
                return;
            }
            this.o.setText(getResources().getQuantityString(R$plurals.watch_music_selected_playlist_title, list.size(), Integer.valueOf(list.size())));
            if (list.size() == 1) {
                MenuItem menuItem3 = this.r;
                if (menuItem3 != null) {
                    menuItem3.setEnabled(true);
                    this.r.getIcon().setTint(ViewCompat.MEASURED_STATE_MASK);
                }
            } else {
                MenuItem menuItem4 = this.r;
                if (menuItem4 != null) {
                    menuItem4.setEnabled(false);
                    this.r.getIcon().setTint(ContextCompat.getColor(requireContext(), R$color.watch_music_icon_disable_tint));
                }
            }
            MenuItem menuItem5 = this.s;
            if (menuItem5 != null) {
                menuItem5.setEnabled(true);
                this.s.getIcon().setTint(ViewCompat.MEASURED_STATE_MASK);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(Boolean bool) {
        if (isResumed()) {
            this.t.A(bool.booleanValue());
            this.v.k.postValue(new ArrayList());
            if (bool.booleanValue()) {
                this.o.setVisibility(0);
                ve0.b(this.q, this.p);
            } else {
                this.o.setVisibility(8);
                ve0.a(this.q, this.p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(Boolean bool) {
        if (isResumed()) {
            if (bool.booleanValue()) {
                this.v.k.postValue(this.t.w());
            } else {
                this.v.k.postValue(new ArrayList());
            }
        }
    }

    public final /* synthetic */ boolean D0(MenuItem menuItem) throws Resources.NotFoundException {
        if (menuItem.getItemId() == R$id.bottom_rename_menu) {
            if (!ov5.b(this.i, this.w)) {
                return true;
            }
            PlaylistFragmentViewModel playlistFragmentViewModel = this.v;
            playlistFragmentViewModel.l = playlistFragmentViewModel.k.getValue().get(0);
            b96.d(requireActivity(), getString(R$string.watch_music_rename_playlist), this.v.k.getValue().get(0), getString(R$string.watch_music_input_playlist_name_hint), getString(R$string.watch_music_cancel), getString(R$string.watch_music_save), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dqe
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, this);
            return true;
        }
        if (menuItem.getItemId() != R$id.bottom_delete_menu || !ov5.b(this.i, this.w)) {
            return true;
        }
        jnc.G(this.w).D(this.v.k.getValue());
        this.u.n.postValue(Boolean.FALSE);
        return true;
    }

    @Override // com.heytap.health.watch.music.transfer.manage.PlaylistAdapter.a
    public void M(String str, boolean z) {
        this.v.t(str, z);
    }

    @Override // com.oplus.aiunit.vision.b96.b
    public void W6(DialogInterface dialogInterface, String str) {
        if (ov5.b(this.i, this.w) && !TextUtils.isEmpty(str)) {
            if (this.t.w().contains(str)) {
                iin.e(getString(R$string.watch_music_playlist_name_duplicated));
                return;
            }
            if (TextUtils.isEmpty(this.v.l)) {
                jnc.G(this.w).R(str, new ArrayList());
                Intent intent = new Intent(this.i, (Class<?>) PlaylistDetailActivity.class);
                intent.putExtra("extra_playlist_name", str);
                intent.putExtra("currentMac", this.w);
                startActivity(intent);
            } else {
                jnc.G(this.w).c0(this.v.l, str);
                this.v.k.postValue(new ArrayList());
                this.v.l = null;
            }
            dialogInterface.dismiss();
        }
    }

    @Override // com.heytap.health.watch.music.transfer.manage.PlaylistAdapter.a
    public void d(String str) {
        Intent intent = new Intent(this.i, (Class<?>) PlaylistDetailActivity.class);
        intent.putExtra("extra_playlist_name", str);
        intent.putExtra("currentMac", this.w);
        startActivity(intent);
    }

    @Override // com.heytap.health.watch.music.transfer.manage.PlaylistAdapter.a
    public void e() throws Resources.NotFoundException {
        if (ov5.b(this.i, this.w)) {
            if (jnc.G(this.w).I() >= 19) {
                iin.e(getString(R$string.watch_music_playlist_size_overflow));
            } else {
                b96.d(requireActivity(), getString(R$string.watch_music_new_playlist), "", getString(R$string.watch_music_input_playlist_name_hint), getString(R$string.watch_music_cancel), getString(R$string.watch_music_save), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fqe
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                }, this);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.watch_music_manage_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.w = getArguments().getString("currentMac");
        this.u = (MusicManageViewModel) new ViewModelProvider(requireActivity(), new MusicManageViewModel.MusicManageViewModelFactory(this.w)).get(MusicManageViewModel.class);
        PlaylistFragmentViewModel playlistFragmentViewModel = (PlaylistFragmentViewModel) new ViewModelProvider(this, new PlaylistFragmentViewModel.PlaylistFragmentViewModelFactory(this.w)).get(PlaylistFragmentViewModel.class);
        this.v = playlistFragmentViewModel;
        playlistFragmentViewModel.j.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.zpe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.u0((List) obj);
            }
        });
        this.v.k.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.aqe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.w0((List) obj);
            }
        });
        this.u.n.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.bqe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.x0((Boolean) obj);
            }
        });
        this.u.o.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.cqe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.y0((Boolean) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.n = (COUIRecyclerView) view.findViewById(R$id.music_info_list_rv);
        this.o = (TextView) view.findViewById(R$id.music_select_title);
        this.p = (COUIButton) view.findViewById(R$id.add_music_button);
        COUINavigationView cOUINavigationView = (COUINavigationView) view.findViewById(R$id.bottom_navigation_view);
        this.q = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_music_bottom_playlist_menu);
        this.r = this.q.getMenu().findItem(R$id.bottom_rename_menu);
        this.s = this.q.getMenu().findItem(R$id.bottom_delete_menu);
        this.n.setLayoutManager(new LinearLayoutManager(this.i));
        PlaylistAdapter playlistAdapter = new PlaylistAdapter(this);
        this.t = playlistAdapter;
        this.n.setAdapter(playlistAdapter);
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xpe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.i.B0(view2);
            }
        });
        this.q.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.ype
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.D0(menuItem);
            }
        });
    }
}
