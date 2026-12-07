package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.aiunit.vision.dvh;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\"\u00103\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\"\u00107\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010 \u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\"\u0010;\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010&\u001a\u0004\b9\u0010(\"\u0004\b:\u0010*¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/qvh;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "c", "Z", "n", "()Z", "setSedentaryRemindEnable", "(Z)V", "sedentaryRemindEnable", "I", "getSedentaryRemindModifyTime", "()I", "setSedentaryRemindModifyTime", "(I)V", "sedentaryRemindModifyTime", "e", CmcdData.OBJECT_TYPE_MANIFEST, "setDisableInLunchBreak", "disableInLunchBreak", "f", "getDisableInLunchModifyTime", "setDisableInLunchModifyTime", "disableInLunchModifyTime", "g", "getResumeActivityReminderEnable", "setResumeActivityReminderEnable", "resumeActivityReminderEnable", CmcdData.STREAMING_FORMAT_HLS, "getActivityReminderModifyTime", "setActivityReminderModifyTime", "activityReminderModifyTime", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class qvh extends y5 {

    /* renamed from: d, reason: from kotlin metadata */
    public int sedentaryRemindModifyTime;

    /* renamed from: f, reason: from kotlin metadata */
    public int disableInLunchModifyTime;

    /* renamed from: h, reason: from kotlin metadata */
    public int activityReminderModifyTime;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean sedentaryRemindEnable = true;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean disableInLunchBreak = true;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean resumeActivityReminderEnable = true;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.SEDENTARY_REMIND_ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.DISABLE_IN_LUNCH_BREAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.RESUME_ACTIVITY_REMINDER_ENABLE.ordinal()] = 3;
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
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            f2b.o(getTAG(), "build settings pb msg, setting name=RESUME_ACTIVITY_REMINDER_ENABLE value=" + bbo.h(this.resumeActivityReminderEnable));
            return d5c.Y(this.resumeActivityReminderEnable, h(deviceModel));
        }
        f2b.o(getTAG(), "build settings pb msg, setting name=SEDENTARY_REMIND_ENABLE value=" + bbo.h(this.sedentaryRemindEnable) + " name=DISABLE_IN_LUNCH_BREAK value=" + bbo.h(this.disableInLunchBreak));
        return d5c.Z(this.sedentaryRemindEnable, 9, 21, this.disableInLunchBreak, h(deviceModel));
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf((Object[]) new SportHealthSetting[]{SportHealthSetting.SEDENTARY_REMIND_ENABLE, SportHealthSetting.DISABLE_IN_LUNCH_BREAK, SportHealthSetting.RESUME_ACTIVITY_REMINDER_ENABLE});
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        dvh dvhVarQ = deviceSettings.q();
        if (dvhVarQ != null) {
            dvh.c cVarC = dvhVarQ.c();
            if (cVarC != null) {
                int iA = cVarC.a();
                boolean z = cVarC.c() != this.sedentaryRemindEnable;
                if (iA != 0 && iA >= this.sedentaryRemindModifyTime && z) {
                    f2b.o(getTAG(), "Device sedentarySwitch setting modify time is large than local");
                    SportHealthSetting sportHealthSetting = SportHealthSetting.SEDENTARY_REMIND_ENABLE;
                    arrayList2.add(sportHealthSetting);
                    this.sedentaryRemindEnable = cVarC.c();
                    dbRepository.c0(sportHealthSetting, bbo.s(cVarC.b()), iA * 1000, khh.INSTANCE.b(sportHealthSetting));
                } else if (z) {
                    arrayList.add(SportHealthSetting.SEDENTARY_REMIND_ENABLE);
                }
            }
            dvh.a aVarA = dvhVarQ.a();
            if (aVarA != null) {
                int iA2 = aVarA.a();
                boolean z2 = aVarA.c() != this.disableInLunchBreak;
                if (iA2 != 0 && iA2 >= this.disableInLunchModifyTime && z2) {
                    f2b.o(getTAG(), "Device DisableInLunchBreak setting modify time is large than local");
                    this.disableInLunchBreak = aVarA.c();
                    SportHealthSetting sportHealthSetting2 = SportHealthSetting.DISABLE_IN_LUNCH_BREAK;
                    arrayList2.add(sportHealthSetting2);
                    dbRepository.c0(sportHealthSetting2, bbo.s(aVarA.b()), iA2 * 1000, khh.INSTANCE.b(sportHealthSetting2));
                } else if (z2) {
                    arrayList.add(SportHealthSetting.DISABLE_IN_LUNCH_BREAK);
                }
            }
            dvh.b bVarB = dvhVarQ.b();
            if (bVarB != null) {
                int iA3 = bVarB.a();
                boolean z3 = bVarB.c() != this.resumeActivityReminderEnable;
                if (iA3 != 0 && iA3 >= this.activityReminderModifyTime && z3) {
                    f2b.o(getTAG(), "Device ResumeActivityReminder setting modify time is large than local");
                    this.resumeActivityReminderEnable = bVarB.c();
                    SportHealthSetting sportHealthSetting3 = SportHealthSetting.RESUME_ACTIVITY_REMINDER_ENABLE;
                    arrayList2.add(sportHealthSetting3);
                    dbRepository.c0(sportHealthSetting3, bbo.s(bVarB.b()), iA3 * 1000, khh.INSTANCE.b(sportHealthSetting3));
                } else if (z3) {
                    arrayList.add(SportHealthSetting.RESUME_ACTIVITY_REMINDER_ENABLE);
                }
            }
        }
        return new SettingMergeResult(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new qvh();
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = a.$EnumSwitchMapping$0[settings.ordinal()];
        if (i == 1) {
            this.sedentaryRemindEnable = bbo.w(value);
            this.sedentaryRemindModifyTime = modifyTime;
            return;
        }
        if (i == 2) {
            this.disableInLunchBreak = bbo.w(value);
            this.disableInLunchModifyTime = modifyTime;
        } else {
            if (i == 3) {
                this.resumeActivityReminderEnable = bbo.w(value);
                this.activityReminderModifyTime = modifyTime;
                return;
            }
            f2b.o(getTAG(), "unknown setting item = " + settings.name());
        }
    }

    /* renamed from: m, reason: from getter */
    public final boolean getDisableInLunchBreak() {
        return this.disableInLunchBreak;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getSedentaryRemindEnable() {
        return this.sedentaryRemindEnable;
    }
}
