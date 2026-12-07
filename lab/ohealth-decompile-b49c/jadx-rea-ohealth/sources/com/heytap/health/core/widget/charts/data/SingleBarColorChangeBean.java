package com.heytap.health.core.widget.charts.data;

/* loaded from: classes10.dex */
public class SingleBarColorChangeBean {
    private int color;
    private HealthGradientColor gradientColor;
    private int standardsColor;
    private HealthGradientColor standardsGradientColor;
    private float targetY;

    public SingleBarColorChangeBean(HealthGradientColor healthGradientColor, HealthGradientColor healthGradientColor2) {
        this.gradientColor = healthGradientColor;
        this.standardsGradientColor = healthGradientColor2;
    }

    public int getColor() {
        return this.color;
    }

    public HealthGradientColor getGradientColor() {
        return this.gradientColor;
    }

    public int getStandardsColor() {
        return this.standardsColor;
    }

    public HealthGradientColor getStandardsGradientColor() {
        return this.standardsGradientColor;
    }

    public float getTargetY() {
        return this.targetY;
    }

    public boolean isEnable() {
        if (this.color == 0 || this.standardsColor == 0) {
            return (this.gradientColor == null || this.standardsGradientColor == null) ? false : true;
        }
        return true;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setGradientColor(HealthGradientColor healthGradientColor) {
        this.gradientColor = healthGradientColor;
    }

    public void setStandardsColor(int i) {
        this.standardsColor = i;
    }

    public void setStandardsGradientColor(HealthGradientColor healthGradientColor) {
        this.standardsGradientColor = healthGradientColor;
    }

    public void setTargetY(float f) {
        this.targetY = f;
    }
}
