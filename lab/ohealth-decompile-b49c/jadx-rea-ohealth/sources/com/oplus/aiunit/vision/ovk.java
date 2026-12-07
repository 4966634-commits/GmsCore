package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.StepsStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;

/* loaded from: classes8.dex */
public interface ovk {
    @x1e("v2/c2s/sport/steps/queryStepsStatVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/sport/steps/queryStepsDetailData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<DBSportDataDetail>>> b(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/sport/steps/queryStepsStatData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<StepsStatPOJO>>> c(@gy1 Object obj);

    @x1e("v3/c2s/sport/steps/syncStepsDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> d(@gy1 Object obj);

    @x1e("v3/c2s/sport/steps/queryStepsDetailVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> e(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/sport/steps/pullStepsDetailData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<DBSportDataDetail>>> f(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/sport/steps/syncStepsStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> g(@gy1 Object obj);

    @x1e("v5/c2s/mobile/terminal/uploadUserFusionMobileTerminalInfo")
    ocd<DBBaseResponse<String>> h(@gy1 Object obj);

    @x1e("v1/c2s/sport/steps/pullStatVersionPageData")
    ocd<DBBaseResponse<ResponseVersionsData<StepsStatPOJO>>> i(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);
}
