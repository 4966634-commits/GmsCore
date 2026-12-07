package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.c36;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/thl;", "Lcom/oplus/aiunit/vision/i6;", "<init>", "()V", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/y5;", "j", "()Lcom/oplus/aiunit/vision/y5;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/c36$c;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/c36;)Lcom/oplus/aiunit/vision/c36$c;", "n", "()Lcom/heytap/health/device_settings/health/SportHealthSetting;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class thl extends i6 {
    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        f2b.o(getTAG(), "build settings pb msg, setting name=STRESS_AUTO_MEASURE_ENABLE value=" + bbo.h(getSwitchEnable()));
        return d5c.h0(getSwitchEnable(), h(deviceModel));
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new thl();
    }

    @Override // com.oplus.aiunit.vision.i6
    @Nullable
    public c36.c m(@NotNull c36 deviceSettings) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        xhl xhlVarB = deviceSettings.B();
        if (xhlVarB != null) {
            return xhlVarB.b();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.i6
    @NotNull
    public SportHealthSetting n() {
        return SportHealthSetting.STRESS_AUTO_MEASURE_ENABLE;
    }
}
