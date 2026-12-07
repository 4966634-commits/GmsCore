package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.operation.weekreport.reportlist.UpdateStatusBean;
import com.heytap.health.operation.weekreport.reportlist.WeeklyDetailBean;
import com.heytap.health.operation.weekreport.reportlist.WeeklyListBean;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public interface bhp {
    @x1e("v1/c2s/sport/week/queryWeekDetail")
    ocd<BaseResponse<WeeklyDetailBean>> a(@gy1 HashMap map);

    @x1e("v1/c2s/sport/week/queryWeekList")
    ocd<BaseResponse<List<WeeklyListBean>>> b(@gy1 HashMap map);

    @x1e("v1/c2s/sport/week/updateState")
    ocd<BaseResponse<UpdateStatusBean>> c(@gy1 HashMap map);
}
