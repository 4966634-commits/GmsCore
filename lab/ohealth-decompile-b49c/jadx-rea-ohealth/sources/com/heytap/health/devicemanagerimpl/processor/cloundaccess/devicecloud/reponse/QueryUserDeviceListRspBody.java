package com.heytap.health.devicemanagerimpl.processor.cloundaccess.devicecloud.reponse;

import androidx.annotation.Keep;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class QueryUserDeviceListRspBody<T> {
    private List<T> resultList;

    public List<T> getResultList() {
        return this.resultList;
    }

    public void setResultList(List<T> list) {
        this.resultList = list;
    }

    public String toString() {
        return "QueryUserDeviceListRspBody{resultList=" + this.resultList + AbstractJsonLexerKt.END_OBJ;
    }
}
