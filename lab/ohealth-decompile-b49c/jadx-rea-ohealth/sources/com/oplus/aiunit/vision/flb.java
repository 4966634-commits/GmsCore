package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010'\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010+\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!\"\u0004\b*\u0010#R\"\u0010/\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010!\"\u0004\b.\u0010#R\"\u00103\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001f\u001a\u0004\b1\u0010!\"\u0004\b2\u0010#R\"\u00107\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001f\u001a\u0004\b5\u0010!\"\u0004\b6\u0010#¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/flb;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "c", "I", "getMetricOrImperialUnitValue", "()I", "setMetricOrImperialUnitValue", "(I)V", "metricOrImperialUnitValue", "getConsumeUnitValue", "setConsumeUnitValue", "consumeUnitValue", "e", "getWeightUnitValue", "setWeightUnitValue", "weightUnitValue", "f", "getHeightUnitValue", "setHeightUnitValue", "heightUnitValue", "g", "getTemperatureUnitValue", "setTemperatureUnitValue", "temperatureUnitValue", CmcdData.STREAMING_FORMAT_HLS, "getLocalModifyTime", "setLocalModifyTime", "localModifyTime", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class flb extends y5 {

    /* renamed from: c, reason: from kotlin metadata */
    public int metricOrImperialUnitValue;

    /* renamed from: d, reason: from kotlin metadata */
    public int consumeUnitValue;

    /* renamed from: e, reason: from kotlin metadata */
    public int weightUnitValue;

    /* renamed from: f, reason: from kotlin metadata */
    public int heightUnitValue;

    /* renamed from: g, reason: from kotlin metadata */
    public int temperatureUnitValue;

    /* renamed from: h, reason: from kotlin metadata */
    public int localModifyTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.CONSUME_UNIT_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.WEIGHT_UNIT_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportHealthSetting.HEIGHT_UNIT_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SportHealthSetting.TEMPERATURE_UNIT_VALUE.ordinal()] = 5;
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
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = a.$EnumSwitchMapping$0[item.ordinal()];
        if (i == 1) {
            if (this.metricOrImperialUnitValue > 0) {
                arrayList.add(1);
                arrayList2.add(Integer.valueOf(this.metricOrImperialUnitValue));
            }
            f2b.o(getTAG(), "build settings pb msg, setting name=" + item.name() + " value=" + this.metricOrImperialUnitValue);
        } else if (i == 2) {
            if (this.consumeUnitValue > 0) {
                arrayList.add(3);
                arrayList2.add(Integer.valueOf(this.consumeUnitValue));
            }
            f2b.o(getTAG(), "build settings pb msg, setting name=" + item.name() + " value=" + this.consumeUnitValue);
        } else if (i == 3) {
            if (this.weightUnitValue > 0) {
                arrayList.add(2);
                arrayList2.add(Integer.valueOf(this.weightUnitValue));
            }
            f2b.o(getTAG(), "build settings pb msg, setting name=" + item.name() + " value=" + this.weightUnitValue);
        } else if (i == 4) {
            if (this.heightUnitValue > 0) {
                arrayList.add(4);
                arrayList2.add(Integer.valueOf(this.heightUnitValue));
            }
            f2b.o(getTAG(), "build settings pb msg, setting name=" + item.name() + " value=" + this.heightUnitValue);
        } else if (i != 5) {
            f2b.o(getTAG(), "unknown setting item = " + item.name());
        } else {
            if (this.temperatureUnitValue > 0) {
                arrayList.add(5);
                arrayList2.add(Integer.valueOf(this.temperatureUnitValue));
            }
            f2b.o(getTAG(), "build settings pb msg, setting name=" + item.name() + " value=" + this.temperatureUnitValue);
        }
        return d5c.t(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf((Object[]) new SportHealthSetting[]{SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE, SportHealthSetting.CONSUME_UNIT_VALUE, SportHealthSetting.WEIGHT_UNIT_VALUE, SportHealthSetting.HEIGHT_UNIT_VALUE, SportHealthSetting.TEMPERATURE_UNIT_VALUE});
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        return new SettingMergeResult(new ArrayList(), new ArrayList());
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new flb();
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = a.$EnumSwitchMapping$0[settings.ordinal()];
        if (i == 1) {
            this.metricOrImperialUnitValue = bbo.v(value);
        } else if (i == 2) {
            this.consumeUnitValue = bbo.v(value);
        } else if (i == 3) {
            this.weightUnitValue = bbo.v(value);
        } else if (i == 4) {
            this.heightUnitValue = bbo.v(value);
        } else if (i != 5) {
            f2b.o(getTAG(), "unknown setting item = " + settings.name());
        } else {
            this.temperatureUnitValue = bbo.v(value);
        }
        this.localModifyTime = modifyTime;
    }
}
