package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.dataShare.GoogleFitAuthHandler;
import com.heytap.health.dataShare.GoogleFitConnectActivity;
import com.heytap.health.dataShare.HealthConnectActivity;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.dataShare.healthconnect.HealthConnectDataManager;
import com.heytap.health.dataShare.strava.StravaDataManager;
import com.heytap.health.export.HealthServiceImpl;
import com.heytap.health.homecard.HomeCardEditActivity;
import com.heytap.health.main.HealthFragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$health", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$health implements IRouteGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, GoogleFitAuthHandler.class, "/health/googlefitauthhandler", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/health/GoogleFitAuthHandler", routeMetaBuild);
        RouteType routeType2 = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType2, GoogleFitConnectActivity.class, "/health/googlefitconnectactivity", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/health/GoogleFitConnectActivity", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType2, HealthConnectActivity.class, "/health/healthconnectactivity", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/health/HealthConnectActivity", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, HealthConnectDataManager.class, "/health/healthconnectdatamanager", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/health/HealthConnectDataManager", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(RouteType.FRAGMENT, HealthFragment.class, "/health/healthfragment", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/health/HealthFragment", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, HealthServiceImpl.class, "/health/healthservice", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/health/HealthService", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType2, HomeCardEditActivity.class, "/health/homecardeditactivity", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/health/HomeCardEditActivity", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType2, StravaActivity.class, "/health/stravaactivity", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/health/StravaActivity", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType, StravaDataManager.class, "/health/stravadatamanager", "health", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        atlas.put("/health/StravaDataManager", routeMetaBuild9);
    }
}
