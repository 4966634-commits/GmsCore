package com.heytap.health.core.widget.charts.animator;

import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.oplus.aiunit.vision.f2b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public class WaveAnimatorHelper {
    private static final boolean LOG_ENABLE = false;
    private static final String TAG = "WaveAnimatorHelper";
    private static final int XBOUND_MAX_KEY = -2;
    private static final int XBOUND_MIN_KEY = -1;
    private IDataSet dataSet;
    private HashMap<Integer, Float> barPhases = new LinkedHashMap();
    private float startOffset = 0.0f;
    private int barTurn = 0;
    private int visibleCount = 0;
    private float totalPhase = 0.0f;
    private float criticalPhase = 0.1f;
    private boolean filterInvalidValue = true;
    private float invalidLowerLimit = 0.0f;

    private void animateLog(String str) {
    }

    private int findBarTurn() {
        for (Integer num : this.barPhases.keySet()) {
            if (num.intValue() > this.barTurn) {
                return num.intValue();
            }
        }
        return this.barTurn + 1;
    }

    private void fixBarTurn(float f) {
        f2b.g(TAG, "fixBarTurn");
        int iRound = Math.round(f / this.criticalPhase);
        animateLog("changeRange is so big, pastBarTurn:" + iRound);
        while (iRound >= 0) {
            this.barTurn = getValidIndex(this.dataSet, findBarTurn());
            iRound--;
        }
    }

    private int getValidIndex(IDataSet iDataSet, int i) {
        return Math.min(iDataSet.getEntryCount() - 1, Math.max(0, i));
    }

    private boolean hasBoundChange(int i, int i2) {
        Float f = this.barPhases.get(-1);
        Float f2 = this.barPhases.get(-2);
        if (f2 == null || f == null) {
            initBarPhasesBounds(i, i2);
            return true;
        }
        if (((int) f.floatValue()) == i && ((int) f2.floatValue()) == i2) {
            initBarPhases(i, i2, false);
            return false;
        }
        initBarPhasesBounds(i, i2);
        return true;
    }

    private void initBarPhases(int i, int i2, boolean z) {
        animateLog("initBarPhases");
        Iterator<Integer> it = this.barPhases.keySet().iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() != -1 && next.intValue() != -2 && (next.intValue() < i || next.intValue() > i2)) {
                it.remove();
            }
        }
        for (int i3 = i; i3 <= i2; i3++) {
            if ((!this.filterInvalidValue || isValidData(this.dataSet, i3) || i3 == i || i3 == i2) && (this.barPhases.get(Integer.valueOf(i3)) == null || this.barPhases.get(Integer.valueOf(i3)).floatValue() > Float.MAX_VALUE || this.barPhases.get(Integer.valueOf(i3)).floatValue() < Float.MIN_VALUE || z)) {
                this.barPhases.put(Integer.valueOf(i3), Float.valueOf(this.startOffset));
            }
        }
    }

    private void initBarPhasesBounds(int i, int i2) {
        animateLog("initBarPhasesBounds init barTurn");
        this.barPhases.clear();
        this.barPhases.put(-2, Float.valueOf(i2));
        this.barPhases.put(-1, Float.valueOf(i));
        this.barTurn = i;
        initBarPhases(i, i2, false);
    }

    private boolean isValidData(IDataSet iDataSet, int i) {
        return i >= 0 && i < iDataSet.getEntryCount() && iDataSet.getEntryForIndex(i).getY() > this.invalidLowerLimit;
    }

    public float getBarPhaseY(ChartAnimator chartAnimator, int i) {
        return Math.min(1.0f, Math.max(0.0f, this.barPhases.get(Integer.valueOf(i)) == null ? this.filterInvalidValue ? 0.0f : chartAnimator.getPhaseY() : this.barPhases.get(Integer.valueOf(i)).floatValue()));
    }

    public float getRelativePhaseY(ChartAnimator chartAnimator) {
        return chartAnimator.getPhaseY() / this.totalPhase;
    }

    public void setBarPhases(IDataSet iDataSet, ChartAnimator chartAnimator, int i, int i2) {
        this.dataSet = iDataSet;
        animateLog("setBarPhases visibleCount:" + this.visibleCount + ",totalPhase:" + this.totalPhase + ",criticalPhase:" + this.criticalPhase);
        int i3 = this.barTurn;
        if (i3 == 0 || i3 < i || i3 > i2) {
            f2b.c(TAG, "setBarPhases barTurn not in right range:" + this.barTurn);
            this.barTurn = i;
        }
        animateLog("setBarPhases XBounds min:" + i + ",max:" + i2 + ",barTurn:" + this.barTurn);
        float phaseY = chartAnimator.getPhaseY();
        if (!hasBoundChange(i, i2)) {
            Float f = this.barPhases.get(Integer.valueOf(i));
            if (f == null) {
                animateLog("setBarPhases error,get min key null");
                return;
            }
            float fFloatValue = phaseY - f.floatValue();
            animateLog("setBarPhases phaseY:" + phaseY + ",minValue:" + f + ",changeRange:" + fFloatValue + ",barTurn:" + this.barTurn);
            if (fFloatValue < 0.0f) {
                f2b.o(TAG, "setBarPhases changeRange < 0, initBarPhases");
                initBarPhasesBounds(i, i2);
                return;
            }
            if (fFloatValue == 0.0f) {
                return;
            }
            Float fValueOf = this.barPhases.get(Integer.valueOf(this.barTurn));
            if (fValueOf == null) {
                fValueOf = Float.valueOf(this.startOffset);
            }
            if (fValueOf.floatValue() + fFloatValue > this.startOffset + this.criticalPhase) {
                this.barTurn = getValidIndex(iDataSet, findBarTurn());
                if (fFloatValue > this.criticalPhase + 0.05f) {
                    fixBarTurn(fFloatValue);
                }
                this.barTurn = Math.max(Math.min(this.barTurn, i2), i);
                animateLog("setBarPhases minValue:" + f + ",bigger than increment, add barTurn:" + this.barTurn);
            }
            animateLog("setBarPhases final changeRange:" + fFloatValue);
            while (i <= this.barTurn) {
                Float f2 = this.barPhases.get(Integer.valueOf(i));
                if (f2 != null) {
                    this.barPhases.put(Integer.valueOf(i), Float.valueOf(f2.floatValue() + fFloatValue));
                }
                i++;
            }
            animateLog("setBarPhases final map:" + this.barPhases);
            animateLog("============  setBarPhases end  ==========");
            return;
        }
        this.barPhases.put(Integer.valueOf(i), Float.valueOf(phaseY));
        this.barPhases.put(Integer.valueOf(i2), Float.valueOf(phaseY));
        while (true) {
            i++;
            if (i >= i2) {
                animateLog("setBarPhases init barValues:" + this.barPhases);
                return;
            }
            if (this.filterInvalidValue && isValidData(iDataSet, i)) {
                this.barPhases.put(Integer.valueOf(i), Float.valueOf(phaseY));
            } else if (!this.filterInvalidValue) {
                this.barPhases.put(Integer.valueOf(i), Float.valueOf(phaseY));
            }
        }
    }

    public WaveAnimatorHelper setCriticalPhase(float f) {
        this.criticalPhase = f;
        return this;
    }

    public WaveAnimatorHelper setFilterInvalidValue(boolean z) {
        this.filterInvalidValue = z;
        return this;
    }

    public WaveAnimatorHelper setStartOffset(float f) {
        this.startOffset = f;
        return this;
    }

    public WaveAnimatorHelper setTotalPhase(float f) {
        this.totalPhase = f;
        return this;
    }

    public WaveAnimatorHelper setVisibleCount(int i) {
        this.visibleCount = i;
        return this;
    }
}
