package com.heytap.health.watch0.watchface.business.main.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceFindResponse {

    @SerializedName("dialDetailList")
    private List<WatchFaceGroupBean> mDialDetailList;

    @SerializedName("totalNum")
    private int mTotalNum;

    public List<WatchFaceGroupBean> getDialDetailList() {
        return this.mDialDetailList;
    }

    public int getTotalNum() {
        return this.mTotalNum;
    }

    public void setDialDetailList(List<WatchFaceGroupBean> list) {
        this.mDialDetailList = list;
    }

    public void setTotalNum(int i) {
        this.mTotalNum = i;
    }
}
