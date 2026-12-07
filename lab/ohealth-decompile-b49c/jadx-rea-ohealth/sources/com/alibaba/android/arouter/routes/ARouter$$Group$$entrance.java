package com.alibaba.android.arouter.routes;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity;
import com.heytap.health.wallet.entrance.ui.activities.AccessCardOpenActivity;
import com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity;
import com.heytap.health.wallet.entrance.ui.activities.EntranceTunningParamActivity;
import com.heytap.health.wallet.entrance.ui.activities.EntranceTunningResultActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$entrance", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$entrance implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, CardDetailActivity.class, "/entrance/detail", "entrance", MapsKt.mutableMapOf(TuplesKt.to("cardName", 8), TuplesKt.to("KEY_ACTION", 8), TuplesKt.to("appCode", 8), TuplesKt.to("aid", 8)), -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/entrance/detail", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, AccessCardEntryActivity.class, "/entrance/index", "entrance", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/entrance/index", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, AccessCardOpenActivity.class, "/entrance/suckcardenc", "entrance", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/entrance/suckCardEnc", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, EntranceTunningParamActivity.class, "/entrance/tunningparam", "entrance", MapsKt.mutableMapOf(TuplesKt.to("cardName", 8), TuplesKt.to("appCode", 8), TuplesKt.to("aid", 8)), -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/entrance/tunningParam", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, EntranceTunningResultActivity.class, "/entrance/tunningparamresult", "entrance", MapsKt.mutableMapOf(TuplesKt.to("cardName", 8), TuplesKt.to(TypedValues.TransitionType.S_FROM, 8), TuplesKt.to("appCode", 8), TuplesKt.to("TYPE", 3), TuplesKt.to("aid", 8)), -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/entrance/tunningParamResult", routeMetaBuild5);
    }
}
