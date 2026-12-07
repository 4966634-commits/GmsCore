package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B;\u0012 \u0010\u0006\u001a\u001c\u0012\u0016\b\u0001\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/mpk;", "Lcom/heytap/health/core/widget/charts/listener/HealthBarLineChartTouchListener;", "Lcom/github/mikephil/charting/charts/BarLineChartBase;", "Lcom/github/mikephil/charting/data/BarLineScatterCandleBubbleData;", "Lcom/github/mikephil/charting/interfaces/datasets/IBarLineScatterCandleBubbleDataSet;", "Lcom/github/mikephil/charting/data/Entry;", "chart", "Landroid/graphics/Matrix;", "touchMatrix", "", "dragTriggerDistance", "<init>", "(Lcom/github/mikephil/charting/charts/BarLineChartBase;Landroid/graphics/Matrix;F)V", "Landroid/view/MotionEvent;", "e", "", "performHighlightDrag", "(Landroid/view/MotionEvent;)V", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "performHighlight", "(Lcom/github/mikephil/charting/highlight/Highlight;Landroid/view/MotionEvent;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class mpk extends HealthBarLineChartTouchListener {
    public mpk(@Nullable BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, @Nullable Matrix matrix, float f) {
        super(barLineChartBase, matrix, f);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener, com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(@Nullable Highlight h, @Nullable MotionEvent e) {
        if (h == null || h.getY() <= 0.0f) {
            ((BarLineChartBase) this.mChart).highlightValue((Highlight) null, true);
            this.mLastHighlighted = null;
            return;
        }
        super.performHighlight(h, e);
        if (((BarLineChartBase) this.mChart).getAnimator() instanceof CustomChartAnimator) {
            ChartAnimator animator = ((BarLineChartBase) this.mChart).getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
            ((CustomChartAnimator) animator).animateMarker(false);
        }
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener
    public void performHighlightDrag(@NotNull MotionEvent e) {
        Highlight highlightByTouchPoint;
        Intrinsics.checkNotNullParameter(e, "e");
        T t = this.mChart;
        if (t == 0) {
            return;
        }
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) t).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartLongPressed(e);
        }
        if ((((BarLineChartBase) this.mChart).isHighlightPerTapEnabled() || ((BarLineChartBase) this.mChart).isHighlightPerDragEnabled()) && (highlightByTouchPoint = ((BarLineChartBase) this.mChart).getHighlightByTouchPoint(e.getX(), e.getY())) != null && !highlightByTouchPoint.equalTo(this.mLastHighlighted) && highlightByTouchPoint.getY() > 0.0f) {
            this.mLastHighlighted = highlightByTouchPoint;
            ((BarLineChartBase) this.mChart).highlightValue(highlightByTouchPoint, true);
            if (this.mTouchMode == 10) {
                vibrate();
            }
        }
    }
}
