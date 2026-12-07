package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.Spo2WarningPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface duj {
    @x1e("v3/c2s/health/bloodOxygen/queryBloodOxygenDetailVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v1/c2s/health/bloodOxygen/pullStatVersionPageData")
    ocd<DBBaseResponse<ResponseVersionsData<DBBloodOxygenSaturationDataStat>>> b(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/syncBloodOxygenStat")
    ocd<DBBaseResponse<Long>> c(@gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/queryOriginDataVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> d(@gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/queryBloodOxygenStatVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> e(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/syncBloodOxygenWarningDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> f(@gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/queryBloodOxygenWarningDetailData")
    ocd<DBBaseResponse<List<Spo2WarningPOJO>>> g(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/bloodOxygen/queryBloodOxygenDetailData")
    ocd<DBBaseResponse<List<DBBloodOxygenSaturation>>> h(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/bloodOxygen/queryOriginData")
    ocd<DBBaseResponse<List<DBHealthOriginData>>> i(@gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/syncOriginData")
    ocd<DBBaseResponse<Long>> j(@gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/syncBloodOxygenDetail")
    ocd<DBBaseResponse<Long>> k(@gy1 Object obj);

    @x1e("v3/c2s/health/bloodOxygen/queryBloodOxygenWarningDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> l(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/bloodOxygen/pullBloodOxygenDetailData")
    ocd<DBBaseResponse<List<DBBloodOxygenSaturation>>> m(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);
}
