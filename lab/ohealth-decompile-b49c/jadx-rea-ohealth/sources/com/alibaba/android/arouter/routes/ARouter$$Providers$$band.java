package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.health.band.BandFaceServiceImpl;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Providers$$band implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.heytap.health.device.tab.watchface.IBandFaceService", RouteMeta.build(RouteType.PROVIDER, BandFaceServiceImpl.class, "/band/bandface/BandfaceServiceImpl", "band", null, -1, Integer.MIN_VALUE));
    }
}
