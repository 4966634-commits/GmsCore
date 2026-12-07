package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.device_settings.health.SportHealthSetting;

/* loaded from: classes11.dex */
public class pbj {
    public ocd<Boolean> b(SportHealthSetting sportHealthSetting, String str) {
        String strName = sportHealthSetting.name();
        boolean zA = khh.a(sportHealthSetting);
        UserPreference userPreference = new UserPreference();
        userPreference.setSsoid(bm.a().getSsoid());
        userPreference.setSyncStatus(0);
        userPreference.setModifiedTime(System.currentTimeMillis());
        userPreference.setKey(strName);
        userPreference.setValue(str);
        userPreference.setPushToCloud(zA);
        return SportHealthDataAPI.getInstance().setUserPreference(userPreference).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.obj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        });
    }
}
