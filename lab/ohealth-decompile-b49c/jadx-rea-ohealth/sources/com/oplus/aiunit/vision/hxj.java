package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.aiunit.vision.c36;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\"\u00103\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\"\u00107\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010 \u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\"\u0010;\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010 \u001a\u0004\b9\u0010\"\"\u0004\b:\u0010$¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/hxj;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "c", "Z", TtmlNode.TAG_P, "()Z", "setOximetryEnable", "(Z)V", "oximetryEnable", "I", "q", "()I", "setOximetryType", "(I)V", "oximetryType", "e", "getLocalModifyTime", "setLocalModifyTime", "localModifyTime", "f", "o", "setAutoStopAudioFileEnable", "autoStopAudioFileEnable", "g", "n", "setAutoCleanUpAudioFileEnable", "autoCleanUpAudioFileEnable", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_MANIFEST, "setAudioFileKeepToCloudEnable", "audioFileKeepToCloudEnable", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class hxj extends y5 {

    /* renamed from: c, reason: from kotlin metadata */
    public boolean oximetryEnable = true;

    /* renamed from: d, reason: from kotlin metadata */
    public int oximetryType;

    /* renamed from: e, reason: from kotlin metadata */
    public int localModifyTime;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean autoStopAudioFileEnable;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean autoCleanUpAudioFileEnable;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean audioFileKeepToCloudEnable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.OXIMETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.OXIMETRY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        f2b.o(getTAG(), "build settings pb msg, setting name=OXIMETRY value=" + bbo.h(this.oximetryEnable) + " name=OXIMETRY_TYPE value=" + this.oximetryType);
        return d5c.N(this.oximetryEnable, this.oximetryType);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf((Object[]) new SportHealthSetting[]{SportHealthSetting.OXIMETRY, SportHealthSetting.OXIMETRY_TYPE, SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE, SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE, SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE});
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c36.b0 b0VarS = deviceSettings.s();
        if (b0VarS != null) {
            int iA = b0VarS.a();
            boolean z = b0VarS.c() != this.oximetryEnable;
            boolean z2 = b0VarS.d() != this.oximetryType;
            if (iA != 0 && iA >= this.localModifyTime) {
                f2b.o(getTAG(), "Device Spo2 setting modify time is large than local");
                if (z) {
                    this.oximetryEnable = b0VarS.c();
                    SportHealthSetting sportHealthSetting = SportHealthSetting.OXIMETRY;
                    arrayList2.add(sportHealthSetting);
                    dbRepository.c0(sportHealthSetting, bbo.s(b0VarS.b()), iA * 1000, khh.INSTANCE.b(sportHealthSetting));
                }
                if (z2) {
                    this.oximetryType = b0VarS.d();
                    SportHealthSetting sportHealthSetting2 = SportHealthSetting.OXIMETRY_TYPE;
                    arrayList2.add(sportHealthSetting2);
                    dbRepository.c0(sportHealthSetting2, bbo.s(b0VarS.d()), iA * 1000, khh.INSTANCE.b(sportHealthSetting2));
                }
            } else if (z || z2) {
                arrayList.add(SportHealthSetting.OXIMETRY);
            }
        }
        return new SettingMergeResult(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new hxj();
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = a.$EnumSwitchMapping$0[settings.ordinal()];
        if (i == 1) {
            this.oximetryEnable = bbo.w(value);
            this.localModifyTime = modifyTime;
            return;
        }
        if (i == 2) {
            this.oximetryType = bbo.v(value);
            return;
        }
        if (i == 3) {
            this.autoStopAudioFileEnable = bbo.w(value);
            return;
        }
        if (i == 4) {
            this.autoCleanUpAudioFileEnable = bbo.w(value);
            return;
        }
        if (i == 5) {
            this.audioFileKeepToCloudEnable = bbo.w(value);
            return;
        }
        f2b.o(getTAG(), "unknown setting item = " + settings.name());
    }

    /* renamed from: m, reason: from getter */
    public final boolean getAudioFileKeepToCloudEnable() {
        return this.audioFileKeepToCloudEnable;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getAutoCleanUpAudioFileEnable() {
        return this.autoCleanUpAudioFileEnable;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getAutoStopAudioFileEnable() {
        return this.autoStopAudioFileEnable;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getOximetryEnable() {
        return this.oximetryEnable;
    }

    /* renamed from: q, reason: from getter */
    public final int getOximetryType() {
        return this.oximetryType;
    }
}
