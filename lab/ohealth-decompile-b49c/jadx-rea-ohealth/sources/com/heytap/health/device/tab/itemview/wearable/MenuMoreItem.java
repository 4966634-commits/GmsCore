package com.heytap.health.device.tab.itemview.wearable;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.MenuMoreItem;
import com.heytap.health.device_pair.IDevicePairExtService;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.mf1;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vzd;
import com.oplus.aiunit.vision.w07;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u000eR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/MenuMoreItem;", "Lcom/oplus/aiunit/vision/mf1;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "", "r", "()I", "", "data", "V0", "(Lkotlin/Unit;)V", "J0", "()V", "Lcom/oplus/aiunit/vision/w07;", "type", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "", IDeviceEvent.FLAG_MAC, "model", "v0", "(Ljava/lang/String;Ljava/lang/String;)V", "T0", "", "D", "Z", "showPoint", "Lcom/heytap/health/device_pair/IDevicePairExtService;", ExifInterface.LONGITUDE_EAST, "Lkotlin/Lazy;", "U0", "()Lcom/heytap/health/device_pair/IDevicePairExtService;", "pairExtService", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenuMoreItem extends mf1 {

    /* renamed from: D, reason: from kotlin metadata */
    public boolean showPoint;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy pairExtService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuMoreItem(@NotNull DeviceTabAdapterController controller) {
        super("MenuMoreView", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.pairExtService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.y2c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenuMoreItem.X0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IDevicePairExtService U0() {
        return (IDevicePairExtService) this.pairExtService.getValue();
    }

    public static final void W0(MenuMoreItem menuMoreItem, String str) {
        menuMoreItem.U0().I(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IDevicePairExtService X0() {
        Object objNavigation = u1.c().a("/device_pair/DevicePairExtServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_pair.IDevicePairExtService");
        return (IDevicePairExtService) objNavigation;
    }

    @Override // com.oplus.aiunit.vision.rb1
    public void J0() {
        final String mac;
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            return;
        }
        if (this.showPoint && (mac = userDeviceInfoN0.getMac()) != null) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.x2c
                @Override // java.lang.Runnable
                public final void run() {
                    MenuMoreItem.W0(this.i, mac);
                }
            });
            this.showPoint = false;
            Q();
        }
        vzd.a.q(n(), userDeviceInfoN0, k0(userDeviceInfoN0), 200);
    }

    public final void T0() {
        String mac;
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null || (mac = userDeviceInfoN0.getMac()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(n()), fw8.a.e(), null, new MenuMoreItem$checkShowPoint$1(this, mac, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        T0();
        return super.V(type);
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull Unit data) {
        Intrinsics.checkNotNullParameter(data, "data");
        H0().setText(R$string.device_settings_more_function);
        F0().setImageResource(R$drawable.device_settings_ic_icon_more1);
        if (this.showPoint) {
            I0().setVisibility(0);
        } else {
            I0().setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 41;
    }

    @Override // com.oplus.aiunit.vision.k61
    public void v0(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        super.v0(mac, model);
        IDevicePairExtService iDevicePairExtServiceU0 = U0();
        if (iDevicePairExtServiceU0 != null) {
            iDevicePairExtServiceU0.L2(mac);
        }
    }
}
