package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/cj0;", "Lcom/oplus/aiunit/vision/em0;", "", "g5", "()Z", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "", "f", "()I", "Q1", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppStoreAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppStoreAbility.kt\ncom/heytap/health/device_app_store/impl/appstore/ability/AppStoreAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,50:1\n31#2,5:51\n31#2,5:56\n38#2,5:61\n38#2,5:66\n*S KotlinDebug\n*F\n+ 1 AppStoreAbility.kt\ncom/heytap/health/device_app_store/impl/appstore/ability/AppStoreAbility\n*L\n29#1:51,5\n33#1:56,5\n37#1:61,5\n47#1:66,5\n*E\n"})
/* loaded from: classes10.dex */
public interface cj0 extends em0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/cj0$a;", "", "<init>", "()V", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.cj0$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Q1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getWatch3() || uv5Var.getWatchSE();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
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
    default boolean g5() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).R7();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
