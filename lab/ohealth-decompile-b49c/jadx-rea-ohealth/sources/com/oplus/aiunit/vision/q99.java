package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.HeartRateStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface q99 {
    @x1e("v3/c2s/health/heartRate/queryHeartRateDetailVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/heartRate/pullHeartRateDetailData")
    ocd<DBBaseResponse<List<DBHeartRate>>> b(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/heartRate/syncHeartRateWarningDetail")
    ocd<DBBaseResponse<Long>> c(@gy1 Object obj);

    @x1e("v3/c2s/health/heartRate/syncHeartRateDetail")
    ocd<DBBaseResponse<Long>> d(@gy1 Object obj);

    @x1e("v1/c2s/health/heartRate/pullStatVersionPageData")
    ocd<DBBaseResponse<ResponseVersionsData<HeartRateStatPOJO>>> e(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/heartRate/queryHeartRateWarningDetailVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> f(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/heartRate/queryHeartRateDetailData")
    ocd<DBBaseResponse<List<DBHeartRate>>> g(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/heartRate/syncHeartRateStat")
    ocd<DBBaseResponse<Long>> h(@gy1 Object obj);

    @x1e("v2/c2s/health/heartRate/queryHeartRateWarningDetailData")
    ocd<DBBaseResponse<List<DBHeartRateWarning>>> i(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/heartRate/queryHeartRateStatVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> j(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);
}
