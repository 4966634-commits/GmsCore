package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.c36;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/qrg;", "Lcom/oplus/aiunit/vision/k7;", "<init>", "()V", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/c36$g;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/c36;)Lcom/oplus/aiunit/vision/c36$g;", "o", "()Lcom/heytap/health/device_settings/health/SportHealthSetting;", "Lcom/oplus/aiunit/vision/y5;", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "value", "e", "I", "n", "()I", TtmlNode.TAG_P, "(I)V", "settingValue", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class qrg extends k7 {

    /* renamed from: e, reason: from kotlin metadata */
    public int settingValue = 1380;

    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        f2b.o(getTAG(), "build settings pb msg, setting name=NAP_REGULAREARLYBEDTIME value=" + bbo.s(getSettingValue()));
        return d5c.X(getSettingValue());
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new qrg();
    }

    @Override // com.oplus.aiunit.vision.k7
    @Nullable
    public c36.g m(@NotNull c36 deviceSettings) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        return deviceSettings.p();
    }

    @Override // com.oplus.aiunit.vision.k7
    /* renamed from: n, reason: from getter */
    public int getSettingValue() {
        return this.settingValue;
    }

    @Override // com.oplus.aiunit.vision.k7
    @NotNull
    public SportHealthSetting o() {
        return SportHealthSetting.NAP_REGULAREARLYBEDTIME;
    }

    @Override // com.oplus.aiunit.vision.k7
    public void p(int i) {
        if (i > 0) {
            this.settingValue = i;
        }
    }
}
