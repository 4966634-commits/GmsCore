package com.heytap.health.wallet.bean;

import java.io.Serializable;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class CardPackageListRspVo implements Serializable {
    private static final long serialVersionUID = 338863596231052731L;
    private List<CardPackageRspVo> cardPackageRspVoList;

    public List<CardPackageRspVo> getCardPackageRspVoList() {
        return this.cardPackageRspVoList;
    }

    public void setCardPackageRspVoList(List<CardPackageRspVo> list) {
        this.cardPackageRspVoList = list;
    }

    public String toString() {
        return "CardPackageListRspVo{cardPackageRspVoList=" + this.cardPackageRspVoList + AbstractJsonLexerKt.END_OBJ;
    }
}
