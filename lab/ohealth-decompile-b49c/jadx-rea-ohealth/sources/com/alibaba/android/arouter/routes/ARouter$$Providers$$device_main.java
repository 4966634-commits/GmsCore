package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.health.watch.watchmain.WatchMainServiceImpl;
import com.heytap.health.watch.watchmain.WatchTransportServiceImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Providers$$device_main implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.heytap.health.devicemanager.api.WatchMainService", RouteMeta.build(routeType, WatchMainServiceImpl.class, "/watchmain/WatchService", "watchmain", null, -1, Integer.MIN_VALUE));
        map.put("com.heytap.health.devicemanager.api.WatchTransportService", RouteMeta.build(routeType, WatchTransportServiceImpl.class, "/watchmain/WatchTransportService", "watchmain", null, -1, Integer.MIN_VALUE));
    }
}
