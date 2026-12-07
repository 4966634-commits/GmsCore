package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/gy2;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/ey2;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ey2;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/oplus/aiunit/vision/ey2;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class gy2 {

    @NotNull
    public static final gy2 a = new gy2();

    @JvmStatic
    @NotNull
    public static final ey2 a(@Nullable UserDeviceInfo deviceInfo) {
        return new fy2(deviceInfo);
    }

    @JvmStatic
    @NotNull
    public static final ey2 b(@Nullable String mac) {
        return new fy2(w56.b(mac));
    }
}
