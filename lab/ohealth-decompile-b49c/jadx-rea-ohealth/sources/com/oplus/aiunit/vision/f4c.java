package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.LatestDataVersionOutBean;
import java.util.List;

/* loaded from: classes8.dex */
public interface f4c {
    @x1e("v1/c2s/data/version/queryLatestDataVersion")
    ocd<DBBaseResponse<List<LatestDataVersionOutBean>>> a(@gy1 Object obj);
}
