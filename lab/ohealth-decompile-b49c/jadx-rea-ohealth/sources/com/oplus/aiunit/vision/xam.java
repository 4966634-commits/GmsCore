package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBodyNew;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.syncdata.relax.CloudRelaxPOVO;
import java.util.List;

/* loaded from: classes8.dex */
public interface xam {
    @x1e("v2/c2s/health/stress/queryStressRelaxDetailData")
    ocd<DBBaseResponse<List<CloudRelaxPOVO>>> a(@gy1 Object obj);

    @x1e("v2/c2s/health/stress/syncStressRelaxDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBodyNew>> b(@gy1 Object obj);

    @x1e("v2/c2s/health/stress/queryStressRelaxDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 Object obj);
}
