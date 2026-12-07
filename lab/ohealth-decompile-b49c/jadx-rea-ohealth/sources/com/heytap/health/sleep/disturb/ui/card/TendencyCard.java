package com.heytap.health.sleep.disturb.ui.card;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.disturb.bean.DisturbCombinedData;
import com.heytap.health.sleep.disturb.bean.DisturbDayData;
import com.heytap.health.sleep.disturb.ui.card.TendencyCard;
import com.heytap.health.sleep.disturb.view.DisturbCombinedChart;
import com.oplus.aiunit.vision.fd6;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.vgp;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0004?@ABB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0016\u0010&\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0016\u0010'\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0016\u0010)\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010 R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010$R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006C"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard;", "Lcom/heytap/health/sleep/disturb/ui/card/a;", "Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$Type;", "type", "<init>", "(Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$Type;)V", "", "r", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "n", "(Landroid/content/Context;Landroid/view/View;)V", "Lcom/heytap/health/sleep/disturb/bean/DisturbCombinedData;", "combinedData", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/sleep/disturb/bean/DisturbCombinedData;)V", "Landroid/widget/TextView;", "textView", "", "t", "(Landroid/widget/TextView;Ljava/lang/String;)V", "o", "Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$Type;", "q", "()Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$Type;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvCardTitle", "tvNoData", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "linData", "tvEvaluate1", "tvEvaluate2", "u", "tvChartBottom1", "Landroid/widget/RelativeLayout;", "v", "Landroid/widget/RelativeLayout;", "rlChartTop", "w", "llChartBottom", "Landroid/widget/FrameLayout;", "x", "Landroid/widget/FrameLayout;", "flChartTendency", "y", "loadingTendencyChart", "Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "z", "Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "chart", "Landroidx/lifecycle/Observer;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/Observer;", "updateChartObserver", "Type", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TendencyCard extends com.heytap.health.sleep.disturb.ui.card.a {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> updateChartObserver;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Type type;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView tvCardTitle;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView tvNoData;

    /* renamed from: r, reason: from kotlin metadata */
    public LinearLayout linData;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView tvEvaluate1;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView tvEvaluate2;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView tvChartBottom1;

    /* renamed from: v, reason: from kotlin metadata */
    public RelativeLayout rlChartTop;

    /* renamed from: w, reason: from kotlin metadata */
    public LinearLayout llChartBottom;

    /* renamed from: x, reason: from kotlin metadata */
    public FrameLayout flChartTendency;

    /* renamed from: y, reason: from kotlin metadata */
    public LinearLayout loadingTendencyChart;

    /* renamed from: z, reason: from kotlin metadata */
    public DisturbCombinedChart chart;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$Type;", "", "<init>", "(Ljava/lang/String;I)V", "FALL_SLEEP", "DURATION", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type FALL_SLEEP = new Type("FALL_SLEEP", 0);
        public static final Type DURATION = new Type("DURATION", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{FALL_SLEEP, DURATION};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        private Type(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$a;", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "chart", "<init>", "(Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;)V", "", "visibleIndex", "", "value", "", "getAxisLabel", "(ID)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "getChart", "()Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements AxisValueFormatter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DisturbCombinedChart chart;

        public a(@NotNull DisturbCombinedChart chart) {
            Intrinsics.checkNotNullParameter(chart, "chart");
            this.chart = chart;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
        @NotNull
        public String getAxisLabel(int visibleIndex, double value) {
            long fullSleepMin;
            long fullSleepMax;
            long jQ = h55.q(System.currentTimeMillis());
            if (visibleIndex == 0) {
                fullSleepMin = this.chart.getFullSleepMin();
            } else {
                if (visibleIndex == 1) {
                    fullSleepMax = jQ + ((this.chart.getFullSleepMax() + this.chart.getFullSleepMin()) / 2);
                    String strD = op9.d(fullSleepMax, "HH:mm");
                    Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                    return strD;
                }
                fullSleepMin = this.chart.getFullSleepMax();
            }
            fullSleepMax = jQ + fullSleepMin;
            String strD2 = op9.d(fullSleepMax, "HH:mm");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
            return strD2;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$b;", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "<init>", "()V", "", "visibleIndex", "", "value", "", "getAxisLabel", "(ID)Ljava/lang/String;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements AxisValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
        @NotNull
        public String getAxisLabel(int visibleIndex, double value) {
            String strC = fd6.c((int) value);
            Intrinsics.checkNotNullExpressionValue(strC, "getDurationHourDecimal(...)");
            return strC;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/TendencyCard$c;", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "chart", "<init>", "(Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;)V", "", "visibleIndex", "", "value", "", "getAxisLabel", "(ID)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "getChart", "()Lcom/heytap/health/sleep/disturb/view/DisturbCombinedChart;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements AxisValueFormatter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DisturbCombinedChart chart;

        public c(@NotNull DisturbCombinedChart chart) {
            Intrinsics.checkNotNullParameter(chart, "chart");
            this.chart = chart;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
        @NotNull
        public String getAxisLabel(int visibleIndex, double value) {
            T data = this.chart.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.bean.DisturbCombinedData");
            List<T> values = ((DisturbCombinedData) data).getBarDataSet().getValues();
            Intrinsics.checkNotNull(values);
            if (values.isEmpty()) {
                return "";
            }
            Object data2 = ((BarEntry) values.get(visibleIndex)).getData();
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.bean.DisturbDayData");
            return vgp.e(((DisturbDayData) data2).getDayStartTime());
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/disturb/ui/card/TendencyCard$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ DisturbCombinedChart j;

        public d(DisturbCombinedChart disturbCombinedChart) {
            this.j = disturbCombinedChart;
        }

        public static final void c(DisturbCombinedChart disturbCombinedChart, TendencyCard tendencyCard) {
            if (disturbCombinedChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
                float fA = oth.a(disturbCombinedChart.getContext(), 32.0f);
                DisturbCombinedChart disturbCombinedChart2 = tendencyCard.chart;
                DisturbCombinedChart disturbCombinedChart3 = null;
                if (disturbCombinedChart2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chart");
                    disturbCombinedChart2 = null;
                }
                float[] fArr = {fA, disturbCombinedChart2.getWidth() - oth.a(disturbCombinedChart.getContext(), 38.0f)};
                DisturbCombinedChart disturbCombinedChart4 = tendencyCard.chart;
                if (disturbCombinedChart4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chart");
                } else {
                    disturbCombinedChart3 = disturbCombinedChart4;
                }
                XAxisRenderer rendererXAxis = disturbCombinedChart.getRendererXAxis();
                Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
                XAxisRenderer rendererXAxis2 = disturbCombinedChart.getRendererXAxis();
                Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(new float[]{0.0f, disturbCombinedChart3.getWidth()});
            }
        }

        public static final void d(DisturbCombinedChart disturbCombinedChart, TendencyCard tendencyCard) {
            if (disturbCombinedChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
                DisturbCombinedChart disturbCombinedChart2 = tendencyCard.chart;
                DisturbCombinedChart disturbCombinedChart3 = null;
                if (disturbCombinedChart2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chart");
                    disturbCombinedChart2 = null;
                }
                float[] fArr = {2.0f, disturbCombinedChart2.getWidth() - oth.a(disturbCombinedChart.getContext(), 38.0f)};
                DisturbCombinedChart disturbCombinedChart4 = tendencyCard.chart;
                if (disturbCombinedChart4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chart");
                } else {
                    disturbCombinedChart3 = disturbCombinedChart4;
                }
                XAxisRenderer rendererXAxis = disturbCombinedChart.getRendererXAxis();
                Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
                XAxisRenderer rendererXAxis2 = disturbCombinedChart.getRendererXAxis();
                Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(new float[]{0.0f, disturbCombinedChart3.getWidth()});
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            DisturbCombinedChart disturbCombinedChart = TendencyCard.this.chart;
            DisturbCombinedChart disturbCombinedChart2 = null;
            if (disturbCombinedChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chart");
                disturbCombinedChart = null;
            }
            if (disturbCombinedChart.getWidth() <= 0 || !this.j.getViewTreeObserver().isAlive()) {
                return;
            }
            this.j.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (TendencyCard.this.getType() != Type.FALL_SLEEP) {
                this.j.setOffsets(12.0f, 0.0f, 50.0f, 0.0f);
                final DisturbCombinedChart disturbCombinedChart3 = this.j;
                final TendencyCard tendencyCard = TendencyCard.this;
                disturbCombinedChart3.post(new Runnable() { // from class: com.oplus.aiunit.vision.l5n
                    @Override // java.lang.Runnable
                    public final void run() {
                        TendencyCard.d.d(disturbCombinedChart3, tendencyCard);
                    }
                });
                return;
            }
            DisturbCombinedChart disturbCombinedChart4 = this.j;
            DisturbCombinedChart disturbCombinedChart5 = TendencyCard.this.chart;
            if (disturbCombinedChart5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chart");
            } else {
                disturbCombinedChart2 = disturbCombinedChart5;
            }
            disturbCombinedChart4.setLeftYAxisValueFormatter(new a(disturbCombinedChart2));
            this.j.setOffsets(40.0f, 0.0f, 50.0f, 0.0f);
            final DisturbCombinedChart disturbCombinedChart6 = this.j;
            final TendencyCard tendencyCard2 = TendencyCard.this;
            disturbCombinedChart6.post(new Runnable() { // from class: com.oplus.aiunit.vision.k5n
                @Override // java.lang.Runnable
                public final void run() {
                    TendencyCard.d.c(disturbCombinedChart6, tendencyCard2);
                }
            });
        }
    }

    public TendencyCard(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.updateChartObserver = new Observer() { // from class: com.oplus.aiunit.vision.j5n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TendencyCard.u(this.i, ((Boolean) obj).booleanValue());
            }
        };
    }

    private final void r() {
        DisturbCombinedChart disturbCombinedChart = this.chart;
        if (disturbCombinedChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chart");
            disturbCombinedChart = null;
        }
        MutableLiveData<Boolean> updateChartLiveData = disturbCombinedChart.getUpdateChartLiveData();
        Object context = disturbCombinedChart.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        updateChartLiveData.observe((LifecycleOwner) context, this.updateChartObserver);
        disturbCombinedChart.getAxisRight().setYOffset(10.0f);
        disturbCombinedChart.getAxisLeft().setYOffset(10.0f);
        disturbCombinedChart.getAxisRight().setXOffset(6.0f);
        disturbCombinedChart.setUseDefaultLabelPosition(true);
        disturbCombinedChart.setYLabelsIndent(true);
        disturbCombinedChart.setBarWidth(0.35f);
        disturbCombinedChart.setRadius(1.0f);
        disturbCombinedChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbCombinedChart.getContext(), 3.67f), UIUtil.dip(disturbCombinedChart.getContext(), 3.67f)}, 0.0f));
        disturbCombinedChart.getAxisLeft().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbCombinedChart.getContext(), 3.67f), UIUtil.dip(disturbCombinedChart.getContext(), 3.67f)}, 0.0f));
        disturbCombinedChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbCombinedChart.getContext(), 3.67f), UIUtil.dip(disturbCombinedChart.getContext(), 3.67f)}, 0.0f));
        disturbCombinedChart.getAxisLeft().setDrawAxisLine(false);
        disturbCombinedChart.getAxisRight().setDrawAxisLine(false);
        disturbCombinedChart.setXAxisMinimum(0.0f);
        disturbCombinedChart.setXAxisMaximum(6.0f);
        disturbCombinedChart.setYAxisMinimum(0.0f);
        disturbCombinedChart.setYAxisLabelCount(2);
        disturbCombinedChart.setBarTouchable(true);
        disturbCombinedChart.setLineTouchable(true);
        disturbCombinedChart.setShowYAxisStartLine(true);
        disturbCombinedChart.customOffsetsEnabled(true, false, true, false);
        disturbCombinedChart.setBarColor(jf8.a().getColor(R$color.health_base_263263ED));
        disturbCombinedChart.setLineColor(jf8.a().getColor(R$color.health_base_7366FF));
        disturbCombinedChart.setXAxisValueFormatter(new c(disturbCombinedChart));
        disturbCombinedChart.setRightYAxisValueFormatter(new b());
        disturbCombinedChart.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        disturbCombinedChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        disturbCombinedChart.getViewTreeObserver().addOnGlobalLayoutListener(new d(disturbCombinedChart));
    }

    public static final void u(TendencyCard tendencyCard, boolean z) {
        if (z) {
            DisturbCombinedChart disturbCombinedChart = tendencyCard.chart;
            LinearLayout linearLayout = null;
            if (disturbCombinedChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chart");
                disturbCombinedChart = null;
            }
            disturbCombinedChart.setVisibility(0);
            LinearLayout linearLayout2 = tendencyCard.loadingTendencyChart;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingTendencyChart");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(8);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_view_disturb_tendency;
    }

    @Override // com.heytap.health.sleep.disturb.ui.card.a
    public void n(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewFindViewById = cardView.findViewById(R$id.tvCardTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCardTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = cardView.findViewById(R$id.tvNoData);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvNoData = (TextView) viewFindViewById2;
        View viewFindViewById3 = cardView.findViewById(R$id.linData);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.linData = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = cardView.findViewById(R$id.tvEvaluate1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvEvaluate1 = (TextView) viewFindViewById4;
        View viewFindViewById5 = cardView.findViewById(R$id.tvEvaluate2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvEvaluate2 = (TextView) viewFindViewById5;
        View viewFindViewById6 = cardView.findViewById(R$id.tvChartBottom1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvChartBottom1 = (TextView) viewFindViewById6;
        View viewFindViewById7 = cardView.findViewById(R$id.rlChartTop);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.rlChartTop = (RelativeLayout) viewFindViewById7;
        View viewFindViewById8 = cardView.findViewById(R$id.llChartBottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.llChartBottom = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = cardView.findViewById(R$id.flChartTendency);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.flChartTendency = (FrameLayout) viewFindViewById9;
        View viewFindViewById10 = cardView.findViewById(R$id.loadingTendencyChart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.loadingTendencyChart = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = cardView.findViewById(R$id.chartTendency);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        DisturbCombinedChart disturbCombinedChart = (DisturbCombinedChart) viewFindViewById11;
        this.chart = disturbCombinedChart;
        RelativeLayout relativeLayout = null;
        if (disturbCombinedChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chart");
            disturbCombinedChart = null;
        }
        disturbCombinedChart.setType(this.type);
        if (this.type == Type.FALL_SLEEP) {
            TextView textView = this.tvCardTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCardTitle");
                textView = null;
            }
            textView.setText(R$string.health_sleep_disturb_fall_sleep_and_usage);
            TextView textView2 = this.tvChartBottom1;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChartBottom1");
                textView2 = null;
            }
            textView2.setText(R$string.health_sleep_start_suggest);
            RelativeLayout relativeLayout2 = this.rlChartTop;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlChartTop");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(0);
        } else {
            TextView textView3 = this.tvCardTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCardTitle");
                textView3 = null;
            }
            textView3.setText(R$string.health_sleep_disturb_sleep_duration_and_usage);
            TextView textView4 = this.tvChartBottom1;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChartBottom1");
                textView4 = null;
            }
            textView4.setText(R$string.health_sleep_time_desc);
            RelativeLayout relativeLayout3 = this.rlChartTop;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlChartTop");
            } else {
                relativeLayout = relativeLayout3;
            }
            relativeLayout.setVisibility(8);
        }
        r();
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.widget.LinearLayout] */
    public final void s(@NotNull DisturbCombinedData combinedData) {
        Intrinsics.checkNotNullParameter(combinedData, "combinedData");
        DisturbCombinedChart disturbCombinedChart = null;
        if (combinedData.isEmpty()) {
            TextView textView = this.tvNoData;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
                textView = null;
            }
            textView.setVisibility(0);
            ?? r8 = this.linData;
            if (r8 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("linData");
            } else {
                disturbCombinedChart = r8;
            }
            disturbCombinedChart.setVisibility(8);
            return;
        }
        TextView textView2 = this.tvNoData;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
            textView2 = null;
        }
        textView2.setVisibility(8);
        LinearLayout linearLayout = this.linData;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linData");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        if (this.type == Type.FALL_SLEEP) {
            RelativeLayout relativeLayout = this.rlChartTop;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlChartTop");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(0);
            TextView textView3 = this.tvEvaluate1;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEvaluate1");
                textView3 = null;
            }
            t(textView3, combinedData.getFallSleepEvaluate1());
            TextView textView4 = this.tvEvaluate2;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEvaluate2");
                textView4 = null;
            }
            t(textView4, combinedData.getFallSleepEvaluate2());
        } else {
            RelativeLayout relativeLayout2 = this.rlChartTop;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlChartTop");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(8);
            TextView textView5 = this.tvEvaluate1;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEvaluate1");
                textView5 = null;
            }
            t(textView5, combinedData.getSleepDurationEvaluate1());
            TextView textView6 = this.tvEvaluate2;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvEvaluate2");
                textView6 = null;
            }
            t(textView6, combinedData.getSleepDurationEvaluate2());
        }
        DisturbCombinedData disturbCombinedData = new DisturbCombinedData(combinedData.getBarDataSet(), combinedData.getLineDataSets());
        disturbCombinedData.setEmpty(combinedData.isEmpty());
        disturbCombinedData.setFallSleepMin(combinedData.getFallSleepMin());
        disturbCombinedData.setFallSleepMax(combinedData.getFallSleepMax());
        disturbCombinedData.setFallSleepEvaluate1(combinedData.getFallSleepEvaluate1());
        disturbCombinedData.setFallSleepEvaluate2(combinedData.getFallSleepEvaluate2());
        disturbCombinedData.setSleepDurationEvaluate1(combinedData.getSleepDurationEvaluate1());
        disturbCombinedData.setSleepDurationEvaluate2(combinedData.getSleepDurationEvaluate2());
        DisturbCombinedChart disturbCombinedChart2 = this.chart;
        if (disturbCombinedChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chart");
        } else {
            disturbCombinedChart = disturbCombinedChart2;
        }
        disturbCombinedChart.setDisturbCombinedData(disturbCombinedData);
    }

    public final void t(TextView textView, String s) {
        if (TextUtils.isEmpty(s)) {
            textView.setVisibility(8);
        } else {
            textView.setText(s);
            textView.setVisibility(0);
        }
    }
}
