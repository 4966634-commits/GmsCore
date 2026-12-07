package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.widget.charts.SleepDailyChart;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.sleep.SleepHistoryActivity;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.viewmodel.SleepDayViewModel;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class tvi extends gt8 {
    public View A;
    public View B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView G;
    public SleepDailyChart H;
    public SleepDayViewModel I;
    public SleepDayBean L;
    public final Observer<List<SleepDayBean>> M;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 5.0f);
        }
    }

    public tvi(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.M = new Observer() { // from class: com.oplus.aiunit.vision.svi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.M((List) obj);
            }
        };
        f2b.c("SleepCard", "SleepCard");
        J();
    }

    private void J() {
        f2b.c("SleepCard", "initStoreModel:" + hashCode());
        if (this.I == null) {
            SleepDayViewModel sleepDayViewModel = (SleepDayViewModel) new ViewModelProvider(this.k).get(SleepDayViewModel.class);
            this.I = sleepDayViewModel;
            sleepDayViewModel.z().observe(this.k, new Observer() { // from class: com.oplus.aiunit.vision.rvi
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.L((Long) obj);
                }
            });
        }
        this.I.y();
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(List list) {
        if (bwa.a(list)) {
            return;
        }
        boolean zG = G(this.L, (SleepDayBean) list.get(0));
        f2b.c("SleepCard", "mObserverDetail dataConsistent is " + zG);
        if (zG) {
            return;
        }
        this.L = (SleepDayBean) list.get(0);
        N();
    }

    public final boolean G(SleepDayBean sleepDayBean, SleepDayBean sleepDayBean2) {
        if (sleepDayBean != null && sleepDayBean2 != null) {
            return !C() && sleepDayBean.getTotalSleepTime() == sleepDayBean2.getTotalSleepTime() && sleepDayBean.getTotalDeepSleepTime() == sleepDayBean2.getTotalDeepSleepTime() && sleepDayBean.getTotalLightlySleepTime() == sleepDayBean2.getTotalLightlySleepTime() && sleepDayBean.getStartSleepTime() == sleepDayBean2.getStartSleepTime() && sleepDayBean.getEndSleepTime() == sleepDayBean2.getEndSleepTime();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("checkDataConsistent last is ");
        sb.append(sleepDayBean == null);
        sb.append(" newly is ");
        sb.append(sleepDayBean2 == null);
        f2b.c("SleepCard", sb.toString());
        return false;
    }

    public final void H(long j) {
        SleepDayViewModel sleepDayViewModel = this.I;
        wv8 wv8Var = wv8.a;
        sleepDayViewModel.E(wv8Var.o(j), wv8Var.n(j), false).observe((LifecycleOwner) this.j, this.M);
    }

    public final void I(SleepDailyChart sleepDailyChart) {
        if (K()) {
            sleepDailyChart.setSleepData(Collections.singletonList(new SleepUnitData(-1L, 1, 0L)));
        } else if (this.L.getTotalSleepTime() >= 120) {
            sleepDailyChart.setSleepData(this.L.getSleepUnitDataList());
        } else {
            sleepDailyChart.setSleepData(Collections.singletonList(new SleepUnitData(System.currentTimeMillis(), 2, this.L.getTotalSleepTime() * 60000)));
        }
        sleepDailyChart.setOnTouchListener((ChartTouchListener) null);
        sleepDailyChart.setDrawGridBackground(true);
        sleepDailyChart.setGridBackgroundColor(ml0.o(this.j) ? this.j.getColor(com.heytap.health.health.impl.R$color.health_1AFFFFFF) : this.j.getColor(com.heytap.health.health.impl.R$color.health_0F000000));
        sleepDailyChart.customOffsetsEnabled(true);
        sleepDailyChart.setOffsets(0.0f, 0.0f, 0.0f, 0.0f);
        sleepDailyChart.getXAxis().setEnabled(false);
        sleepDailyChart.getAxisLeft().setEnabled(false);
        sleepDailyChart.getAxisRight().setEnabled(false);
        sleepDailyChart.setOutlineProvider(new a());
        sleepDailyChart.setClipToOutline(true);
    }

    public boolean K() {
        SleepDayBean sleepDayBean = this.L;
        return sleepDayBean == null || !sleepDayBean.hasRealSleepData();
    }

    public final /* synthetic */ void L(Long l) {
        f2b.c("SleepCard", "prepareFetchData:" + l + "/" + this.I.hashCode());
        if (l.longValue() == Long.MIN_VALUE) {
            r();
        } else {
            H(l.longValue());
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void N() {
        f2b.c("SleepCard", "refreshViewIfNeed mCommonView is " + this.B);
        if (this.B == null) {
            r();
            return;
        }
        this.x = System.currentTimeMillis();
        if (K()) {
            f2b.o("SleepCard", "refreshViewIfNeed data is isEmpty" + K());
            return;
        }
        int totalSleepTime = (int) this.L.getTotalSleepTime();
        f2b.o("SleepCard", "sleepTime:" + totalSleepTime);
        if (totalSleepTime < 60) {
            this.E.setVisibility(8);
            this.F.setVisibility(8);
            this.C.setText(d3d.e(totalSleepTime));
            this.D.setText(com.heytap.health.health.impl.R$string.health_charts_unit_minute);
        } else {
            this.E.setVisibility(0);
            this.F.setVisibility(0);
            String strE = d3d.e(totalSleepTime / 60);
            int i = totalSleepTime % 60;
            String strE2 = d3d.e(i);
            this.C.setText(strE);
            this.D.setText(com.heytap.health.health.impl.R$string.health_charts_unit_hour);
            if (i > 0) {
                this.E.setText(strE2);
                this.F.setText(com.heytap.health.health.impl.R$string.health_charts_unit_minute);
            } else {
                this.E.setText("");
                this.F.setText("");
            }
        }
        if (totalSleepTime > 120) {
            ((TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.two_hour_sleep_range)).setVisibility(4);
            this.H.setVisibility(0);
            I(this.H);
            d();
        } else {
            this.H.setVisibility(8);
            TextView textView = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.two_hour_sleep_range);
            textView.setVisibility(0);
            textView.setText(op9.d(this.L.getStartSleepTime(), "HH:mm") + "-" + op9.d(this.L.getEndSleepTime() - 60000, "HH:mm"));
        }
        this.p.g(this.G, this.L.getCurDayEndTime(), true);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void d() {
        View view = this.B;
        if (view != null) {
            ((SleepDailyChart) view.findViewById(com.heytap.health.health.impl.R$id.sleep_daily_chart)).animateY(g());
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.SLEEP;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        boolean zK = K();
        f2b.c("SleepCard", "onCommonBindViewHolder isEmpty is " + zK + " mCurrentViewType is " + this.y);
        if (zK) {
            this.p.d(context.getString(com.heytap.health.health.impl.R$string.health_sleep), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "");
            if (this.A == null) {
                View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_sleep_card_guide, (ViewGroup) this.p.getFrameLayout(), false);
                this.A = viewInflate;
                I((SleepDailyChart) viewInflate.findViewById(com.heytap.health.health.impl.R$id.sleep_daily_chart_guide));
            }
            if (this.y != 1) {
                this.p.addView(this.A);
                this.y = 1;
            }
        } else {
            if (this.B == null) {
                View viewInflate2 = LayoutInflater.from(context).inflate(com.heytap.health.health.impl.R$layout.health_common_sleep_card_new, (ViewGroup) this.p.getFrameLayout(), false);
                this.B = viewInflate2;
                this.C = (TextView) viewInflate2.findViewById(com.heytap.health.health.impl.R$id.tv_hour);
                this.D = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_hour_unit);
                this.E = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_minute);
                this.F = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_minute_unit);
                this.G = (TextView) this.B.findViewById(com.heytap.health.health.impl.R$id.tv_time);
                this.H = (SleepDailyChart) this.B.findViewById(com.heytap.health.health.impl.R$id.sleep_daily_chart);
                this.p.setDataModel(context.getString(com.heytap.health.health.impl.R$string.health_sleep));
                N();
            }
            if (this.y != 2) {
                this.p.addView(this.B);
                this.y = 2;
            }
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_sleep);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("SleepCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            J();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, new Intent(this.j, (Class<?>) SleepHistoryActivity.class), this.p);
    }
}
