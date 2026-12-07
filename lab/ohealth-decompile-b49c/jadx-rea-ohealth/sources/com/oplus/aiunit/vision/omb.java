package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.operation.medal.bean.MedalAllListBean;
import com.heytap.health.operation.medal.bean.MedalUserActList;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.operations.bean.MedalRecordBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public interface omb {
    @x1e("v2/c2s/medal/updateUserMedal")
    ocd<BaseResponse<List<MedalRecordBean>>> a(@gy1 ArrayList arrayList);

    @x1e("v1/c2s/medal/ackUserMedal")
    ocd<BaseResponse<Object>> b(@gy1 HashMap map);

    @x1e("v2/c2s/medal/queryUserMedal")
    ocd<BaseResponse<List<MedalRecordBean>>> c();

    @x1e("v1/c2s/medal/queryIndexMedal")
    ocd<BaseResponse<List<MedalListBean>>> d(@gy1 HashMap map);

    @x1e("v1/c2s/medal/queryMedalList")
    ocd<BaseResponse<List<MedalAllListBean>>> e();

    @x1e("v1/c2s/sport/act/queryUserActList")
    ocd<BaseResponse<MedalUserActList>> f();
}
