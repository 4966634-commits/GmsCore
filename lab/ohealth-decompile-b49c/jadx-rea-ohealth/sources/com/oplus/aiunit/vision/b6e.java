package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/b6e;", "", "<init>", "()V", "", "model", "Lcom/oplus/aiunit/vision/y5e;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/y5e;", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/x5e;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/x5e;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/oplus/aiunit/vision/x5e;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b6e {

    @NotNull
    public static final b6e a = new b6e();

    @JvmStatic
    @NotNull
    public static final x5e a(@Nullable UserDeviceInfo deviceInfo) {
        return new z5e(deviceInfo);
    }

    @JvmStatic
    @NotNull
    public static final x5e b(@Nullable String mac) {
        return new z5e(w56.b(mac));
    }

    @JvmStatic
    @NotNull
    public static final y5e c(@Nullable String model) {
        return new a6e(model);
    }
}
