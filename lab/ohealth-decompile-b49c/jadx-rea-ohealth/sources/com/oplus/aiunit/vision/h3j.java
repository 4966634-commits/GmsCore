package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.disturb.bean.DisturbBarData;
import com.heytap.health.sleep.disturb.ui.DisturbActivity;
import com.heytap.health.sleep.disturb.view.DisturbBarChart;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u001e\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00105R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/h3j;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "", "u", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "", "Lcom/heytap/health/sleep/disturb/bean/DisturbBarData;", "barDataList", "", "currentDayTime", "borderStartTime", "borderEndTime", "", "canJump", "x", "(Ljava/util/List;JJJZ)V", TtmlNode.TAG_P, "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "q", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rlDisturb", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "tvSnoreValue", CmcdData.STREAMING_FORMAT_SS, "Landroid/view/View;", "ivArrow", "Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", "t", "Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", "chartUsageWeek", "Ljava/util/List;", "v", "J", "w", "y", "Z", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepDisturbWeekCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDisturbWeekCard.kt\ncom/heytap/health/sleep/week/card/SleepDisturbWeekCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,192:1\n256#2,2:193\n256#2,2:195\n*S KotlinDebug\n*F\n+ 1 SleepDisturbWeekCard.kt\ncom/heytap/health/sleep/week/card/SleepDisturbWeekCard\n*L\n184#1:193,2\n187#1:195,2\n*E\n"})
/* loaded from: classes11.dex */
public final class h3j extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rlDisturb;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreValue;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public View ivArrow;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public DisturbBarChart chartUsageWeek;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public List<? extends DisturbBarData> barDataList;

    /* renamed from: v, reason: from kotlin metadata */
    public long currentDayTime;

    /* renamed from: w, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: x, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean canJump;

    public h3j(@NotNull BaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    private final void u() {
        final DisturbBarChart disturbBarChart = this.chartUsageWeek;
        if (disturbBarChart != null) {
            disturbBarChart.setStyle(DisturbBarChart.Style.WEEK);
            disturbBarChart.setXAxisLabelCount(7);
            disturbBarChart.setShowYAxisStartLine(true);
            disturbBarChart.setShowYAxisEndLine(true);
            disturbBarChart.setShowBarRoundTop(false);
            disturbBarChart.getAxisRight().setYOffset(10.0f);
            disturbBarChart.getAxisLeft().setYOffset(10.0f);
            disturbBarChart.getAxisRight().setXOffset(6.0f);
            disturbBarChart.setUseDefaultLabelPosition(true);
            disturbBarChart.setYLabelsIndent(true);
            disturbBarChart.enableSkipBarWidthOffset();
            disturbBarChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart.getContext(), 3.67f), UIUtil.dip(disturbBarChart.getContext(), 3.67f)}, 0.0f));
            disturbBarChart.getAxisLeft().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart.getContext(), 3.67f), UIUtil.dip(disturbBarChart.getContext(), 3.67f)}, 0.0f));
            disturbBarChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart.getContext(), 3.67f), UIUtil.dip(disturbBarChart.getContext(), 3.67f)}, 0.0f));
            disturbBarChart.setXAxisTimeUnit(TimeUnit.DAY);
            disturbBarChart.setRadius(0.0f);
            disturbBarChart.setBarWidth(0.4f);
            disturbBarChart.getXAxis().setGranularity(1.0f);
            disturbBarChart.setExtraTopOffset(55.0f);
            disturbBarChart.setHighlightFullBarEnabled(true);
            disturbBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.f3j
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return h3j.v(disturbBarChart, i, d);
                }
            });
            disturbBarChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.g3j
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return h3j.w(i, d);
                }
            });
            disturbBarChart.setOnTouchListener((ChartTouchListener) null);
            BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
            disturbBarChart.setGridLineEndPos(linePosition, 16.0f);
            disturbBarChart.setGridLineStartPos(linePosition, 0.0f);
            disturbBarChart.setOffsets(12.0f, 0.0f, 54.0f, 0.0f);
        }
    }

    public static final String v(DisturbBarChart disturbBarChart, int i, double d) {
        long unit = (long) (d * disturbBarChart.getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? disturbBarChart.getContext().getString(com.heytap.health.base.R$string.lib_base_chart_today) : vgp.e(unit);
    }

    public static final String w(int i, double d) {
        return i > 0 ? fd6.c((int) d) : "";
    }

    public static final void y(DisturbBarChart disturbBarChart, h3j h3jVar) {
        if (disturbBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {0.0f, h3jVar.chartUsageWeek != null ? r3.getWidth() : 0 - oth.a(disturbBarChart.getContext(), 50.0f)};
            float[] fArr2 = {0.0f, h3jVar.chartUsageWeek != null ? r7.getWidth() : 0.0f - oth.a(disturbBarChart.getContext(), 16.0f)};
            XAxisRenderer rendererXAxis = disturbBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
            XAxisRenderer rendererXAxis2 = disturbBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
        }
    }

    public static final void z(h3j h3jVar, long j, long j2, long j3, View view) {
        DisturbActivity.INSTANCE.b(h3jVar.n(), j, j2, j3, 1, true);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.sleep.R$layout.health_sleep_history_view_disturb_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(this.fragment, cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, com.heytap.health.sleep.R$id.rl_disturb);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rlDisturb = (ConstraintLayout) viewA;
        View viewA2 = a(cardView, com.heytap.health.sleep.R$id.tv_snore_value);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreValue = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.sleep.R$id.iv_disturb_week_arrow_right);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.view.View");
        this.ivArrow = viewA3;
        View viewA4 = a(cardView, com.heytap.health.sleep.R$id.chart_usage_week);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.view.DisturbBarChart");
        this.chartUsageWeek = (DisturbBarChart) viewA4;
        u();
        List<? extends DisturbBarData> list = this.barDataList;
        if (list != null) {
            x(list, this.currentDayTime, this.borderStartTime, this.borderEndTime, this.canJump);
        }
    }

    public final void x(@NotNull List<? extends DisturbBarData> barDataList, final long currentDayTime, final long borderStartTime, final long borderEndTime, boolean canJump) {
        Intrinsics.checkNotNullParameter(barDataList, "barDataList");
        this.barDataList = barDataList;
        this.currentDayTime = currentDayTime;
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
        this.canJump = canJump;
        if (this.rlDisturb == null) {
            return;
        }
        int iN = uc6.n(barDataList);
        if (iN > 0) {
            DisturbBarChart disturbBarChart = this.chartUsageWeek;
            if (disturbBarChart != null) {
                disturbBarChart.setVisibility(0);
            }
            SpannableString spannableStringF = fd6.f(iN, 34.0f, 0);
            TextView textView = this.tvSnoreValue;
            if (textView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = n().getString(com.heytap.health.sleep.R$string.health_sleep_average_disturb_tip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{spannableStringF}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
            DisturbBarChart disturbBarChart2 = this.chartUsageWeek;
            if (disturbBarChart2 != null) {
                disturbBarChart2.showLimitLine(iN, n().getString(com.heytap.health.sleep.R$string.health_sleep_disturb_average), ContextCompat.getColor(n(), com.heytap.health.health_base.R$color.health_base_black_85alpha));
            }
            final DisturbBarChart disturbBarChart3 = this.chartUsageWeek;
            if (disturbBarChart3 != null) {
                disturbBarChart3.setTimeXAxisMinimum(disturbBarChart3.getXAxisTimeUnit().timeStampToUnitDouble(barDataList.get(0).getTimestamp()));
                disturbBarChart3.setTimeXAxisMaximum(disturbBarChart3.getXAxisTimeUnit().timeStampToUnitDouble(barDataList.get(barDataList.size() - 1).getTimestamp()));
                disturbBarChart3.setVisibleXRange(6.0f, 6.0f);
                disturbBarChart3.setDisturbBarData(barDataList);
                disturbBarChart3.post(new Runnable() { // from class: com.oplus.aiunit.vision.d3j
                    @Override // java.lang.Runnable
                    public final void run() {
                        h3j.y(disturbBarChart3, this);
                    }
                });
                disturbBarChart3.k();
            }
        } else {
            TextView textView2 = this.tvSnoreValue;
            if (textView2 != null) {
                textView2.setText(n().getString(com.heytap.health.health_base.R$string.health_base_no_data));
            }
            DisturbBarChart disturbBarChart4 = this.chartUsageWeek;
            if (disturbBarChart4 != null) {
                disturbBarChart4.setVisibility(8);
            }
        }
        if (canJump) {
            ConstraintLayout constraintLayout = this.rlDisturb;
            if (constraintLayout != null) {
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e3j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        h3j.z(this.i, currentDayTime, borderStartTime, borderEndTime, view);
                    }
                });
            }
            View view = this.ivArrow;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.rlDisturb;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(null);
        }
        View view2 = this.ivArrow;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }
}
