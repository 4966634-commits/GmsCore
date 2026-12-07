package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/x26;", "Lcom/oplus/aiunit/vision/y26;", "Lcom/oplus/aiunit/vision/em0;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "Y5", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceSettingAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceSettingAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ability/DeviceSettingAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,87:1\n38#2,5:88\n38#2,5:93\n*S KotlinDebug\n*F\n+ 1 DeviceSettingAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ability/DeviceSettingAbility$Info\n*L\n71#1:88,5\n78#1:93,5\n*E\n"})
/* loaded from: classes11.dex */
public interface x26 extends y26, em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean Y5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (!uv5Var.S5() || uv5Var.u8()) {
                return false;
            }
            return uv5Var.o8() ? uv5Var.f9(175) : uv5Var.E8(es5.BaseDevice.b.e.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean i() {
        if (this instanceof uv5) {
            return Y5() && ((uv5) this).a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
