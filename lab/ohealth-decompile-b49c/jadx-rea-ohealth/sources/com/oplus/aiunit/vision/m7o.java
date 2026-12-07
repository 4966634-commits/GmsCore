package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullSportGoalRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullUserInfoResBody;
import java.util.List;

/* loaded from: classes8.dex */
public interface m7o {
    @x1e("v2/c2s/sport/goal/reportGoal")
    ocd<DBBaseResponse<Object>> a(@gy1 Object obj);

    @x1e("v2/c2s/account/updateUserAccount")
    ocd<DBBaseResponse<Object>> b(@gy1 Object obj);

    @x1e("v2/c2s/account/queryUserAccount")
    ocd<DBBaseResponse<PullUserInfoResBody>> c();

    @x1e("v2/c2s/sport/goal/queryUserGoal")
    ocd<DBBaseResponse<List<PullSportGoalRspBody>>> d();
}
