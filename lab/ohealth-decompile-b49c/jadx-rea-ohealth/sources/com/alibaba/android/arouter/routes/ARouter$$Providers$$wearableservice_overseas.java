package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.oplus.wearable.linkservice.transport.gms.GMSListenerManagerImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Providers$$wearableservice_overseas implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.heytap.health.wearableservice.api.GMSListenerManagaerApi", RouteMeta.build(RouteType.PROVIDER, GMSListenerManagerImpl.class, "/gmsservice/GMSListenerManagaerApi", "gmsservice", null, -1, Integer.MIN_VALUE));
    }
}
