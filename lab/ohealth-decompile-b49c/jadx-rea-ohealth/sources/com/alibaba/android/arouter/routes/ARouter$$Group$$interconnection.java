package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.wearable.watch.export.ClockSyncHandler;
import com.heytap.wearable.watch.weather.WeatherActivity;
import com.heytap.wearable.watch.weather.WeatherMessageHandler;
import com.heytap.wearable.watch.weather.WeatherRouterService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$interconnection", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$interconnection implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteMeta routeMetaBuild = RouteMeta.build(RouteType.ACTIVITY, WeatherActivity.class, "/interconnection/weatheractivity", "interconnection", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/interconnection/WeatherActivity", routeMetaBuild);
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, WeatherRouterService.class, "/interconnection/syncafterpermissiongrant", "interconnection", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/interconnection/syncAfterPermissionGrant", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, ClockSyncHandler.class, "/interconnection/syncclock", "interconnection", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/interconnection/syncclock", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, WeatherMessageHandler.class, "/interconnection/weather", "interconnection", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/interconnection/weather", routeMetaBuild4);
    }
}
