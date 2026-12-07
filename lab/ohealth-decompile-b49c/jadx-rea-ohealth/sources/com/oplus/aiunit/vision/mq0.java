package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface mq0 {
    @x1e("v1/c2s/health/atrialFibril/syncAtrialFibrilDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 Object obj);

    @x1e("v1/c2s/health/atrialFibril/queryAtrialFibrilDetailData")
    ocd<DBBaseResponse<List<DBAtrialFibrilDetail>>> b(@gy1 Object obj);

    @x1e("v1/c2s/health/atrialFibril/queryAtrialFibrilDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 Object obj);

    @x1e("v1/c2s/health/atrialFibril/pullAtrialFibrilDetailData")
    ocd<DBBaseResponse<List<DBAtrialFibrilDetail>>> d(@gy1 Object obj);
}
