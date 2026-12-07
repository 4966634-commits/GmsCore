package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.heytap.health.watch.notification.impl.module.NotificationTransportInitializer;
import com.heytap.health.watch.notification.impl.quickreply.QuickReplyManageActivity;
import com.heytap.health.watch.notification.impl.transceiver.NotificationTransceiverManager;
import com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingActivity;
import com.heytap.health.watch.notification.impl.ui.NotificationFluidActivity;
import com.heytap.health.watch.notification.impl.ui.NotificationGuideActivity;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncActivity;
import com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$ntf", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$ntf implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, NotificationFluidActivity.class, "/ntf/fluidactivity", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/ntf/FluidActivity", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, NTFSwitchSettingActivity.class, "/ntf/ntfswitchsettingactivity", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/ntf/NTFSwitchSettingActivity", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, NotificationGuideActivity.class, "/ntf/notificationguideactivity", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/ntf/NotificationGuideActivity", routeMetaBuild3);
        RouteType routeType2 = RouteType.PROVIDER;
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType2, NotificationTransportInitializer.class, "/ntf/notificationmodule", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/ntf/NotificationModule", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, NotificationSyncActivity.class, "/ntf/notificationsyncactivity", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/ntf/NotificationSyncActivity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, NotificationWuyiSyncActivity.class, "/ntf/notificationwuyisyncactivity", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/ntf/NotificationWuyiSyncActivity", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType, QuickReplyManageActivity.class, "/ntf/quickreplymanageactivity", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/ntf/QuickReplyManageActivity", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType2, NotificationTransceiverManager.class, "/ntf/transceivermanager", "ntf", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/ntf/TransceiverManager", routeMetaBuild8);
    }
}
