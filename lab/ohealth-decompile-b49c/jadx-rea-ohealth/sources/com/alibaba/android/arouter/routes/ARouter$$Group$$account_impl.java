package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.account_impl.InternalImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Group$$account_impl implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/account_impl/Internal", RouteMeta.build(RouteType.PROVIDER, InternalImpl.class, "/account_impl/internal", "account_impl", null, -1, Integer.MIN_VALUE));
    }
}
