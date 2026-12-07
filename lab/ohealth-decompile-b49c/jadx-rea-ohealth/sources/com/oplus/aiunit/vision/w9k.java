package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010\u0004¨\u0006)À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/w9k;", "Lcom/oplus/aiunit/vision/em0;", "", "G1", "()Z", "Y", "L2", "G4", "p0", "p4", CmcdData.OBJECT_TYPE_MANIFEST, "u3", "J1", "m2", "D5", "v1", "K4", "", "K", "()Ljava/lang/String;", "verNumber", "", "version", "H0", "(Ljava/lang/String;I)Z", "f5", "I", "e0", "b6", "h0", "()I", "a6", "f4", "l5", "I0", "N2", "Y4", "Q", "X5", "m5", "R", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportHealthAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHealthAbility.kt\ncom/heytap/device/data/sporthealth/ability/SportHealthAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,299:1\n38#2,5:300\n38#2,5:305\n38#2,5:310\n38#2,5:315\n38#2,5:320\n38#2,5:325\n38#2,5:330\n38#2,5:335\n38#2,5:340\n38#2,5:345\n38#2,5:350\n38#2,5:355\n38#2,5:360\n38#2,5:365\n38#2,5:370\n38#2,5:375\n38#2,5:380\n38#2,5:385\n38#2,5:390\n38#2,5:399\n38#2,5:404\n38#2,5:409\n38#2,5:414\n38#2,5:419\n38#2,5:424\n38#2,5:429\n38#2,5:434\n38#2,5:439\n38#2,5:444\n38#2,5:449\n38#2,5:454\n38#2,5:459\n38#2,5:464\n38#2,5:469\n37#3:395\n36#3,3:396\n*S KotlinDebug\n*F\n+ 1 SportHealthAbility.kt\ncom/heytap/device/data/sporthealth/ability/SportHealthAbility\n*L\n16#1:300,5\n20#1:305,5\n24#1:310,5\n28#1:315,5\n32#1:320,5\n39#1:325,5\n44#1:330,5\n51#1:335,5\n55#1:340,5\n59#1:345,5\n78#1:350,5\n90#1:355,5\n102#1:360,5\n114#1:365,5\n121#1:370,5\n128#1:375,5\n145#1:380,5\n149#1:385,5\n153#1:390,5\n198#1:399,5\n207#1:404,5\n213#1:409,5\n220#1:414,5\n227#1:419,5\n234#1:424,5\n241#1:429,5\n245#1:434,5\n253#1:439,5\n259#1:444,5\n265#1:449,5\n271#1:454,5\n280#1:459,5\n285#1:464,5\n294#1:469,5\n178#1:395\n178#1:396,3\n*E\n"})
/* loaded from: classes8.dex */
public interface w9k extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean D5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean G1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.I7() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean G4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getWatch3() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    default boolean H0(@NotNull String verNumber, int version) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(verNumber, "verNumber");
        if (TextUtils.isEmpty(verNumber)) {
            f2b.g("WatchVersionUtil", "isOverThanVersion version is empty");
            return false;
        }
        try {
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) verNumber, new String[]{"_"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length >= 4 && strArr[2].length() > 2) {
                String strSubstring = strArr[2].substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int i = Integer.parseInt(strSubstring);
                f2b.c("WatchVersionUtil", "isSupportAutoSportRecognize:" + verNumber + ",int:" + i);
                if (i >= version) {
                    return true;
                }
            }
        } catch (Exception e) {
            f2b.g("WatchVersionUtil", "isOverThanVersion error=" + e);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean I() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean I0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean J1() {
        if (this instanceof uv5) {
            return ((uv5) this).k9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String K() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.e8() ? "WatchColumbus" : uv5Var.o8() ? "WatchStarRiver" : uv5Var.p8() ? "WatchTaycan" : uv5Var.u8() ? "WatchWuYi" : uv5Var.getWatchSE() ? "Watch3SE" : uv5Var.getWatch3() ? "Watch3" : uv5Var.T7() ? "Watch2" : uv5Var.R7() ? "Watch1" : uv5Var.I7() ? "Heisenberg" : uv5Var.F7() ? "Band" : uv5Var.J7() ? "OnePlus" : uv5Var.j8() ? "WatchFree" : uv5Var.getRealMe() ? "isRealMe" : "Watch3";
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean K4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean L2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getWatch3() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean N2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.e8() && uv5Var.f9(210)) {
                return true;
            }
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Q() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean R() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean X5() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Y() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Y4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.e8() && uv5Var.f9(210)) {
                return true;
            }
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean a6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean b6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.p8()) {
                return true;
            }
            return uv5Var.o8() && uv5Var.f9(180);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean e0() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean f4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.R7()) {
                return false;
            }
            return ((uv5Var.T7() && !uv5Var.i9()) || uv5Var.J7() || uv5Var.j8()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean f5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.M();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int h0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.s8() || uv5Var.i8()) ? 2 : 5;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.p8()) {
                return true;
            }
            return uv5Var.o8() && uv5Var.f9(188);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean m() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean m2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.o8() || uv5Var.p8() || uv5Var.u8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean m5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.e8() && uv5Var.f9(210);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.T7() || uv5Var.getWatchSE();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.I7() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean u3() {
        if (this instanceof uv5) {
            return ((uv5) this).F7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean v1() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.o8() || uv5Var.p8() || uv5Var.u8() || uv5Var.I7()) {
            return true;
        }
        if (!uv5Var.T7()) {
            return false;
        }
        UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
        Intrinsics.checkNotNull(deviceInfo);
        String firmwareVersion = deviceInfo.getFirmwareVersion();
        Intrinsics.checkNotNull(firmwareVersion);
        return H0(firmwareVersion, 60);
    }
}
