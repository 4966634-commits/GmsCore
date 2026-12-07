package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.model.GradientColor;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.heartrate.ui.HeartRateHistoryActivity;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.heytap.health.heartrate.viewmodel.HeartRateStoreViewModel;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class x29 extends gt8 {
    public y29 A;
    public View B;
    public View C;
    public long D;
    public long E;
    public HeartRateCardViewModel F;
    public xfl G;
    public String H;
    public final Observer<y29> I;

    public class a extends xfl {
        public a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(@NonNull yfl yflVar) {
            f2b.o("HeartRateCard", "prepareFetchData:" + this.c);
            if (d(this.c)) {
                x29.this.r();
                return;
            }
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.c), ZoneId.systemDefault()).toLocalDate();
            x29.this.D = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            x29.this.E = localDate.plusDays(1L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            x29.this.K();
        }
    }

    public x29(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.I = new Observer() { // from class: com.oplus.aiunit.vision.k29
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.R((y29) obj);
            }
        };
        f2b.c("HeartRateCard", "HeartRateCard");
        if (this.l != null) {
            P();
        }
    }

    private void O() {
        if (this.C == null || Q()) {
            return;
        }
        HeartRateBarChart heartRateBarChart = (HeartRateBarChart) this.C.findViewById(com.heytap.health.heartrate.R$id.heart_rate_bar_chart);
        heartRateBarChart.setEntryList(this.A.a());
        N(heartRateBarChart);
    }

    private void P() {
        if (this.G == null) {
            this.G = new a(this.k).k(DataModel.LAST);
        }
        this.G.f(HeartRateStoreViewModel.class);
        D();
    }

    public final boolean J(y29 y29Var, y29 y29Var2) {
        if (y29Var == null || y29Var2 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("checkDataConsistent last is ");
            sb.append(y29Var == null);
            sb.append(" newly is ");
            sb.append(y29Var2 == null);
            f2b.c("HeartRateCard", sb.toString());
            return false;
        }
        if (C()) {
            return false;
        }
        if (y29Var.e() != y29Var2.e()) {
            f2b.c("HeartRateCard", "checkDataConsistent getTime last time is " + y29Var.e() + " newly time is " + y29Var2.e());
            return false;
        }
        if (y29Var.c().size() != y29Var2.c().size()) {
            f2b.c("HeartRateCard", "checkDataConsistent size lastsize is " + y29Var.c().size() + " newly size is " + y29Var2.c().size());
            return false;
        }
        if (y29Var.getHeartRateDataStatusBean() != null && y29Var2.getHeartRateDataStatusBean() != null && (y29Var.getHeartRateDataStatusBean().i() != y29Var2.getHeartRateDataStatusBean().i() || y29Var.getHeartRateDataStatusBean().h() != y29Var2.getHeartRateDataStatusBean().h())) {
            return false;
        }
        if (y29Var.a().size() != y29Var2.a().size()) {
            f2b.c("HeartRateCard", "checkDataConsistent last candle size is " + y29Var.a().size() + " newly candle size is " + y29Var2.a().size());
            return false;
        }
        for (int i = 0; i < y29Var.a().size(); i++) {
            HealthCandleEntry healthCandleEntry = y29Var2.a().get(i);
            HealthCandleEntry healthCandleEntry2 = y29Var.a().get(i);
            if (healthCandleEntry.getLow() != healthCandleEntry2.getLow() || healthCandleEntry.getHigh() != healthCandleEntry2.getHigh()) {
                f2b.c("HeartRateCard", "checkDataConsistent low or high not equal");
                return false;
            }
        }
        return true;
    }

    public final void K() {
        if (this.F == null) {
            HeartRateCardViewModel heartRateCardViewModel = (HeartRateCardViewModel) new ViewModelProvider(this.k).get(HeartRateCardViewModel.class);
            this.F = heartRateCardViewModel;
            heartRateCardViewModel.E().observe(this.k, this.I);
        }
        f2b.c("HeartRateCard", "fetchHeartRateData mStartTime = " + this.D + " mEndTime = " + (this.E - 1));
        this.F.y(this.D, this.E - 1);
    }

    public final List<HealthCandleEntry> L() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HealthCandleEntry(-1.0f, 0.0f, 0.0f));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float M(HeartRateBarChart heartRateBarChart) {
        return ((CandleData) heartRateBarChart.getData()).getYMin() == ((CandleData) heartRateBarChart.getData()).getYMax() ? heartRateBarChart.getYMax() + 1.0f : ((ICandleDataSet) ((CandleData) heartRateBarChart.getData()).getDataSetByIndex(0)).getEntryCount() == 1 ? (float) ((heartRateBarChart.getYMax() - (heartRateBarChart.getYMin() * 0.3d)) / 0.699999988079071d) : heartRateBarChart.getYMax();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(HeartRateBarChart heartRateBarChart) {
        heartRateBarChart.getXAxis().setEnabled(false);
        heartRateBarChart.getAxisRight().setEnabled(false);
        heartRateBarChart.getXAxis().setGranularity(1.0f);
        heartRateBarChart.setOnTouchListener((ChartTouchListener) null);
        heartRateBarChart.setBarWidth(0.5f);
        heartRateBarChart.setXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
        heartRateBarChart.setXAxisMaximum(24.0d);
        heartRateBarChart.customOffsetsEnabled(true);
        heartRateBarChart.setOffsets(1.0f, 1.0f, 1.0f, 1.0f);
        heartRateBarChart.setForceCandleHeightBiggerThanWidth(true);
        heartRateBarChart.setYAxisMinimum(((CandleData) heartRateBarChart.getData()).getYMin() == ((CandleData) heartRateBarChart.getData()).getYMax() ? heartRateBarChart.getYMin() - 1.0f : heartRateBarChart.getYMin());
        heartRateBarChart.setYAxisMaximum(M(heartRateBarChart));
        Context context = this.j;
        int i = com.heytap.health.health.impl.R$color.health_color_heart;
        heartRateBarChart.setBarGradientColor(new GradientColor(ContextCompat.getColor(context, i), ContextCompat.getColor(this.j, i)));
        CandleDataSet candleDataSet = (CandleDataSet) ((CandleData) heartRateBarChart.getData()).getDataSetByIndex(0);
        candleDataSet.setShowCandleBar(true);
        candleDataSet.setShadowColor(ml0.o(this.j) ? heartRateBarChart.getContext().getColor(com.heytap.health.health.impl.R$color.health_1AFFFFFF) : heartRateBarChart.getContext().getColor(com.heytap.health.health.impl.R$color.health_0F000000));
    }

    public boolean Q() {
        y29 y29Var = this.A;
        return y29Var == null || y29Var.f();
    }

    public final /* synthetic */ void R(y29 y29Var) {
        f2b.c("HeartRateCard", "mObserverDetailData");
        boolean zJ = J(this.A, y29Var);
        f2b.c("HeartRateCard", "mObservableCard dataConsistent is " + zJ);
        if (zJ) {
            return;
        }
        this.A = y29Var;
        r();
        O();
        d();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void d() {
        View view;
        if (Q() || (view = this.C) == null) {
            return;
        }
        HeartRateBarChart heartRateBarChart = (HeartRateBarChart) view.findViewById(com.heytap.health.heartrate.R$id.heart_rate_bar_chart);
        f2b.c("Animate_HeartRateCard", "animateY");
        heartRateBarChart.animateY(g());
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.HEART_RATE;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(RecyclerView.ViewHolder viewHolder, int i, Context context) {
        super.n(viewHolder, i, context);
        boolean zQ = Q();
        f2b.c("HeartRateCard", "onCommonBindViewHolder isEmpty is " + zQ + " mCurrentViewType is " + this.y);
        if (zQ) {
            if (this.B == null) {
                this.p.d(context.getString(com.heytap.health.heartrate.R$string.health_heart_rate), context.getString(com.heytap.health.health.impl.R$string.health_common_no_data), "");
                View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.heartrate.R$layout.health_heart_rate_guide, (ViewGroup) this.p.getFrameLayout(), false);
                this.B = viewInflate;
                HeartRateBarChart heartRateBarChart = (HeartRateBarChart) viewInflate.findViewById(com.heytap.health.heartrate.R$id.heart_rate_chart_guide);
                heartRateBarChart.setEntryList(L());
                N(heartRateBarChart);
            }
            if (this.y != 1) {
                this.p.addView(this.B);
                this.y = 1;
            }
        } else {
            this.p.setDataModel(context.getString(com.heytap.health.heartrate.R$string.health_heart_rate));
            if (this.C == null) {
                this.C = LayoutInflater.from(context).inflate(com.heytap.health.heartrate.R$layout.health_heart_rate_common_card, (ViewGroup) this.p.getFrameLayout(), false);
                O();
                d();
            }
            if (this.y != 2) {
                this.p.addView(this.C);
                this.y = 2;
            }
            TextView textView = (TextView) this.C.findViewById(com.heytap.health.health.impl.R$id.tv_cur_value);
            TextView textView2 = (TextView) this.C.findViewById(com.heytap.health.health.impl.R$id.tv_time);
            q49 heartRateDataStatusBean = this.A.getHeartRateDataStatusBean();
            String strE = (op9.b(this.A.e(), System.currentTimeMillis()) || heartRateDataStatusBean == null) ? d3d.e(this.A.d()) : heartRateDataStatusBean.i() == heartRateDataStatusBean.h() ? d3d.e(heartRateDataStatusBean.i()) : d3d.j(heartRateDataStatusBean.i(), heartRateDataStatusBean.h());
            if (!Objects.equals(this.H, strE)) {
                textView.setText(strE);
                this.H = strE;
            }
            this.p.f(textView2, this.A.e());
        }
        this.p.setTitleIcon(com.heytap.health.health.impl.R$drawable.health_icon_heart);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        boolean zB = B();
        f2b.o("HeartRateCard", "refresh start! canRefresh is " + zB);
        if (zB) {
            P();
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
        at.c(this.k, new Intent(this.j, (Class<?>) HeartRateHistoryActivity.class), this.p);
    }
}
