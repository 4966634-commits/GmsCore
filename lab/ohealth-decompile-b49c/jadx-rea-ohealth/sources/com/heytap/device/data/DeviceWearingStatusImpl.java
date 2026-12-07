package com.heytap.device.data;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.device.data.DeviceWearingStatusImpl;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService;
import com.heytap.health.protocol.dm.DMProto$WearingStatus;
import com.oplus.aiunit.vision.b7p;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.x66;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/wearing/watch/DeviceWearStatusService")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/device/data/DeviceWearingStatusImpl;", "Lcom/heytap/health/device_data_sync/data_sync/IDeviceWearStatusService;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ci3;", "", "callback", "", "n0", "(Lcom/oplus/aiunit/vision/ci3;)V", "Lcom/oplus/aiunit/vision/b7p;", "listener", "d4", "(Lcom/oplus/aiunit/vision/b7p;)V", "o2", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DeviceWearingStatusImpl implements IDeviceWearStatusService {
    public static final void J2(ci3 ci3Var) throws InterruptedException {
        DMProto$WearingStatus dMProto$WearingStatusF = x66.c().f();
        Intrinsics.checkNotNullExpressionValue(dMProto$WearingStatusF, "loadDeviceWearingStatus(...)");
        ci3Var.onResult(Integer.valueOf(dMProto$WearingStatusF.getState()));
    }

    @Override // com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService
    public void d4(@NotNull b7p listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        x66.c().b(listener);
    }

    @Override // com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService, com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
        super.init(context);
    }

    @Override // com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService
    public void n0(@NotNull final ci3<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.v66
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                DeviceWearingStatusImpl.J2(callback);
            }
        });
    }

    @Override // com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService
    public void o2(@NotNull b7p listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        x66.c().g(listener);
    }
}
