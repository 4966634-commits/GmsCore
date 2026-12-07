package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.stress.bean.StressTSData;
import com.heytap.health.stress.ui.StressHistoryActivity;
import com.heytap.health.stress.viewmodel.StressCardViewModel;
import com.heytap.health.stress.viewmodel.StressStoreViewModel;
import com.heytap.sporthealth.blib.Consistents;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class hil extends gt8 {
    public xfl A;
    public StressCardViewModel B;
    public final List<StressTSData> C;
    public List<Stress> D;
    public long E;
    public View F;
    public View G;
    public TextView H;
    public TextView I;
    public TextView L;
    public TextView M;
    public HealthBarChart Q;
    public final Observer<List<Stress>> R;

    public class a extends xfl {
        public a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            f2b.c("StressCard", "prepareFetchData:" + yflVar.a() + Consistents.CONTACT_DOS + yflVar.b());
            hil.this.C.clear();
            long jA = (yflVar.b() == null || !(yflVar.b() instanceof StressDataStat)) ? Long.MIN_VALUE : h55.a(((StressDataStat) yflVar.b()).getDate());
            if (d(jA)) {
                hil.this.U();
                return;
            }
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jA), ZoneId.systemDefault());
            long epochMilli = LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long epochMilli2 = LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            hil.this.E = epochMilli;
            hil.this.L(epochMilli, epochMilli2);
            if (jA == Long.MIN_VALUE || op9.b(jA, System.currentTimeMillis())) {
                return;
            }
            if (yflVar.b() == null) {
                f2b.g("StressCard", "data is error");
                return;
            }
            StressDataStat stressDataStat = (StressDataStat) yflVar.b();
            StressTSData stressTSData = new StressTSData();
            stressTSData.setTimestamp(jA);
            stressTSData.setMinStress(stressDataStat.getMinStress());
            stressTSData.setMaxStress(stressDataStat.getMaxStress());
            stressTSData.setAvgStress(stressDataStat.getAverageStress());
            hil.this.C.add(stressTSData);
        }
    }

    public hil(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.R = new Observer() { // from class: com.oplus.aiunit.vision.gil
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.T((List) obj);
            }
        };
        f2b.c("StressCard", "StressCard");
        R();
    }

    private boolean K(List<Stress> list, List<Stress> list2) {
        return list != null && list2 != null && list.size() == list2.size() && !C() && list.get(list.size() - 1).getDataCreatedTimestamp() == list2.get(list2.size() - 1).getDataCreatedTimestamp() && list.get(list.size() - 1).getStressValue() == list2.get(list2.size() - 1).getStressValue();
    }

    private List<HealthSingleBarEntry> M(List<StressTSData> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (bwa.a(list)) {
            arrayList.add(new HealthSingleBarEntry(-1.0f, 0.0f, 0));
            return arrayList;
        }
        if (list.size() > 1) {
            Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.fil
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((StressTSData) obj).getTimestamp(), ((StressTSData) obj2).getTimestamp());
                }
            });
        }
        Iterator<StressTSData> it = list.iterator();
        while (it.hasNext()) {
            int hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(it.next().getTimestamp()), ZoneId.systemDefault()).getHour();
            if (arrayList.isEmpty()) {
                arrayList.add(new HealthSingleBarEntry(hour, r1.getMaxStress(), N(r1.getMaxStress())));
            } else {
                HealthSingleBarEntry healthSingleBarEntry = (HealthSingleBarEntry) arrayList.get(arrayList.size() - 1);
                float f = hour;
                if (healthSingleBarEntry.getX() == f) {
                    healthSingleBarEntry.setY(healthSingleBarEntry.getY() + r1.getMaxStress());
                    i++;
                } else if (i > 0) {
                    healthSingleBarEntry.setY(healthSingleBarEntry.getY() / i);
                    healthSingleBarEntry.setColor(N(healthSingleBarEntry.getY()));
                    arrayList.add(new HealthSingleBarEntry(f, r1.getMaxStress(), N(r1.getMaxStress())));
                }
            }
            i = 1;
        }
        if (i > 0) {
            HealthSingleBarEntry healthSingleBarEntry2 = (HealthSingleBarEntry) arrayList.get(arrayList.size() - 1);
            healthSingleBarEntry2.setY(healthSingleBarEntry2.getY() / i);
            healthSingleBarEntry2.setColor(N(healthSingleBarEntry2.getY()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float O(HealthBarChart healthBarChart) {
        if (healthBarChart.getYMax() <= 0.0f) {
            return 1.0f;
        }
        return ((IBarDataSet) ((BarData) healthBarChart.getData()).getDataSetByIndex(0)).getEntryCount() == 1 ? healthBarChart.getYMax() / 0.7f : healthBarChart.getYMax();
    }

    private void R() {
        f2b.c("StressCard", "initStoreModel");
        if (this.A == null) {
            this.A = new a(this.k).k(DataModel.LAST);
            if (this.B == null) {
                StressCardViewModel stressCardViewModel = (StressCardViewModel) new ViewModelProvider(this.k).get(StressCardViewModel.class);
                this.B = stressCardViewModel;
                stressCardViewModel.s().observe(this.k, this.R);
            }
        }
        this.A.f(StressStoreViewModel.class);
        D();
    }

    private boolean S() {
        return bwa.a(this.C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(List list) {
        if (list == null) {
            return;
        }
        boolean zK = K(this.D, list);
        f2b.c("StressCard", "mObservableCard dataConsistent is " + zK);
        if (zK) {
            return;
        }
        this.D.clear();
        this.D.addAll(list);
        U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        String strValueOf;
        String str;
        f2b.c("StressCard", "refreshViewIfNeed mCommonView is " + this.G);
        if (this.G == null) {
            r();
            return;
        }
        this.x = System.currentTimeMillis();
        Q(this.Q, V(this.D));
        if (!S()) {
            StressTSData stressTSData = this.C.get(r0.size() - 1);
            strValueOf = String.valueOf(stressTSData.getAvgStress());
            str = "(" + qll.a(stressTSData.getAvgStress()) + ")";
            this.p.f(this.M, stressTSData.getTimestamp());
        } else if (P()) {
            Stress stress = this.D.get(r0.size() - 1);
            strValueOf = String.valueOf(stress.getStressValue());
            str = "(" + qll.a(stress.getStressValue()) + ")";
            this.p.f(this.M, stress.getDataCreatedTimestamp());
        } else {
            strValueOf = "";
            str = "";
        }
        this.H.setText(strValueOf);
        this.I.setText(str);
        d();
    }

    public final void L(long j, long j2) {
        f2b.c("StressCard", "fetchTodayDetailData");
        this.B.r(j, j2);
    }

    public final int N(float f) {
        return f <= 29.0f ? ContextCompat.getColor(this.j, com.heytap.health.health.impl.R$color.health_FF1ECDCD) : f <= 59.0f ? ContextCompat.getColor(this.j, com.heytap.health.health.impl.R$color.health_FF2EC84E) : f <= 79.0f ? ContextCompat.getColor(this.j, com.heytap.health.health.impl.R$color.health_FFFFBB10) : ContextCompat.getColor(this.j, com.heytap.health.health.impl.R$color.health_FFFD8227);
    }

    public final boolean P() {
        return bwa.b(this.D, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(HealthBarChart healthBarChart, List<StressTSData> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("initChart size is ");
        sb.append(list == null ? -1 : list.size());
        f2b.c("StressCard", sb.toString());
        healthBarChart.setBarWidth(0.5f);
        healthBarChart.setXAxisMinimum(0.0f);
        healthBarChart.setXAxisMaximum(24.0f);
        healthBarChart.getXAxis().setGranularity(1.0f);
        healthBarChart.getXAxis().setEnabled(false);
        healthBarChart.getAxisRight().setEnabled(false);
        healthBarChart.getAxisLeft().setEnabled(false);
        healthBarChart.setOnTouchListener((ChartTouchListener) null);
        List<HealthSingleBarEntry> listM = M(list);
        f2b.c("StressCard", "initChart entries size is " + listM.size());
        healthBarChart.setEntryList(listM);
        healthBarChart.setDrawAllBarShadow(true);
        healthBarChart.setYAxisMinimum(0.0f);
        healthBarChart.customOffsetsEnabled(true);
        healthBarChart.setOffsets(1.0f, 1.0f, 1.0f, 1.0f);
        healthBarChart.setYAxisMaximum(O(healthBarChart));
        ((BarDataSet) ((BarData) healthBarChart.getData()).getDataSetByIndex(0)).setBarShadowColor(ml0.o(this.j) ? healthBarChart.getContext().getColor(com.heytap.health.health.impl.R$color.health_1AFFFFFF) : healthBarChart.getContext().getColor(com.heytap.health.health.impl.R$color.health_0F000000));
    }

    public final List<StressTSData> V(List<Stress> list) {
        if (bwa.a(list)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Stress stress : list) {
            StressTSData stressTSData = new StressTSData(stress.getDataCreatedTimestamp(), stress.getStressValue());
            stressTSData.setMaxStress(stress.getStressValue());
            stressTSData.setMinStress(stress.getStressValue());
            arrayList.add(stressTSData);
        }
        return arrayList;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void d() {
        HealthBarChart healthBarChart = this.Q;
        if (healthBarChart != null) {
            f2b.o("AnimateStressCard", "animateY");
            healthBarChart.animateY(g());
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.STRESS;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        boolean zS = S();
        boolean zP = P();
        f2b.c("StressCard", "onCommonBindViewHolder isEmpty is " + zS + " mCurrentViewType is " + this.y + " hasLastData is " + zP);
        if (!zS || zP) {
            this.p.setDataModel(context.getString(com.heytap.health.stress.R$string.health_stress));
            if (this.G == null) {
                View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.stress.R$layout.health_stress_common_card, (ViewGroup) this.p.getFrameLayout(), false);
                this.G = viewInflate;
                this.H = (TextView) viewInflate.findViewById(com.heytap.health.stress.R$id.tv_cur_value);
                this.I = (TextView) this.G.findViewById(com.heytap.health.stress.R$id.tv_stress_status);
                this.L = (TextView) this.G.findViewById(com.heytap.health.health.impl.R$id.tv_target_value);
                this.M = (TextView) this.G.findViewById(com.heytap.health.stress.R$id.tv_time_stress);
                this.Q = (HealthBarChart) this.G.findViewById(com.heytap.health.stress.R$id.health_heart_rate_bar_chart);
                U();
            }
            if (this.y != 2) {
                this.p.addView(this.G);
                this.y = 2;
            }
            this.L.setVisibility(8);
        } else {
            this.p.d(context.getString(com.heytap.health.stress.R$string.health_stress), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "");
            if (this.F == null) {
                View viewInflate2 = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_guide_health_bar_chart, (ViewGroup) this.p.getFrameLayout(), false);
                this.F = viewInflate2;
                Q((HealthBarChart) viewInflate2.findViewById(com.heytap.health.health.impl.R$id.health_bar_chart_guide), new ArrayList());
            }
            if (this.y != 1) {
                this.p.addView(this.F);
                this.y = 1;
            }
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_stress);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("StressCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            R();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, StressHistoryActivity.va(this.j, 1, this.E, 0), this.p);
    }
}
