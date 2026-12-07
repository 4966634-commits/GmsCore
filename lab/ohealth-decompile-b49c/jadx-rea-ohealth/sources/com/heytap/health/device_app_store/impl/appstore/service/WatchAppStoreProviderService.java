package com.heytap.health.device_app_store.impl.appstore.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device_app_store.internal.AppStoreProvider;
import com.oplus.aiunit.vision.cro;

@Route(path = "/device_app_store/getAppUpdateCount")
/* loaded from: classes10.dex */
public class WatchAppStoreProviderService implements AppStoreProvider {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        cro.a("WatchAppUpdateCountService", "[init] ...");
    }
}
