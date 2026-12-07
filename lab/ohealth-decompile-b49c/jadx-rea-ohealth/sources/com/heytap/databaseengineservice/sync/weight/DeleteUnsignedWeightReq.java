package com.heytap.databaseengineservice.sync.weight;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Keep
/* loaded from: classes8.dex */
public class DeleteUnsignedWeightReq {

    @SerializedName("weightId")
    private String weightId;

    @SerializedName("weightIdList")
    private List<String> weightIdList;

    public DeleteUnsignedWeightReq(List<String> list) {
        this.weightIdList = list;
    }

    public DeleteUnsignedWeightReq(String str) {
        this.weightId = str;
    }
}
