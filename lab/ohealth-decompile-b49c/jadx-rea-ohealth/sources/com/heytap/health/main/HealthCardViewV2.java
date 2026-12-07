package com.heytap.health.main;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.main.card.common.HealthBaseCard;
import com.heytap.health.main.view.HealthGridItemDecoration;
import com.oplus.aiunit.vision.at8;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class HealthCardViewV2 extends com.heytap.health.base.view.card.HealthCardView implements LifecycleEventObserver {
    public final String i;
    public BaseFragment j;
    public LifecycleOwner k;
    public RecyclerView l;
    public MultiLayoutAdapter m;
    public GridLayoutManager n;
    public List<HealthBaseCard> o;
    public at8 p;
    public LinearLayout q;
    public TextView r;
    public boolean s;

    public class a extends GridLayoutManager {
        public a(Context context, int i, int i2, boolean z) {
            super(context, i, i2, z);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return false;
        }
    }

    public class b extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return i == this.a ? 2 : 1;
        }
    }

    public HealthCardViewV2(@NonNull BaseFragment baseFragment) {
        super(baseFragment.requireContext());
        this.i = "HealthCardViewV2";
        this.o = new ArrayList();
        this.s = false;
        this.j = baseFragment;
        this.k = baseFragment;
        c();
        this.k.getLifecycle().addObserver(this);
    }

    private void c() {
        View.inflate(getContext(), R$layout.health_card_view, this);
        this.l = (RecyclerView) findViewById(R$id.recyclerView);
        this.q = (LinearLayout) this.j.g0(R$id.lin_no_card);
        this.r = (TextView) this.j.g0(R$id.lin_all_data);
        this.m = new MultiLayoutAdapter(getContext(), null);
        b();
        e();
    }

    private void setSpanSizeLookup(int i) {
        this.n.setSpanSizeLookup(new b(i));
    }

    public final void b() {
        this.n = new a(getContext(), 2, 1, false);
        com.heytap.health.base.resposiveui.config.a.m(getContext()).p().observe(this.j, new Observer() { // from class: com.oplus.aiunit.vision.bt8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.d((NearUIConfig.Status) obj);
            }
        });
        this.l.addItemDecoration(new HealthGridItemDecoration(getContext(), 6, 12, 12));
        this.l.setLayoutManager(this.n);
        this.l.setAdapter(this.m);
    }

    public final /* synthetic */ void d(NearUIConfig.Status status) {
        f2b.o("HealthCardViewV2", "ui status change:" + status);
        this.n.setSpanCount(status == NearUIConfig.Status.UNFOLD ? 4 : 2);
    }

    public void e() {
        if (this.p == null) {
            this.p = new at8(this.j, this.m);
        }
        this.o = this.p.b();
        f2b.o("HealthCardViewV2", " mCardList size" + this.o.size());
        if (this.o.isEmpty()) {
            this.q.setVisibility(0);
            this.r.setVisibility(8);
        } else {
            this.q.setVisibility(8);
            this.r.setVisibility(0);
        }
        int i = -1;
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            if (this.o.get(i2).f() == HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_FOLLOWED) {
                i = i2;
            }
        }
        if (i != -1) {
            setSpanSizeLookup(i);
        }
        this.m.w(this.o);
    }

    public void f(int... iArr) {
        this.p.e(iArr);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        at8 at8Var;
        f2b.o("HealthCardViewV2", "onStateChanged event :" + event + "/" + lifecycleOwner.getLifecycle().getState());
        if (event != Lifecycle.Event.ON_RESUME || (at8Var = this.p) == null) {
            return;
        }
        at8Var.e(2, 3, 1, 7, 8, 10, 11, 12, 15, 9, 16, 17, 20, 21, 22, 23);
    }
}
