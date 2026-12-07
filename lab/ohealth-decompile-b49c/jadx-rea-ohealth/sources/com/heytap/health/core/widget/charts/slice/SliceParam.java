package com.heytap.health.core.widget.charts.slice;

/* loaded from: classes10.dex */
public class SliceParam {
    private float currentNumber = 0.0f;
    private float pageNumber = 0.0f;
    private float minOfWholeData = 0.0f;
    private float maxOfWholeData = 0.0f;
    private float minOfHoldingData = 0.0f;
    private float maxOfHoldingData = 0.0f;
    private float fixedSaveNumber = 0.0f;
    private float fixedSaveNumberInQuick = 0.0f;
    private int pageTimes = 5;

    public static class ParamFlag {
        public static final int MAX_OF_HOLDING_DATA = 3;
        public static final int MAX_OF_WHOLE_DATA = 1;
        public static final int MIN_OF_HOLDING_DATA = 2;
        public static final int MIN_OF_WHOLE_DATA = 0;
    }

    public SliceParam(float f, float f2, float f3, float f4) {
        initParam(f, f2, f3, f4);
    }

    private void checkReachBounds() {
        float f = this.minOfHoldingData;
        float f2 = this.minOfWholeData;
        if (f <= f2) {
            this.minOfHoldingData = f2;
        }
        float f3 = this.maxOfHoldingData;
        float f4 = this.maxOfWholeData;
        if (f3 >= f4) {
            this.maxOfHoldingData = f4;
        }
    }

    public boolean checkParamValid(int i) {
        return i == 1 && this.maxOfWholeData != 0.0f;
    }

    public boolean checkValueValid(float f) {
        return f >= this.minOfWholeData && f <= this.maxOfWholeData;
    }

    public float decreaseMaxOfHoldingData() {
        this.maxOfHoldingData -= 1.0f;
        checkReachBounds();
        return this.maxOfHoldingData;
    }

    public float decreaseMinOfHoldingData() {
        this.minOfHoldingData -= 1.0f;
        checkReachBounds();
        return this.minOfHoldingData;
    }

    public float getCurMaxDataRange() {
        return this.maxOfHoldingData - this.currentNumber;
    }

    public float getCurrentNumber() {
        return this.currentNumber;
    }

    public float getFixedSaveNumber() {
        return this.fixedSaveNumber;
    }

    public float getFixedSaveNumberInQuick() {
        return this.fixedSaveNumberInQuick;
    }

    public float getHoldingDataRange() {
        return this.maxOfHoldingData - this.minOfHoldingData;
    }

    public float getMaxOfHoldingData() {
        return this.maxOfHoldingData;
    }

    public float getMaxOfWholeData() {
        return this.maxOfWholeData;
    }

    public float getMinCurDataRange() {
        return this.currentNumber - this.minOfHoldingData;
    }

    public float getMinOfHoldingData() {
        return this.minOfHoldingData;
    }

    public float getMinOfWholeData() {
        return this.minOfWholeData;
    }

    public float getPageNumber() {
        return this.pageNumber;
    }

    public int getPageTimes() {
        return this.pageTimes;
    }

    public float increaseMaxOfHoldingData() {
        this.maxOfHoldingData += 1.0f;
        checkReachBounds();
        return this.maxOfHoldingData;
    }

    public float increaseMinOfHoldingData() {
        this.minOfHoldingData += 1.0f;
        checkReachBounds();
        return this.minOfHoldingData;
    }

    public void initParam(float f, float f2, float f3, float f4) {
        this.minOfWholeData = f;
        this.maxOfWholeData = f2;
        this.minOfHoldingData = f3;
        this.maxOfHoldingData = f4;
    }

    public boolean reachMaximum() {
        return this.maxOfHoldingData >= this.maxOfWholeData;
    }

    public boolean reachMinimum() {
        return this.minOfHoldingData <= this.minOfWholeData;
    }

    public void setCurrentNumber(float f) {
        this.currentNumber = f;
    }

    public void setFixedSaveNumber(float f) {
        this.fixedSaveNumber = f;
    }

    public void setFixedSaveNumberInQuick(float f) {
        this.fixedSaveNumberInQuick = f;
    }

    public void setMaxOfHoldingData(float f) {
        this.maxOfHoldingData = f;
        checkReachBounds();
    }

    public void setMaxOfWholeData(float f) {
        this.maxOfWholeData = f;
    }

    public void setMinOfHoldingData(float f) {
        this.minOfHoldingData = f;
        checkReachBounds();
    }

    public void setMinOfWholeData(float f) {
        this.minOfWholeData = f;
    }

    public void setPageNumber(float f) {
        this.pageNumber = f;
    }

    public void setPageTimes(int i) {
        this.pageTimes = i;
    }

    public boolean toEnd() {
        return toLeftEnd() || toRightEnd();
    }

    public boolean toLeftEnd() {
        return this.minOfHoldingData <= this.minOfWholeData;
    }

    public boolean toRightEnd() {
        return this.maxOfHoldingData >= this.maxOfWholeData;
    }

    public float decreaseMaxOfHoldingData(float f) {
        this.maxOfHoldingData -= f;
        checkReachBounds();
        return this.maxOfHoldingData;
    }

    public float decreaseMinOfHoldingData(float f) {
        this.minOfHoldingData -= f;
        checkReachBounds();
        return this.minOfHoldingData;
    }

    public float increaseMaxOfHoldingData(float f) {
        this.maxOfHoldingData += f;
        checkReachBounds();
        return this.maxOfHoldingData;
    }

    public float increaseMinOfHoldingData(float f) {
        this.minOfHoldingData += f;
        checkReachBounds();
        return this.minOfHoldingData;
    }

    public SliceParam() {
    }
}
