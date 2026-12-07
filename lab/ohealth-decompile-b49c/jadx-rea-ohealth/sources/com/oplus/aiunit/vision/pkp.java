package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0007J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0007J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0007J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0007J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0007J\u0017\u0010(\u001a\n '*\u0004\u0018\u00010\t0\tH\u0016¢\u0006\u0004\b(\u0010\u001dJ\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0007J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0007¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pkp;", "Lcom/oplus/aiunit/vision/em0;", "", "f", "()I", "", "t2", "()Z", CmcdData.STREAM_TYPE_LIVE, "", "firmwareVersion", "V2", "(Ljava/lang/String;)Z", "l2", "wfUnique", "V0", "(Ljava/lang/String;Ljava/lang/String;)Z", "N", "D3", "H4", "u1", "L", "isConnected", "b2", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "d1", "Z1", "()Ljava/lang/String;", "m1", "n1", "j", "x2", "s1", "A2", "Y2", "u6", "W5", "kotlin.jvm.PlatformType", "B5", "E2", "F4", "e2", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWfAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WfAbility.kt\ncom/heytap/health/watch/ability/WfAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,473:1\n38#2,5:474\n38#2,5:479\n38#2,5:484\n38#2,5:489\n38#2,5:494\n38#2,5:499\n38#2,5:504\n38#2,5:509\n38#2,5:514\n38#2,5:519\n38#2,5:524\n38#2,5:529\n38#2,5:534\n38#2,5:539\n31#2,5:544\n38#2,5:549\n31#2,5:554\n38#2,5:559\n38#2,5:564\n38#2,5:569\n38#2,5:574\n38#2,5:579\n38#2,5:584\n38#2,5:589\n38#2,5:594\n38#2,5:599\n31#2,5:604\n38#2,5:609\n38#2,5:614\n38#2,5:619\n38#2,5:624\n38#2,5:629\n*S KotlinDebug\n*F\n+ 1 WfAbility.kt\ncom/heytap/health/watch/ability/WfAbility$Info\n*L\n73#1:474,5\n83#1:479,5\n89#1:484,5\n97#1:489,5\n101#1:494,5\n108#1:499,5\n124#1:504,5\n147#1:509,5\n151#1:514,5\n155#1:519,5\n159#1:524,5\n164#1:529,5\n169#1:534,5\n181#1:539,5\n189#1:544,5\n193#1:549,5\n200#1:554,5\n209#1:559,5\n215#1:564,5\n225#1:569,5\n229#1:574,5\n262#1:579,5\n295#1:584,5\n337#1:589,5\n344#1:594,5\n349#1:599,5\n354#1:604,5\n358#1:609,5\n367#1:614,5\n371#1:619,5\n376#1:624,5\n387#1:629,5\n*E\n"})
/* loaded from: classes2.dex */
public interface pkp extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean A2() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default String B5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return W5() ? p6b.b(uv5Var.Y8()) : p6b.a(uv5Var.Y8());
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean D3() {
        if (this instanceof uv5) {
            return !t2();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean E2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.s8() || uv5Var.i8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean F4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.i8() && u3p.a(uv5Var.Y8(), 120);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean H4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c)) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean L() {
        if (this instanceof uv5) {
            return ((uv5) this).p8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean N() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return l() || uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean V0(@NotNull String firmwareVersion, @NotNull String wfUnique) {
        Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        hnp.a("WfAbility", "isPhotoOnFormatAlbum firmwareVersion " + firmwareVersion + " wfUnique " + wfUnique);
        return uv5Var.p8() ? TextUtils.equals(wfUnique, "a2bba1a3480548f023cf806dfd39c49b") : uv5Var.o8() && TextUtils.equals(wfUnique, "1078a089f16ea3529ab277c30a47ccf7") && ut7.d(firmwareVersion, 172);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean V2(@NotNull String firmwareVersion) {
        Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (ut7.d(firmwareVersion, 85) && l()) || uv5Var.o8() || uv5Var.p8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean W5() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.R7() || deviceModel.J7() || deviceModel.getRealMe() || deviceModel.getWatchStar() || deviceModel.T7();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Y2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.i8()) {
                return true;
            }
            return uv5Var.s8() && uv5Var.f9(60);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String Z1() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return (deviceModel.P7() || deviceModel.j8()) ? "1" : (deviceModel.F7() || deviceModel.I7()) ? "2" : (deviceModel.J7() || deviceModel.e8() || deviceModel.D8(es5.BaseDevice.a.c.c)) ? "3" : "";
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default DevicePageType a() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).s7();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int b2() {
        if (this instanceof uv5) {
            return l() ? com.heytap.health.watch.watchface.R$string.watch_face_wearos_disconnect_error_tips : com.heytap.health.watch.watchface.R$string.watch_face_disconnect_error_tips;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int d1() {
        if (this instanceof uv5) {
            return (l() || ((uv5) this).D8(es5.BaseDevice.a.c.c)) ? 10 : 1;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean e2() {
        if (this instanceof uv5) {
            return ((uv5) this).i8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int f() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.Z8()) {
                return !uv5Var.b9() ? 2 : 0;
            }
            return 1;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean isConnected() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        if (!l()) {
            return lo4.managerApi.isCurrentConnected();
        }
        ip4 ip4Var = lo4.managerApi;
        hnp.a("WfAbility", "isWearOsBtConnecte " + ip4Var.isCurrentConnected());
        return ip4Var.isCurrentConnected();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String j() {
        String quantityString;
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        try {
            quantityString = uv5Var.u8() ? jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_complications_power_warning_tip_message, 2, "2") : uv5Var.b8() ? jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_complications_power_warning_tip_message, 2, "1-1.5") : jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_complications_power_warning_tip_message, 2, "1.5-2");
        } catch (Exception e) {
            hnp.g("WfAbility", "getComplicationPowerTip exception " + e);
            quantityString = "";
        }
        Intrinsics.checkNotNullExpressionValue(quantityString, "applyInfo(...)");
        return quantityString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l() {
        if (this instanceof uv5) {
            return ((uv5) this).S5();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l2(@NotNull String firmwareVersion) {
        Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        hnp.a("WfAbility", "isSupportPhotoOnFormatAlbum firmwareVersion " + firmwareVersion);
        if (uv5Var.p8()) {
            return true;
        }
        if (uv5Var.o8()) {
            return ut7.d(firmwareVersion, 172);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean m1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7() || l() || uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean n1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.i8() && uv5Var.f9(120);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String s1() throws Resources.NotFoundException {
        String quantityString;
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (Intrinsics.areEqual(uv5Var.o7(), j3b.a)) {
            try {
                quantityString = uv5Var.u8() ? jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_long_battery_power_tips, 2, "1-2") : uv5Var.b8() ? jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_long_battery_power_tips, 2, "1-1.5") : jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_long_battery_power_tips, 2, "1.5-2");
            } catch (Exception e) {
                hnp.g("WfAbility", "getWfHighPowerTip exception " + e);
                quantityString = "";
            }
        } else {
            quantityString = jf8.a().getResources().getString(com.heytap.health.watch.watchface.R$string.watch_face_high_power_tips);
        }
        Intrinsics.checkNotNullExpressionValue(quantityString, "applyInfo(...)");
        return quantityString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean t2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (l() || uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c)) {
                return false;
            }
            return (uv5Var.I7() && nl0.c()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean u1() {
        if (this instanceof uv5) {
            return ((uv5) this).a9() && l();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean u6() {
        if (this instanceof uv5) {
            return ((uv5) this).i8() && nl0.b(jf8.a()) != RegionUtils.AccountRegion.RU;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String x2() {
        String quantityString;
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        try {
            quantityString = uv5Var.u8() ? jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_power_warning_tip_message, 2, "2") : uv5Var.b8() ? jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_power_warning_tip_message, 2, "1-1.5") : jf8.a().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_power_warning_tip_message, 2, "1.5-2");
        } catch (Exception e) {
            hnp.g("WfAbility", "getWfComplicationPowerTip exception " + e);
            quantityString = "";
        }
        Intrinsics.checkNotNullExpressionValue(quantityString, "applyInfo(...)");
        return quantityString;
    }
}
