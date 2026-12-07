package com.heytap.health.band.watchface.main;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.settings.update.DeviceUpdateActivity;
import com.heytap.health.band.watchface.album.DialAlbumActivity;
import com.heytap.health.band.watchface.edit.EditWatchFacesActivity;
import com.heytap.health.band.watchface.main.OverViewWatchFacesAdapter;
import com.heytap.health.band.watchface.online.BandBottomDialog;
import com.heytap.health.band.watchface.online.DialOnlineActivity;
import com.heytap.health.band.watchface.worldclock.DialClockActivity;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.lx5;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.r11;
import com.oplus.aiunit.vision.s11;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.w06;
import heytap.health.device.protocol.ota.OTAProto$Ota;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@Route(path = "/band/BandWatchFaceOverViewActivity")
/* loaded from: classes8.dex */
public class BandWatchFaceOverViewActivity extends BaseActivity implements OverViewWatchFacesAdapter.d {
    public View i;
    public View j;
    public View k;
    public OverViewWatchFacesAdapter l;
    public GridLayoutManager m;
    public RecyclerView n;
    public boolean o;
    public boolean p;
    public String s;
    public cto t;
    public BandBottomDialog u;
    public int v;
    public boolean q = true;
    public GridLayoutManager.SpanSizeLookup r = new a();
    public w06 w = new b();
    public r11 x = new d();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (BandWatchFaceOverViewActivity.this.l.A(i)) {
                return BandWatchFaceOverViewActivity.this.m.getSpanCount();
            }
            return 1;
        }
    }

    public class b implements w06 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.w06
        public void Y7(String str, OTAProto$Ota oTAProto$Ota) {
            inp.a("watch", "mac=" + str + ";ota=" + oTAProto$Ota.getDeviceStatus());
            if (oTAProto$Ota.getDeviceStatus() != 4 || !BandWatchFaceOverViewActivity.this.s.equals(str)) {
                u11.v(BandWatchFaceOverViewActivity.this.s).x(BandWatchFaceOverViewActivity.this.x);
                return;
            }
            BandWatchFaceOverViewActivity.this.j.setVisibility(0);
            BandWatchFaceOverViewActivity.this.n.setVisibility(8);
            BandWatchFaceOverViewActivity.this.i.setVisibility(8);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BandWatchFaceOverViewActivity bandWatchFaceOverViewActivity = BandWatchFaceOverViewActivity.this;
            BandWatchFaceOverViewActivity.this.startActivity(DeviceUpdateActivity.Ga(bandWatchFaceOverViewActivity, bandWatchFaceOverViewActivity.s));
        }
    }

    public class d extends n11 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void a(String str, List<cto> list) {
            BandWatchFaceOverViewActivity.this.i3(list);
            inp.a(u11.m, "getFaceCacheSuccess ==" + list.size());
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void b(String str, List<cto> list) {
            BandWatchFaceOverViewActivity.this.i3(list);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void d(String str, List<cto> list, int i) {
            BandWatchFaceOverViewActivity.this.i3(list);
            inp.a(u11.m, "getFaceSuccess ==" + list.size());
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void e(String str, List<cto> list) {
            if (BandWatchFaceOverViewActivity.this.p) {
                BandWatchFaceOverViewActivity.this.o = true;
            } else {
                BandWatchFaceOverViewActivity.this.l.D(list);
                BandWatchFaceOverViewActivity.this.Ca();
            }
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void f(String str, int i, int i2) {
            inp.a(u11.m, "bandFaceFail ==" + toString() + ":" + i + ";" + i2);
            BandWatchFaceOverViewActivity.this.Ha(i2);
            if (i != 2 && i == 1) {
                BandWatchFaceOverViewActivity.this.Ca();
            }
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void g(String str, List<cto> list) {
            inp.a("WatchFaceOverViewActivity", "syncCurrentSuccess() called with: mac = [" + d7b.a(str) + "], list = [" + list + "]");
            if (TextUtils.equals(str, BandWatchFaceOverViewActivity.this.s)) {
                Iterator<cto> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    cto next = it.next();
                    if (next.r()) {
                        BandWatchFaceOverViewActivity.this.t = next;
                        break;
                    }
                }
                BandWatchFaceOverViewActivity.this.i3(list);
                HashMap map = new HashMap();
                map.put("type", "0");
                map.put("second", String.valueOf(BandWatchFaceOverViewActivity.this.t.m()));
                dxg.g("1001307", map);
            }
        }
    }

    private void Ea() {
        inp.a(u11.m, "initData ==start");
        this.s = getIntent().getStringExtra("currentMac");
        this.v = getIntent().getIntExtra("WatchFaceManagerContract.CONNECT_STATUS", 0);
        if (TextUtils.isEmpty(this.s)) {
            finish();
        }
        lx5.z(this.s).q(this.w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3(List<cto> list) {
        if (this.p) {
            this.o = true;
            return;
        }
        if (this.q) {
            this.q = false;
            Fa(list);
        }
        this.l.D(list);
        this.i.setVisibility(8);
        this.n.setVisibility(0);
    }

    @Override // com.heytap.health.band.watchface.main.OverViewWatchFacesAdapter.d
    public void A5(int i, cto ctoVar) {
        this.t = ctoVar;
        dxg.h("1001306", String.valueOf(ctoVar.m()));
        if (ctoVar.r()) {
            return;
        }
        Ga();
    }

    public final void Ca() {
        BandBottomDialog bandBottomDialog = this.u;
        if (bandBottomDialog == null || !bandBottomDialog.isVisible()) {
            return;
        }
        this.u.dismiss();
    }

    public final void Da() {
        int i = this.v;
        if (i == 102 || i == 104) {
            lx5.z(this.s).Q();
        } else {
            Ha(1);
        }
    }

    public final void Fa(List<cto> list) {
        cto next;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<cto> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next.r()) {
                    break;
                }
            }
        }
        if (next != null) {
            dxg.h("1001301", String.valueOf(next.m()));
        }
    }

    public final void Ga() {
        String watchDialId = this.t.j() != null ? this.t.j().getWatchDialId() : this.t.o();
        inp.a(u11.m, "currentKey = " + watchDialId);
        u11.v(this.s).L(watchDialId, this.x);
    }

    public final void Ha(int i) {
        if (!s11.a(i)) {
            this.k.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            this.k.setVisibility(0);
            this.n.setVisibility(8);
            this.i.setVisibility(8);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void initView() {
        this.i = findViewById(R$id.iv_default);
        this.k = findViewById(R$id.vs_face_empty);
        this.j = findViewById(R$id.face_ota);
        ((Button) findViewById(R$id.btn_update)).setOnClickListener(new c());
        this.n = (RecyclerView) findViewById(R$id.rv_watch_face);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        this.m = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.r);
        this.n.setLayoutManager(this.m);
        OverViewWatchFacesAdapter overViewWatchFacesAdapter = new OverViewWatchFacesAdapter(this.s, this);
        this.l = overViewWatchFacesAdapter;
        overViewWatchFacesAdapter.setOnItemClickListener(this);
        this.n.setAdapter(this.l);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 2) {
            i3(u11.v(this.s).s());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_white));
        setContentView(R$layout.band_face_main);
        Ea();
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_face_my_watch_faces));
        initToolbar(this.mToolbar, true);
        initView();
        Da();
        dxg.f("1000404");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            lx5.z(this.s).M(this.w);
            u11.v(this.s).H(this.x);
        } catch (Exception e) {
            inp.e("WatchFaceOverViewActivity", "onDestroy Exception " + e);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.p = true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.p = false;
        inp.a("WatchFaceOverViewActivity", "onResume: mIsWatchFaceChanged=" + this.o);
        if (this.o) {
            this.o = false;
            u11.v(this.s).x(this.x);
        }
    }

    @Override // com.heytap.health.band.watchface.main.OverViewWatchFacesAdapter.d
    public void onSelectClickListener(View view) {
        int id = view.getId();
        if (id == R$id.iv_online) {
            dxg.f("1001302");
            startActivity(DialOnlineActivity.ua(this.mContext, this.s));
            return;
        }
        if (id == R$id.iv_album) {
            dxg.f("1001303");
            startActivity(DialAlbumActivity.La(this.mContext, this.s));
        } else if (id == R$id.iv_clock) {
            dxg.f("1001304");
            startActivity(DialClockActivity.Ba(this.mContext, this.s));
        } else if (id == R$id.tv_edit) {
            dxg.f("1001305");
            startActivity(EditWatchFacesActivity.ya(this.mContext, this.s));
        }
    }
}
