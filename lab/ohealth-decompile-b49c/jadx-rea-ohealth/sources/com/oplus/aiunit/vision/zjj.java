package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.QueryUserFileRsp;
import java.util.List;

/* loaded from: classes8.dex */
public interface zjj {
    @x1e("v2/c2s/file/queryUserFiles")
    ocd<DBBaseResponse<List<QueryUserFileRsp>>> a(@gy1 Object obj);

    @x1e("v2/c2s/file/deleteUserFiles")
    ocd<DBBaseResponse<Object>> b(@gy1 Object obj);
}
