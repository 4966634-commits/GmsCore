package com.heytap.health.watch.watchface.business.mine.base;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter;
import com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.aw6;
import com.oplus.aiunit.vision.f7l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ia1;
import com.oplus.aiunit.vision.ja1;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.tkp;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseInstallItemActivity<T, RA extends BaseInstallItemAdapter> extends BaseWatchFaceSyncActivity<ja1<T>, ia1<T>> implements ja1<T>, BaseInstallItemAdapter.a, BaseAdapter.c {
    public View o;
    public ImageView p;
    public TextView q;
    public RecyclerView r;
    public RA s;
    public View t;
    public COUIButton u;

    public abstract RA Ba();

    public abstract aw6 Ca();

    public View Da() {
        return View.inflate(this, R$layout.watch_face_foot_loading_end, null);
    }

    public abstract int Ea();

    public abstract void Fa(RecyclerView recyclerView, BaseAdapter baseAdapter);

    public boolean Ga() {
        return false;
    }

    public boolean Ha() {
        return true;
    }

    public boolean Ia() {
        return true;
    }

    public boolean Ja() {
        return true;
    }

    public final /* synthetic */ void Ka(View view) {
        La(this.t, this.u);
    }

    @Override // com.oplus.aiunit.vision.ja1
    public void L7(int i) {
        List<T> listJ = this.s.J();
        if (listJ == null || listJ.size() == 0) {
            Na(false);
            Ma();
        } else {
            this.s.notifyItemRemoved(i);
            this.s.notifyItemRangeChanged(i, 1);
        }
    }

    public void La(View view, COUIButton cOUIButton) {
        ((ia1) this.k).R();
    }

    public final void Ma() {
        aw6 aw6VarCa = Ca();
        if (aw6VarCa != null) {
            this.p.setImageResource(aw6VarCa.a());
            this.q.setText(aw6VarCa.b());
            this.q.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public final void Na(boolean z) {
        this.r.setVisibility(z ? 0 : 8);
        this.o.setVisibility(z ? 8 : 0);
    }

    @Override // com.oplus.aiunit.vision.ja1
    public List<T> Y9() {
        return this.s.J();
    }

    @Override // com.oplus.aiunit.vision.ja1
    public COUIButton g4() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.ja1
    public View getCustomLayout() {
        return this.t;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemAdapter.a
    public void i4(int i, int i2, f7l f7lVar) {
        ((ia1) this.k).Q(i, i2, f7lVar);
    }

    @Override // com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter.c
    public void n(boolean z) {
        ((ia1) this.k).P();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((ia1) this.k).S();
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemAdapter.a
    public void r4(int i, WatchFaceHomeCard.Item item) {
        hnp.g("BaseInstallItemActivity", "[onItemClick] position " + i + ",item " + item);
        if (item == null) {
            hnp.g("BaseInstallItemActivity", "[onItemClick] item==null");
            return;
        }
        if (Ja()) {
            Proto.DeviceInfo deviceInfoS = ((ia1) this.k).s();
            if (deviceInfoS == null) {
                hnp.g("BaseInstallItemActivity", "[onItemClick] deviceInfo==null");
                return;
            }
            String jumpUrl = item.getJumpUrl();
            if (TextUtils.isEmpty(jumpUrl)) {
                hnp.g("BaseInstallItemActivity", "[onItemClick] jumpUrl==null");
            } else {
                tkp.b(deviceInfoS.getModel()).K2(this, deviceInfoS, jumpUrl, item.getMasterId(), item);
            }
        }
    }

    public void u1(boolean z, boolean z2, List<T> list) {
        hnp.a("BaseInstallItemActivity", "[updateData] isFirst " + z + " isEnd " + z2 + " --> " + list);
        boolean z3 = list != null && list.size() > 0;
        if (z && z3) {
            this.s.Y(list);
            Na(true);
            if (z2) {
                this.s.R();
            }
        } else if (z && !z3) {
            Na(false);
            Ma();
        } else if (!z && z3) {
            this.s.V(list);
        }
        if (z || !z2) {
            return;
        }
        this.s.R();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public View wa() {
        return LayoutInflater.from(this).inflate(R$layout.watch_face_activity_install_status, (ViewGroup) null);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public String xa() {
        return getString(Ea());
    }

    public void z6(Bundle bundle) {
        this.o = findViewById(R$id.layout_exception);
        this.p = (ImageView) findViewById(R$id.iv_icon);
        this.q = (TextView) findViewById(R$id.tv_text);
        this.r = (RecyclerView) findViewById(R$id.rv_watch_theme);
        this.t = findViewById(R$id.cl_custom_layout);
        this.u = (COUIButton) findViewById(R$id.btn_custom);
        ((RecyclerTopLineView) findViewById(R$id.v_top_line)).b(this, this.r);
        RA ra = (RA) Ba();
        this.s = ra;
        Fa(this.r, ra);
        if (!Ga()) {
            rlo.d(this, this.r);
        }
        if (this.s != null) {
            if (Ha()) {
                this.s.W(R$layout.watch_face_foot_loading_more);
                View viewDa = Da();
                if (viewDa != null) {
                    this.s.U(viewDa);
                }
                this.s.setOnLoadMoreListener(this);
            }
            this.s.Z(Ia());
            this.r.setAdapter(this.s);
            this.s.setOnItemClickListener(this);
        }
        this.u.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ha1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ka(view);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ja1
    public void z8(int i) {
        this.s.notifyItemChanged(i);
    }
}
