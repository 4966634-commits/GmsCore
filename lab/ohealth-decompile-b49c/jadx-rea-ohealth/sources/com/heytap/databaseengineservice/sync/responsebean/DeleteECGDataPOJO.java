package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class DeleteECGDataPOJO {

    @SerializedName("clientDataIdList")
    private List<String> clientDataIdList;

    public void setClientDataIdList(List<String> list) {
        this.clientDataIdList = list;
    }

    public String toString() {
        return "DeleteECGDataPOJO{clientDataIdList=" + this.clientDataIdList + AbstractJsonLexerKt.END_OBJ;
    }
}
