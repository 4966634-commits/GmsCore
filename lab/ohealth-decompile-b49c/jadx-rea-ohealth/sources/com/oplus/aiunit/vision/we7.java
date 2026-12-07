package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.weight.UserTagCloudBody;
import com.heytap.databaseengineservice.sync.weight.WeightCalResultRsp;
import java.util.List;

/* loaded from: classes8.dex */
public interface we7 {
    @x1e("v1/c2s/health/weight/assignWeightToUser")
    ocd<DBBaseResponse<Object>> a(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/editUserTag")
    ocd<DBBaseResponse<Object>> b(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/queryUserWeight")
    ocd<DBBaseResponse<List<DBWeightBodyFat>>> c(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/deleteUserTag")
    ocd<DBBaseResponse<Object>> d(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/querySignedWeight")
    ocd<DBBaseResponse<List<DBWeightBodyFat>>> e(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/deleteWeightList")
    ocd<DBBaseResponse<Object>> f(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/addUserTag")
    ocd<DBBaseResponse<String>> g(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/queryWeightCalculateResult")
    ocd<DBBaseResponse<WeightCalResultRsp>> h(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/queryUnsignedWeight")
    ocd<DBBaseResponse<List<DBWeightBodyFat>>> i(@gy1 Object obj);

    @x1e("v1/c2s/health/weight/queryUserTagList")
    ocd<DBBaseResponse<List<UserTagCloudBody>>> j();

    @x1e("v1/c2s/health/weight/addWeight")
    ocd<DBBaseResponse<String>> k(@gy1 Object obj);
}
