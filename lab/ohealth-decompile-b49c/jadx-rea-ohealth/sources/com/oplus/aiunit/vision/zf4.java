package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zf4;", "Lcom/oplus/aiunit/vision/fm0;", "", "y5", "()Z", "n3", "v0", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomizeAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomizeAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings/activity/customize/ability/CustomizeAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,45:1\n31#2,5:46\n31#2,5:51\n31#2,5:56\n*S KotlinDebug\n*F\n+ 1 CustomizeAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings/activity/customize/ability/CustomizeAbility\n*L\n26#1:46,5\n34#1:51,5\n42#1:56,5\n*E\n"})
/* loaded from: classes11.dex */
public interface zf4 extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean n3() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).S5();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean v0() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean y5() {
        if (this instanceof DeviceModel) {
            return n3() || v0();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
