package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0004¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/rtb;", "Lcom/oplus/aiunit/vision/em0;", "", "Y0", "()Z", "X0", "f3", "g", ExifInterface.LONGITUDE_EAST, "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualAbility.kt\ncom/heytap/health/menstrual_period/device/MenstrualAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,52:1\n38#2,5:53\n38#2,5:58\n38#2,5:63\n*S KotlinDebug\n*F\n+ 1 MenstrualAbility.kt\ncom/heytap/health/menstrual_period/device/MenstrualAbility\n*L\n20#1:53,5\n42#1:58,5\n49#1:63,5\n*E\n"})
/* loaded from: classes10.dex */
public interface rtb extends em0 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/rtb$a;", "", "<init>", "()V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.rtb$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    default boolean E() {
        return !rq5.a(lo4.managerApi.getCurrActiveMac()).r3(24);
    }

    default boolean X0() {
        boolean zY0 = Y0();
        boolean zE = E();
        f2b.o("MenstrualAbility", "isSupportMenstrualFunc support:" + zY0 + ", uninstalled:" + zE);
        return zY0 && !zE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Y0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.o8() || uv5Var.e8() || uv5Var.p8()) {
                return true;
            }
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean f3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean g() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
