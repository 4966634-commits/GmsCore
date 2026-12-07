package com.heytap.health.sleep.service.homecard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.SnoreRoundChart;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.service.homecard.SnoreRiskHomeCard;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.zqj;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0005J?\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u001e\u00108\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010:R*\u0010E\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SnoreRiskHomeCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CmcdData.STREAMING_FORMAT_HLS, "()V", Name.LENGTH, "e", "(I)I", "f", "Lcom/oplus/aiunit/vision/zqj;", "snoreWeekBean", "averageLevel", "", "borderStartTime", "borderEndTime", "curDayStartTime", "curDayEndTime", "k", "(Lcom/oplus/aiunit/vision/zqj;IJJJJ)V", "Lcom/heytap/health/core/widget/charts/SnoreRoundChart;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/core/widget/charts/SnoreRoundChart;", "snoreRoundChart", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvTitle", "tvSnoreRiskDesc2", "Landroid/view/View;", CmcdData.STREAM_TYPE_LIVE, "Landroid/view/View;", "ivArrow", "Landroid/widget/FrameLayout;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/FrameLayout;", "cardHeelLayout", "", "", "n", "[Ljava/lang/String;", "snoreLevelNormalStrArray", "o", "snoreLevelLowStrArray", TtmlNode.TAG_P, "snoreLevelMediumStrArray", "q", "snoreLevelHighStrArray", "r", "J", CmcdData.STREAMING_FORMAT_SS, "t", "u", "Lkotlin/Function0;", "v", "Lkotlin/jvm/functions/Function0;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "setOnCardClick", "(Lkotlin/jvm/functions/Function0;)V", "onCardClick", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreRiskHomeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreRiskHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SnoreRiskHomeCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,238:1\n256#2,2:239\n*S KotlinDebug\n*F\n+ 1 SnoreRiskHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SnoreRiskHomeCard\n*L\n154#1:239,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SnoreRiskHomeCard extends ConstraintLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public SnoreRoundChart snoreRoundChart;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc2;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public View ivArrow;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public FrameLayout cardHeelLayout;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelNormalStrArray;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelLowStrArray;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelMediumStrArray;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelHighStrArray;

    /* renamed from: r, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: s, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: t, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: u, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onCardClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreRiskHomeCard(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int e(int length) {
        return (int) (Math.random() * length);
    }

    public static final void g(SnoreRiskHomeCard snoreRiskHomeCard, View view) {
        Function0<Unit> function0 = snoreRiskHomeCard.onCardClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void h() {
        final SnoreRoundChart snoreRoundChart = this.snoreRoundChart;
        if (snoreRoundChart != null) {
            TimeUnit timeUnit = TimeUnit.DAY;
            snoreRoundChart.setXAxisTimeUnit(timeUnit);
            snoreRoundChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gqj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return SnoreRiskHomeCard.i(snoreRoundChart, i, d);
                }
            });
            snoreRoundChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hqj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return SnoreRiskHomeCard.j(snoreRoundChart, i, d);
                }
            });
            snoreRoundChart.setMarker(null);
            snoreRoundChart.setXAxisTimeUnit(timeUnit);
            snoreRoundChart.setXAxisLabelCount(7);
            snoreRoundChart.getXAxis().setGranularity(1.0f);
            snoreRoundChart.getXAxis().setGranularityEnabled(true);
            snoreRoundChart.setForceGranularity(true);
            snoreRoundChart.setShowYAxisStartLine(false);
            snoreRoundChart.getAxisRight().setYOffset(20.0f);
            snoreRoundChart.setVisibleXOffset(1.0f);
            snoreRoundChart.setOnTouchListener((ChartTouchListener) null);
            snoreRoundChart.setUseDefaultLabelPosition(true);
            snoreRoundChart.customOffsetsEnabled(true, false, true, false);
            snoreRoundChart.setOffsets(16.0f, 0.0f, 50.0f, 0.0f);
        }
    }

    public static final String i(SnoreRoundChart snoreRoundChart, int i, double d) {
        long unit = (long) (d * snoreRoundChart.getXAxisTimeUnit().getUnit());
        if (i == 0) {
            return op9.d(unit, "MMMd").toString();
        }
        String string = op9.b(unit, System.currentTimeMillis()) ? snoreRoundChart.getContext().getString(R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String j(SnoreRoundChart snoreRoundChart, int i, double d) {
        return i != 1 ? i != 2 ? i != 3 ? snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_normal) : snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_hight) : snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_medium) : snoreRoundChart.getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_low);
    }

    public final void f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.health_sleep_snore_risk_home_card, (ViewGroup) this, true);
        this.snoreRoundChart = (SnoreRoundChart) findViewById(R$id.snore_round_chart);
        this.tvSnoreRiskDesc2 = (TextView) findViewById(R$id.tv_snore_risk_desc2);
        this.ivArrow = findViewById(R$id.iv_go);
        this.tvTitle = (TextView) findViewById(R$id.tv_title);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.card_hell_layout);
        this.cardHeelLayout = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fqj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SnoreRiskHomeCard.g(this.i, view);
                }
            });
        }
        this.snoreLevelNormalStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_normal_desc);
        this.snoreLevelLowStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_low_desc);
        this.snoreLevelMediumStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_medium_desc);
        this.snoreLevelHighStrArray = context.getResources().getStringArray(R$array.health_sleep_snore_level_high_desc);
        h();
    }

    @Nullable
    public final Function0<Unit> getOnCardClick() {
        return this.onCardClick;
    }

    @SuppressLint({"SetTextI18n"})
    public final void k(@NotNull zqj snoreWeekBean, int averageLevel, long borderStartTime, long borderEndTime, long curDayStartTime, long curDayEndTime) {
        Intrinsics.checkNotNullParameter(snoreWeekBean, "snoreWeekBean");
        View view = this.ivArrow;
        if (view != null) {
            view.setVisibility(0);
        }
        List<SnoreLevelData> listA = snoreWeekBean.a();
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
        this.curDayStartTime = curDayStartTime;
        this.curDayEndTime = curDayEndTime;
        if (snoreWeekBean.getIsEmpty()) {
            TextView textView = this.tvSnoreRiskDesc2;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SnoreRoundChart snoreRoundChart = this.snoreRoundChart;
            if (snoreRoundChart != null) {
                snoreRoundChart.setVisibility(8);
                return;
            }
            return;
        }
        SnoreRoundChart snoreRoundChart2 = this.snoreRoundChart;
        if (snoreRoundChart2 != null) {
            snoreRoundChart2.setVisibility(0);
            snoreRoundChart2.setExtraTopOffset(0.0f);
            snoreRoundChart2.setXAxisMinimum(snoreRoundChart2.getXAxisTimeUnit().timeStampToUnitDouble(listA.get(0).getTimestamp()));
            snoreRoundChart2.setXAxisMaximum(snoreRoundChart2.getXAxisTimeUnit().timeStampToUnitDouble(listA.get(listA.size() - 1).getTimestamp()));
            snoreRoundChart2.setCircleRadius(13.0f);
            snoreRoundChart2.setVisibleXRange(6.0f, 6.0f);
            snoreRoundChart2.setGridLinePos(new float[]{UIUtil.dip(snoreRoundChart2.getContext(), 16.0f), oth.e(snoreRoundChart2.getContext()) - UIUtil.dip(snoreRoundChart2.getContext(), 82.0f)});
            BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
            snoreRoundChart2.setGridLineEndPos(linePosition, 16.0f);
            snoreRoundChart2.setGridLineStartPos(linePosition, 16.0f);
            snoreRoundChart2.setSnoreData(listA);
        }
        if (averageLevel == 0) {
            TextView textView2 = this.tvSnoreRiskDesc2;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (averageLevel == 1) {
            TextView textView3 = this.tvSnoreRiskDesc2;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            String[] strArr = this.snoreLevelLowStrArray;
            if (strArr != null) {
                int iE = e(strArr.length);
                TextView textView4 = this.tvSnoreRiskDesc2;
                if (textView4 != null) {
                    textView4.setText(strArr[iE]);
                    return;
                }
                return;
            }
            return;
        }
        if (averageLevel == 2) {
            TextView textView5 = this.tvTitle;
            if (textView5 != null) {
                textView5.setText(getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_mid));
            }
            TextView textView6 = this.tvSnoreRiskDesc2;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            String[] strArr2 = this.snoreLevelMediumStrArray;
            if (strArr2 != null) {
                int iE2 = e(strArr2.length);
                TextView textView7 = this.tvSnoreRiskDesc2;
                if (textView7 != null) {
                    textView7.setText(strArr2[iE2]);
                    return;
                }
                return;
            }
            return;
        }
        if (averageLevel != 3) {
            TextView textView8 = this.tvSnoreRiskDesc2;
            if (textView8 != null) {
                textView8.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView9 = this.tvTitle;
        if (textView9 != null) {
            textView9.setText(getContext().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_high));
        }
        TextView textView10 = this.tvSnoreRiskDesc2;
        if (textView10 != null) {
            textView10.setVisibility(0);
        }
        String[] strArr3 = this.snoreLevelHighStrArray;
        if (strArr3 != null) {
            int iE3 = e(strArr3.length);
            TextView textView11 = this.tvSnoreRiskDesc2;
            if (textView11 != null) {
                textView11.setText(strArr3[iE3]);
            }
        }
    }

    public final void setOnCardClick(@Nullable Function0<Unit> function0) {
        this.onCardClick = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreRiskHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        f(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreRiskHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        f(context);
    }
}
