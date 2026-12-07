package com.heytap.health.devicemanager.manager;

import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.oplus.aiunit.vision.i46;
import com.oplus.aiunit.vision.k46;
import com.oplus.aiunit.vision.lo4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J \u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/devicemanager/manager/DevicePairHelper;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Lcom/oplus/aiunit/vision/i46;", "", "<init>", "()V", "value", "", "c", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", "", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "Lcom/heytap/health/devicemanager/manager/DevicePairHelper$a;", "callback", "e", "(Lcom/heytap/health/devicemanager/manager/DevicePairHelper$a;)V", "f", "oobeStatusBean", "deviceStatusCallback", "d", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", "k", "Lcom/heytap/health/devicemanager/manager/DevicePairHelper$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevicePairHelper implements Observer<OobeStatusBean>, i46 {

    @NotNull
    public static final DevicePairHelper j;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public static a callback;
    public final /* synthetic */ k46 i = new k46();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/devicemanager/manager/DevicePairHelper$a;", "", "", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull String mac);

        void b(@NotNull String mac, boolean isReset, boolean isOobeFinish);
    }

    static {
        DevicePairHelper devicePairHelper = new DevicePairHelper();
        j = devicePairHelper;
        lo4.devicePrimary.nodeApi.c().observeForever(devicePairHelper);
    }

    private DevicePairHelper() {
    }

    @Override // com.oplus.aiunit.vision.i46
    public void a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        a aVar = callback;
        if (aVar != null) {
            aVar.a(mac);
        }
    }

    @Override // com.oplus.aiunit.vision.i46
    public void b(@NotNull String mac, boolean isReset, boolean isOobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        a aVar = callback;
        if (aVar != null) {
            aVar.b(mac, isReset, isOobeFinish);
        }
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull OobeStatusBean value) {
        Intrinsics.checkNotNullParameter(value, "value");
        d(value, this);
    }

    public void d(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        this.i.c(oobeStatusBean, deviceStatusCallback);
    }

    public final void e(@NotNull a callback2) {
        Intrinsics.checkNotNullParameter(callback2, "callback");
        callback = callback2;
    }

    public final void f(@Nullable a callback2) {
        if (callback2 == null || callback == callback2) {
            callback = null;
        }
    }
}
