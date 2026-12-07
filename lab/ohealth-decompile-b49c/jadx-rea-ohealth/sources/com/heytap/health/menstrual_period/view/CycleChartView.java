package com.heytap.health.menstrual_period.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.view.CycleChartView;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.y45;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u001eR.\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\r¨\u0006&"}, d2 = {"Lcom/heytap/health/menstrual_period/view/CycleChartView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/oplus/aiunit/vision/xh4;", "cycle", "", "g", "(Lcom/oplus/aiunit/vision/xh4;)V", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/LinearLayout;", "realView", "Landroid/widget/TextView;", "j", "Lkotlin/Lazy;", "getCycleText", "()Landroid/widget/TextView;", "cycleText", "k", "getCycleDesc", "cycleDesc", "Lcom/heytap/health/menstrual_period/view/CycleCandleChart;", CmcdData.STREAM_TYPE_LIVE, "getCycleCandleChart", "()Lcom/heytap/health/menstrual_period/view/CycleCandleChart;", "cycleCandleChart", "value", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/xh4;", "getCycle", "()Lcom/oplus/aiunit/vision/xh4;", "setCycle", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleChartView extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout realView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleText;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDesc;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleCandleChart;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Cycle cycle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleChartView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.menstrual_all_cycle_chart_view, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.realView = (LinearLayout) viewInflate;
        this.cycleText = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aj4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleChartView.f(this.i);
            }
        });
        this.cycleDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bj4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleChartView.e(this.i);
            }
        });
        this.cycleCandleChart = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cj4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleChartView.d(this.i);
            }
        });
    }

    public static final CycleCandleChart d(CycleChartView cycleChartView) {
        return (CycleCandleChart) cycleChartView.realView.findViewById(R$id.cycle_candle_chart);
    }

    public static final TextView e(CycleChartView cycleChartView) {
        return (TextView) cycleChartView.realView.findViewById(R$id.cycle_desc);
    }

    public static final TextView f(CycleChartView cycleChartView) {
        return (TextView) cycleChartView.realView.findViewById(R$id.cycle_from_to_date);
    }

    private final CycleCandleChart getCycleCandleChart() {
        Object value = this.cycleCandleChart.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CycleCandleChart) value;
    }

    private final TextView getCycleDesc() {
        Object value = this.cycleDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getCycleText() {
        Object value = this.cycleText.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void g(@Nullable Cycle cycle) {
        if (cycle == null) {
            Toast.makeText(getContext(), "周期数据错误", 0).show();
            setVisibility(8);
            return;
        }
        getCycleText().setText(y45.G(cycle.getStartDate()) + y45.G(cycle.getEndDate()));
        getCycleDesc().setText("持续6天");
        getCycleCandleChart().setCycleCandleData(cycle);
    }

    @Nullable
    public final Cycle getCycle() {
        return this.cycle;
    }

    public final void setCycle(@Nullable Cycle cycle) {
        this.cycle = cycle;
        g(cycle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleChartView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.menstrual_all_cycle_chart_view, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.realView = (LinearLayout) viewInflate;
        this.cycleText = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aj4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleChartView.f(this.i);
            }
        });
        this.cycleDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bj4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleChartView.e(this.i);
            }
        });
        this.cycleCandleChart = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cj4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleChartView.d(this.i);
            }
        });
    }
}
