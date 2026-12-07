package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.cardiovascular.service.CardiovascularServiceImpl;
import com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity;
import com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity;
import com.heytap.health.cardiovascular.ui.CardiovascularVascularDescriptionActivity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailV2Activity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$cardiovascular", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$cardiovascular implements IRouteGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, CardiovascularPrepareActivity.class, "/cardiovascular/cardiovascularprepareactivity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/cardiovascular/CardiovascularPrepareActivity", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, CardiovascularRecordsActivity.class, "/cardiovascular/cardiovascularrecordsactivity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/cardiovascular/CardiovascularRecordsActivity", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(RouteType.PROVIDER, CardiovascularServiceImpl.class, "/cardiovascular/cardiovascularservice", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/cardiovascular/CardiovascularService", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, QuicklyCheckupDescriptionActivity.class, "/cardiovascular/quicklycheckupdescriptionactivity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/cardiovascular/QuicklyCheckupDescriptionActivity", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, QuicklyCheckupDescriptionV2Activity.class, "/cardiovascular/quicklycheckupdescriptionv2activity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/cardiovascular/QuicklyCheckupDescriptionV2Activity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, QuicklyCheckupDetailActivity.class, "/cardiovascular/quicklycheckupdetailactivity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/cardiovascular/QuicklyCheckupDetailActivity", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType, QuicklyCheckupDetailV2Activity.class, "/cardiovascular/quicklycheckupdetailv2activity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/cardiovascular/QuicklyCheckupDetailV2Activity", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType, CardiovascularVascularDescriptionActivity.class, "/cardiovascular/vasculardescriptionactivity", "cardiovascular", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/cardiovascular/VascularDescriptionActivity", routeMetaBuild8);
    }
}
