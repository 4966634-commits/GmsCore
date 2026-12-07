package com.heytap.health.main.card;

import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.provider.ProviderConstant;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.R$string;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.viewmodel.ConsumeStoreViewModel;
import com.heytap.health.daily.viewmodel.ConsumptionHistoryViewModel;
import com.heytap.health.daily.viewmodel.DailyActivityCardViewModel;
import com.heytap.health.health.impl.R$color;
import com.heytap.health.health.impl.R$drawable;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.oplus.aiunit.vision.at;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.gt8;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes10.dex */
public class DailyConsumptionCard extends gt8 implements LifecycleEventObserver {
    public long A;
    public long B;
    public List<TimeStampedData> C;
    public LocalDateTime D;
    public xfl E;
    public c F;
    public b G;
    public ConsumptionHistoryViewModel H;
    public DailyActivityCardViewModel I;
    public View L;
    public final Observer<DailyActivityDayBean> M;
    public final d Q;

    public class a extends xfl {
        public a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            f2b.o("DailyConsumptionCard", "prepareFetchData:" + this.c);
            if (i()) {
                if (!d(this.c)) {
                    DailyConsumptionCard.this.D = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault());
                    DailyConsumptionCard.this.S();
                }
                DailyConsumptionCard.this.c0();
            } else if (d(this.c)) {
                DailyConsumptionCard.this.A = 0L;
                DailyConsumptionCard.this.r();
            } else {
                DailyConsumptionCard.this.D = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault());
                DailyConsumptionCard.this.S();
                DailyConsumptionCard.this.T();
            }
            DailyConsumptionCard.this.B = this.c;
        }
    }

    public class b implements Observer<List<TimeStampedData>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<TimeStampedData> list) {
            DailyConsumptionCard dailyConsumptionCard = DailyConsumptionCard.this;
            boolean zR = dailyConsumptionCard.R(dailyConsumptionCard.C, list);
            f2b.c("DailyConsumptionCard", "mObservableCard dataConsistent is " + zR);
            if (bwa.a(list) || zR) {
                return;
            }
            DailyConsumptionCard.this.C = list;
            DailyConsumptionCard.this.u();
            DailyConsumptionCard.this.r();
        }

        public b() {
        }
    }

    public class c implements Observer<List<SportDataStat>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<SportDataStat> list) {
            SportDataStat sportDataStat = list.get(list.size() - 1);
            DailyConsumptionCard.this.A = (long) fwk.d(sportDataStat.getTotalCalories());
            f2b.o("DailyConsumptionCard", "total calorie1 : " + DailyConsumptionCard.this.A);
            DailyConsumptionCard.this.r();
        }

        public c() {
        }
    }

    public class d extends ContentObserver {
        public d(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            DailyConsumptionCard.this.c0();
        }
    }

    public DailyConsumptionCard(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.B = System.currentTimeMillis();
        this.C = new ArrayList();
        this.M = new Observer() { // from class: com.oplus.aiunit.vision.gu4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Y((DailyActivityDayBean) obj);
            }
        };
        this.Q = new d(new Handler());
        f2b.c("DailyConsumptionCard", "DailyConsumptionCard");
        if (this.l != null) {
            gua.b(fragmentActivity.getLifecycle(), this);
        }
        P();
    }

    public final boolean R(List<TimeStampedData> list, List<TimeStampedData> list2) {
        if (bwa.a(list) || bwa.a(list2)) {
            f2b.c("DailyConsumptionCard", "checkDataConsistent | empty");
            return false;
        }
        if (C()) {
            return false;
        }
        f2b.c("DailyConsumptionCard", "checkDataConsistent last size is " + list.size() + " newly size is " + list2.size());
        if (list.size() != list2.size()) {
            f2b.c("DailyConsumptionCard", "checkDataConsistent | diff size");
            return false;
        }
        if (list.get(list.size() - 1).getTimestamp() != list2.get(list2.size() - 1).getTimestamp()) {
            f2b.c("DailyConsumptionCard", "checkDataConsistent | diff Timestamp");
            return false;
        }
        for (int i = 0; i < list2.size(); i++) {
            if (list2.get(i).getY() != list.get(i).getY()) {
                return false;
            }
        }
        return true;
    }

    public final void S() {
        f2b.c("DailyConsumptionCard", "fetchDetailData");
        if (this.H == null) {
            this.H = (ConsumptionHistoryViewModel) new ViewModelProvider((FragmentActivity) this.j).get(ConsumptionHistoryViewModel.class);
        }
        if (this.G == null) {
            this.G = new b();
        }
        this.H.s(LocalDateTime.of(this.D.toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), LocalDateTime.of(this.D.toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).observe((LifecycleOwner) this.j, this.G);
    }

    public final void T() {
        if (this.H == null) {
            this.H = (ConsumptionHistoryViewModel) new ViewModelProvider((FragmentActivity) this.j).get(ConsumptionHistoryViewModel.class);
        }
        if (this.F == null) {
            this.F = new c();
        }
        this.H.t(LocalDateTime.of(this.D.toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), LocalDateTime.of(this.D.toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), -2).observe((LifecycleOwner) this.j, this.F);
    }

    public final List<HealthSingleBarEntry> U(List<TimeStampedData> list) {
        ArrayList arrayList = new ArrayList();
        if (bwa.a(list)) {
            arrayList.add(new HealthSingleBarEntry(-1.0f, 0.0f, 0));
            return arrayList;
        }
        if (list.size() > 1) {
            Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.fu4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((TimeStampedData) obj).getTimestamp(), ((TimeStampedData) obj2).getTimestamp());
                }
            });
        }
        for (TimeStampedData timeStampedData : list) {
            int hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStampedData.getTimestamp()), ZoneId.systemDefault()).getHour();
            if (arrayList.isEmpty()) {
                arrayList.add(new HealthSingleBarEntry(hour, timeStampedData.getY(), ContextCompat.getColor(this.j, R$color.health_orange_ff6738)));
            } else {
                HealthSingleBarEntry healthSingleBarEntry = (HealthSingleBarEntry) arrayList.get(arrayList.size() - 1);
                float f = hour;
                if (healthSingleBarEntry.getX() == f) {
                    healthSingleBarEntry.setY(Math.min(healthSingleBarEntry.getY(), timeStampedData.getY()));
                    healthSingleBarEntry.setColor(ContextCompat.getColor(this.j, R$color.health_orange_ff6738));
                } else {
                    arrayList.add(new HealthSingleBarEntry(f, timeStampedData.getY(), ContextCompat.getColor(this.j, R$color.health_orange_ff6738)));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float V(HealthBarChart healthBarChart) {
        if (healthBarChart.getYMax() <= 0.0f) {
            return 1.0f;
        }
        BarDataSet barDataSet = (BarDataSet) ((BarData) healthBarChart.getData()).getDataSetByIndex(0);
        int i = 0;
        for (int i2 = 0; i2 < barDataSet.getEntryCount() && i < 2; i2++) {
            if (((BarEntry) barDataSet.getEntryForIndex(i2)).getY() != 0.0f) {
                i++;
            }
        }
        if (i == 1) {
            return healthBarChart.getYMax() / 0.7f;
        }
        if (i == 0) {
            return 1.0f;
        }
        return healthBarChart.getYMax();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(HealthBarChart healthBarChart) {
        healthBarChart.setBarWidth(0.5f);
        healthBarChart.setXAxisMinimum(0.0f);
        healthBarChart.setXAxisMaximum(24.0f);
        healthBarChart.getXAxis().setGranularity(1.0f);
        healthBarChart.getXAxis().setEnabled(false);
        healthBarChart.getAxisRight().setEnabled(false);
        healthBarChart.getAxisLeft().setEnabled(false);
        healthBarChart.setOnTouchListener((ChartTouchListener) null);
        healthBarChart.setDrawAllBarShadow(true);
        healthBarChart.setYAxisMinimum(0.0f);
        healthBarChart.customOffsetsEnabled(true);
        healthBarChart.setOffsets(1.0f, 1.0f, 1.0f, 1.0f);
        healthBarChart.setEntryList(new ArrayList());
        ((BarDataSet) ((BarData) healthBarChart.getData()).getDataSetByIndex(0)).setBarShadowColor(ml0.o(this.j) ? healthBarChart.getContext().getColor(R$color.health_1AFFFFFF) : healthBarChart.getContext().getColor(R$color.health_0F000000));
    }

    public final void X() {
        f2b.c("DailyConsumptionCard", "initStoreModel");
        a aVar = new a(this.k);
        this.E = aVar;
        aVar.f(ConsumeStoreViewModel.class);
    }

    public final /* synthetic */ void Y(DailyActivityDayBean dailyActivityDayBean) {
        f2b.c("DailyConsumptionCard", "mDayBeanObserver() called dailyActivityDayBean: " + dailyActivityDayBean);
        this.A = ((long) fwk.e(dailyActivityDayBean.getCurrentCalorie())) * 1000;
        r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(List<TimeStampedData> list, View view) {
        StringBuilder sb = new StringBuilder();
        sb.append("refreshChartData mHealthBarChart is ");
        sb.append(view);
        sb.append(" size is ");
        sb.append(list == null ? -1 : list.size());
        f2b.c("DailyConsumptionCard", sb.toString());
        if (view == null || bwa.a(list)) {
            return;
        }
        HealthBarChart healthBarChart = (HealthBarChart) view.findViewById(R$id.calorie_health_bar_chart);
        healthBarChart.setEntryList(U(list));
        healthBarChart.setYAxisMaximum(V(healthBarChart));
        ((BarDataSet) ((BarData) healthBarChart.getData()).getDataSetByIndex(0)).setBarShadowColor(ml0.o(this.j) ? healthBarChart.getContext().getColor(R$color.health_1AFFFFFF) : healthBarChart.getContext().getColor(R$color.health_0F000000));
    }

    public final void a0(View view, boolean z) {
        f2b.c("DailyConsumptionCard", "refreshViewIfNeed mCommonView is " + view);
        if (view == null) {
            return;
        }
        this.x = System.currentTimeMillis();
        Z(this.C, view);
        if (z) {
            d();
        }
    }

    public final void b0() {
        View view = this.L;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R$id.tv_target_value);
            String quantityString = fwk.K() ? this.j.getResources().getQuantityString(R$plurals.health_daily_kilojoule, (int) this.A) : this.j.getString(R$string.health_daily_calorie_2);
            if (textView != null) {
                textView.setText(quantityString);
            }
        }
    }

    public final void c0() {
        f2b.c("DailyConsumptionCard", "updateSportView");
        if (this.I == null) {
            DailyActivityCardViewModel dailyActivityCardViewModel = (DailyActivityCardViewModel) new ViewModelProvider(this.k).get(DailyActivityCardViewModel.class);
            this.I = dailyActivityCardViewModel;
            dailyActivityCardViewModel.s().observe(this.k, this.M);
        }
        this.I.y(LocalDate.now());
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void d() {
        super.d();
        HealthBarChart healthBarChart = (HealthBarChart) this.L.findViewById(R$id.calorie_health_bar_chart);
        f2b.c("AnimateDailyConsumptionCard", "animateY");
        healthBarChart.animateY(g());
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.CALORIE;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        f2b.c("DailyConsumptionCard", "onCommonBindViewHolder position is " + i);
        this.p.setDataModel(context.getString(com.heytap.health.health.impl.R$string.health_consumption));
        this.p.setTitleIcon(R$drawable.health_icon_consump);
        long j = this.B;
        if (j <= 0 || j > System.currentTimeMillis() + 31536000000L) {
            this.B = System.currentTimeMillis();
        }
        if (this.L == null) {
            this.L = LayoutInflater.from(context).inflate(R$layout.health_common_daily_consumption_card_new, (ViewGroup) this.p.getFrameLayout(), false);
        }
        if (this.y != 2) {
            this.p.addView(this.L);
            this.y = 2;
        }
        HealthBarChart healthBarChart = (HealthBarChart) this.L.findViewById(R$id.calorie_health_bar_chart);
        TextView textView = (TextView) this.L.findViewById(R$id.tv_cur_value);
        TextView textView2 = (TextView) this.L.findViewById(R$id.tv_time_calorie);
        W(healthBarChart);
        a0(this.L, e());
        int i2 = (int) (this.A / 1000.0f);
        if (i2 > 9999) {
            i2 = 9999;
        }
        textView.setText(d3d.e(i2));
        if (i2 == 0) {
            textView2.setVisibility(8);
        } else {
            this.p.g(textView2, this.B, true);
        }
        b0();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            this.k.getContentResolver().registerContentObserver(Uri.parse(ProviderConstant.SPORT_URI), true, this.Q);
        } else if (event == Lifecycle.Event.ON_STOP) {
            this.k.getContentResolver().unregisterContentObserver(this.Q);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.o("DailyConsumptionCard", "refresh start! canRefresh is ");
        xfl xflVar = this.E;
        if (xflVar == null) {
            X();
        } else {
            xflVar.f(ConsumeStoreViewModel.class);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void r() {
        super.r();
        f2b.c("DailyConsumptionCard", "refreshCardView");
        b0();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, new Intent(this.k, (Class<?>) ConsumptionHistoryActivity.class), this.p);
    }
}
