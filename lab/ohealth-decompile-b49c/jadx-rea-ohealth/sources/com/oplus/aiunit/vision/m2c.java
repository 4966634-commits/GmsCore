package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/m2c;", "Lcom/oplus/aiunit/vision/mf1;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "", "r", "()I", "", "data", "O0", "(Lkotlin/Unit;)V", "J0", "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class m2c extends mf1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2c(@NotNull DeviceTabAdapterController controller) {
        super("MenuCalendarView", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    @Override // com.oplus.aiunit.vision.rb1
    public void J0() {
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 != null) {
            vzd.a.h(o(), userDeviceInfoN0);
        } else {
            f2b.g(getMTag(), "itemClick not find device");
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull Unit data) {
        Intrinsics.checkNotNullParameter(data, "data");
        H0().setText(com.heytap.health.device_settings.impl.R$string.device_settings_calender_manager);
        F0().setImageResource(com.heytap.health.device_settings.impl.R$drawable.device_settings_ic_icon_calendar);
        G0().setText("");
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 43;
    }
}
