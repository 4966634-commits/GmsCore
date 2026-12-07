package com.heytap.health.core.widget.charts.listener;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.utils.UIUtil;

/* loaded from: classes10.dex */
public class HealthBarLineChartClashTouchListener extends HealthBarLineChartTouchListener {
    private float distance;
    private float downX;

    public HealthBarLineChartClashTouchListener(BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f) {
        this(barLineChartBase, matrix, f, null);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mTouchMode == 10) {
            return super.onTouch(view, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downX = motionEvent.getX();
        } else if (action == 2 && Math.abs(motionEvent.getX() - this.downX) >= this.distance) {
            ((BarLineChartBase) this.mChart).getParent().requestDisallowInterceptTouchEvent(false);
            this.mTouchMode = 0;
        }
        return super.onTouch(view, motionEvent);
    }

    public HealthBarLineChartClashTouchListener(BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, HealthChartInterceptListener healthChartInterceptListener) {
        super(barLineChartBase, matrix, f, healthChartInterceptListener);
        this.distance = UIUtil.dip(barLineChartBase.getContext(), 5.0f);
    }
}
