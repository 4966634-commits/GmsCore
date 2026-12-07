package com.heytap.health.relax.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.relax.R$id;
import com.heytap.health.relax.R$layout;
import com.heytap.health.relax.bean.RelaxBarData;
import com.heytap.health.relax.bean.RelaxBean;
import com.heytap.health.relax.view.RelaxBarChart;
import com.heytap.health.relax.viewModel.RelaxHistoryViewModel;
import com.heytap.health.relax.viewModel.RelaxStoreViewModel;
import com.oplus.aiunit.vision.gtg;
import com.oplus.aiunit.vision.rtg;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class RelaxBaseFragment extends BaseFragment {
    public long A;
    public long B;
    public long C;
    public RelaxHistoryViewModel o;
    public RelaxBarChart s;
    public LinearLayout t;
    public TextView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public long y;
    public long z;
    public final String n = "RelaxBaseFragment";
    public OLiveData<RelaxBean> p = new OLiveData<>();
    public OLiveData<List<RelaxStat>> q = new OLiveData<>();
    public List<RelaxBarData> r = new ArrayList();
    public boolean D = true;
    public final Observer<RelaxBean> E = new Observer() { // from class: com.oplus.aiunit.vision.yrg
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.u0((RelaxBean) obj);
        }
    };
    public final Observer<List<RelaxStat>> F = new Observer() { // from class: com.oplus.aiunit.vision.zrg
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.t0((List) obj);
        }
    };

    public class a extends xfl {
        public a(BaseFragment baseFragment) {
            super(baseFragment);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            rtg.c("RelaxBaseFragment", "prepareFetchData:" + this.c);
            if (d(this.c)) {
                RelaxBaseFragment.this.A = LocalDateTime.of(LocalDate.now(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            } else {
                RelaxBaseFragment.this.A = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            }
            RelaxBaseFragment relaxBaseFragment = RelaxBaseFragment.this;
            relaxBaseFragment.y = relaxBaseFragment.m0();
            RelaxBaseFragment.this.s0();
        }
    }

    private void o0() {
        new a(this).k(DataModel.LAST).f(RelaxStoreViewModel.class);
    }

    private void p0() {
        this.o = (RelaxHistoryViewModel) ViewModelProviders.of(this).get(RelaxHistoryViewModel.class);
        this.p.observe(this, this.E);
        this.q.observe(this, this.F);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_relax_fragment_base;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        o0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        p0();
        this.s = (RelaxBarChart) g0(R$id.chart_health_relax_history_base);
        this.t = (LinearLayout) g0(R$id.loading_health_relax_history_base);
        this.u = (TextView) g0(R$id.tv_health_relax_times_content);
        this.v = (TextView) g0(R$id.tv_health_relax_duration_content);
        this.w = (TextView) g0(R$id.tv_health_relax_meditation_content);
        this.x = (TextView) g0(R$id.tv_health_relax_breath_content);
        n0();
    }

    public abstract long m0();

    public abstract void n0();

    public final /* synthetic */ void q0(double d) {
        this.s.moveToDataX(d);
    }

    public void r0(final double d) {
        rtg.a("RelaxBaseFragment", "moveToDataXDelayed x = " + d);
        this.s.setVisibility(0);
        this.t.setVisibility(8);
        this.s.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.asg
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q0(d);
            }
        }, 100L);
    }

    public abstract void s0();

    public void t0(List<RelaxStat> list) {
        long totalDuration = 0;
        if (list.isEmpty()) {
            rtg.b("RelaxBaseFragment", "relaxStatList is empty");
            this.u.setText(gtg.f(0));
            this.v.setText(gtg.b(0L));
            this.x.setText(gtg.c(0L, 0));
            this.w.setText(gtg.c(0L, 0));
            return;
        }
        long totalDuration2 = 0;
        int totalCounts = 0;
        int totalCounts2 = 0;
        int totalCounts3 = 0;
        long totalDuration3 = 0;
        for (RelaxStat relaxStat : list) {
            totalDuration2 += relaxStat.getTotalDuration();
            totalCounts3 += relaxStat.getTotalCounts();
            if (relaxStat.getType() == 1) {
                totalDuration += relaxStat.getTotalDuration();
                totalCounts += relaxStat.getTotalCounts();
            } else if (relaxStat.getType() == 2) {
                totalDuration3 += relaxStat.getTotalDuration();
                totalCounts2 += relaxStat.getTotalCounts();
            }
        }
        this.x.setText(gtg.c(totalDuration, totalCounts));
        this.w.setText(gtg.c(totalDuration3, totalCounts2));
        this.u.setText(gtg.f(totalCounts3));
        this.v.setText(gtg.b(totalDuration2));
    }

    public abstract void u0(RelaxBean relaxBean);
}
