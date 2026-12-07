package com.heytap.health.band.bean.loaclDial;

import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.band.bean.DialOnlineBean;

/* loaded from: classes8.dex */
public class LocalDialBean extends DialOnlineBean {

    @SerializedName(DBHealthReviewPlan.DESC)
    public String desc;

    @SerializedName("dialName")
    public String dialName;

    @Override // com.heytap.health.band.bean.DialOnlineBean
    public String getName() {
        return this.dialName;
    }

    @Override // com.heytap.health.band.bean.DialOnlineBean
    public String getPreviewImg() {
        return this.previewImg;
    }
}
