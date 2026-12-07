package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watch.notification.impl.fluid.ImageBean;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ'\u0010!\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\fJ\u0019\u0010*\u001a\u0004\u0018\u00010\u00192\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/kwc;", "Lcom/oplus/aiunit/vision/pwc;", "", "q6", "()I", "", "E4", "()Ljava/lang/String;", "l0", "e1", "", "o6", "()Z", "O0", "P1", "n5", "h1", "Z2", "B0", CmcdData.STREAMING_FORMAT_SS, "L3", "N5", "A3", "K3", "Z3", "Landroid/graphics/Bitmap;", "bitmap", "", "j6", "(Landroid/graphics/Bitmap;)[B", "G", "forceLarge", "color", "t5", "(ZLandroid/graphics/Bitmap;I)[B", "j3", "F2", "q4", "Q5", "U2", "Lcom/heytap/health/watch/notification/impl/fluid/ImageBean;", "bean", "L1", "(Lcom/heytap/health/watch/notification/impl/fluid/ImageBean;)Landroid/graphics/Bitmap;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationAbility.kt\ncom/heytap/health/watch/notification/impl/ability/NotificationAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,270:1\n38#2,5:271\n38#2,5:276\n38#2,5:281\n38#2,5:286\n38#2,5:291\n38#2,5:296\n38#2,5:301\n38#2,5:306\n38#2,5:311\n38#2,5:316\n38#2,5:321\n38#2,5:326\n38#2,5:331\n38#2,5:336\n38#2,5:341\n38#2,5:346\n38#2,5:351\n38#2,5:356\n38#2,5:361\n38#2,5:366\n38#2,5:371\n38#2,5:376\n38#2,5:381\n38#2,5:386\n38#2,5:391\n*S KotlinDebug\n*F\n+ 1 NotificationAbility.kt\ncom/heytap/health/watch/notification/impl/ability/NotificationAbility$Info\n*L\n44#1:271,5\n53#1:276,5\n63#1:281,5\n72#1:286,5\n79#1:291,5\n84#1:296,5\n89#1:301,5\n94#1:306,5\n98#1:311,5\n102#1:316,5\n106#1:321,5\n110#1:326,5\n115#1:331,5\n120#1:336,5\n125#1:341,5\n130#1:346,5\n134#1:351,5\n146#1:356,5\n174#1:361,5\n191#1:366,5\n201#1:371,5\n206#1:376,5\n213#1:381,5\n221#1:386,5\n229#1:391,5\n*E\n"})
/* loaded from: classes2.dex */
public interface kwc extends pwc {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean A3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.R7() && !uv5Var.a9()) || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean B0() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String E4() {
        if (this instanceof uv5) {
            Context contextA = jf8.a();
            String string = Intrinsics.areEqual(((uv5) this).o7(), lua.a) ? contextA.getString(com.heytap.health.watch.notification.R$string.mode_smart_weak) : contextA.getString(com.heytap.health.base.R$string.lib_base_long_battery_life_mode);
            Intrinsics.checkNotNullExpressionValue(string, "applyInfo(...)");
            return string;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean F2() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default byte[] G(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            swc swcVar = swc.a;
            Bitmap bitmapQ = swcVar.q(bitmap, q6(), 16.0f);
            return (uv5Var.T7() || uv5Var.getWatch3() || O0()) ? swcVar.e(bitmapQ) : (uv5Var.j8() || uv5Var.I7()) ? swcVar.b(bitmapQ) : swcVar.d(bitmapQ);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean K3() {
        if (this instanceof uv5) {
            return ((uv5) this).J7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r3.equals("D18") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r3.equals("A0") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        if (r3.equals(androidx.exifinterface.media.ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        if (r3.equals("compatRightIcon") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00af, code lost:
    
        return com.oplus.aiunit.vision.swc.a.o(r4.getBitmap(), 32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b6, code lost:
    
        if (r3.equals("externalIcon") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e5, code lost:
    
        return com.oplus.aiunit.vision.swc.a.o(r4.getBitmap(), 48);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r3.equals("compatLeftIcon") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r3.equals("icon") == false) goto L46;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    default Bitmap L1(@NotNull ImageBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String level = bean.getLevel();
        switch (level.hashCode()) {
            case -1386268956:
                break;
            case -799292589:
                break;
            case 65:
                break;
            case 2063:
                break;
            case 2064:
                if (level.equals("A1")) {
                    return swc.a.o(bean.getBitmap(), 64);
                }
                f2b.v("NTF_Ability", "fluidImageToBitmap: " + bean.getLevel() + ",not match config");
                return null;
            case 2157:
                if (level.equals("D1")) {
                    return bean.getSquare() ? swc.a.n(bean.getBitmap(), 84, 112, 10) : swc.a.o(bean.getBitmap(), 84);
                }
                f2b.v("NTF_Ability", "fluidImageToBitmap: " + bean.getLevel() + ",not match config");
                return null;
            case 66917:
                if (level.equals("D12")) {
                    return swc.a.a(bean.getBitmap(), 36);
                }
                f2b.v("NTF_Ability", "fluidImageToBitmap: " + bean.getLevel() + ",not match config");
                return null;
            case 66923:
                break;
            case 3226745:
                break;
            case 1465838274:
                break;
            default:
                f2b.v("NTF_Ability", "fluidImageToBitmap: " + bean.getLevel() + ",not match config");
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean L3() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean N5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.a9() && uv5Var.R7()) || uv5Var.J7() || uv5Var.F7() || uv5Var.getRealMe();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean O0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.S5() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean P1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.S5() && !uv5Var.a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int Q5() {
        if (this instanceof uv5) {
            return ((uv5) this).a0() ? 1 : 2;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean U2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.S5() && !uv5Var.a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Z2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.S5() && uv5Var.a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    default int Z3() {
        return q6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String e1() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        Context contextA = jf8.a();
        if (Intrinsics.areEqual(((uv5) this).o7(), lua.a)) {
            String string = contextA.getString(com.heytap.health.watch.notification.impl.R$string.notification_permission_status);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = contextA.getString(com.heytap.health.watch.notification.impl.R$string.notification_permission_status_1);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean h1() {
        if (this instanceof uv5) {
            return Z2() || B0();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean j3() {
        if (this instanceof uv5) {
            return C0() > 0;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default byte[] j6(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (t6()) {
            swc swcVar = swc.a;
            return swcVar.l(swcVar.o(bitmap, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE));
        }
        if (uv5Var.R7() || uv5Var.F7() || uv5Var.J7() || uv5Var.getRealMe()) {
            swc swcVar2 = swc.a;
            return swcVar2.d(swcVar2.r(bitmap, q6()));
        }
        swc swcVar3 = swc.a;
        Bitmap bitmapO = swcVar3.o(bitmap, q6());
        return (uv5Var.T7() || uv5Var.getWatch3() || O0()) ? swcVar3.e(bitmapO) : (uv5Var.j8() || uv5Var.I7()) ? swcVar3.b(bitmapO) : swcVar3.d(bitmapO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default String l0() {
        if (this instanceof uv5) {
            Context contextA = jf8.a();
            String string = Intrinsics.areEqual(((uv5) this).o7(), lua.a) ? contextA.getString(com.heytap.health.watch.notification.R$string.mode_smart_weak) : contextA.getString(com.heytap.health.base.R$string.lib_base_long_battery_life_mode);
            Intrinsics.checkNotNull(string);
            String string2 = contextA.getString(com.heytap.health.watch.notification.impl.R$string.device_in_stub_settings_not_enable_1, string);
            Intrinsics.checkNotNullExpressionValue(string2, "applyInfo(...)");
            return string2;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean n5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.S5() && uv5Var.a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean o6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.B4() && !uv5Var.a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int q4() {
        if (this instanceof uv5) {
            return ((uv5) this).i8() ? com.heytap.health.watch.notification.impl.R$drawable.notification_fluid_tips_square_unbent : C0() == 2 ? com.heytap.health.watch.notification.impl.R$drawable.fluid_tips : com.heytap.health.watch.notification.impl.R$drawable.notification_fluid_tips_r;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int q6() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (uv5Var.p8() || uv5Var.j8()) {
            return 64;
        }
        if (uv5Var.o8() && uv5Var.f9(FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE)) {
            return 64;
        }
        if (uv5Var.V7() || uv5Var.getWatchSE() || uv5Var.Y7()) {
            return 78;
        }
        if (uv5Var.I7()) {
            return 80;
        }
        return O0() ? 48 : 84;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean s() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.e8() && uv5Var.f9(FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE)) || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default byte[] t5(boolean forceLarge, @NotNull Bitmap bitmap, int color) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this instanceof uv5) {
            int i = forceLarge ? 48 : 32;
            swc swcVar = swc.a;
            return swcVar.e(swcVar.p(bitmap, i, color));
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
