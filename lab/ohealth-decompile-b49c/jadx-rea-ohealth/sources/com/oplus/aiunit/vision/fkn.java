package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.model.GradientColor;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.sports.home.view.SubsectionChart;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0003R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/fkn;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", CmcdData.STREAMING_FORMAT_SS, "(Landroid/content/Context;)V", "x", "Lcom/oplus/aiunit/vision/lpk;", "o", "Lcom/oplus/aiunit/vision/lpk;", "statCardBean", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvTitle", "Lcom/heytap/sports/home/view/SubsectionChart;", "q", "Lcom/heytap/sports/home/view/SubsectionChart;", "getMChart", "()Lcom/heytap/sports/home/view/SubsectionChart;", "setMChart", "(Lcom/heytap/sports/home/view/SubsectionChart;)V", "mChart", "Landroid/widget/ImageView;", "r", "Landroid/widget/ImageView;", "titleIcon", "mUnitTv", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTouchBalanceTrendCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchBalanceTrendCard.kt\ncom/heytap/sports/home/card/sporthighordercard/TouchBalanceTrendCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,248:1\n1#2:249\n774#3:250\n865#3,2:251\n*S KotlinDebug\n*F\n+ 1 TouchBalanceTrendCard.kt\ncom/heytap/sports/home/card/sporthighordercard/TouchBalanceTrendCard\n*L\n97#1:250\n97#1:251,2\n*E\n"})
/* loaded from: classes7.dex */
public final class fkn extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public SportStatCardBean statCardBean;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public SubsectionChart mChart;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ImageView titleIcon;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView mUnitTv;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/fkn$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements OnChartValueSelectedListener {
        public a() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TextView textView = fkn.this.mUnitTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            TextView textView = fkn.this.mUnitTv;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/fkn$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Pair<*, *>");
            Object second = ((Pair) data).getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) second).doubleValue() / 10;
            return this.a.getString(com.heytap.sports.R$string.sports_avg_baclance_left) + dDoubleValue + " " + this.a.getString(com.heytap.sports.R$string.sports_avg_baclance_right) + (100 - dDoubleValue) + " ";
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return "";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final String t(List list, Context context, int i, double d) {
        if (!list.isEmpty() && i < list.size()) {
            long jLongValue = ((Number) ((Pair) list.get(i)).getFirst()).longValue();
            ((Number) ((Pair) list.get(i)).getSecond()).doubleValue();
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jLongValue), ZoneId.systemDefault());
            if (jLongValue > 0) {
                return context.getString(com.heytap.sports.R$string.sports_highorder_card_unit, Integer.valueOf(localDateTimeOfInstant.getMonthValue()), Integer.valueOf(localDateTimeOfInstant.getDayOfMonth()));
            }
        }
        return "--";
    }

    public static final String u(int i, double d) {
        return c3d.h((int) d);
    }

    public static final void v(Context context, View view) {
        pqc.a().a("moduleid", 4).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_running)).b();
        v1 v1Var = v1.a;
        RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
        v1Var.a("/sports/RecordDetailInstructionActivity", MapsKt.mutableMapOf(TuplesKt.to("type", "running_posture_touchdown_balance")));
    }

    public static final Unit w(fkn fknVar, Context context, List list) {
        Object next;
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SportStatCardBean) next).getCardType() == 600016) {
                break;
            }
        }
        SportStatCardBean sportStatCardBean = (SportStatCardBean) next;
        if (sportStatCardBean != null) {
            fknVar.statCardBean = sportStatCardBean;
            Intrinsics.checkNotNull(sportStatCardBean);
            SportStatCardBean sportStatCardBean2 = fknVar.statCardBean;
            Intrinsics.checkNotNull(sportStatCardBean2);
            List<Pair<Long, Double>> listB = sportStatCardBean2.b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (((Number) ((Pair) obj).getSecond()).doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    arrayList.add(obj);
                }
            }
            sportStatCardBean.h(arrayList);
            if (sportStatCardBean.b().isEmpty()) {
                fknVar.l(false);
            } else {
                fknVar.s(context);
                fknVar.x();
                fknVar.l(true);
            }
        } else {
            fknVar.l(false);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_highorder_subsection_card;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable final Context context, @Nullable View cardView) {
        List<Pair<Long, Double>> listB;
        if (context == 0) {
            l(false);
            return;
        }
        this.tvTitle = cardView != null ? (TextView) cardView.findViewById(com.heytap.sports.R$id.sport_stat_title) : null;
        this.mChart = cardView != null ? (SubsectionChart) cardView.findViewById(com.heytap.sports.R$id.sport_stat_chart) : null;
        this.mUnitTv = cardView != null ? (TextView) cardView.findViewById(com.heytap.sports.R$id.sport_stat_unit) : null;
        this.titleIcon = cardView != null ? (ImageView) cardView.findViewById(com.heytap.sports.R$id.iv_title_info) : null;
        TextView textView = this.mUnitTv;
        if (textView != null) {
            textView.setText(context.getString(com.heytap.sports.R$string.sports_avg_baclance_unit));
        }
        TextView textView2 = this.tvTitle;
        if (textView2 != null) {
            textView2.setText(context.getString(com.heytap.sports.R$string.sports_stat_avg_baclance));
        }
        ImageView imageView = this.titleIcon;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bkn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fkn.v(context, view);
                }
            });
        }
        ((SportStatisticsViewModel) new ViewModelProvider((FragmentActivity) context).get(SportStatisticsViewModel.class)).x().observe((LifecycleOwner) context, new c(new Function1() { // from class: com.oplus.aiunit.vision.ckn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fkn.w(this.i, context, (List) obj);
            }
        }));
        SportStatCardBean sportStatCardBean = this.statCardBean;
        if (sportStatCardBean == null || (listB = sportStatCardBean.b()) == null || !listB.isEmpty()) {
            return;
        }
        l(false);
    }

    public final void s(@NotNull final Context context) {
        final List<Pair<Long, Double>> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        SubsectionChart subsectionChart = this.mChart;
        if (subsectionChart != null) {
            subsectionChart.setExtraTopOffset(36.0f);
            subsectionChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(context, 3.0f), oth.a(context, 3.0f)}, 0.0f));
            subsectionChart.setGridLinePos(new float[]{UIUtil.dip(context, 0.0f), oth.e(context) - UIUtil.dip(context, 85.0f)});
            subsectionChart.setRadius(3.0f);
            subsectionChart.setDefaultBatHeightScale(0.0f);
            subsectionChart.setVibrate(false);
            subsectionChart.setShowYAxisStartLine(true);
            subsectionChart.setYAxisLabelCount(2);
            subsectionChart.customOffsetsEnabled(true, false, true, false);
            subsectionChart.setOffsets(20.0f, 0.0f, 35.0f, 0.0f);
            subsectionChart.setBarWidth(0.5f);
            subsectionChart.setVisibleXRange(6.0f, 6.0f);
            subsectionChart.getXAxis().setLabelCount(7, false);
            SportStatCardBean sportStatCardBean = this.statCardBean;
            if (sportStatCardBean == null || (listEmptyList = sportStatCardBean.b()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            subsectionChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.dkn
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return fkn.t(listEmptyList, context, i, d);
                }
            });
            subsectionChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ekn
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return fkn.u(i, d);
                }
            });
            CommonMarkerView commonMarkerView = new CommonMarkerView(subsectionChart.getContext(), new b(context));
            commonMarkerView.showTitleView(Boolean.FALSE);
            subsectionChart.setMarker(commonMarkerView);
            commonMarkerView.setChartView(this.mChart);
            subsectionChart.setOnChartValueSelectedListener(new a());
            subsectionChart.setXAxisTimeUnit(TimeUnit.ORIGINAL);
            subsectionChart.setTimeXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
            subsectionChart.setTimeXAxisMaximum(6.0d);
            subsectionChart.setYAxisValues(new float[]{0.0f, 50.0f, 100.0f});
        }
    }

    public final void x() {
        List<Pair<Long, Double>> list;
        SportStatCardBean sportStatCardBean = this.statCardBean;
        List<Pair<Long, Double>> listB = sportStatCardBean != null ? sportStatCardBean.b() : null;
        if (this.mChart == null || (list = listB) == null || list.isEmpty()) {
            SubsectionChart subsectionChart = this.mChart;
            if (subsectionChart != null) {
                subsectionChart.clear();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            float fDoubleValue = (float) (listB.get(i).getSecond().doubleValue() / 10);
            arrayList.add(fDoubleValue <= 0.0f ? new BarEntry(i, new float[]{0.0f, 0.0f}, listB.get(i)) : new BarEntry(i, new float[]{fDoubleValue, 100 - fDoubleValue}, listB.get(i)));
        }
        BarDataSet barDataSet = new BarDataSet(new ArrayList(arrayList), "Sleep Bar Chart");
        barDataSet.setDrawIcons(false);
        ArrayList arrayList2 = new ArrayList();
        SubsectionChart subsectionChart2 = this.mChart;
        Intrinsics.checkNotNull(subsectionChart2);
        Context context = subsectionChart2.getContext();
        int i2 = com.heytap.sports.R$color.sports_health_charts_blue;
        int color = ContextCompat.getColor(context, i2);
        SubsectionChart subsectionChart3 = this.mChart;
        Intrinsics.checkNotNull(subsectionChart3);
        arrayList2.add(new GradientColor(color, ContextCompat.getColor(subsectionChart3.getContext(), i2)));
        SubsectionChart subsectionChart4 = this.mChart;
        Intrinsics.checkNotNull(subsectionChart4);
        Context context2 = subsectionChart4.getContext();
        int i3 = com.heytap.sports.R$color.sports_health_charts_pace;
        int color2 = ContextCompat.getColor(context2, i3);
        SubsectionChart subsectionChart5 = this.mChart;
        Intrinsics.checkNotNull(subsectionChart5);
        arrayList2.add(new GradientColor(color2, ContextCompat.getColor(subsectionChart5.getContext(), i3)));
        barDataSet.setGradientColors(arrayList2);
        barDataSet.setDrawValues(false);
        barDataSet.setHighLightAlpha(0);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(barDataSet);
        BarData barData = new BarData(arrayList3);
        barData.setBarWidth(0.5f);
        SubsectionChart subsectionChart6 = this.mChart;
        if (subsectionChart6 != null) {
            subsectionChart6.setData(barData);
        }
        SubsectionChart subsectionChart7 = this.mChart;
        if (subsectionChart7 != null) {
            subsectionChart7.invalidate();
        }
    }
}
