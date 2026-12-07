package com.heytap.health.watch.music.transfer.add;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.watch.music.R$drawable;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.add.MusicEditListAdapter;
import com.heytap.health.watch.music.transfer.add.MusicIndexAdapter;
import com.heytap.health.watch.music.transfer.manage.MusicTransferActivity;
import com.heytap.health.watch.music.transfer.viewmodel.MusicAddPageViewModel;
import com.heytap.health.watch.music.transfer.viewmodel.MusicAddViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.ulc;
import com.oplus.aiunit.vision.wmc;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicAddFragment extends BaseFragment implements MusicEditListAdapter.b, MusicIndexAdapter.b {
    public COUIRecyclerView n;
    public View o;
    public ImageView p;
    public TextView q;
    public TextView r;
    public COUINavigationView s;
    public MenuItem t;
    public MusicEditListAdapter u;
    public MusicIndexAdapter v;
    public MusicAddViewModel w;
    public MusicAddPageViewModel x;
    public int y;
    public String z;

    public static MusicAddFragment A0(int i, String str) {
        MusicAddFragment musicAddFragment = new MusicAddFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("extra_type", i);
        bundle.putString("currentMac", str);
        musicAddFragment.setArguments(bundle);
        return musicAddFragment;
    }

    private void B0() {
        this.o.setVisibility(0);
        int i = this.y;
        if (i == 0) {
            this.q.setText(getString(R$string.watch_music_empty_songs));
            this.q.setVisibility(0);
            this.p.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.watch_music_empty_song));
            this.r.setVisibility(0);
            this.r.setText(ulc.a(this.z).q());
            return;
        }
        if (i == 1) {
            this.q.setVisibility(8);
            this.p.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.watch_music_empty_common));
            this.r.setVisibility(0);
            this.r.setText(getString(R$string.watch_music_empty_artists));
            return;
        }
        if (i == 2) {
            this.q.setVisibility(8);
            this.p.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.watch_music_empty_common));
            this.r.setText(getString(R$string.watch_music_empty_albums));
            this.r.setVisibility(0);
            return;
        }
        if (i != 3) {
            return;
        }
        this.q.setVisibility(8);
        this.p.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.watch_music_empty_file));
        this.r.setText(getString(R$string.watch_music_empty_folders));
        this.r.setVisibility(0);
    }

    private void D0() {
        jnc.G(this.z).V();
        Intent intent = new Intent(this.i, (Class<?>) MusicTransferActivity.class);
        intent.putExtra("currentMac", this.z);
        startActivity(intent);
        requireActivity().finish();
    }

    private void F0() {
        List<wmc> listY = this.u.y();
        HashSet hashSet = new HashSet(this.u.x());
        HashSet hashSet2 = new HashSet(this.u.z());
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
        if (size == 0 || size == i) {
            MusicAddViewModel musicAddViewModel = this.w;
            musicAddViewModel.o = false;
            musicAddViewModel.k.postValue(Boolean.TRUE);
        } else {
            MusicAddViewModel musicAddViewModel2 = this.w;
            musicAddViewModel2.o = true;
            if (i + i2 < size) {
                musicAddViewModel2.k.postValue(Boolean.TRUE);
            } else {
                musicAddViewModel2.k.postValue(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(List list) {
        if (list == null || this.u == null) {
            return;
        }
        if (list.isEmpty()) {
            B0();
            this.s.setVisibility(8);
            this.w.p(false);
        } else {
            r0();
            this.s.setVisibility(0);
            this.w.p(true);
        }
        this.u.B(list);
        F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(List list) {
        MusicEditListAdapter musicEditListAdapter;
        if (list != null && (musicEditListAdapter = this.u) != null) {
            musicEditListAdapter.C(list);
            F0();
        }
        if (list == null || list.isEmpty()) {
            MenuItem menuItem = this.t;
            if (menuItem != null) {
                menuItem.setEnabled(false);
                return;
            }
            return;
        }
        MenuItem menuItem2 = this.t;
        if (menuItem2 != null) {
            menuItem2.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(List list) {
        MusicEditListAdapter musicEditListAdapter;
        if (list == null || (musicEditListAdapter = this.u) == null) {
            return;
        }
        musicEditListAdapter.D(list);
        F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(Boolean bool) {
        if (isResumed() && this.u != null) {
            jnc.G(this.z).y(this.u.y(), bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(List list) {
        if (list == null || this.v == null) {
            return;
        }
        if (list.isEmpty()) {
            B0();
        } else {
            r0();
        }
        this.v.u(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean y0(MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.bottom_add_menu || !ov5.a(this.i, this.z) || !ov5.c(this.i, this.z)) {
            return true;
        }
        D0();
        return true;
    }

    @Override // com.heytap.health.watch.music.transfer.add.MusicIndexAdapter.b
    public void d(String str) {
        Intent intent = new Intent(requireActivity(), (Class<?>) SecondListActivity.class);
        intent.putExtra("extra_type", this.y);
        intent.putExtra("extra_title", str);
        intent.putExtra("currentMac", this.z);
        requireActivity().startActivityForResult(intent, 1);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.watch_music_add_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.y = arguments.getInt("extra_type", 0);
            this.z = arguments.getString("currentMac");
        }
        if (this.y != 0) {
            MusicIndexAdapter musicIndexAdapter = new MusicIndexAdapter(this);
            this.v = musicIndexAdapter;
            this.n.setAdapter(musicIndexAdapter);
            MusicAddPageViewModel musicAddPageViewModel = (MusicAddPageViewModel) new ViewModelProvider(this, new MusicAddPageViewModel.MusicPageViewModelFactory(this.y, this.z)).get(MusicAddPageViewModel.class);
            this.x = musicAddPageViewModel;
            musicAddPageViewModel.k.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.cmc
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.x0((List) obj);
                }
            });
            return;
        }
        MusicEditListAdapter musicEditListAdapter = new MusicEditListAdapter(this.z, true, this);
        this.u = musicEditListAdapter;
        this.n.setAdapter(musicEditListAdapter);
        this.w = (MusicAddViewModel) new ViewModelProvider(requireActivity(), new MusicAddViewModel.MusicAddViewModelFactory(this.z)).get(MusicAddViewModel.class);
        jnc.G(this.z).d.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.ylc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.s0((List) obj);
            }
        });
        jnc.G(this.z).h.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.zlc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.t0((List) obj);
            }
        });
        jnc.G(this.z).j.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.amc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.u0((List) obj);
            }
        });
        this.w.l.observe(getViewLifecycleOwner(), new Observer() { // from class: com.oplus.aiunit.vision.bmc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.w0((Boolean) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.o = view.findViewById(R$id.empty_layout);
        this.p = (ImageView) view.findViewById(R$id.empty_icon_iv);
        this.q = (TextView) view.findViewById(R$id.empty_tip_tv);
        this.r = (TextView) view.findViewById(R$id.second_tip_tv);
        this.n = (COUIRecyclerView) view.findViewById(R$id.music_info_list_rv);
        COUINavigationView cOUINavigationView = (COUINavigationView) view.findViewById(R$id.bottom_navigation_view);
        this.s = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_music_bottom_add_menu);
        this.t = this.s.getMenu().findItem(R$id.bottom_add_menu);
        this.n.setLayoutManager(new LinearLayoutManager(getContext()));
        this.s.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.dmc
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.y0(menuItem);
            }
        });
    }

    public final void r0() {
        this.o.setVisibility(8);
        this.n.setVisibility(0);
    }

    @Override // com.heytap.health.watch.music.transfer.add.MusicEditListAdapter.b
    public void s(wmc wmcVar, boolean z) {
        jnc.G(this.z).T(wmcVar, z);
    }
}
