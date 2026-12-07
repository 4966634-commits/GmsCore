package com.heytap.sporthealth.blib.basic.ui;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.basic.BasicRecvLoadMoreViewModel;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sporthealth.blib.weiget.JLinearLayoutManager;
import com.oplus.aiunit.vision.j53;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class BasicRecvActivity<VM extends BasicRecvLoadMoreViewModel<ITEM>, ITEM extends JViewBean> extends BasicActivity<VM, List<ITEM>> implements OnViewClickListener<ITEM> {
    public List<ITEM> o = new ArrayList();
    public JVBrecvAdapter<ITEM> p;
    public RecyclerView q;

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void Ba(Toolbar toolbar) {
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void Pa() {
        super.Pa();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return R$layout.fit_common_recv_basic_layout;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Ra() {
        return xa() ? R$layout.fit_basic_scacle_title_state_layout : R$layout.fit_state_basic_layout;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: bb, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(View view, ITEM item) {
    }

    public RecyclerView.LayoutManager cb() {
        return new JLinearLayoutManager();
    }

    public int db() {
        return this.q.getPaddingBottom();
    }

    public int eb() {
        return this.q.getPaddingLeft();
    }

    public int fb() {
        return this.q.getPaddingRight();
    }

    public int gb() {
        return this.q.getPaddingTop();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    @CallSuper
    public void initView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.fit_recv_basic);
        this.q = recyclerView;
        recyclerView.setLayoutManager(cb());
        this.q.setItemAnimator(new DefaultItemAnimator());
        this.q.setPadding(eb(), gb(), fb(), db());
        JVBrecvAdapter<ITEM> jVBrecvAdapter = new JVBrecvAdapter<>(this.o, this);
        this.p = jVBrecvAdapter;
        this.q.setAdapter(jVBrecvAdapter);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
    public void o2(int i) {
        VM vm = this.i;
        if (vm != 0) {
            ((BasicRecvLoadMoreViewModel) vm).w(null);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void qa(NetResult<List<ITEM>> netResult) {
        if (netResult.isSucceed()) {
            if (!j53.a((Collection) netResult.body)) {
                Sa(netResult);
                return;
            } else {
                this.p.refreshAllData((List) netResult.body);
                Wa((List) netResult.body);
                return;
            }
        }
        if (netResult.isEmpty()) {
            Sa(netResult);
        } else if (netResult.isShowLoading()) {
            l();
        } else {
            Va(netResult);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public boolean xa() {
        return true;
    }
}
