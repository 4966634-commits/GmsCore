package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.account_impl.LibCoreRrouterServiceImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Group$$lib_core implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/lib_core/LibCoreRrouterService", RouteMeta.build(RouteType.PROVIDER, LibCoreRrouterServiceImpl.class, "/lib_core/libcorerrouterservice", "lib_core", null, -1, Integer.MIN_VALUE));
    }
}
