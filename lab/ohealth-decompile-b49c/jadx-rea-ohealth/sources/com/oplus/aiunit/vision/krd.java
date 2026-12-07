package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\n¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/krd;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/String;", "", "K1", "()Z", "a5", "getDeviceUniqueId", "N4", "l1", "B1", "X3", "", "A5", "()I", "B3", "e5", "f", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOtaAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtaAbility.kt\ncom/heytap/health/device/ota/ability/OtaAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,139:1\n38#2,5:140\n38#2,5:145\n38#2,5:150\n38#2,5:155\n38#2,5:160\n38#2,5:165\n38#2,5:170\n38#2,5:175\n38#2,5:180\n38#2,5:185\n38#2,5:190\n38#2,5:195\n38#2,5:200\n38#2,5:205\n*S KotlinDebug\n*F\n+ 1 OtaAbility.kt\ncom/heytap/health/device/ota/ability/OtaAbility\n*L\n33#1:140,5\n37#1:145,5\n61#1:150,5\n68#1:155,5\n75#1:160,5\n82#1:165,5\n94#1:170,5\n98#1:175,5\n105#1:180,5\n112#1:185,5\n119#1:190,5\n123#1:195,5\n131#1:200,5\n135#1:205,5\n*E\n"})
/* loaded from: classes10.dex */
public interface krd extends em0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/krd$a;", "", "<init>", "()V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.krd$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int A5() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c) ? com.heytap.health.deviceota.R$string.device_ota_auto_install_tip2 : com.heytap.health.deviceota.R$string.device_ota_auto_install_tip;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean B1() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean B3() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean K1() {
        if (this instanceof uv5) {
            return !((uv5) this).F7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean N4() {
        if (this instanceof uv5) {
            return ((uv5) this).P7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String T() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (!uv5Var.Z8()) {
            return "status_disconnection_mode";
        }
        if (uv5Var.T7() || uv5Var.getWatch3()) {
            return uv5Var.a9() ? "status_low_smart_mode" : "status_high_smart_mode";
        }
        if (uv5Var.a9()) {
            return "status_stub_mode";
        }
        if (uv5Var.b9()) {
            return "status_normal_mode";
        }
        f2b.v("OtaAbility", "error status in ble");
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean X3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.J7() || uv5Var.j8() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default DevicePageType a() {
        if (this instanceof uv5) {
            return ((uv5) this).s7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean a5() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean e5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.e8() && u3p.a(uv5Var.Y8(), FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE)) || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    default String getDeviceUniqueId() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (uv5Var.P7()) {
            UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
            if (deviceInfo != null) {
                return deviceInfo.getRm();
            }
            return null;
        }
        UserDeviceInfo deviceInfo2 = uv5Var.getDeviceInfo();
        if (deviceInfo2 != null) {
            return deviceInfo2.getDeviceSn();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l1() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
