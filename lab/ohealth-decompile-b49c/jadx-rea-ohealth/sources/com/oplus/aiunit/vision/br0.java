package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface br0 {
    @x1e("v1/c2s/health/atrialFibril/syncAtrialWarningDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 Object obj);

    @x1e("v1/c2s/health/atrialFibril/queryAtrialWarningDetailData")
    ocd<DBBaseResponse<List<DBAtrialFibrilWarn>>> b(@gy1 Object obj);

    @x1e("v1/c2s/health/atrialFibril/queryAtrialWarningDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 Object obj);
}
