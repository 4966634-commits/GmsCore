package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.health.account_impl.InternalImpl;
import com.heytap.health.account_impl.LibCoreRrouterServiceImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Providers$$account_impl implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.heytap.health.base.router.libcore.LibCoreRrouterService", RouteMeta.build(routeType, LibCoreRrouterServiceImpl.class, "/lib_core/LibCoreRrouterService", "lib_core", null, -1, Integer.MIN_VALUE));
        map.put("com.heytap.health.account.internal.IInternal", RouteMeta.build(routeType, InternalImpl.class, "/account_impl/Internal", "account_impl", null, -1, Integer.MIN_VALUE));
    }
}
