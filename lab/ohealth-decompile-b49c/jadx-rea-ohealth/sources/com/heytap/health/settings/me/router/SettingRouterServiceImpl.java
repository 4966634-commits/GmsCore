package com.heytap.health.settings.me.router;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.router.SettingRouterService;
import com.heytap.health.settings.R$string;

@Route(path = "/settings/SettingRounterSevicesImpl")
/* loaded from: classes11.dex */
public class SettingRouterServiceImpl implements SettingRouterService {
    @Override // com.heytap.health.base.router.SettingRouterService
    public String H(Context context) {
        return context.getString(R$string.settings_about_watch_user_joinin_info);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.base.router.SettingRouterService
    public String m0(Context context) {
        return context.getString(R$string.settings_about_watch_user_joinin_detail);
    }
}
