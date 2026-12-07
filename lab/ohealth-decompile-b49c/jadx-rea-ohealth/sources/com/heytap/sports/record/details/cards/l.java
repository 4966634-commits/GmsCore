package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.heytap.databaseengine.model.FiveKmPlan;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.FiveKiloCombinedChart;
import com.heytap.health.core.widget.charts.data.FiveKiloCombinedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.FiveKmCalData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u001f\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010.R\u0018\u00109\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.R\u0018\u0010;\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010.R\u0018\u0010=\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010.R\u0018\u0010?\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010.R\u0018\u0010A\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010.R\u0018\u0010B\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0018\u0010C\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.¨\u0006D"}, d2 = {"Lcom/heytap/sports/record/details/cards/l;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/SportMetaData;)V", "Landroid/view/View;", "cardView", "", "M", "(Landroid/view/View;)V", "K", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "k", "(Landroid/content/Context;Landroid/view/View;)V", "N", "Ljava/util/ArrayList;", "Lcom/github/mikephil/charting/data/BarEntry;", "Lkotlin/collections/ArrayList;", "H", "()Ljava/util/ArrayList;", "J", "G", "I", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "", "Lcom/heytap/databaseengine/model/FiveKmPlan;", "v", "Ljava/util/List;", "fiveKmPlans", "Lcom/heytap/health/core/widget/charts/FiveKiloCombinedChart;", "w", "Lcom/heytap/health/core/widget/charts/FiveKiloCombinedChart;", "chart", "Landroid/widget/TextView;", "x", "Landroid/widget/TextView;", "tvTitle", "y", "tvChartTitle", "Landroid/view/ViewGroup;", "z", "Landroid/view/ViewGroup;", "layoutSub", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "tvSubLeftItem", "B", "tvSubLeftItemValue", "C", "tvSubLeftItemValue1", "D", "tvSubRightItem", ExifInterface.LONGITUDE_EAST, "tvSubRightItemValue", UserInfo.SEX_FEMALE, "tvSubRightItemValue1", "tvPaceRange", "tvRealtimePace", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFiveKMEvaluationCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FiveKMEvaluationCard.kt\ncom/heytap/sports/record/details/cards/FiveKMEvaluationCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
/* loaded from: classes7.dex */
public final class l extends e0 {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubLeftItem;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubLeftItemValue;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubLeftItemValue1;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubRightItem;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubRightItemValue;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubRightItemValue1;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public TextView tvPaceRange;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public TextView tvRealtimePace;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public final SportMetaData metaData;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public List<? extends FiveKmPlan> fiveKmPlans;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public FiveKiloCombinedChart chart;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartTitle;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public ViewGroup layoutSub;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TextView textView = l.this.tvSubLeftItemValue;
            if (textView != null) {
                textView.setText(String.valueOf(it.intValue()));
            }
        }
    }

    public l(@NotNull OneTimeSport oneTimeSport, @Nullable SportMetaData sportMetaData) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.metaData = sportMetaData;
    }

    private final void K() {
        XAxis xAxis;
        SportMetaData sportMetaData = this.metaData;
        List listEmptyList = null;
        if (sportMetaData != null) {
            int totalDistance = sportMetaData.getTotalDistance();
            SportChartDataViewModel viewModel = getViewModel();
            if (viewModel != null) {
                listEmptyList = viewModel.N(this.oneTimeSport.getData(), totalDistance);
            }
        }
        J();
        ArrayList<BarEntry> arrayListH = H();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        FiveKiloCombinedData fiveKiloCombinedData = new FiveKiloCombinedData(arrayListH, listEmptyList);
        FiveKiloCombinedChart fiveKiloCombinedChart = this.chart;
        if (fiveKiloCombinedChart != null) {
            fiveKiloCombinedChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.lv7
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.l.L(i, d);
                }
            });
        }
        FiveKiloCombinedChart fiveKiloCombinedChart2 = this.chart;
        if (fiveKiloCombinedChart2 != null) {
            fiveKiloCombinedChart2.setYAxisMinimum(fiveKiloCombinedData, 2.0f);
        }
        FiveKiloCombinedChart fiveKiloCombinedChart3 = this.chart;
        if (fiveKiloCombinedChart3 != null) {
            fiveKiloCombinedChart3.setYAxisMaximum(fiveKiloCombinedData, 2.0f);
        }
        FiveKiloCombinedChart fiveKiloCombinedChart4 = this.chart;
        if (fiveKiloCombinedChart4 != null) {
            fiveKiloCombinedChart4.setXAxisMinimum(0.0f);
        }
        FiveKiloCombinedChart fiveKiloCombinedChart5 = this.chart;
        if (fiveKiloCombinedChart5 != null) {
            fiveKiloCombinedChart5.setXAxisMaximum(5.0f);
        }
        FiveKiloCombinedChart fiveKiloCombinedChart6 = this.chart;
        if (fiveKiloCombinedChart6 != null) {
            fiveKiloCombinedChart6.setXAxisGranularity(1);
        }
        FiveKiloCombinedChart fiveKiloCombinedChart7 = this.chart;
        if (fiveKiloCombinedChart7 != null) {
            fiveKiloCombinedChart7.setXAxisLabelCount(6);
        }
        FiveKiloCombinedChart fiveKiloCombinedChart8 = this.chart;
        if (fiveKiloCombinedChart8 != null && (xAxis = fiveKiloCombinedChart8.getXAxis()) != null) {
            xAxis.setAvoidFirstLastClipping(true);
        }
        Context mContext = getMContext();
        if (mContext != null) {
            if (ml0.o(mContext)) {
                FiveKiloCombinedChart fiveKiloCombinedChart9 = this.chart;
                if (fiveKiloCombinedChart9 != null) {
                    fiveKiloCombinedChart9.setLineColor(ContextCompat.getColor(mContext, R$color.sports_health_charts_line_color_night));
                }
                FiveKiloCombinedChart fiveKiloCombinedChart10 = this.chart;
                if (fiveKiloCombinedChart10 != null) {
                    fiveKiloCombinedChart10.setFillDrawable(ContextCompat.getDrawable(mContext, R$drawable.sports_health_five_km_fill_night));
                }
                FiveKiloCombinedChart fiveKiloCombinedChart11 = this.chart;
                if (fiveKiloCombinedChart11 != null) {
                    fiveKiloCombinedChart11.setXAxisGridLineColor(ContextCompat.getColor(mContext, R$color.sports_health_charts_grid_line_color_night));
                }
                FiveKiloCombinedChart fiveKiloCombinedChart12 = this.chart;
                if (fiveKiloCombinedChart12 != null) {
                    fiveKiloCombinedChart12.setFillBarColor(ContextCompat.getColor(mContext, R$color.sports_health_charts_fill_bar_color_night));
                }
                TextView textView = this.tvPaceRange;
                if (textView != null) {
                    textView.setTextColor(ContextCompat.getColor(mContext, com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night));
                }
                TextView textView2 = this.tvRealtimePace;
                if (textView2 != null) {
                    textView2.setTextColor(ContextCompat.getColor(mContext, com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label_night));
                }
            } else {
                FiveKiloCombinedChart fiveKiloCombinedChart13 = this.chart;
                if (fiveKiloCombinedChart13 != null) {
                    fiveKiloCombinedChart13.setLineColor(ContextCompat.getColor(mContext, R$color.sports_health_charts_line_color));
                }
                FiveKiloCombinedChart fiveKiloCombinedChart14 = this.chart;
                if (fiveKiloCombinedChart14 != null) {
                    fiveKiloCombinedChart14.setFillDrawable(ContextCompat.getDrawable(mContext, R$drawable.sports_health_five_km_fill));
                }
                FiveKiloCombinedChart fiveKiloCombinedChart15 = this.chart;
                if (fiveKiloCombinedChart15 != null) {
                    fiveKiloCombinedChart15.setXAxisGridLineColor(ContextCompat.getColor(mContext, R$color.sports_health_charts_grid_line_color));
                }
                FiveKiloCombinedChart fiveKiloCombinedChart16 = this.chart;
                if (fiveKiloCombinedChart16 != null) {
                    fiveKiloCombinedChart16.setFillBarColor(ContextCompat.getColor(mContext, R$color.sports_health_charts_fill_bar_color));
                }
                TextView textView3 = this.tvPaceRange;
                if (textView3 != null) {
                    textView3.setTextColor(ContextCompat.getColor(mContext, com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
                }
                TextView textView4 = this.tvRealtimePace;
                if (textView4 != null) {
                    textView4.setTextColor(ContextCompat.getColor(mContext, com.heytap.health.lib_chart.R$color.lib_core_charts_axis_label));
                }
            }
        }
        float yMax = fiveKiloCombinedData.getLineDataSet().getYMax();
        if (yMax < fiveKiloCombinedData.getFillBarDataSet().getYMax()) {
            yMax = fiveKiloCombinedData.getFillBarDataSet().getYMax();
        }
        float yMin = fiveKiloCombinedData.getLineDataSet().getYMin();
        if (yMin > fiveKiloCombinedData.getFillBarDataSet().getYMin()) {
            yMin = fiveKiloCombinedData.getFillBarDataSet().getYMin();
        }
        FiveKiloCombinedChart fiveKiloCombinedChart17 = this.chart;
        if (fiveKiloCombinedChart17 != null) {
            fiveKiloCombinedChart17.addLimitLine(yMin, yyk.p((long) (60 * yMin)));
        }
        FiveKiloCombinedChart fiveKiloCombinedChart18 = this.chart;
        if (fiveKiloCombinedChart18 != null) {
            fiveKiloCombinedChart18.addLimitLine(yMax, yyk.p((long) (60 * yMax)));
        }
        FiveKiloCombinedChart fiveKiloCombinedChart19 = this.chart;
        if (fiveKiloCombinedChart19 != null) {
            fiveKiloCombinedChart19.setData((CombinedData) fiveKiloCombinedData);
        }
    }

    public static final String L(int i, double d) {
        if (i != 0) {
            return c3d.h((int) d);
        }
        return c3d.h((int) d) + cwk.INSTANCE.c();
    }

    private final void M(View cardView) {
        if (cardView != null) {
            this.tvTitle = (TextView) a(cardView, R$id.tv_title);
            this.tvChartTitle = (TextView) a(cardView, R$id.tv_chart_title);
            this.layoutSub = (ViewGroup) a(cardView, R$id.layout_sub);
            this.tvSubLeftItem = (TextView) a(cardView, R$id.tv_sub_left_item);
            this.tvSubLeftItemValue = (TextView) a(cardView, R$id.tv_sub_left_item_value);
            this.tvSubLeftItemValue1 = (TextView) a(cardView, R$id.tv_sub_left_item_value1);
            this.tvSubRightItem = (TextView) a(cardView, R$id.tv_sub_right_item);
            this.tvSubRightItemValue = (TextView) a(cardView, R$id.tv_sub_right_item_value0);
            this.tvSubRightItemValue1 = (TextView) a(cardView, R$id.tv_sub_right_item_value1);
            this.tvPaceRange = (TextView) a(cardView, R$id.tv_fk_pace_range);
            this.tvRealtimePace = (TextView) a(cardView, R$id.tv_fk_realtime_pace);
            this.chart = (FiveKiloCombinedChart) a(cardView, R$id.chart_view);
        }
    }

    public final int G() {
        FiveKmPlan fiveKmPlan;
        FiveKmPlan fiveKmPlan2;
        FiveKmPlan fiveKmPlan3;
        FiveKmPlan fiveKmPlan4;
        SportChartDataViewModel viewModel = getViewModel();
        List<FiveKmCalData> listO = viewModel != null ? viewModel.O(this.oneTimeSport.getData()) : null;
        if (listO != null) {
            f2b.o("FiveKMEvaluationCard", "distanceList.size = " + listO.size());
            List<? extends FiveKmPlan> list = this.fiveKmPlans;
            int distance = (list == null || (fiveKmPlan4 = list.get(0)) == null) ? 0 : fiveKmPlan4.getDistance();
            int size = listO.size();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                int distance2 = listO.get(i4).getDistance();
                if (distance < distance2) {
                    if (i < (this.fiveKmPlans != null ? r9.size() : 0) - 1) {
                        i++;
                        List<? extends FiveKmPlan> list2 = this.fiveKmPlans;
                        distance += (list2 == null || (fiveKmPlan3 = list2.get(i)) == null) ? 0 : fiveKmPlan3.getDistance();
                    }
                }
                int pace = listO.get(i4).getPace();
                int state = listO.get(i4).getState();
                List<? extends FiveKmPlan> list3 = this.fiveKmPlans;
                if (pace <= ((list3 == null || (fiveKmPlan2 = list3.get(i)) == null) ? 0 : fiveKmPlan2.getMaxPace())) {
                    List<? extends FiveKmPlan> list4 = this.fiveKmPlans;
                    if (pace >= ((list4 == null || (fiveKmPlan = list4.get(i)) == null) ? 0 : fiveKmPlan.getMinPace()) && state == 0 && distance2 <= 5000) {
                        i2++;
                    }
                }
                if (distance2 > 5000 || state != 0) {
                    if (distance2 > 5000) {
                        break;
                    }
                } else {
                    i3++;
                }
            }
            if (i3 > 0) {
                return (i2 * 100) / i3;
            }
        }
        return 0;
    }

    public final ArrayList<BarEntry> H() {
        ArrayList<BarEntry> arrayList = new ArrayList<>();
        List<? extends FiveKmPlan> list = this.fiveKmPlans;
        if (list != null) {
            List<? extends FiveKmPlan> list2 = list;
            int size = list2.size();
            float distance = 0.0f;
            for (int i = 0; i < size; i++) {
                arrayList.add(new BarEntry(distance, new float[]{list.get(i).getMinPace() / 60.0f, list.get(i).getMaxPace() / 60.0f}));
                distance += list.get(i).getDistance() / 1000.0f;
            }
            if (!list2.isEmpty()) {
                FiveKmPlan fiveKmPlan = list.get(arrayList.size() - 1);
                arrayList.add(new BarEntry(distance, new float[]{fiveKmPlan.getMinPace() / 60.0f, fiveKmPlan.getMaxPace() / 60.0f}));
            }
        }
        return arrayList;
    }

    public final int I() {
        double totalDistance = (this.metaData != null ? r4.getTotalDistance() : 0) / 50.0d;
        if (totalDistance > 100.0d) {
            return 100;
        }
        return (int) totalDistance;
    }

    public final void J() {
        ((wdd) ocd.d0(Integer.valueOf(G())).D0(pz8.d()).h0(oc0.b()).P0(kfh.a((LifecycleOwner) getMContext()))).d(new a());
    }

    public final void N() {
        SportChartDataViewModel viewModel;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(R$string.sports_health_record_five_km_evaluation_title);
        }
        TextView textView2 = this.tvSubLeftItem;
        List<FiveKmPlan> listP = null;
        if (textView2 != null) {
            Context mContext = getMContext();
            textView2.setText(mContext != null ? mContext.getString(R$string.sports_health_record_degree_of_completion) : null);
        }
        TextView textView3 = this.tvSubLeftItemValue1;
        if (textView3 != null) {
            textView3.setText("%");
        }
        TextView textView4 = this.tvSubRightItem;
        if (textView4 != null) {
            Context mContext2 = getMContext();
            textView4.setText(mContext2 != null ? mContext2.getString(R$string.sports_health_record_suitability) : null);
        }
        TextView textView5 = this.tvSubRightItemValue;
        if (textView5 != null) {
            textView5.setText(c3d.h(I()));
        }
        TextView textView6 = this.tvSubRightItemValue1;
        if (textView6 != null) {
            textView6.setText("%");
        }
        TextView textView7 = this.tvChartTitle;
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
        SportMetaData sportMetaData = this.metaData;
        if (sportMetaData != null && (viewModel = getViewModel()) != null) {
            listP = viewModel.P(sportMetaData);
        }
        this.fiveKmPlans = listP;
        List<FiveKmPlan> list = listP;
        if (list != null && !list.isEmpty()) {
            K();
            return;
        }
        TextView textView8 = this.tvSubLeftItemValue;
        if (textView8 != null) {
            textView8.setText(c3d.h(0));
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_fivekm_pace_chart_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        M(cardView);
        N();
    }
}
