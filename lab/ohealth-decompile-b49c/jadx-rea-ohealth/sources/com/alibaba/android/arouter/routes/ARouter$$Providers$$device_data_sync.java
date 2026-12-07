package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.heytap.device.data.DataSyncServiceImpl;
import com.heytap.device.data.DeviceAccountServiceImpl;
import com.heytap.device.data.DeviceWearingStatusImpl;
import com.heytap.wsport.DeviceSportServiceImpl;
import com.heytap.wsport.DispatchMessage;
import com.heytap.wsport.WsportServiceImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¨\u0006\n"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Providers$$device_data_sync", "Lcom/alibaba/android/arouter/facade/template/IProviderGroup;", "<init>", "()V", "loadInto", "", "providers", "", "", "Lcom/alibaba/android/arouter/facade/model/RouteMeta;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Providers$$device_data_sync implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(@Nullable Map<String, RouteMeta> providers) {
        if (providers == null) {
            return;
        }
        RouteType routeType = RouteType.PROVIDER;
        RouteMeta routeMetaBuild = RouteMeta.build(routeType, DeviceSportServiceImpl.class, "/wsport/DeviceSportServiceImpl", "wsport", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild, "build(...)");
        providers.put("com.heytap.health.device_data_sync.IDeviceSportService", routeMetaBuild);
        RouteMeta routeMetaBuild2 = RouteMeta.build(routeType, WsportServiceImpl.class, "/wsport/IWsportService", "wsport", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild2, "build(...)");
        providers.put("com.heytap.health.device_data_sync.IWsportService", routeMetaBuild2);
        RouteMeta routeMetaBuild3 = RouteMeta.build(routeType, DispatchMessage.class, "/wsport/MessageDispatch", "wsport", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild3, "build(...)");
        providers.put("com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler", routeMetaBuild3);
        RouteMeta routeMetaBuild4 = RouteMeta.build(routeType, DataSyncServiceImpl.class, "/wsport/sporthealth/DataSyncServiceImpl", "wsport", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild4, "build(...)");
        providers.put("com.heytap.health.device_data_sync.IDataSyncService", routeMetaBuild4);
        RouteMeta routeMetaBuild5 = RouteMeta.build(routeType, DeviceWearingStatusImpl.class, "/wearing/watch/DeviceWearStatusService", "wearing", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild5, "build(...)");
        providers.put("com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService", routeMetaBuild5);
        RouteMeta routeMetaBuild6 = RouteMeta.build(routeType, DeviceAccountServiceImpl.class, "/device_data_sync/DeviceAccountServiceImpl", "device_data_sync", null, -1, Integer.MIN_VALUE);
        Intrinsics.checkNotNullExpressionValue(routeMetaBuild6, "build(...)");
        providers.put("com.heytap.health.device_data_sync.IDeviceAccountService", routeMetaBuild6);
    }
}
