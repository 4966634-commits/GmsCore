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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\"\u00103\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\"\u00107\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010 \u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\"\u0010;\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010&\u001a\u0004\b9\u0010(\"\u0004\b:\u0010*R\"\u0010>\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b<\u0010\"\"\u0004\b=\u0010$R\"\u0010A\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b?\u0010(\"\u0004\b@\u0010*¨\u0006B"}, d2 = {"Lcom/oplus/aiunit/vision/os;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "c", "Z", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "setActivityCompleteNotifyEnable", "(Z)V", "activityCompleteNotifyEnable", "I", "getActivityCompleteModifyTime", "()I", "setActivityCompleteModifyTime", "(I)V", "activityCompleteModifyTime", "e", "n", "setActivityPraiseNotifyEnable", "activityPraiseNotifyEnable", "f", "getActivityPraiseModifyTime", "setActivityPraiseModifyTime", "activityPraiseModifyTime", "g", "o", "setHealthDailyReportEnable", "healthDailyReportEnable", CmcdData.STREAMING_FORMAT_HLS, "getDailyReportModifyTime", "setDailyReportModifyTime", "dailyReportModifyTime", TtmlNode.TAG_P, "setHealthWeekReportEnable", "healthWeekReportEnable", "getWeekReportModifyTime", "setWeekReportModifyTime", "weekReportModifyTime", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class os extends y5 {

    /* renamed from: d, reason: from kotlin metadata */
    public int activityCompleteModifyTime;

    /* renamed from: f, reason: from kotlin metadata */
    public int activityPraiseModifyTime;

    /* renamed from: h, reason: from kotlin metadata */
    public int dailyReportModifyTime;

    /* renamed from: j, reason: from kotlin metadata */
    public int weekReportModifyTime;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean activityCompleteNotifyEnable = true;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean activityPraiseNotifyEnable = true;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean healthDailyReportEnable = true;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean healthWeekReportEnable = true;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE.ordinal()] = 4;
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
        boolean zH = h(deviceModel);
        int i = a.$EnumSwitchMapping$0[item.ordinal()];
        if (i == 1) {
            f2b.o(getTAG(), "build settings pb msg setting, name=ACTIVITY_COMPLETE_NOTIFY_ENABLE value=" + bbo.h(this.activityCompleteNotifyEnable));
            return d5c.e(this.activityCompleteNotifyEnable, 1, zH);
        }
        if (i == 2) {
            f2b.o(getTAG(), "build settings pb msg, setting name=ACTIVITY_PRAISE_NOTIFY_ENABLE value=" + bbo.h(this.activityPraiseNotifyEnable));
            return d5c.e(this.activityPraiseNotifyEnable, 2, zH);
        }
        if (i == 3) {
            f2b.o(getTAG(), "build settings pb msg, setting name=HEALTH_DAILY_REPORT_ENABLE value=" + bbo.h(this.healthDailyReportEnable));
            return d5c.e(this.healthDailyReportEnable, 3, zH);
        }
        if (i != 4) {
            return null;
        }
        f2b.o(getTAG(), "build settings pb msg, setting name=HEALTH_WEEK_REPORT_ENABLE value=" + bbo.h(this.healthWeekReportEnable));
        return d5c.e(this.healthWeekReportEnable, 4, zH);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.mutableListOf(SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE, SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE, SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE, SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c36.i iVarC = deviceSettings.c();
        c36.j jVarD = deviceSettings.d();
        c36.s sVarK = deviceSettings.k();
        c36.t tVarL = deviceSettings.l();
        if (iVarC != null) {
            int iA = iVarC.a();
            boolean z = iVarC.c() != this.activityCompleteNotifyEnable;
            if (iA != 0 && iA >= this.activityCompleteModifyTime) {
                f2b.o(getTAG(), "Device ActivityGoalComplete setting modify time is large than local");
                if (z) {
                    SportHealthSetting sportHealthSetting = SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE;
                    arrayList2.add(sportHealthSetting);
                    this.activityCompleteNotifyEnable = bbo.r(iVarC.b());
                    dbRepository.c0(sportHealthSetting, bbo.s(iVarC.b()), iA * 1000, khh.INSTANCE.b(sportHealthSetting));
                }
            } else if (z) {
                arrayList.add(SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE);
            }
        }
        if (jVarD != null) {
            int iA2 = jVarD.a();
            boolean z2 = jVarD.c() != this.activityPraiseNotifyEnable;
            if (iA2 != 0 && iA2 >= this.activityPraiseModifyTime) {
                f2b.o(getTAG(), "Device ActivityPraise setting modify time is large than local");
                if (z2) {
                    SportHealthSetting sportHealthSetting2 = SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE;
                    arrayList2.add(sportHealthSetting2);
                    this.activityPraiseNotifyEnable = bbo.r(jVarD.b());
                    dbRepository.c0(sportHealthSetting2, bbo.s(jVarD.b()), iA2 * 1000, khh.INSTANCE.b(sportHealthSetting2));
                }
            } else if (z2) {
                arrayList.add(SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE);
            }
        }
        if (sVarK != null) {
            int iA3 = sVarK.a();
            boolean z3 = sVarK.c() != this.healthDailyReportEnable;
            if (iA3 != 0 && iA3 >= this.dailyReportModifyTime) {
                f2b.o(getTAG(), "Device HealthDailyReport setting modify time is large than local");
                if (z3) {
                    SportHealthSetting sportHealthSetting3 = SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE;
                    arrayList2.add(sportHealthSetting3);
                    this.healthDailyReportEnable = bbo.r(sVarK.b());
                    dbRepository.c0(sportHealthSetting3, bbo.s(sVarK.b()), iA3 * 1000, khh.INSTANCE.b(sportHealthSetting3));
                }
            } else if (z3) {
                arrayList.add(SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE);
            }
        }
        if (tVarL != null) {
            int iA4 = tVarL.a();
            boolean z4 = tVarL.c() != this.healthWeekReportEnable;
            if (iA4 != 0 && iA4 >= this.weekReportModifyTime) {
                f2b.o(getTAG(), "Device HealthWeekReport setting modify time is large than local");
                if (z4) {
                    SportHealthSetting sportHealthSetting4 = SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE;
                    arrayList2.add(sportHealthSetting4);
                    this.healthWeekReportEnable = bbo.r(tVarL.b());
                    dbRepository.c0(sportHealthSetting4, bbo.s(tVarL.b()), iA4 * 1000, khh.INSTANCE.b(sportHealthSetting4));
                }
            } else if (z4) {
                arrayList.add(SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE);
            }
        }
        return new SettingMergeResult(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new os();
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = a.$EnumSwitchMapping$0[settings.ordinal()];
        if (i == 1) {
            this.activityCompleteNotifyEnable = bbo.w(value);
            this.activityCompleteModifyTime = modifyTime;
            return;
        }
        if (i == 2) {
            this.activityPraiseNotifyEnable = bbo.w(value);
            this.activityPraiseModifyTime = modifyTime;
            return;
        }
        if (i == 3) {
            this.healthDailyReportEnable = bbo.w(value);
            this.dailyReportModifyTime = modifyTime;
        } else {
            if (i == 4) {
                this.healthWeekReportEnable = bbo.w(value);
                this.weekReportModifyTime = modifyTime;
                return;
            }
            f2b.o(getTAG(), "unknown setting item = " + settings.name());
        }
    }

    /* renamed from: m, reason: from getter */
    public final boolean getActivityCompleteNotifyEnable() {
        return this.activityCompleteNotifyEnable;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getActivityPraiseNotifyEnable() {
        return this.activityPraiseNotifyEnable;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getHealthDailyReportEnable() {
        return this.healthDailyReportEnable;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getHealthWeekReportEnable() {
        return this.healthWeekReportEnable;
    }
}
