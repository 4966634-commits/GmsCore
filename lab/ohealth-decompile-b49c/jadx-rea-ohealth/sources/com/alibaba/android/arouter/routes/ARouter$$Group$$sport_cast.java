package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.sports.cast.course.SportCastCourseProjectionServiceImpl;
import com.heytap.sports.cast.phone.PhoneSportCastNotificationServiceImpl;
import com.heytap.sports.cast.phone.PhoneSportCastSurfaceServiceImpl;
import com.heytap.sports.cast.realtime.SportRealTimeActivity;
import com.heytap.sports.cast.watch.reverse.SportCastReverseStartServiceImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$sport_cast", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$sport_cast implements IRouteGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, PhoneSportCastNotificationServiceImpl.class, "/sport_cast/phonesportcastnotificationservice", "sport_cast", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/sport_cast/PhoneSportCastNotificationService", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, PhoneSportCastSurfaceServiceImpl.class, "/sport_cast/phonesportcastsurfaceservice", "sport_cast", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/sport_cast/PhoneSportCastSurfaceService", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, SportCastCourseProjectionServiceImpl.class, "/sport_cast/sportcastcourseprojectionservice", "sport_cast", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/sport_cast/SportCastCourseProjectionService", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, SportCastReverseStartServiceImpl.class, "/sport_cast/sportcastreversestartservice", "sport_cast", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/sport_cast/SportCastReverseStartService", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(RouteType.ACTIVITY, SportRealTimeActivity.class, "/sport_cast/sportrealtimeactivity", "sport_cast", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/sport_cast/SportRealTimeActivity", routeMetaBuild5);
    }
}
