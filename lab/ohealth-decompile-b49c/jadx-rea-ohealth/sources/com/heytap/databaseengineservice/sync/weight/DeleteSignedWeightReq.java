package com.heytap.databaseengineservice.sync.weight;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Keep
/* loaded from: classes8.dex */
public class DeleteSignedWeightReq {

    @SerializedName("userTagId")
    private String userTagId;

    @SerializedName("weightId")
    private String weightId;

    @SerializedName("weightIdList")
    private List<String> weightIdList;

    public DeleteSignedWeightReq(List<String> list) {
        this.weightIdList = list;
    }

    public DeleteSignedWeightReq(String str) {
        this.weightId = str;
    }

    public DeleteSignedWeightReq(String str, List<String> list) {
        this.userTagId = str;
        this.weightIdList = list;
    }

    public DeleteSignedWeightReq(String str, String str2) {
        this.userTagId = str;
        this.weightId = str2;
    }
}
