package com.heytap.health.watch.watchface.business.outfits.transfor.bean;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class ColorStatisticsBean {
    private String mColor;
    private int mColumn;
    private int mCount;
    private int mRow;

    public ColorStatisticsBean(String str, int i, int i2, int i3) {
        this.mColor = str;
        this.mCount = i;
        this.mRow = i2;
        this.mColumn = i3;
    }

    public String getColor() {
        return this.mColor;
    }

    public int getColumn() {
        return this.mColumn;
    }

    public int getCount() {
        return this.mCount;
    }

    public int getRow() {
        return this.mRow;
    }

    public void setColor(String str) {
        this.mColor = str;
    }

    public void setColumn(int i) {
        this.mColumn = i;
    }

    public void setCount(int i) {
        this.mCount = i;
    }

    public void setRow(int i) {
        this.mRow = i;
    }

    public String toString() {
        return "{mColor='" + this.mColor + "', mCount=" + this.mCount + ", mRow=" + this.mRow + ", mColumn=" + this.mColumn + AbstractJsonLexerKt.END_OBJ;
    }

    public ColorStatisticsBean(String str, int i) {
        this.mColor = str;
        this.mCount = i;
    }
}
