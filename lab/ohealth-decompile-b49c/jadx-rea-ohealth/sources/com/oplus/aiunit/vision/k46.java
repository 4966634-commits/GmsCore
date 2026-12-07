package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/k46;", "", "<init>", "()V", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "oobeStatusBean", "Lcom/oplus/aiunit/vision/i46;", "deviceStatusCallback", "", "c", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "b", "()Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "oobeStatusList", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceStatusHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceStatusHelper.kt\ncom/heytap/health/devicemanager/manager/DeviceStatusHelperImpl\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,64:1\n17#2,9:65\n*S KotlinDebug\n*F\n+ 1 DeviceStatusHelper.kt\ncom/heytap/health/devicemanager/manager/DeviceStatusHelperImpl\n*L\n47#1:65,9\n*E\n"})
/* loaded from: classes10.dex */
public final class k46 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy oobeStatusList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.j46
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return k46.d();
        }
    });

    public static final LocKDMHashSet d() {
        return new LocKDMHashSet();
    }

    public final LocKDMHashSet<String> b() {
        return (LocKDMHashSet) this.oobeStatusList.getValue();
    }

    public void c(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        LocKDMHashSet<String> locKDMHashSetB = b();
        try {
            locKDMHashSetB.writeLock();
            String mac = oobeStatusBean.getMac();
            if (!oobeStatusBean.isConnect()) {
                b().remove(mac);
                Intrinsics.checkNotNull(mac);
                deviceStatusCallback.a(mac);
            } else if (oobeStatusBean.isOobeFinish()) {
                Intrinsics.checkNotNull(mac);
                deviceStatusCallback.b(mac, b().contains(mac), true);
            } else {
                b().add(mac);
                Intrinsics.checkNotNull(mac);
                deviceStatusCallback.b(mac, true, false);
            }
            Unit unit = Unit.INSTANCE;
            locKDMHashSetB.writeUnLock();
        } catch (Throwable th) {
            locKDMHashSetB.writeUnLock();
            throw th;
        }
    }
}
