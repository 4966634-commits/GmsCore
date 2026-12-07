package com.heytap.sporthealth.blib.basic.ui;

import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.basic.BasicRecvLoadMoreViewModel;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.j53;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class BasicRecvFragment<VM extends BasicRecvLoadMoreViewModel<ITEM>, ITEM extends JViewBean> extends BasicFragment<VM, List<ITEM>> implements OnViewClickListener<ITEM> {
    public List<ITEM> r = new ArrayList();
    public JVBrecvAdapter<ITEM> s;
    public RecyclerView t;

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(View view, ITEM item) {
    }

    public void M0() {
        RecyclerView recyclerView = this.t;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
        }
    }

    public RecyclerView.LayoutManager P0() {
        return new LinearLayoutManager(getContext());
    }

    public int Q0() {
        return this.t.getPaddingBottom();
    }

    public int R0() {
        return this.t.getPaddingLeft();
    }

    public int S0() {
        return this.t.getPaddingRight();
    }

    public int T0() {
        return this.t.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sporthealth.blib.basic.ui.BasicFragment
    public void h0(NetResult<List<ITEM>> netResult) {
        if (netResult.isSucceed()) {
            if (!j53.a((Collection) netResult.body)) {
                y0(netResult);
                return;
            }
            if (this.t.getVisibility() == 8) {
                this.t.setVisibility(0);
            }
            this.s.refreshAllData((List) netResult.body);
            G0((List) netResult.body);
            iha.a(this, "刷新成功 有数据 ");
            return;
        }
        if (netResult.isEmpty()) {
            iha.a(this, "刷新 显示 empty 界面");
            y0(netResult);
            return;
        }
        if (netResult.isShowLoading()) {
            iha.a(this, "刷新 显示 loading 界面");
            F0();
            return;
        }
        if (!netResult.isLoadMoreSucced() && !netResult.isLoadMoreFinish()) {
            iha.a(this, "刷新 显示 error 界面");
            D0(netResult);
        } else if (j53.a((Collection) netResult.body)) {
            iha.a(this, "上拉加载成功 ");
            this.s.addMoreList((List) netResult.body);
        } else {
            iha.a(this, "上拉加载 关闭 ");
            M0();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicFragment
    public void n0() {
        RecyclerView recyclerView = (RecyclerView) l0(R$id.fit_recv_basic);
        this.t = recyclerView;
        recyclerView.setPadding(R0(), T0(), S0(), Q0());
        this.t.setLayoutManager(P0());
        this.t.setItemAnimator(new DefaultItemAnimator());
        JVBrecvAdapter<ITEM> jVBrecvAdapter = new JVBrecvAdapter<>(this.r, this);
        this.s = jVBrecvAdapter;
        this.t.setAdapter(jVBrecvAdapter);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicFragment
    public int u0() {
        return R$layout.fit_common_recv_basic_layout;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicFragment
    public void x0() {
        super.x0();
        this.s.notifyItemRangeRemoved(0, this.r.size());
        this.t.setVisibility(8);
    }
}
