package com.oplus.aiunit.vision;

import com.heytap.health.base.switchManager.SpecialSwitchBean;
import com.heytap.health.base.switchManager.SwitchBean;
import com.heytap.health.base.switchManager.UserSetting;
import com.heytap.health.network.core.BaseResponse;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public interface syl {
    @x1e("v1/c2s/switch/queryUserSetting")
    ocd<BaseResponse<UserSetting>> a(@gy1 HashMap map);

    @x1e("v1/c2s/switch/syncSpecialSwitch")
    ocd<BaseResponse<String>> b(@gy1 HashMap map);

    @x1e("v1/c2s/switch/syncUserSetting")
    ocd<BaseResponse<UserSetting>> c(@gy1 HashMap map);

    @x1e("v1/c2s/switch/syncUserSetting")
    ocd<BaseResponse<String>> d(@gy1 HashMap map);

    @x1e("v1/c2s/globalSwitch/queryGlobalOpenSwitch")
    ocd<BaseResponse<SwitchBean>> e(@gy1 HashMap<String, Object> map);

    @x1e("v1/c2s/switch/querySpecialSwitch")
    ocd<BaseResponse<SpecialSwitchBean>> f(@gy1 HashMap map);

    @x1e("v1/c2s/switch/queryUserSettingList")
    ocd<BaseResponse<List<UserSetting>>> g(@gy1 HashMap map);
}
