package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import java.util.List;

/* loaded from: classes8.dex */
public interface ep6 {
    @x1e("v2/c2s/health/cardiogram/queryCardiogramDataVersion")
    ocd<DBBaseResponse<List<Long>>> a(@gy1 Object obj);

    @x1e("v3/c2s/health/cardiogram/syncCardiogramData")
    ocd<DBBaseResponse<Long>> b(@gy1 Object obj);

    @x1e("v2/c2s/health/cardiogram/deleteCardiogramData")
    ocd<DBBaseResponse<Object>> c(@gy1 Object obj);

    @x1e("v2/c2s/health/cardiogram/queryCardiogramDataByClientId")
    ocd<DBBaseResponse<DBECGRecord>> d(@gy1 Object obj);

    @x1e("v3/c2s/health/cardiogram/queryCardiogramData")
    ocd<DBBaseResponse<List<DBECGRecord>>> e(@gy1 Object obj);
}
