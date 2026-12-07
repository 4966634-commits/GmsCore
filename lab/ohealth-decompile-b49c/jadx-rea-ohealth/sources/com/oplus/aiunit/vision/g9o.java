package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.international.BuildConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/g9o;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "Lkotlin/Pair;", "b", "()Lkotlin/Pair;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class g9o {

    @NotNull
    public static final g9o a = new g9o();

    public final boolean a() {
        Object packageName = jf8.a().getPackageName();
        if (packageName == null) {
            packageName = Boolean.FALSE;
        }
        return Intrinsics.areEqual(packageName, BuildConfig.APPLICATION_ID);
    }

    @NotNull
    public final Pair<Boolean, Boolean> b() {
        UserDeviceInfo userDeviceInfoJ = ly8.j();
        String mac = userDeviceInfoJ != null ? userDeviceInfoJ.getMac() : null;
        if (mac != null) {
            return new Pair<>(Boolean.TRUE, Boolean.valueOf(qk9.a(mac).K0()));
        }
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }
}
