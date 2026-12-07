package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.yng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\tJ'\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/d3c;", "Lcom/oplus/aiunit/vision/mf1;", "Lcom/oplus/aiunit/vision/yng$b;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "j", "", "r", "()I", "data", "R0", "(Lkotlin/Unit;)V", "J0", "", IDeviceEvent.FLAG_MAC, "tag", "", "isShow", "c", "(Ljava/lang/String;Ljava/lang/String;Z)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class d3c extends mf1 implements yng.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3c(@NotNull DeviceTabAdapterController controller) {
        String strD;
        String strB;
        super("MenuOtaItem", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId) || !yng.c().e(currentConnectId)) {
            return;
        }
        pqc.a aVarA = pqc.f().a("redid", 6);
        xq5 xq5VarO0 = o0();
        String str = "";
        pqc.a aVarA2 = aVarA.a("device_model", (xq5VarO0 == null || (strB = xq5VarO0.b()) == null) ? "" : strB).a("device_sku", "");
        xq5 xq5VarO02 = o0();
        if (xq5VarO02 != null && (strD = xq5VarO02.d()) != null) {
            str = strD;
        }
        aVarA2.a("device_soft_version", str).b();
    }

    public static final boolean S0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7() && !applyInfo.Z8();
    }

    public static final boolean T0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7();
    }

    public static final void U0(String str, d3c d3cVar, String str2, boolean z) {
        if (TextUtils.equals("settingsOTARedDot", str)) {
            f2b.c(d3cVar.getMTag(), "onRedDotChanged change " + d7b.a(str2));
            d3cVar.Q();
            if (z) {
                pqc.f().a("redid", 6).b();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rb1
    public void J0() {
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            f2b.g(getMTag(), "itemClick getCurrSelectWearableDevice is null");
            return;
        }
        if (((Boolean) ur5.b(userDeviceInfoN0).a(new Function1() { // from class: com.oplus.aiunit.vision.a3c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(d3c.T0((uv5) obj));
            }
        })).booleanValue() && !userDeviceInfoN0.isConnect()) {
            iin.e(n().getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        if (yng.c().e(userDeviceInfoN0.getMac())) {
            pqc.e().a("redid", 6).a("device_model", userDeviceInfoN0.getModel()).a("device_sku", userDeviceInfoN0.getSku()).a("device_soft_version", userDeviceInfoN0.getOtaVersion()).b();
        }
        vzd.a.t(o(), userDeviceInfoN0, k0(userDeviceInfoN0));
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull Unit data) {
        String mac;
        boolean zE;
        Intrinsics.checkNotNullParameter(data, "data");
        H0().setText(com.heytap.health.device_settings.impl.R$string.device_settings_ota_update_software);
        F0().setImageResource(com.heytap.health.device_settings.impl.R$drawable.device_settings_ic_icon_ota_update);
        if (((Boolean) ur5.b(n0()).a(new Function1() { // from class: com.oplus.aiunit.vision.b3c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(d3c.S0((uv5) obj));
            }
        })).booleanValue()) {
            zE = false;
        } else {
            yng yngVarC = yng.c();
            UserDeviceInfo userDeviceInfoN0 = n0();
            if (userDeviceInfoN0 == null || (mac = userDeviceInfoN0.getMac()) == null) {
                mac = "";
            }
            zE = yngVarC.e(mac);
        }
        G0().setText(zE ? o().getString(com.heytap.health.device_settings.impl.R$string.device_settings_device_new_versiom) : "");
    }

    @Override // com.oplus.aiunit.vision.yng.b
    public void c(@NotNull final String mac, @NotNull final String tag, final boolean isShow) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(tag, "tag");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.c3c
            @Override // java.lang.Runnable
            public final void run() {
                d3c.U0(tag, this, mac, isShow);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void i() {
        super.i();
        yng.c().a(this);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void j() {
        super.j();
        yng.c().f(this);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 40;
    }
}
