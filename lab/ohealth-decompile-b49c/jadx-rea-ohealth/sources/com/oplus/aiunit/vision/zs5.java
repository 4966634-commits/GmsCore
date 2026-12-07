package com.oplus.aiunit.vision;

import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.oplus.aiunit.vision.es5;
import java.util.BitSet;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zs5;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/heytap/health/watchpair/ability/OobeAbility$a;", "Lcom/oplus/aiunit/vision/sck;", "Ljava/util/BitSet;", "q1", "()Ljava/util/BitSet;", "", "T3", "()Z", "w5", "J3", "k5", "s4", "c5", "Q3", "x5", "", "otaVersion", "b1", "(Ljava/lang/String;)Z", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceEntranceAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceEntranceAbility.kt\ncom/heytap/health/device/tab/ability/DeviceEntranceAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,181:1\n38#2,5:182\n38#2,5:187\n38#2,5:192\n38#2,5:197\n38#2,5:202\n38#2,5:207\n38#2,5:212\n31#2,5:217\n38#2,5:222\n*S KotlinDebug\n*F\n+ 1 DeviceEntranceAbility.kt\ncom/heytap/health/device/tab/ability/DeviceEntranceAbility$Info\n*L\n34#1:182,5\n143#1:187,5\n150#1:192,5\n159#1:197,5\n161#1:202,5\n163#1:207,5\n167#1:212,5\n172#1:217,5\n176#1:222,5\n*E\n"})
/* loaded from: classes10.dex */
public interface zs5 extends em0, OobeAbility.a, sck {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean J3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.i8() && uv5Var.f9(120);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Q3() {
        if (this instanceof uv5) {
            return ((uv5) this).S5();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean T3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.D8(es5.BaseDevice.a.b.c)) {
                return true;
            }
            return uv5Var.E8(es5.BaseDevice.b.e.c) && nl0.b(jf8.a()) != RegionUtils.AccountRegion.US;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean b1(String otaVersion) {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.G7()) {
                return true;
            }
            return (uv5Var.n6() || otaVersion == null || otaVersion.length() == 0 || StringsKt.equals(otaVersion, "unknown", false)) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c5() {
        if (this instanceof uv5) {
            return ((uv5) this).F7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean k5() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default BitSet q1() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (!uv5Var.v8()) {
            return new BitSet();
        }
        BitSet bitSet = new BitSet(100);
        if (uv5Var.M()) {
            bitSet.set(56);
            if (vnd.a.c()) {
                bitSet.set(55);
            }
            bitSet.set(58);
            return bitSet;
        }
        UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
        if (deviceInfo != null && deviceInfo.isCurrTerminal() && uv5Var.g9()) {
            bitSet.set(50);
            bitSet.set(49);
            bitSet.set(52);
            bitSet.set(51);
            return bitSet;
        }
        boolean zH = h();
        boolean zF = zH ? lo4.businessApi.f(uv5Var.Y8()) : false;
        if (x5()) {
            bitSet.set(30);
        }
        if (k5()) {
            bitSet.set(82);
        }
        if (J3()) {
            bitSet.set(31);
        }
        if (zH) {
            bitSet.set(84);
        }
        bitSet.set(39);
        bitSet.set(61);
        bitSet.set(62);
        if (W0()) {
            bitSet.set(78);
        }
        if (V()) {
            if (c()) {
                bitSet.set(64);
            } else {
                bitSet.set(77);
            }
        }
        if (J5()) {
            bitSet.set(63);
        }
        if (j5()) {
            bitSet.set(66);
        }
        if (r()) {
            bitSet.set(65);
        }
        if (zF) {
            return bitSet;
        }
        if (uv5Var.I8()) {
            bitSet.set(34);
        }
        if (s4()) {
            bitSet.set(45);
        }
        if (uv5Var.S5()) {
            bitSet.set(83);
        }
        if (!uv5Var.R7() && (E3() || I1())) {
            bitSet.set(43);
        }
        if (z1()) {
            bitSet.set(60);
        }
        if (w5()) {
            bitSet.set(53);
            if (!oi.b.j()) {
                bitSet.set(54);
            }
        }
        bitSet.set(41);
        if (c5()) {
            bitSet.set(32);
        }
        if (Q3()) {
            bitSet.set(85);
        }
        if (!uv5Var.e9()) {
            bitSet.set(38);
        }
        UserDeviceInfo deviceInfo2 = uv5Var.getDeviceInfo();
        String otaVersion = deviceInfo2 != null ? deviceInfo2.getOtaVersion() : null;
        if (b1(otaVersion)) {
            bitSet.set(40);
        }
        if (T3()) {
            bitSet.set(37);
        }
        String model = uv5Var.getModel();
        UserDeviceInfo deviceInfo3 = uv5Var.getDeviceInfo();
        f2b.c("EnreanceAbility", "getDeviceMenu model:" + model + ",otaVersion:" + otaVersion + ",firmwareVersion:" + (deviceInfo3 != null ? deviceInfo3.getFirmwareVersion() : null) + ",supperEntrance:" + bitSet);
        return bitSet;
    }

    default boolean s4() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean w5() {
        if (this instanceof DeviceModel) {
            return ml0.n() && ((DeviceModel) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean x5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (!uv5Var.P7() || uv5Var.R7()) {
                return uv5Var.N7() && !uv5Var.F7();
            }
            return true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
