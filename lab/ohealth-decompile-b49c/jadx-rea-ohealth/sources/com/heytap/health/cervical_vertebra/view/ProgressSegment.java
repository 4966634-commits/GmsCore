package com.heytap.health.cervical_vertebra.view;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public class ProgressSegment {
    private int color;
    private String endText;
    private float endValue;
    private float endValueXPoint;
    private float maxRangeValue;
    private float minRangeValue;
    private int rangeBgColor;
    private int shadeViewColor;
    private String startText;
    private float startValue;
    private float startValueXPoint;

    public ProgressSegment(float f, float f2, int i, String str, String str2) {
        this.startValue = f;
        this.endValue = f2;
        this.color = i;
        this.startText = str;
        this.endText = str2;
    }

    public int getColor() {
        return this.color;
    }

    public String getEndText() {
        return this.endText;
    }

    public float getEndValue() {
        return this.endValue;
    }

    public float getEndValueXPoint() {
        return this.endValueXPoint;
    }

    public float getMaxRangeValue() {
        return this.maxRangeValue;
    }

    public float getMinRangeValue() {
        return this.minRangeValue;
    }

    public int getRangeBgColor() {
        return this.rangeBgColor;
    }

    public int getShadeViewColor() {
        return this.shadeViewColor;
    }

    public String getStartText() {
        return this.startText;
    }

    public float getStartValue() {
        return this.startValue;
    }

    public float getStartValueXPoint() {
        return this.startValueXPoint;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setEndText(String str) {
        this.endText = str;
    }

    public void setEndValue(float f) {
        this.endValue = f;
    }

    public void setEndValueXPoint(float f) {
        this.endValueXPoint = f;
    }

    public void setMaxRangeValue(float f) {
        this.maxRangeValue = f;
    }

    public void setMinRangeValue(float f) {
        this.minRangeValue = f;
    }

    public void setRangeBgColor(int i) {
        this.rangeBgColor = i;
    }

    public void setShadeViewColor(int i) {
        this.shadeViewColor = i;
    }

    public void setStartText(String str) {
        this.startText = str;
    }

    public void setStartValue(float f) {
        this.startValue = f;
    }

    public void setStartValueXPoint(float f) {
        this.startValueXPoint = f;
    }

    public ProgressSegment(float f, float f2, int i, int i2, int i3, String str, String str2) {
        this.startValue = f;
        this.endValue = f2;
        this.color = i;
        this.startText = str;
        this.endText = str2;
        this.rangeBgColor = i2;
        this.shadeViewColor = i3;
    }
}
