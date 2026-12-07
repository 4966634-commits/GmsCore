package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.AppUsageDetail;
import com.heytap.databaseengineservice.sync.responsebean.DisturbSleepStatRsp;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import java.util.List;

/* loaded from: classes8.dex */
public interface kf6 {
    @x1e("v1/c2s/health/syncAppUsageDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 Object obj);

    @x1e("v1/c2s/health/pullAppUsageStatPageList")
    ocd<DBBaseResponse<DisturbSleepStatRsp>> b(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v1/c2s/health/queryAppUsageDetailList")
    ocd<DBBaseResponse<List<AppUsageDetail>>> c(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v1/c2s/health/syncAppUsageStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> e(@gy1 Object obj);
}
