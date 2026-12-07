package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.ConfirmLoginActivity;
import com.heytap.health.FaqActivity;
import com.heytap.health.NetAnomalyActivity;
import com.heytap.health.launch.LaunchActivity;
import com.heytap.health.main.MainActivity;
import com.heytap.health.router.AppRouterServiceImpl;
import com.heytap.health.statement.UserExperiencePlanActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$app", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$app implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteMeta routeMetaBuild = RouteMeta.build(RouteType.PROVIDER, AppRouterServiceImpl.class, "/app/approuterserviceimpl", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/app/AppRouterServiceImpl", routeMetaBuild);
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, ConfirmLoginActivity.class, "/app/confirmloginactivity", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/app/ConfirmLoginActivity", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, FaqActivity.class, "/app/faq", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/app/FAQ", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, LaunchActivity.class, "/app/launchactivity", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/app/LaunchActivity", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, MainActivity.class, "/app/mainactivity", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/app/MainActivity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, NetAnomalyActivity.class, "/app/netanomalyactivity", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/app/NetAnomalyActivity", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType, UserExperiencePlanActivity.class, "/app/userexperienceplanactivity", zzfjs.zzaA, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/app/UserExperiencePlanActivity", routeMetaBuild7);
    }
}
