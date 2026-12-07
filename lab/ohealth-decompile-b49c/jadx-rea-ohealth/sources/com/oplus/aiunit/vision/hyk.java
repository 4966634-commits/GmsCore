package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.c36;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/hyk;", "Lcom/oplus/aiunit/vision/i6;", "<init>", "()V", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/c36$c;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/c36;)Lcom/oplus/aiunit/vision/c36$c;", "n", "()Lcom/heytap/health/device_settings/health/SportHealthSetting;", "Lcom/oplus/aiunit/vision/y5;", "j", "()Lcom/oplus/aiunit/vision/y5;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class hyk extends i6 {
    public static final MessageEvent s(hyk hykVar, String str, boolean z) {
        if (z) {
            MessageEvent messageEventH = d5c.h(hykVar.getSwitchEnable());
            Intrinsics.checkNotNullExpressionValue(messageEventH, "getAutoPauseSportMessageForBand(...)");
            return messageEventH;
        }
        MessageEvent messageEventG = d5c.g(hykVar.getSwitchEnable(), hykVar.h(str));
        Intrinsics.checkNotNullExpressionValue(messageEventG, "getAutoPauseSportMessage(...)");
        return messageEventG;
    }

    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull final String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_PAUSE_SPORT_ENABLE value=" + bbo.h(getSwitchEnable()));
        return apk.a(lo4.managerApi.getCurrentConnectId()).t1(new Function1() { // from class: com.oplus.aiunit.vision.gyk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hyk.s(this.i, deviceModel, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new hyk();
    }

    @Override // com.oplus.aiunit.vision.i6
    @Nullable
    public c36.c m(@NotNull c36 deviceSettings) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        return deviceSettings.v();
    }

    @Override // com.oplus.aiunit.vision.i6
    @NotNull
    public SportHealthSetting n() {
        return SportHealthSetting.AUTO_PAUSE_SPORT_ENABLE;
    }
}
