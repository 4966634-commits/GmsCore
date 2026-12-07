package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.health.settings.me.minev2.connect.DeviceInfoApiImpl;
import com.heytap.health.settings.me.minev2.connect.TryConnectAutoServiceImpl;
import com.heytap.health.settings.me.minev2.devicejob.DeviceSettingServiceImpl;
import com.heytap.health.settings.me.minev2.ipml.DeviceInformationServiceImpl;
import com.heytap.health.settings.me.router.SettingRouterServiceImpl;
import com.heytap.health.settings.me.router.UnitsServiceImpl;
import com.heytap.health.settings.me.router.UserInfoServiceImpl;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSServiceImpl;
import com.heytap.health.settings.watch.warranty.WatchWarrantyCardServiceImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Providers$$settings", "Lcom/alibaba/android/arouter/facade/template/IProviderGroup;", "<init>", "()V", "loadInto", "", "providers", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Providers$$settings implements IProviderGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(@Nullable Map<String, RouteMeta> providers) {
        if (providers == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, SettingRouterServiceImpl.class, "/settings/SettingRounterSevicesImpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        providers.put("com.heytap.health.base.router.SettingRouterService", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, UnitsServiceImpl.class, "/settings/UnitsServiceImpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        providers.put("com.heytap.health.base.router.IUnitsService", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, UserInfoServiceImpl.class, "/settings/UserInfoServiceImpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        providers.put("com.heytap.health.base.router.UserInfoService", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, DeviceSettingServiceImpl.class, "/settings/device/DeviceSettingServiceImpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        providers.put("com.heytap.health.device_settings.setting.IDeviceSettingService", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, SHSServiceImpl.class, "/settings/device/SHSettingManager", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        providers.put("com.heytap.health.device_settings.health.SHSServiceApi", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, WatchWarrantyCardServiceImpl.class, "/settings/watch/WatchWarrantyCardServiceImpl", "settings", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        providers.put("com.heytap.health.devicemanager.api.WatchWarrantyCardService", routeMetaBuild6);
        RouteMeta routeMetaBuild7 = RouteMeta.build(routeType, DeviceInfoApiImpl.class, "/devicesetting/DeviceInfoApiImpl", "devicesetting", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild7, "build(...)");
        providers.put("com.heytap.health.devicemanager.api.DeviceInfoApi", routeMetaBuild7);
        RouteMeta routeMetaBuild8 = RouteMeta.build(routeType, TryConnectAutoServiceImpl.class, "/devicesetting/TryConnectAutoService", "devicesetting", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild8, "build(...)");
        providers.put("com.heytap.health.devicemanager.api.TryConnectAutoService", routeMetaBuild8);
        RouteMeta routeMetaBuild9 = RouteMeta.build(routeType, DeviceInformationServiceImpl.class, "/devicesetting/device", "devicesetting", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild9, "build(...)");
        providers.put("com.heytap.health.devicemanager.api.DeviceInformationService", routeMetaBuild9);
    }
}
