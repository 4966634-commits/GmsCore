package com.oplus.aiunit.vision;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.lf1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/l3c;", "Lcom/oplus/aiunit/vision/mf1;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "", "J0", "()V", "", "r", "()I", "data", "O0", "(Lkotlin/Unit;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class l3c extends mf1 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/l3c$a", "Lcom/oplus/aiunit/vision/lf1$a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements lf1.a {
        public final /* synthetic */ UserDeviceInfo a;

        public a(UserDeviceInfo userDeviceInfo) {
            this.a = userDeviceInfo;
        }

        @Override // com.oplus.aiunit.vision.lf1.a
        public void a() {
            u1.c().a("/app/MainActivity").withString("unbinded_node_id", this.a.getMac()).navigation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3c(@NotNull DeviceTabAdapterController controller) {
        super("MenuUnbindItem", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    @Override // com.oplus.aiunit.vision.rb1
    public void J0() {
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 != null) {
            yyn yynVar = new yyn((AppCompatActivity) n());
            yynVar.a(new a(userDeviceInfoN0));
            yynVar.x(userDeviceInfoN0.getMac(), userDeviceInfoN0.getModel(), false);
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull Unit data) {
        Intrinsics.checkNotNullParameter(data, "data");
        H0().setText(com.heytap.health.device_settings.impl.R$string.settings_unbind_text_01);
        F0().setImageResource(com.heytap.health.device_settings.impl.R$drawable.device_settings_unbind);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 49;
    }
}
