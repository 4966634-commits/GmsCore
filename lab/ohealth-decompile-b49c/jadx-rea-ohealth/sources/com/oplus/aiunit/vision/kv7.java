package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullFitCourseRspBean;
import com.heytap.databaseengineservice.sync.responsebean.PullFitPlanRspBean;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullThirdPartFitCourseRspBean;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBody;

/* loaded from: classes8.dex */
public interface kv7 {
    @x1e("v2/c2s/training/data/queryVersionData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<PullFitCourseRspBean>>> a(@gy1 Object obj);

    @x1e("v2/c2s/new/training/data/queryCourseStatVersionList")
    ocd<DBBaseResponse<VersionListRspBody>> b(@gy1 Object obj);

    @x1e("v2/c2s/training/data/queryVersionData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<PullFitPlanRspBean>>> c(@gy1 Object obj);

    @x1e("v2/c2s/training/data/queryVersionList")
    ocd<DBBaseResponse<VersionListRspBody>> d(@gy1 Object obj);

    @x1e("v2/c2s/new/training/data/syncCourseStatisticData")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> e(@gy1 Object obj);

    @x1e("v2/c2s/training/data/queryVersionList")
    ocd<DBBaseResponse<VersionListRspBody>> f(@gy1 Object obj);

    @x1e("v2/c2s/training/data/syncPlanStatisticData")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> g(@gy1 Object obj);

    @x1e("v2/c2s/training/data/syncCourseStatisticData")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> h(@gy1 Object obj);

    @x1e("v2/c2s/new/training/data/queryCourseStatVersionData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<PullThirdPartFitCourseRspBean>>> i(@gy1 Object obj);
}
