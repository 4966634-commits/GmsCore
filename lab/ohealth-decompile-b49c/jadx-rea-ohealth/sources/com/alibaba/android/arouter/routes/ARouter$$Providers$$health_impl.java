package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.health.dataShare.GoogleFitAuthHandler;
import com.heytap.health.dataShare.healthconnect.HealthConnectDataManager;
import com.heytap.health.dataShare.strava.StravaDataManager;
import com.heytap.health.export.HealthServiceImpl;
import com.heytap.health.insight.service.InsightServiceImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Providers$$health_impl", "Lcom/alibaba/android/arouter/facade/template/IProviderGroup;", "<init>", "()V", "loadInto", "", "providers", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Providers$$health_impl implements IProviderGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(@Nullable Map<String, RouteMeta> providers) {
        if (providers == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, InsightServiceImpl.class, "/insight/InsightService", "insight", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        providers.put("com.heytap.health.health.insight.InsightService", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, GoogleFitAuthHandler.class, "/health/GoogleFitAuthHandler", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        providers.put("com.heytap.health.base.router.health.IDataShareService", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, HealthConnectDataManager.class, "/health/HealthConnectDataManager", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        providers.put("com.heytap.health.base.router.health.IHCDataShareService", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, HealthServiceImpl.class, "/health/HealthService", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        providers.put("com.heytap.health.health.HealthService", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, StravaDataManager.class, "/health/StravaDataManager", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        providers.put("com.heytap.health.base.router.health.IStravaShareService", routeMetaBuild5);
    }
}
