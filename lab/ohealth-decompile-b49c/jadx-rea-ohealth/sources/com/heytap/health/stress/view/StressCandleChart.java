package com.heytap.health.stress.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointD;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.stress.R$array;
import com.heytap.health.stress.bean.StressCandleEntry;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.qll;
import com.oplus.aiunit.vision.rnl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class StressCandleChart extends HeartRateBarChart {
    public List<eil> i;

    public StressCandleChart(Context context) {
        super(context);
        this.i = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.github.mikephil.charting.interfaces.datasets.IDataSet] */
    @Override // com.heytap.health.core.widget.charts.HealthCandleStickChart, com.heytap.health.core.widget.charts.ControllableOffsetCandleChart, com.github.mikephil.charting.charts.Chart
    public void drawMarkers(Canvas canvas) {
        if (this.mMarker == null || !isDrawMarkersEnabled() || !valuesToHighlight()) {
            return;
        }
        int i = 0;
        while (true) {
            Highlight[] highlightArr = this.mIndicesToHighlight;
            if (i >= highlightArr.length) {
                return;
            }
            Highlight highlight = highlightArr[i];
            ?? dataSetByIndex = ((CandleData) this.mData).getDataSetByIndex(highlight.getDataSetIndex());
            Entry entryForHighlight = ((CandleData) this.mData).getEntryForHighlight(this.mIndicesToHighlight[i]);
            int entryIndex = dataSetByIndex.getEntryIndex(entryForHighlight);
            if (entryForHighlight != null && entryIndex <= dataSetByIndex.getEntryCount() * this.mAnimator.getPhaseX()) {
                float[] markerPosition = getMarkerPosition(highlight);
                if (this.mViewPortHandler.isInBounds(markerPosition[0], markerPosition[1])) {
                    this.mMarker.refreshContent(entryForHighlight, highlight);
                    if (entryForHighlight instanceof CandleEntry) {
                        CandleEntry candleEntry = (CandleEntry) entryForHighlight;
                        MPPointD pixelForValues = getTransformer(dataSetByIndex.getAxisDependency()).getPixelForValues(candleEntry.getX(), candleEntry.getHigh());
                        if (this.mAnimator instanceof CustomChartAnimator) {
                            doAnimateMarker(canvas, (float) pixelForValues.x, (float) pixelForValues.y);
                        } else {
                            this.mMarker.draw(canvas, (float) pixelForValues.x, (float) pixelForValues.y);
                        }
                    } else if (this.mAnimator instanceof CustomChartAnimator) {
                        doAnimateMarker(canvas, markerPosition[0], markerPosition[1]);
                    } else {
                        this.mMarker.draw(canvas, markerPosition[0], markerPosition[1]);
                    }
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void k(List list, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            eil eilVar = (eil) list.get(i);
            float fMin = Math.min(eilVar.getMinimum(), eilVar.getMaximum());
            float fMax = Math.max(eilVar.getMinimum(), eilVar.getMaximum());
            int iA = eilVar.a();
            if (getStyle() == HeartRateBarChart.Style.YEAR) {
                arrayList.add(new StressCandleEntry(iA, i, fMin, fMax, eilVar));
            } else {
                arrayList.add(new StressCandleEntry(iA, (float) (this.xAxisTimeUnit.timeStampToUnitDouble(eilVar.getTimestamp()) - this.xStart), fMin, fMax, eilVar));
            }
        }
        addVar.onNext(arrayList);
        addVar.onComplete();
    }

    public final /* synthetic */ void l(int[] iArr, List list) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(Integer.valueOf(iArr[qll.b(((StressCandleEntry) list.get(i)).getAvgStress())]));
        }
        setColorEntryList(new ArrayList(list), arrayList);
        getObservableChartData().setValue(Boolean.TRUE);
    }

    public final /* synthetic */ void m(Throwable th) throws Throwable {
        rnl.c("StressCandleChart", "setHeartRateData, failed, " + th.toString());
        setEntryList(Collections.EMPTY_LIST);
    }

    public void reset() {
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            ((CustomChartAnimator) chartAnimator).resetChartYAxisToZeroState();
        }
    }

    public void setStressCandleData(List<eil> list) throws Resources.NotFoundException {
        this.i.clear();
        this.i.addAll(list);
        setStressData(this.i);
        this.mAnimator.setPhaseY(0.0f);
    }

    @SuppressLint({"CheckResult"})
    public void setStressData(final List<eil> list) throws Resources.NotFoundException {
        if (list == null || list.isEmpty()) {
            clear();
        } else {
            final int[] intArray = jf8.a().getResources().getIntArray(R$array.health_stress_color_array);
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bil
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.k(list, addVar);
                }
            }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.cil
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.l(intArray, (List) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.dil
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.m((Throwable) obj);
                }
            });
        }
    }

    public StressCandleChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new ArrayList();
    }

    public StressCandleChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new ArrayList();
    }
}
