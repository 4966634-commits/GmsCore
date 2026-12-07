package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.oplus.wearable.linkservice.transport.gms.GMSListenerManagerImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Group$$gmsservice implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/gmsservice/GMSListenerManagaerApi", RouteMeta.build(RouteType.PROVIDER, GMSListenerManagerImpl.class, "/gmsservice/gmslistenermanagaerapi", "gmsservice", null, -1, Integer.MIN_VALUE));
    }
}
