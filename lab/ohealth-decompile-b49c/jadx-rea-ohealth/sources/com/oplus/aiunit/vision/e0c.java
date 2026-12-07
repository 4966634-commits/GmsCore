package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.charts.PieRadarChartBase;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.heytap.health.core.widget.charts.listener.BasePieRadarChartTouchListener;
import com.heytap.health.menstrual_period.view.MenstrualPieChart;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/e0c;", "Lcom/heytap/health/core/widget/charts/listener/BasePieRadarChartTouchListener;", "Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;", "chart", "<init>", "(Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;", "getChart", "()Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualPieTouchListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualPieTouchListener.kt\ncom/heytap/health/menstrual_period/view/MenstrualPieTouchListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
/* loaded from: classes10.dex */
public final class e0c extends BasePieRadarChartTouchListener {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MenstrualPieChart chart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0c(@NotNull MenstrualPieChart chart) {
        super(chart);
        Intrinsics.checkNotNullParameter(chart, "chart");
        this.chart = chart;
    }

    @Override // com.heytap.health.core.widget.charts.listener.BasePieRadarChartTouchListener, com.github.mikephil.charting.listener.PieRadarChartTouchListener, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.mLastGesture = ChartTouchListener.ChartGesture.SINGLE_TAP;
        OnChartGestureListener onChartGestureListener = ((PieRadarChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.onChartSingleTapped(e);
        }
        Highlight highlightByTouchPoint = ((PieRadarChartBase) this.mChart).getHighlightByTouchPoint(e.getX(), e.getY());
        if (highlightByTouchPoint == null) {
            return true;
        }
        this.chart.l((int) highlightByTouchPoint.getX());
        return true;
    }

    @Override // com.heytap.health.core.widget.charts.listener.BasePieRadarChartTouchListener, com.github.mikephil.charting.listener.PieRadarChartTouchListener, android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View v, @Nullable MotionEvent event) {
        if (event == null) {
            return false;
        }
        ((PieRadarChartBase) this.mChart).requestDisallowInterceptTouchEvent(true);
        if (this.mGestureDetector.onTouchEvent(event)) {
            return true;
        }
        float x = event.getX();
        float y = event.getY();
        int action = event.getAction();
        if (action == 0) {
            startAction(event);
            stopDeceleration();
            setGestureStartAngle(x, y);
        } else if (action == 1) {
            if (((PieRadarChartBase) this.mChart).isDragDecelerationEnabled()) {
                stopDeceleration();
            }
            ((PieRadarChartBase) this.mChart).enableScroll();
            this.mTouchMode = 0;
            endAction(event);
        } else if (action == 2) {
            Highlight highlightByTouchPoint = ((PieRadarChartBase) this.mChart).getHighlightByTouchPoint(event.getX(), event.getY());
            f2b.o("MenstrualPieTouchListener", "move high:" + highlightByTouchPoint);
            if (highlightByTouchPoint != null) {
                this.chart.l((int) highlightByTouchPoint.getX());
            }
        }
        return true;
    }
}
