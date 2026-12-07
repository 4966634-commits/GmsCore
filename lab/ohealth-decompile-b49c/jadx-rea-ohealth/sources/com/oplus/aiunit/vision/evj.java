package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.aiunit.vision.c36;
import com.oplus.aiunit.vision.khh;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\"\u00103\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\"\u00107\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/evj;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "c", "Z", "o", "()Z", "setSpo2AllDayMonitorEnable", "(Z)V", "spo2AllDayMonitorEnable", "I", "getDayMonitorModifyTime", "()I", "setDayMonitorModifyTime", "(I)V", "dayMonitorModifyTime", "e", CmcdData.OBJECT_TYPE_MANIFEST, "setLowSpo2WarningEnable", "lowSpo2WarningEnable", "f", "getWarningModifyTime", "setWarningModifyTime", "warningModifyTime", "g", "n", "setLowSpo2WarningValue", "lowSpo2WarningValue", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class evj extends y5 {

    /* renamed from: d, reason: from kotlin metadata */
    public int dayMonitorModifyTime;

    /* renamed from: f, reason: from kotlin metadata */
    public int warningModifyTime;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean spo2AllDayMonitorEnable = true;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean lowSpo2WarningEnable = true;

    /* renamed from: g, reason: from kotlin metadata */
    public int lowSpo2WarningValue = 90;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.LOW_SPO2_WARNING_ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.SPO2_WARNING_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        int i = a.$EnumSwitchMapping$0[item.ordinal()];
        if (i == 1) {
            f2b.o(getTAG(), "build settings pb msg, setting name=SPO2_ALL_DAY_MONITOR_ENABLE value=" + bbo.h(this.spo2AllDayMonitorEnable));
            return d5c.c0(this.spo2AllDayMonitorEnable, h(deviceModel));
        }
        if (i != 2 && i != 3) {
            return null;
        }
        f2b.o(getTAG(), "build settings pb msg, setting name=LOW_SPO2_WARNING_ENABLE value=" + bbo.h(this.lowSpo2WarningEnable) + " name=SPO2_WARNING_VALUE value=" + this.lowSpo2WarningValue);
        return d5c.d0(this.lowSpo2WarningEnable, this.lowSpo2WarningValue, h(deviceModel));
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf((Object[]) new SportHealthSetting[]{SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE, SportHealthSetting.LOW_SPO2_WARNING_ENABLE, SportHealthSetting.SPO2_WARNING_VALUE});
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c36.a0 a0VarT = deviceSettings.t();
        if (a0VarT != null) {
            int iA = a0VarT.a();
            boolean z = a0VarT.c() != this.spo2AllDayMonitorEnable;
            if (iA != 0 && iA >= this.dayMonitorModifyTime) {
                f2b.o(getTAG(), "Device Spo2AllDayMonitor setting modify time is large than local");
                if (z) {
                    this.spo2AllDayMonitorEnable = a0VarT.c();
                    SportHealthSetting sportHealthSetting = SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE;
                    arrayList2.add(sportHealthSetting);
                    dbRepository.c0(sportHealthSetting, bbo.s(a0VarT.b()), iA * 1000, khh.INSTANCE.b(sportHealthSetting));
                }
            } else if (z) {
                arrayList.add(SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE);
            }
        }
        c36.c0 c0VarU = deviceSettings.u();
        if (c0VarU != null) {
            int iA2 = c0VarU.a();
            boolean z2 = c0VarU.c() != this.lowSpo2WarningEnable;
            boolean z3 = c0VarU.d() != this.lowSpo2WarningValue;
            if (iA2 != 0 && iA2 >= this.warningModifyTime && z2) {
                f2b.o(getTAG(), "Device Spo2LowWarning setting modify time is large than local");
                this.lowSpo2WarningEnable = c0VarU.c();
                SportHealthSetting sportHealthSetting2 = SportHealthSetting.LOW_SPO2_WARNING_ENABLE;
                arrayList2.add(sportHealthSetting2);
                String strS = bbo.s(c0VarU.b());
                long j = iA2 * 1000;
                khh.Companion companion = khh.INSTANCE;
                dbRepository.c0(sportHealthSetting2, strS, j, companion.b(sportHealthSetting2));
                if (c0VarU.d() <= 0 || !z3) {
                    f2b.o(getTAG(), "Device Spo2LowWarning from device is " + c0VarU.d());
                } else {
                    this.lowSpo2WarningValue = c0VarU.d();
                    SportHealthSetting sportHealthSetting3 = SportHealthSetting.SPO2_WARNING_VALUE;
                    arrayList2.add(sportHealthSetting3);
                    dbRepository.c0(sportHealthSetting3, bbo.s(c0VarU.d()), j, companion.b(sportHealthSetting3));
                }
            } else if (z2 || z3) {
                arrayList.add(SportHealthSetting.LOW_SPO2_WARNING_ENABLE);
            }
        }
        return new SettingMergeResult(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new evj();
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = a.$EnumSwitchMapping$0[settings.ordinal()];
        if (i == 1) {
            this.spo2AllDayMonitorEnable = bbo.w(value);
            this.dayMonitorModifyTime = modifyTime;
            return;
        }
        if (i == 2) {
            this.lowSpo2WarningEnable = bbo.w(value);
            this.warningModifyTime = modifyTime;
        } else {
            if (i == 3) {
                this.lowSpo2WarningValue = bbo.v(value);
                return;
            }
            f2b.o(getTAG(), "unknown setting item = " + settings.name());
        }
    }

    /* renamed from: m, reason: from getter */
    public final boolean getLowSpo2WarningEnable() {
        return this.lowSpo2WarningEnable;
    }

    /* renamed from: n, reason: from getter */
    public final int getLowSpo2WarningValue() {
        return this.lowSpo2WarningValue;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getSpo2AllDayMonitorEnable() {
        return this.spo2AllDayMonitorEnable;
    }
}
