package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.c36;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\"\u0010.\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/hrd;", "Lcom/oplus/aiunit/vision/i6;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/c36$c;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/c36;)Lcom/oplus/aiunit/vision/c36$c;", "n", "()Lcom/heytap/health/device_settings/health/SportHealthSetting;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "Lcom/oplus/aiunit/vision/y5;", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "e", "Z", "t", "()Z", "setAutoStopAudioFileEnable", "(Z)V", "autoStopAudioFileEnable", "f", CmcdData.STREAMING_FORMAT_SS, "setAutoCleanUpAudioFileEnable", "autoCleanUpAudioFileEnable", "g", "r", "setAudioFileKeepToCloudEnable", "audioFileKeepToCloudEnable", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class hrd extends i6 {

    /* renamed from: e, reason: from kotlin metadata */
    public boolean autoStopAudioFileEnable = true;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean autoCleanUpAudioFileEnable = true;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean audioFileKeepToCloudEnable = true;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.OSA_ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        f2b.o(getTAG(), "build settings pb msg, setting name=OSA_ENABLE value=" + bbo.h(getSwitchEnable()));
        return d5c.M(getSwitchEnable(), h(deviceModel));
    }

    @Override // com.oplus.aiunit.vision.i6, com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf((Object[]) new SportHealthSetting[]{SportHealthSetting.OSA_ENABLE, SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE, SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE, SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE});
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new hrd();
    }

    @Override // com.oplus.aiunit.vision.i6, com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = a.$EnumSwitchMapping$0[settings.ordinal()];
        if (i == 1) {
            q(bbo.w(value));
            p(modifyTime);
            return;
        }
        if (i == 2) {
            this.autoStopAudioFileEnable = bbo.w(value);
            return;
        }
        if (i == 3) {
            this.autoCleanUpAudioFileEnable = bbo.w(value);
            return;
        }
        if (i == 4) {
            this.audioFileKeepToCloudEnable = bbo.w(value);
            return;
        }
        f2b.o(getTAG(), "unknown setting item = " + settings.name());
    }

    @Override // com.oplus.aiunit.vision.i6
    @Nullable
    public c36.c m(@NotNull c36 deviceSettings) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        return deviceSettings.n();
    }

    @Override // com.oplus.aiunit.vision.i6
    @NotNull
    public SportHealthSetting n() {
        return SportHealthSetting.OSA_ENABLE;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getAudioFileKeepToCloudEnable() {
        return this.audioFileKeepToCloudEnable;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getAutoCleanUpAudioFileEnable() {
        return this.autoCleanUpAudioFileEnable;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getAutoStopAudioFileEnable() {
        return this.autoStopAudioFileEnable;
    }
}
