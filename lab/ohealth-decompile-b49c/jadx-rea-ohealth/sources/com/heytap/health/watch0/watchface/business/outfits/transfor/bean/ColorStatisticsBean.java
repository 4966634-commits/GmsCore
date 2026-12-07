package com.heytap.health.watch0.watchface.business.outfits.transfor.bean;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class ColorStatisticsBean {
    private String mColor;
    private int mCount;

    public ColorStatisticsBean(String str, int i) {
        this.mColor = str;
        this.mCount = i;
    }

    public String getColor() {
        return this.mColor;
    }

    public int getCount() {
        return this.mCount;
    }

    public void setColor(String str) {
        this.mColor = str;
    }

    public void setCount(int i) {
        this.mCount = i;
    }

    public String toString() {
        return "ColorStatisticsBean{mColor='" + this.mColor + "', mCount=" + this.mCount + AbstractJsonLexerKt.END_OBJ;
    }
}
