package com.heytap.health.home.homecard;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class CardUploadBean {
    private String cardCode;
    private int sort;

    public CardUploadBean(String str, int i) {
        this.cardCode = str;
        this.sort = i;
    }

    public String getCardCode() {
        return this.cardCode;
    }

    public int getSort() {
        return this.sort;
    }

    public void setCardCode(String str) {
        this.cardCode = str;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public String toString() {
        return "CardUploadBean{cardCode='" + this.cardCode + "', sort=" + this.sort + AbstractJsonLexerKt.END_OBJ;
    }
}
