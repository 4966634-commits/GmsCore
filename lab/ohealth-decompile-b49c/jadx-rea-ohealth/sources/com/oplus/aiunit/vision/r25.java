package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.oplus.aiunit.vision.es5;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u000fJ\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u000fJ\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u000fJ\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\u000f¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/r25;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/pq5;", "", "", "i4", "()Ljava/util/List;", "appPackageConstant", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "installAppSet", "", "V3", "(ILjava/util/HashSet;)Z", ExifInterface.LONGITUDE_WEST, "()Z", "d5", "v5", "u2", "v4", "p2", "l4", "L4", "A1", "m6", "J", "O4", "h3", "k4", "P", "e6", "w", "B", "a4", "c2", "d3", "p3", UserInfo.SEX_FEMALE, "Z4", "y2", "L0", "c", "E5", "F1", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataSyncListAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSyncListAbility.kt\ncom/heytap/device/data/sporthealth/ability/DataSyncListAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,352:1\n38#2,5:353\n38#2,5:358\n38#2,5:363\n38#2,5:368\n38#2,5:373\n38#2,5:378\n38#2,5:383\n38#2,5:388\n38#2,5:393\n38#2,5:398\n38#2,5:403\n38#2,5:408\n38#2,5:413\n38#2,5:418\n38#2,5:423\n38#2,5:428\n38#2,5:433\n38#2,5:438\n38#2,5:443\n38#2,5:448\n38#2,5:453\n38#2,5:458\n38#2,5:463\n38#2,5:468\n38#2,5:473\n38#2,5:478\n38#2,5:483\n38#2,5:488\n38#2,5:493\n38#2,5:498\n38#2,5:503\n*S KotlinDebug\n*F\n+ 1 DataSyncListAbility.kt\ncom/heytap/device/data/sporthealth/ability/DataSyncListAbility\n*L\n29#1:353,5\n199#1:358,5\n204#1:363,5\n209#1:368,5\n214#1:373,5\n219#1:378,5\n224#1:383,5\n229#1:388,5\n234#1:393,5\n239#1:398,5\n245#1:403,5\n250#1:408,5\n255#1:413,5\n260#1:418,5\n265#1:423,5\n270#1:428,5\n275#1:433,5\n280#1:438,5\n285#1:443,5\n290#1:448,5\n295#1:453,5\n300#1:458,5\n305#1:463,5\n310#1:468,5\n315#1:473,5\n320#1:478,5\n325#1:483,5\n330#1:488,5\n335#1:493,5\n340#1:498,5\n348#1:503,5\n*E\n"})
/* loaded from: classes8.dex */
public interface r25 extends em0, pq5 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean A1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.R7() && uv5Var.b9()) || uv5Var.I7() || uv5Var.J7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean B() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean E5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean F() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean F1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean J() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.j8()) {
                return true;
            }
            return uv5Var.R7() && uv5Var.b9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean L0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.m9() && uv5Var.b9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean L4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.F7()) {
                return true;
            }
            return (uv5Var.R7() && uv5Var.b9()) || uv5Var.j8() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.J7() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean O4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.I7() || uv5Var.u8() || uv5Var.o8()) {
                return true;
            }
            return (uv5Var.p8() && uv5Var.b9()) || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean P() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean V3(int appPackageConstant, @Nullable HashSet<Integer> installAppSet) {
        if (this instanceof uv5) {
            if (installAppSet != null) {
                return installAppSet.contains(Integer.valueOf(appPackageConstant));
            }
            return true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean W() {
        if (this instanceof uv5) {
            return ((uv5) this).v8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Z4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.o8()) {
                return true;
            }
            return (uv5Var.p8() && uv5Var.b9()) || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean a4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean d3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean d5() {
        if (this instanceof uv5) {
            return ((uv5) this).v8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean e6() {
        if (this instanceof uv5) {
            return ((uv5) this).I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean h3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default List<Integer> i4() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        ArrayList arrayList = new ArrayList();
        if (uv5Var.M()) {
            arrayList.add(1);
            arrayList.add(34);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(23);
            arrayList.add(20);
            arrayList.add(5);
            return arrayList;
        }
        if (uv5Var.e9()) {
            f2b.g("Data-Sync", "Device is family device, sync data not support");
            return arrayList;
        }
        AppListBean appListBeanFindDeviceAppListByMac = lo4.businessApi.findDeviceAppListByMac(uv5Var.Y8());
        HashSet<Integer> installAppSet = appListBeanFindDeviceAppListByMac != null ? appListBeanFindDeviceAppListByMac.getInstallAppSet() : null;
        if (W() && V3(10, installAppSet)) {
            arrayList.add(1);
        }
        if (d5() && V3(12, installAppSet)) {
            arrayList.add(2);
        }
        if (p2() && V3(17, installAppSet)) {
            arrayList.add(3);
        }
        if (l4() && V3(16, installAppSet)) {
            arrayList.add(4);
        }
        if (A1() && V3(12, installAppSet)) {
            arrayList.add(6);
        }
        if (v5() && V3(10, installAppSet)) {
            arrayList.add(7);
        }
        if (v4() && V3(10, installAppSet)) {
            arrayList.add(34);
        }
        if (m6() && V3(19, installAppSet)) {
            arrayList.add(8);
        }
        if (O4() && V3(18, installAppSet)) {
            arrayList.add(10);
        }
        if (u2() && V3(10, installAppSet)) {
            arrayList.add(11);
        }
        if (h3() && V3(12, installAppSet)) {
            arrayList.add(13);
        }
        if (k4() && V3(12, installAppSet)) {
            arrayList.add(14);
        }
        if (P()) {
            arrayList.add(15);
        }
        if (e6() && V3(12, installAppSet)) {
            arrayList.add(16);
        }
        if (w()) {
            arrayList.add(17);
        }
        if (B() && V3(11, installAppSet)) {
            arrayList.add(18);
        }
        if (a4() && V3(16, installAppSet)) {
            arrayList.add(19);
        }
        if (c2() && V3(17, installAppSet)) {
            arrayList.add(20);
        }
        if (d3() && V3(17, installAppSet)) {
            arrayList.add(21);
        }
        if (p3() && V3(17, installAppSet)) {
            arrayList.add(22);
        }
        if (F() && V3(17, installAppSet)) {
            arrayList.add(23);
        }
        if (Z4() && V3(15, installAppSet)) {
            arrayList.add(24);
        }
        if (y2() && V3(23, installAppSet)) {
            arrayList.add(28);
            arrayList.add(29);
        }
        if (c() && V3(19, installAppSet)) {
            arrayList.add(32);
            arrayList.add(33);
        }
        if (E5() && V3(33, installAppSet)) {
            arrayList.add(35);
            arrayList.add(36);
        }
        if (J() && V3(11, installAppSet)) {
            arrayList.add(9);
        }
        if (L4() && V3(11, installAppSet)) {
            arrayList.add(5);
        }
        if (L0() && V3(13, installAppSet)) {
            arrayList.add(12);
        }
        if (arrayList.isEmpty()) {
            f2b.g("Data-Sync", "Device type not support, dataType=null");
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean k4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.F7() || uv5Var.j8() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.J7() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean m6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.J7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p2() {
        if (this instanceof uv5) {
            return ((uv5) this).v8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean u2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean v4() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean v5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.v8() && !uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean w() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return ((uv5Var.u8() || uv5Var.o8() || uv5Var.p8()) && uv5Var.b9()) || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean y2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.n8() || uv5Var.d8() || uv5Var.p8() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
