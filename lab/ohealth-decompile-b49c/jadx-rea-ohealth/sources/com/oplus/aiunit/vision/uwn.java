package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullTumbleRecordRsp;

/* loaded from: classes8.dex */
public interface uwn {
    @x1e("v1/c2s/health/tumble/syncTumbleRecord")
    ocd<DBBaseResponse<Long>> a(@gy1 Object obj);

    @x1e("v1/c2s/health/tumble/pullTumbleRecordData")
    ocd<DBBaseResponse<PullTumbleRecordRsp>> b(@gy1 Object obj);
}
