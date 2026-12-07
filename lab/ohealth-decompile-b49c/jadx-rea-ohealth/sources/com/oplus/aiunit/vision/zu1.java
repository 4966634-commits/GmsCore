package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface zu1 {
    @x1e("v1/c2s/health/bloodPressure/syncBloodPressureDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/queryBloodPressureDetailData")
    ocd<DBBaseResponse<List<DBBloodPressure>>> b(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/queryBloodPressureDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/pullBloodPressureDetailData")
    ocd<DBBaseResponse<List<DBBloodPressure>>> d(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/syncBloodPressureStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> e(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/queryBloodPressureStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> f(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/deleteBloodPressureDetail")
    ocd<DBBaseResponse<Object>> g(@gy1 Object obj);

    @x1e("v1/c2s/health/bloodPressure/queryBloodPressureStatData")
    ocd<DBBaseResponse<List<DBBloodPressureStat>>> h(@gy1 Object obj);
}
