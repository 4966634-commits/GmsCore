package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.photo.business.select.AlbumWatchFaceSelectActivity;
import java.util.Map;

/* loaded from: classes9.dex */
public class ARouter$$Group$$photo implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/photo/AlbumWatchFaceSelectActivity", RouteMeta.build(RouteType.ACTIVITY, AlbumWatchFaceSelectActivity.class, "/photo/albumwatchfaceselectactivity", "photo", null, -1, Integer.MIN_VALUE));
    }
}
