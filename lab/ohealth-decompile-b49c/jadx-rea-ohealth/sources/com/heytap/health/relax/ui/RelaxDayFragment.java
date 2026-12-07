package com.heytap.health.relax.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.relax.R$id;
import com.heytap.health.relax.R$layout;
import com.heytap.health.relax.R$string;
import com.heytap.health.relax.bean.RelaxDayBean;
import com.heytap.health.relax.view.RelaxDayChart;
import com.heytap.health.relax.viewModel.RelaxHistoryViewModel;
import com.heytap.health.relax.viewModel.RelaxStoreViewModel;
import com.oplus.aiunit.vision.ct8;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ftg;
import com.oplus.aiunit.vision.gtg;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rtg;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public class RelaxDayFragment extends BaseFragment {
    public RelaxHistoryViewModel n;
    public RelaxDayChart o;
    public RelativeLayout p;
    public ftg q;
    public LinearLayout r;
    public TextView s;
    public TextView t;
    public TextView u;
    public RecyclerView v;
    public c w;
    public long x;
    public final Observer<List<RelaxDayBean>> y = new Observer() { // from class: com.oplus.aiunit.vision.atg
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws Resources.NotFoundException {
            this.i.F0((List) obj);
        }
    };
    public final Observer<List<RelaxStat>> z = new Observer() { // from class: com.oplus.aiunit.vision.btg
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.G0((List) obj);
        }
    };
    public final Observer<List<Relax>> A = new Observer() { // from class: com.oplus.aiunit.vision.ctg
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.H0((List) obj);
        }
    };
    public final Observer<Boolean> B = new Observer() { // from class: com.oplus.aiunit.vision.dtg
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.I0((Boolean) obj);
        }
    };

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            rtg.c("RelaxDayFragment", "chart onPageSelected: " + i);
            RelaxDayFragment.this.q.g(i, RelaxDayFragment.this.o.getData().get(RelaxDayFragment.this.o.getCurrentItem()).getDataList().get(0).getTimestamp());
            long j = RelaxDayFragment.this.x + (((long) i) * 86400000);
            long j2 = 86399000 + j;
            RelaxDayFragment.this.n.A(j, j2);
            RelaxDayFragment.this.n.B(j, j2);
        }
    }

    public class b extends xfl {
        public b(BaseFragment baseFragment) {
            super(baseFragment);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) throws Resources.NotFoundException {
            rtg.c("RelaxDayFragment", "prepareFetchData:" + this.c);
            if (RelaxDayFragment.this.q != null) {
                RelaxDayFragment.this.q.f().clear();
            }
            if (!d(this.c)) {
                RelaxDayFragment.this.q.l(this.c);
                RelaxDayFragment.this.y0();
                return;
            }
            ArrayList arrayList = new ArrayList();
            RelaxDayBean relaxDayBean = new RelaxDayBean();
            relaxDayBean.insertCurTimeEmptyData(h55.r(System.currentTimeMillis()), h55.l(System.currentTimeMillis()));
            arrayList.add(relaxDayBean);
            RelaxDayFragment.this.L0(arrayList);
            RelaxDayFragment.this.o.setVisibility(0);
            RelaxDayFragment.this.r.setVisibility(8);
        }
    }

    public static class c extends RecyclerView.Adapter<a> {
        public List<Relax> i;

        public static class a extends RecyclerView.ViewHolder {
            public final TextView i;
            public final TextView j;
            public final TextView k;

            public a(@NonNull View view) {
                super(view);
                this.i = (TextView) view.findViewById(R$id.tv_health_relaxation_day_item_heart_rate);
                this.j = (TextView) view.findViewById(R$id.tv_health_relaxation_day_item_name);
                this.k = (TextView) view.findViewById(R$id.tv_health_relaxation_day_item_stress);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getFinalCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull a aVar, int i) {
            Context context = aVar.i.getContext();
            Relax relax = this.i.get(i);
            String strD = op9.d(relax.getStartTimestamp(), "HH:mm");
            if (relax.getMaxHeartRate() <= 0) {
                aVar.i.setText(context.getString(R$string.health_relax_detail_item_time, strD, "- -"));
            } else {
                aVar.i.setText(context.getString(R$string.health_relax_detail_item_time, strD, String.format(Locale.getDefault(), "%d-%d", Integer.valueOf(Math.max(relax.getMinHeartRate(), 0)), Integer.valueOf(Math.max(relax.getMaxHeartRate(), 0)))));
            }
            aVar.j.setText(gtg.e(relax.getType(), relax.getSubType()));
            if (relax.getType() != 3) {
                if (relax.getPhysicalMental() != null && relax.getPhysicalMental().intValue() > 0) {
                    aVar.k.setText(context.getString(R$string.health_relax_physical_mental_value, String.valueOf(relax.getPhysicalMental())));
                } else if (relax.getStressValue() <= 0) {
                    aVar.k.setText("");
                } else {
                    aVar.k.setText(context.getString(R$string.health_relax_stress_value, String.valueOf(relax.getStressValue())));
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.health_relax_view_day_detail_item, viewGroup, false));
        }

        public void u(List<Relax> list) {
            this.i = list;
            notifyDataSetChanged();
        }

        public c() {
            this.i = new ArrayList();
        }
    }

    private void A0() {
        new b(this).k(DataModel.LAST).f(RelaxStoreViewModel.class);
    }

    private void B0() {
        RelaxHistoryViewModel relaxHistoryViewModel = (RelaxHistoryViewModel) new ViewModelProvider(this).get(RelaxHistoryViewModel.class);
        this.n = relaxHistoryViewModel;
        relaxHistoryViewModel.E().observe(this, this.y);
        this.n.F().observe(this, this.z);
        this.n.G().observe(this, this.A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(List<RelaxDayBean> list) throws Resources.NotFoundException {
        f2b.o("RelaxDayFragment", "setData size:" + list.size());
        this.o.setData(list);
        this.o.setCurrentItem(this.q.e(), false);
    }

    public final /* synthetic */ void D0(long j, long j2) {
        f2b.o("RelaxDayFragment", "sendStartTimestamp:" + j + "/" + j2);
        this.x = j;
        this.o.setVisibility(4);
        this.r.setVisibility(0);
        this.n.z(j, j2);
    }

    public final /* synthetic */ void F0(List list) throws Resources.NotFoundException {
        f2b.o("RelaxDayFragment", "Observer db data size:" + list.size());
        L0(this.q.n(list));
    }

    public final /* synthetic */ void G0(List list) {
        if (list.isEmpty()) {
            rtg.c("RelaxDayFragment", "day stat is empty");
            this.s.setText(getString(R$string.health_relax_total_times_empty));
            this.t.setText(getString(R$string.health_relax_total_minute_empty));
        } else {
            RelaxStat relaxStat = (RelaxStat) list.get(0);
            this.s.setText(gtg.f(relaxStat.getTotalCounts()));
            this.t.setText(gtg.b(relaxStat.getTotalDuration()));
        }
    }

    public final /* synthetic */ void H0(List list) {
        if (list.isEmpty()) {
            this.u.setVisibility(8);
            this.v.setVisibility(8);
        } else {
            this.u.setVisibility(0);
            this.v.setVisibility(0);
        }
        this.w.u(list);
    }

    public final /* synthetic */ void I0(Boolean bool) {
        this.o.setVisibility(0);
        this.r.setVisibility(8);
        this.p.setVisibility(0);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_relax_fragment_day;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        A0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        B0();
        this.o = (RelaxDayChart) g0(R$id.chart_health_relax_history_day);
        this.p = (RelativeLayout) g0(R$id.rl_health_relax_day_chart_notes);
        this.r = (LinearLayout) g0(R$id.loading_health_relax_day);
        this.s = (TextView) g0(R$id.tv_health_relax_times_content);
        this.t = (TextView) g0(R$id.tv_health_relax_duration_content);
        this.u = (TextView) g0(R$id.tv_health_relax_day_detail_title);
        this.v = (RecyclerView) g0(R$id.rv_health_relax_day);
        ftg ftgVar = new ftg(0, System.currentTimeMillis(), new ct8() { // from class: com.oplus.aiunit.vision.zsg
            @Override // com.oplus.aiunit.vision.ct8
            public final void a(long j, long j2) {
                this.a.D0(j, j2);
            }
        });
        this.q = ftgVar;
        ftgVar.o(3);
        this.o.getUpdateChartLiveData().observe(this, this.B);
        this.o.addOnPageChangeListener(new a());
        this.v.setLayoutManager(new LinearLayoutManager(getContext()));
        c cVar = new c();
        this.w = cVar;
        this.v.setAdapter(cVar);
    }

    public final void y0() throws Resources.NotFoundException {
        if (System.currentTimeMillis() >= SlicePageUtil.CHART_DETAILS_START_TIME) {
            this.q.k(SlicePageUtil.CHART_DETAILS_START_TIME, false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        RelaxDayBean relaxDayBean = new RelaxDayBean();
        relaxDayBean.insertCurTimeEmptyData(h55.r(System.currentTimeMillis()), h55.l(System.currentTimeMillis()));
        arrayList.add(relaxDayBean);
        L0(arrayList);
        this.o.setVisibility(0);
        this.r.setVisibility(8);
    }
}
