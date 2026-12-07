package com.heytap.health.wallet.bean;

import com.heytap.health.wallet.model.response.PayCardInfo;
import java.io.Serializable;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class CardPackageRspVo implements Serializable {
    private static final long serialVersionUID = -5428155796242290716L;
    private String cardType;
    private String name;
    List<PayCardInfo> payCardInfos;
    private String subName;

    public boolean equals(Object obj) {
        if (toString().equals(obj.toString())) {
            return true;
        }
        return super.equals(obj);
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getName() {
        return this.name;
    }

    public List<PayCardInfo> getPayCardInfos() {
        return this.payCardInfos;
    }

    public String getSubName() {
        return this.subName;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPayCardInfos(List<PayCardInfo> list) {
        this.payCardInfos = list;
    }

    public void setSubName(String str) {
        this.subName = str;
    }

    public String toString() {
        return "CardPackageRspVo{name='" + this.name + "', subName='" + this.subName + "', cardType='" + this.cardType + "', payCardInfos=" + this.payCardInfos + AbstractJsonLexerKt.END_OBJ;
    }
}
