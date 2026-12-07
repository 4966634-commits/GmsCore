package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBodyNew;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface zol {
    @x1e("v2/c2s/health/stress/pullStressDetailData")
    ocd<DBBaseResponse<List<DBStress>>> a(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/stress/queryStressDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> b(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/stress/queryStressDetailData")
    ocd<DBBaseResponse<List<DBStress>>> c(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/stress/syncStressStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBodyNew>> d(@gy1 Object obj);

    @x1e("v2/c2s/health/stress/queryStressStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> e(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/stress/syncStressDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBodyNew>> f(@gy1 Object obj);

    @x1e("v1/c2s/health/stress/pullStatVersionPageData")
    ocd<DBBaseResponse<ResponseVersionsData<DBStressDataStat>>> g(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);
}
