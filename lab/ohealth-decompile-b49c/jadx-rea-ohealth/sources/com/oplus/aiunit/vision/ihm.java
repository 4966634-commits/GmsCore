package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ihm {
    public static final String a = "com.oplus.aiunit.vision.ihm";

    public static class a extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c(ihm.a, "syncDBData errorCode=" + commonBackBean.getErrorCode());
        }
    }

    public static void a(int i, String str) {
        ArrayList arrayList = new ArrayList();
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(bm.a().getSsoid());
        userGoalInfo.setType(i);
        userGoalInfo.setValue(str);
        userGoalInfo.setSyncStatus(0);
        arrayList.add(userGoalInfo);
        f2b.c(a, "save data detail : " + arrayList);
        SportHealthDataAPI.getInstance().setUserGoalInfo(arrayList).subscribe(new a());
    }
}
