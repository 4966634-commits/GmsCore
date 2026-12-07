package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.sports.export.SportRecordServiceImpl;
import com.heytap.sports.export.StepServiceImpl;
import com.heytap.sports.map.ui.DialogServiceImpl;
import com.heytap.sports.netresources.NetResourcesDownloadService;
import com.heytap.sports.record.helper.SportRecordItemHelper;
import com.heytap.sports.record.watchjump.WatchSportAutoJumpServiceImpl;
import com.heytap.sports.service.PhoneSportControlServiceImpl;
import com.heytap.sports.service.PhoneSportDataServiceImpl;
import com.heytap.sports.service.SportNotifyServiceImpl;
import com.heytap.sports.service.SportRecordQueryServiceImpl;
import com.heytap.sports.service.StartVo2MaxServiceImpl;
import com.heytap.sports.step.StepCleanServiceImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Providers$$sport_impl", "Lcom/alibaba/android/arouter/facade/template/IProviderGroup;", "<init>", "()V", "loadInto", "", "providers", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Providers$$sport_impl implements IProviderGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(@Nullable Map<String, RouteMeta> providers) {
        if (providers == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, DialogServiceImpl.class, "/sports/IDialogService", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        providers.put("com.heytap.health.sport.IDialogService", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, SportRecordItemHelper.class, "/sports/ISportRecordItemHelper", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        providers.put("com.heytap.health.sport.ISportRecordItemHelper", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, SportNotifyServiceImpl.class, "/sports/NotifyServiceHelper", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        providers.put("com.heytap.health.sport.services.SportNotifyService", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, PhoneSportControlServiceImpl.class, "/sports/PhoneSportControlService", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        providers.put("com.heytap.health.sport.services.PhoneSportControlService", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, PhoneSportDataServiceImpl.class, "/sports/PhoneSportDataService", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        providers.put("com.heytap.health.sport.services.PhoneSportDataService", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, SportRecordQueryServiceImpl.class, "/sports/SportRecordQueryService", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        providers.put("com.heytap.health.sport.ISportRecordQueryService", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType, SportRecordServiceImpl.class, "/sports/SportRecordService", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        providers.put("com.heytap.health.sport.sportrecord.SportRecordService", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType, WatchSportAutoJumpServiceImpl.class, "/sports/WatchSportAutoJumpService", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        providers.put("com.heytap.health.sport.IWatchSportAutoJumpService", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType, NetResourcesDownloadService.class, "/sports/net/resources/download/service", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        providers.put("com.heytap.health.sport.netresouces.INetResourcesDownloadService", routeMetaBuild9);
        RouteMeta routeMetaBuild10 = RouteMeta.build(routeType, StepServiceImpl.class, "/sports/step", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild10, "build(...)");
        providers.put("com.heytap.health.base.step.StepService", routeMetaBuild10);
        RouteMeta routeMetaBuild11 = RouteMeta.build(routeType, StartVo2MaxServiceImpl.class, "/sports/vo2Max", "sports", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild11, "build(...)");
        providers.put("com.heytap.health.sport.services.StartVo2MaxService", routeMetaBuild11);
        RouteMeta routeMetaBuild12 = RouteMeta.build(routeType, StepCleanServiceImpl.class, "/lib_base/stepClean", "lib_base", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild12, "build(...)");
        providers.put("com.heytap.health.base.router.health.StepCleanService", routeMetaBuild12);
    }
}
