package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import androidx.annotation.Nullable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.CandleDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ICandleDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineScatterCandleRadarDataSet;
import com.github.mikephil.charting.renderer.CandleStickChartRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.LineCandleCombinedChart;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public class BaseCandleStickChartRenderer extends CandleStickChartRenderer {
    private boolean drawHighlightedCenterY;
    protected boolean needChangeMonthBar;
    protected int notWholeMonthBarColor;

    public BaseCandleStickChartRenderer(CandleDataProvider candleDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(candleDataProvider, chartAnimator, viewPortHandler);
        this.drawHighlightedCenterY = true;
        this.notWholeMonthBarColor = -7829368;
        this.needChangeMonthBar = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.CandleStickChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        CandleData candleData = this.mChart.getCandleData();
        float fMin = Math.min(this.mAnimator.getPhaseY(), 1.0f);
        for (Highlight highlight : highlightArr) {
            ILineScatterCandleRadarDataSet iLineScatterCandleRadarDataSet = (ICandleDataSet) candleData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iLineScatterCandleRadarDataSet != null && iLineScatterCandleRadarDataSet.isHighlightEnabled()) {
                CandleEntry candleEntry = (CandleEntry) iLineScatterCandleRadarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(candleEntry, iLineScatterCandleRadarDataSet)) {
                    float low = candleEntry.getLow() * fMin;
                    float high = candleEntry.getHigh() * fMin;
                    float f = (low + high) / 2.0f;
                    if (this.drawHighlightedCenterY) {
                        MPPointD pixelForValues = this.mChart.getTransformer(iLineScatterCandleRadarDataSet.getAxisDependency()).getPixelForValues(candleEntry.getX(), f);
                        highlight.setDraw((float) pixelForValues.x, (float) pixelForValues.y);
                        drawHighlightLines(canvas, (float) pixelForValues.x, (float) pixelForValues.y, iLineScatterCandleRadarDataSet);
                    } else {
                        MPPointD pixelForValues2 = this.mChart.getTransformer(iLineScatterCandleRadarDataSet.getAxisDependency()).getPixelForValues(candleEntry.getX(), high);
                        float fMin2 = (float) Math.min(pixelForValues2.y, this.mChart.getTransformer(iLineScatterCandleRadarDataSet.getAxisDependency()).getPixelForValues(candleEntry.getX(), low).y);
                        highlight.setDraw((float) pixelForValues2.x, fMin2);
                        drawHighlightLines(canvas, (float) pixelForValues2.x, fMin2, iLineScatterCandleRadarDataSet);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public LocalDate getCurDrawCandleTime(ICandleDataSet iCandleDataSet, int i) {
        if (iCandleDataSet.getEntryForIndex(i) instanceof HeartRateCandleEntry) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedCandleEntry) ((CandleEntry) iCandleDataSet.getEntryForIndex(i)).getData()).getTimestamp()), ZoneId.systemDefault()).toLocalDate();
        }
        return null;
    }

    @Nullable
    public LocalDateTime getLowestVisibleDate() {
        CandleDataProvider candleDataProvider = this.mChart;
        if (candleDataProvider instanceof LineCandleCombinedChart) {
            return ((LineCandleCombinedChart) candleDataProvider).getLowestVisiableDate();
        }
        return null;
    }

    public void setDrawHighlightedCenterY(boolean z) {
        this.drawHighlightedCenterY = z;
    }

    public void setNeedChangeMonthBar(boolean z) {
        this.needChangeMonthBar = z;
    }

    public void setRoundBarColor(ICandleDataSet iCandleDataSet, int i) {
        if (!this.needChangeMonthBar || getLowestVisibleDate() == null) {
            return;
        }
        LocalDate localDate = getLowestVisibleDate().toLocalDate();
        LocalDate curDrawCandleTime = getCurDrawCandleTime(iCandleDataSet, i);
        if (localDate == null || curDrawCandleTime == null || localDate.getDayOfMonth() != 1 || curDrawCandleTime.getMonthValue() == localDate.getMonthValue()) {
            return;
        }
        this.mRenderPaint.setColor(this.notWholeMonthBarColor);
    }
}
