package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.watch.watchmain.WatchMainServiceImpl;
import com.heytap.health.watch.watchmain.WatchTransportServiceImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Group$$watchmain implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("/watchmain/WatchService", RouteMeta.build(routeType, WatchMainServiceImpl.class, "/watchmain/watchservice", "watchmain", null, -1, Integer.MIN_VALUE));
        map.put("/watchmain/WatchTransportService", RouteMeta.build(routeType, WatchTransportServiceImpl.class, "/watchmain/watchtransportservice", "watchmain", null, -1, Integer.MIN_VALUE));
    }
}
