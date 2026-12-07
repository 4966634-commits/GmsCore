package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.data.Entry;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class HealthRect extends Entry {
    private float x1;
    private float y1;

    public HealthRect(float f, float f2, float f3, float f4, Object obj) {
        super(f, f2, obj);
        this.x1 = f3;
        this.y1 = f4;
    }

    public float getX1() {
        return this.x1;
    }

    public float getY1() {
        return this.y1;
    }

    public void setX1(float f) {
        this.x1 = f;
    }

    public void setY1(float f) {
        this.y1 = f;
    }

    @Override // com.github.mikephil.charting.data.Entry
    public String toString() {
        return "HealthRect{x=" + getX() + "y=" + getY() + "x1=" + this.x1 + "y1=" + this.y1 + AbstractJsonLexerKt.END_OBJ;
    }
}
