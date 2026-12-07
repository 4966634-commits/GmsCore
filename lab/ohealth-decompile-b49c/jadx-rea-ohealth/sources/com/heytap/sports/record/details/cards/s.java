package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.ValueFormatter;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.oplus.aiunit.vision.i2l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\u00020\b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\u00172\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b/\u00100J)\u00103\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\u00172\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020*H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0004¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\bH\u0004¢\u0006\u0004\b6\u0010\u0003J\u001f\u00109\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u00010\u000f2\u0006\u00108\u001a\u00020\u000f¢\u0006\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010I\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bF\u0010@\u001a\u0004\bG\u0010B\"\u0004\bH\u0010DR$\u0010M\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010B\"\u0004\bL\u0010DR$\u0010U\u001a\u0004\u0018\u00010N8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010Y\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bV\u0010@\u001a\u0004\bW\u0010B\"\u0004\bX\u0010DR$\u0010]\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010@\u001a\u0004\b[\u0010B\"\u0004\b\\\u0010DR$\u0010a\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u0010@\u001a\u0004\b_\u0010B\"\u0004\b`\u0010DR$\u0010e\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010@\u001a\u0004\bc\u0010B\"\u0004\bd\u0010DR$\u0010i\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010@\u001a\u0004\bg\u0010B\"\u0004\bh\u0010DR$\u0010m\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010@\u001a\u0004\bk\u0010B\"\u0004\bl\u0010DR$\u0010u\u001a\u0004\u0018\u00010n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010}\u001a\u0004\u0018\u00010v8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", ExifInterface.LONGITUDE_WEST, "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "k", "", DBHealthReviewPlan.TITLE, "e0", "(Ljava/lang/String;)V", "", "visibility", "d0", "(Z)V", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "J", "()Lcom/heytap/health/core/widget/charts/HealthLineChart;", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "timeStampedDataList", "", "duration", "type", "b0", "(Ljava/util/List;JLjava/lang/String;)V", "moveZeroY", "c0", "(Ljava/util/List;JLjava/lang/String;Z)V", "lineChart", "X", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;)V", "", "value", "I", "(F)F", "healthLineChart", "Z", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;F)V", "maxValue", "minValue", "a0", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;FF)V", "f0", "S", "clientId", "chartType", "g0", "(Ljava/lang/String;Ljava/lang/String;)V", "t", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "mHealthLineChart", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "R", "()Landroid/widget/TextView;", "setTvTitle", "(Landroid/widget/TextView;)V", "tvTitle", "v", "getTvChartTitle", "setTvChartTitle", "tvChartTitle", "w", "getTvChartDes", "setTvChartDes", "tvChartDes", "Landroid/view/ViewGroup;", "x", "Landroid/view/ViewGroup;", "getLayoutSub", "()Landroid/view/ViewGroup;", "setLayoutSub", "(Landroid/view/ViewGroup;)V", "layoutSub", "y", "L", "setTvSubLeftItem", "tvSubLeftItem", "z", "M", "setTvSubLeftItemValue", "tvSubLeftItemValue", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "N", "setTvSubLeftItemValue1", "tvSubLeftItemValue1", "B", UserInfo.SEX_OTHER, "setTvSubRightItem", "tvSubRightItem", "C", "P", "setTvSubRightItemValue", "tvSubRightItemValue", "D", "Q", "setTvSubRightItemValue1", "tvSubRightItemValue1", "Landroid/widget/ImageView;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/ImageView;", "K", "()Landroid/widget/ImageView;", "setIvTitleInfo", "(Landroid/widget/ImageView;)V", "ivTitleInfo", "Landroid/widget/LinearLayout;", UserInfo.SEX_FEMALE, "Landroid/widget/LinearLayout;", "getLlLoading", "()Landroid/widget/LinearLayout;", "setLlLoading", "(Landroid/widget/LinearLayout;)V", "llLoading", "G", "Landroid/view/View;", "unfoldBt", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public class s extends e0 {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubLeftItemValue1;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubRightItem;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubRightItemValue;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubRightItemValue1;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public ImageView ivTitleInfo;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public LinearLayout llLoading;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public View unfoldBt;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public HealthLineChart mHealthLineChart;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartTitle;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartDes;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public ViewGroup layoutSub;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubLeftItem;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public TextView tvSubLeftItemValue;

    public static final String U(int i, double d) {
        return ((int) d) + "%";
    }

    public static final String V(s sVar, int i, double d) {
        TimeUnit xAxisTimeUnit;
        HealthLineChart healthLineChart = sVar.mHealthLineChart;
        int unit = (int) ((d * ((healthLineChart == null || (xAxisTimeUnit = healthLineChart.getXAxisTimeUnit()) == null) ? TimeUnit.MINUTE.getUnit() : xAxisTimeUnit.getUnit())) / 60000);
        if (i != 0) {
            return String.valueOf(unit);
        }
        Context mContext = sVar.getMContext();
        return unit + (mContext != null ? mContext.getString(R$string.sports_minute) : null);
    }

    private final void W(Context context, View cardView) {
        this.tvTitle = cardView != null ? (TextView) cardView.findViewById(R$id.tv_title) : null;
        this.ivTitleInfo = cardView != null ? (ImageView) cardView.findViewById(R$id.iv_title_info) : null;
        this.tvChartTitle = cardView != null ? (TextView) cardView.findViewById(R$id.tv_chart_title) : null;
        this.unfoldBt = cardView != null ? cardView.findViewById(R$id.unfold_chart_bt) : null;
        this.tvChartDes = cardView != null ? (TextView) cardView.findViewById(R$id.tv_chart_des) : null;
        this.layoutSub = cardView != null ? (ViewGroup) cardView.findViewById(R$id.layout_sub) : null;
        this.tvSubLeftItem = cardView != null ? (TextView) cardView.findViewById(R$id.tv_sub_left_item) : null;
        this.tvSubLeftItemValue = cardView != null ? (TextView) cardView.findViewById(R$id.tv_sub_left_item_value) : null;
        this.tvSubLeftItemValue1 = cardView != null ? (TextView) cardView.findViewById(R$id.tv_sub_left_item_value1) : null;
        this.tvSubRightItem = cardView != null ? (TextView) cardView.findViewById(R$id.tv_sub_right_item) : null;
        this.tvSubRightItemValue = cardView != null ? (TextView) cardView.findViewById(R$id.tv_sub_right_item_value0) : null;
        this.tvSubRightItemValue1 = cardView != null ? (TextView) cardView.findViewById(R$id.tv_sub_right_item_value1) : null;
        this.llLoading = cardView != null ? (LinearLayout) cardView.findViewById(R$id.ll_loading) : null;
        this.mHealthLineChart = cardView != null ? (HealthLineChart) cardView.findViewById(R$id.chart_view) : null;
        T(context);
    }

    public static final String Y(Entry entry) {
        if (entry == null || !(entry.getData() instanceof TimeStampedData)) {
            return null;
        }
        Intrinsics.checkNotNull(entry.getData(), "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        return String.valueOf((float) Math.floor(((TimeStampedData) r2).getY()));
    }

    public static final void h0(s sVar, String str, String str2, View view) {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        Context mContext = sVar.getMContext();
        if (mContext != null) {
            i2l.Companion companion = i2l.INSTANCE;
            Context mContext2 = sVar.getMContext();
            Intrinsics.checkNotNull(mContext2, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
            RecyclerCardController cardController = ((RecordDetailsActivity) mContext2).getCardController();
            if (cardController == null || (arrayList = cardController.k()) == null) {
                arrayList = new ArrayList<>();
            }
            companion.b(mContext, str, str2, arrayList);
        }
    }

    public float I(float value) {
        return value;
    }

    @Nullable
    /* renamed from: J, reason: from getter */
    public final HealthLineChart getMHealthLineChart() {
        return this.mHealthLineChart;
    }

    @Nullable
    /* renamed from: K, reason: from getter */
    public final ImageView getIvTitleInfo() {
        return this.ivTitleInfo;
    }

    @Nullable
    /* renamed from: L, reason: from getter */
    public final TextView getTvSubLeftItem() {
        return this.tvSubLeftItem;
    }

    @Nullable
    /* renamed from: M, reason: from getter */
    public final TextView getTvSubLeftItemValue() {
        return this.tvSubLeftItemValue;
    }

    @Nullable
    /* renamed from: N, reason: from getter */
    public final TextView getTvSubLeftItemValue1() {
        return this.tvSubLeftItemValue1;
    }

    @Nullable
    /* renamed from: O, reason: from getter */
    public final TextView getTvSubRightItem() {
        return this.tvSubRightItem;
    }

    @Nullable
    /* renamed from: P, reason: from getter */
    public final TextView getTvSubRightItemValue() {
        return this.tvSubRightItemValue;
    }

    @Nullable
    /* renamed from: Q, reason: from getter */
    public final TextView getTvSubRightItemValue1() {
        return this.tvSubRightItemValue1;
    }

    @Nullable
    /* renamed from: R, reason: from getter */
    public final TextView getTvTitle() {
        return this.tvTitle;
    }

    public final void S() {
        LinearLayout linearLayout = this.llLoading;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        HealthLineChart healthLineChart = this.mHealthLineChart;
        if (healthLineChart != null) {
            healthLineChart.setVisibility(0);
        }
    }

    public void T(@Nullable Context context) {
        HealthLineChart healthLineChart = this.mHealthLineChart;
        if (healthLineChart != null) {
            healthLineChart.setYAxisMinimum(0.0f);
        }
        HealthLineChart healthLineChart2 = this.mHealthLineChart;
        if (healthLineChart2 != null) {
            healthLineChart2.setYAxisLabelCount(2);
        }
        HealthLineChart healthLineChart3 = this.mHealthLineChart;
        if (healthLineChart3 != null) {
            healthLineChart3.setShowYAxisStartLine(true);
        }
        HealthLineChart healthLineChart4 = this.mHealthLineChart;
        if (healthLineChart4 != null) {
            healthLineChart4.setYAxisMaximum(200.0f);
        }
        if (context != null) {
            HealthLineChart healthLineChart5 = this.mHealthLineChart;
            if (healthLineChart5 != null) {
                healthLineChart5.setFillDrawable(ContextCompat.getDrawable(context, R$drawable.sports_health_physical_strength_fill));
            }
            HealthLineChart healthLineChart6 = this.mHealthLineChart;
            if (healthLineChart6 != null) {
                healthLineChart6.setLineColor(ContextCompat.getColor(context, R$color.lib_core_charts_heart_rate_line_start));
            }
        }
        HealthLineChart healthLineChart7 = this.mHealthLineChart;
        if (healthLineChart7 != null) {
            healthLineChart7.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.oua
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.s.U(i, d);
                }
            });
        }
        HealthLineChart healthLineChart8 = this.mHealthLineChart;
        if (healthLineChart8 != null) {
            healthLineChart8.setExtraTopOffset(20.0f);
        }
        HealthLineChart healthLineChart9 = this.mHealthLineChart;
        if (healthLineChart9 != null) {
            healthLineChart9.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.pua
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.s.V(this.a, i, d);
                }
            });
        }
    }

    public void X(@Nullable HealthLineChart lineChart) {
        if (lineChart != null) {
            lineChart.setValueMarkerFormatter(new ValueFormatter() { // from class: com.oplus.aiunit.vision.qua
                @Override // com.heytap.health.core.widget.charts.formatter.ValueFormatter
                public final String getFormattedValue(Object obj) {
                    return com.heytap.sports.record.details.cards.s.Y((Entry) obj);
                }
            });
        }
    }

    public void Z(@Nullable HealthLineChart healthLineChart, float value) {
    }

    public void a0(@Nullable HealthLineChart healthLineChart, float maxValue, float minValue) {
    }

    public final void b0(@Nullable List<TimeStampedData> timeStampedDataList, long duration, @NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        c0(timeStampedDataList, duration, type, false);
    }

    public final void c0(@Nullable List<TimeStampedData> timeStampedDataList, long duration, @NotNull String type, boolean moveZeroY) {
        HealthLineChart healthLineChart;
        Intrinsics.checkNotNullParameter(type, "type");
        if (timeStampedDataList != null) {
            HealthLineChart healthLineChart2 = this.mHealthLineChart;
            if (healthLineChart2 != null) {
                healthLineChart2.setXAxisMinimum(0.0f);
            }
            HealthLineChart healthLineChart3 = this.mHealthLineChart;
            if (healthLineChart3 != null) {
                healthLineChart3.setXAxisTimeUnit(TimeUnit.SECOND);
            }
            HealthLineChart healthLineChart4 = this.mHealthLineChart;
            if (healthLineChart4 != null) {
                healthLineChart4.setXCutInterval(300.0f);
            }
            X(this.mHealthLineChart);
            List<TimeStampedData> list = timeStampedDataList;
            if (!list.isEmpty() && duration > 0 && getViewModel() != null && (healthLineChart = this.mHealthLineChart) != null) {
                healthLineChart.setXAxisLabelCount(100);
                SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
                healthLineChart.setXAxisMaximum(sportChartDataUtils.v(healthLineChart, duration));
                XAxis xAxis = healthLineChart.getXAxis();
                if (xAxis != null) {
                    xAxis.setGranularity(sportChartDataUtils.u(duration) * 60.0f);
                }
                if (!Intrinsics.areEqual(type, "Phone") && timeStampedDataList.size() > 1) {
                    healthLineChart.setXCutInterval(sportChartDataUtils.i(timeStampedDataList));
                }
            }
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            float fI = Float.MAX_VALUE;
            float fI2 = -3.4028235E38f;
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                float y = timeStampedDataList.get(i2).getY();
                if (moveZeroY && y == 0.0f) {
                    arrayList.add(timeStampedDataList.get(i2));
                } else {
                    float fI3 = I(y);
                    timeStampedDataList.get(i2).setY(fI3);
                    if (fI3 > fI2) {
                        i = i2;
                        fI2 = fI3;
                    }
                    if (fI3 < fI) {
                        fI = fI3;
                    }
                }
            }
            timeStampedDataList.removeAll(arrayList);
            if (fI2 == -3.4028235E38f) {
                fI2 = I(100.0f);
            }
            if (fI == Float.MAX_VALUE) {
                fI = I(0.0f);
            }
            Z(this.mHealthLineChart, fI2);
            a0(this.mHealthLineChart, fI2, fI);
            HealthLineChart healthLineChart5 = this.mHealthLineChart;
            if (healthLineChart5 != null) {
                healthLineChart5.setData(timeStampedDataList);
            }
            HealthLineChart healthLineChart6 = this.mHealthLineChart;
            if (healthLineChart6 != null) {
                healthLineChart6.setMarkedValues(new int[]{i});
            }
        }
    }

    public final void d0(boolean visibility) {
        ViewGroup viewGroup = this.layoutSub;
        if (viewGroup != null) {
            viewGroup.setVisibility(visibility ? 0 : 8);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_lines_chart_card;
    }

    public final void e0(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(title);
        }
    }

    public final void f0() {
        HealthLineChart healthLineChart = this.mHealthLineChart;
        if (healthLineChart != null) {
            healthLineChart.setVisibility(8);
        }
        LinearLayout linearLayout = this.llLoading;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public final void g0(@Nullable final String clientId, @NotNull final String chartType) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        View view = this.unfoldBt;
        if (view != null) {
            view.setVisibility(0);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nua
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.heytap.sports.record.details.cards.s.h0(this.i, clientId, chartType, view2);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        W(context, cardView);
    }
}
