package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.operation.ecg.ECGService;
import com.heytap.health.operation.ecg.business.EcgActivationActivity;
import com.heytap.health.operation.ecg.provider.OperatorProviderImpl;
import com.heytap.health.operation.medal.MedalPublicServiceImpl;
import com.heytap.health.operation.medal.activity.MedalDetailsActivity;
import com.heytap.health.operation.medal.activity.MedalWallActivity;
import com.heytap.health.operation.medal.debug.MedalDebugActivity;
import com.heytap.health.operation.notification.NotifyDispatcherActivity;
import com.heytap.health.operation.notification.NotifyManagerServiceImpl;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.heytap.health.operation.weekreport.reportdetail.WeekReportWebViewActivity;
import com.heytap.health.operation.weekreport.reportlist.WeeklyListActivity;
import com.heytap.health.operation.weekreport.reportlist.WeeklyShareActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Group$$operation", "Lcom/alibaba/android/arouter/facade/template/IRouteGroup;", "<init>", "()V", "loadInto", "", "atlas", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Group$$operation implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(@Nullable Map<String, RouteMeta> atlas) {
        if (atlas == null) {
            return;
        }
        RouteType routeType = RouteType.ACTIVITY;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, EcgActivationActivity.class, "/operation/ecgactivationactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        atlas.put("/operation/EcgActivationActivity", routeMetaBuild);
        RouteType routeType2 = RouteType.PROVIDER;
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType2, ECGService.class, "/operation/ecgservice", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        atlas.put("/operation/EcgService", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType2, OperatorProviderImpl.class, "/operation/ioperatorprovider", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        atlas.put("/operation/IOperatorProvider", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, MedalDebugActivity.class, "/operation/medaldebugactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        atlas.put("/operation/MedalDebugActivity", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, MedalDetailsActivity.class, "/operation/medaldetailsactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        atlas.put("/operation/MedalDetailsActivity", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, MedalWallActivity.class, "/operation/medalwallactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        atlas.put("/operation/MedalWallActivity", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType, NotifyDispatcherActivity.class, "/operation/notifydispatcheractivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        atlas.put("/operation/NotifyDispatcherActivity", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType2, NotifyManagerServiceImpl.class, "/operation/notifymanagerservice", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        atlas.put("/operation/NotifyManagerService", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType2, MedalPublicServiceImpl.class, "/operation/medal", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        atlas.put("/operation/medal", routeMetaBuild9);
        RouteMeta routeMetaBuild10 = RouteMeta.build(routeType, OperationWebViewActivity.class, "/operation/report/operationwebviewactivity", zzfjs.zzaD, MapsKt.mutableMapOf(TuplesKt.to("actCode", 8), TuplesKt.to("actType", 8), TuplesKt.to("parentActCode", 8), TuplesKt.to("jumpUrl", 8)), -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild10, "build(...)");
        atlas.put("/operation/report/OperationWebViewActivity", routeMetaBuild10);
        RouteMeta routeMetaBuild11 = RouteMeta.build(routeType, WeekReportWebViewActivity.class, "/operation/report/weekreportwebviewactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild11, "build(...)");
        atlas.put("/operation/report/WeekReportWebViewActivity", routeMetaBuild11);
        RouteMeta routeMetaBuild12 = RouteMeta.build(routeType, WeeklyListActivity.class, "/operation/weekreport/reportlist/weeklylistactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild12, "build(...)");
        atlas.put("/operation/weekreport/reportlist/WeeklyListActivity", routeMetaBuild12);
        RouteMeta routeMetaBuild13 = RouteMeta.build(routeType, WeeklyShareActivity.class, "/operation/weekreport/reportlist/weeklyshareactivity", zzfjs.zzaD, null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild13, "build(...)");
        atlas.put("/operation/weekreport/reportlist/WeeklyShareActivity", routeMetaBuild13);
    }
}
