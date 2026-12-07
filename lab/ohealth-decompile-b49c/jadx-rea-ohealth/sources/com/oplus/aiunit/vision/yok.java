package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainAdapter;
import com.oplus.aiunit.vision.es5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0006J#\u0010,\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0006J\u0015\u00102\u001a\b\u0012\u0004\u0012\u0002010\bH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u0006J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020108H\u0016¢\u0006\u0004\b9\u00103J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\bH\u0016¢\u0006\u0004\b;\u00103¨\u0006<À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yok;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/zf4;", "Lcom/oplus/aiunit/vision/sck;", "", "P3", "()Z", "onlyStepAndCalorie", "", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainAdapter$d;", "F3", "(Z)Ljava/util/List;", "U4", "b3", "x3", "S0", "f6", "k", "O2", "A0", "W4", "l6", "g1", "U3", "x4", "g0", "W2", "a2", "P0", "X1", "a1", "c0", "I3", "b", "V4", "w3", "n", "z2", "I4", "g2", "p5", "Lkotlin/Function1;", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "block", "t1", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "h2", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "i5", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "V5", "()Ljava/util/List;", "y", "b0", "H5", "z5", "", "r2", "Lcom/oplus/aiunit/vision/h89;", "q0", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportSettingAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSettingAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ability/SportSettingAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,789:1\n38#2,5:790\n38#2,5:795\n38#2,5:800\n38#2,5:805\n38#2,5:810\n38#2,5:815\n38#2,5:820\n38#2,5:825\n38#2,5:830\n38#2,5:835\n38#2,5:840\n38#2,5:845\n38#2,5:850\n38#2,5:855\n38#2,5:860\n38#2,5:865\n38#2,5:870\n38#2,5:875\n38#2,5:880\n38#2,5:885\n38#2,5:890\n38#2,5:895\n38#2,5:900\n38#2,5:905\n38#2,5:910\n38#2,5:915\n38#2,5:920\n38#2,5:925\n38#2,5:930\n38#2,5:935\n38#2,5:940\n38#2,5:945\n38#2,5:950\n38#2,5:955\n38#2,5:960\n38#2,5:965\n38#2,5:970\n38#2,5:975\n38#2,5:980\n38#2,5:985\n38#2,5:990\n*S KotlinDebug\n*F\n+ 1 SportSettingAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ability/SportSettingAbility\n*L\n26#1:790,5\n392#1:795,5\n399#1:800,5\n406#1:805,5\n413#1:810,5\n420#1:815,5\n427#1:820,5\n434#1:825,5\n441#1:830,5\n448#1:835,5\n455#1:840,5\n462#1:845,5\n469#1:850,5\n476#1:855,5\n483#1:860,5\n490#1:865,5\n498#1:870,5\n505#1:875,5\n512#1:880,5\n519#1:885,5\n526#1:890,5\n533#1:895,5\n540#1:900,5\n547#1:905,5\n554#1:910,5\n561#1:915,5\n568#1:920,5\n575#1:925,5\n583#1:930,5\n590#1:935,5\n594#1:940,5\n602#1:945,5\n607#1:950,5\n614#1:955,5\n624#1:960,5\n663#1:965,5\n672#1:970,5\n679#1:975,5\n687#1:980,5\n700#1:985,5\n714#1:990,5\n*E\n"})
/* loaded from: classes11.dex */
public interface yok extends em0, zf4, sck {
    static /* synthetic */ List w4(yok yokVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShsSettingItem");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return yokVar.F3(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean A() {
        if (this instanceof uv5) {
            return false;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean A0() {
        if (this instanceof uv5) {
            return ((uv5) this).i8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default List<SHSettingMainAdapter.d> F3(boolean onlyStepAndCalorie) {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        ArrayList arrayList = new ArrayList();
        SHSettingMainAdapter.d dVarC = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_activity));
        Intrinsics.checkNotNullExpressionValue(dVarC, "createTitleItem(...)");
        arrayList.add(dVarC);
        SHSettingMainAdapter.d dVarB = SHSettingMainAdapter.d.b(0, SportHealthSetting.STEP_GOAL_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarB, "createSettingItem(...)");
        arrayList.add(dVarB);
        SHSettingMainAdapter.d dVarB2 = SHSettingMainAdapter.d.b(1, SportHealthSetting.CALORIE_GOAL_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarB2, "createSettingItem(...)");
        arrayList.add(dVarB2);
        if (l6()) {
            SHSettingMainAdapter.d dVarB3 = SHSettingMainAdapter.d.b(35, SportHealthSetting.EXERCISE_TIME_GOAL_VALUE);
            Intrinsics.checkNotNullExpressionValue(dVarB3, "createSettingItem(...)");
            arrayList.add(dVarB3);
            SHSettingMainAdapter.d dVarB4 = SHSettingMainAdapter.d.b(36, SportHealthSetting.ACTIVITY_GOAL_VALUE);
            Intrinsics.checkNotNullExpressionValue(dVarB4, "createSettingItem(...)");
            arrayList.add(dVarB4);
        }
        if (!onlyStepAndCalorie) {
            SHSettingMainAdapter.d dVarB5 = SHSettingMainAdapter.d.b(3, SportHealthSetting.SEDENTARY_REMIND_ENABLE);
            Intrinsics.checkNotNullExpressionValue(dVarB5, "createSettingItem(...)");
            arrayList.add(dVarB5);
            if (U4()) {
                SHSettingMainAdapter.d dVarB6 = SHSettingMainAdapter.d.b(16, SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB6, "createSettingItem(...)");
                arrayList.add(dVarB6);
            }
            if (W0()) {
                SHSettingMainAdapter.d dVarA = SHSettingMainAdapter.d.a(2);
                Intrinsics.checkNotNullExpressionValue(dVarA, "createDataItem(...)");
                arrayList.add(dVarA);
                SHSettingMainAdapter.d dVarC2 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_security_guard));
                Intrinsics.checkNotNullExpressionValue(dVarC2, "createTitleItem(...)");
                arrayList.add(dVarC2);
                SHSettingMainAdapter.d dVarB7 = SHSettingMainAdapter.d.b(21, SportHealthSetting.FALL_DOWN_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB7, "createSettingItem(...)");
                arrayList.add(dVarB7);
            }
            SHSettingMainAdapter.d dVarA2 = SHSettingMainAdapter.d.a(2);
            Intrinsics.checkNotNullExpressionValue(dVarA2, "createDataItem(...)");
            arrayList.add(dVarA2);
            SHSettingMainAdapter.d dVarC3 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_heart_guard));
            Intrinsics.checkNotNullExpressionValue(dVarC3, "createTitleItem(...)");
            arrayList.add(dVarC3);
            if (uv5Var.R7() && P3()) {
                SHSettingMainAdapter.d dVarB8 = SHSettingMainAdapter.d.b(4, SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB8, "createSettingItem(...)");
                arrayList.add(dVarB8);
            } else {
                SHSettingMainAdapter.d dVarB9 = SHSettingMainAdapter.d.b(10, SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB9, "createSettingItem(...)");
                arrayList.add(dVarB9);
            }
            SHSettingMainAdapter.d dVarB10 = SHSettingMainAdapter.d.b(5, SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE);
            Intrinsics.checkNotNullExpressionValue(dVarB10, "createSettingItem(...)");
            arrayList.add(dVarB10);
            if (A()) {
                SHSettingMainAdapter.d dVarB11 = SHSettingMainAdapter.d.b(22, SportHealthSetting.AFIB_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB11, "createSettingItem(...)");
                arrayList.add(dVarB11);
            }
            if (V()) {
                SHSettingMainAdapter.d dVarA3 = SHSettingMainAdapter.d.a(2);
                Intrinsics.checkNotNullExpressionValue(dVarA3, "createDataItem(...)");
                arrayList.add(dVarA3);
                if (c()) {
                    SHSettingMainAdapter.d dVarC4 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_physical_mental_health));
                    Intrinsics.checkNotNullExpressionValue(dVarC4, "createTitleItem(...)");
                    arrayList.add(dVarC4);
                } else {
                    SHSettingMainAdapter.d dVarC5 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_stress));
                    Intrinsics.checkNotNullExpressionValue(dVarC5, "createTitleItem(...)");
                    arrayList.add(dVarC5);
                }
                SHSettingMainAdapter.d dVarB12 = SHSettingMainAdapter.d.b(11, SportHealthSetting.STRESS_AUTO_MEASURE_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB12, "createSettingItem(...)");
                arrayList.add(dVarB12);
                SHSettingMainAdapter.d dVarB13 = SHSettingMainAdapter.d.b(12, SportHealthSetting.STRESS_HIGH_NOTIFY_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB13, "createSettingItem(...)");
                arrayList.add(dVarB13);
                if (z2()) {
                    SHSettingMainAdapter.d dVarB14 = SHSettingMainAdapter.d.b(44, SportHealthSetting.ACHIEVEMENT_REMINDER_ENABLE);
                    Intrinsics.checkNotNullExpressionValue(dVarB14, "createSettingItem(...)");
                    arrayList.add(dVarB14);
                }
                if (c()) {
                    SHSettingMainAdapter.d dVarB15 = SHSettingMainAdapter.d.b(43, SportHealthSetting.MEDITATION_BREATH_VALUE);
                    Intrinsics.checkNotNullExpressionValue(dVarB15, "createSettingItem(...)");
                    arrayList.add(dVarB15);
                }
            }
            if (J5()) {
                SHSettingMainAdapter.d dVarA4 = SHSettingMainAdapter.d.a(2);
                Intrinsics.checkNotNullExpressionValue(dVarA4, "createDataItem(...)");
                arrayList.add(dVarA4);
                SHSettingMainAdapter.d dVarC6 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_spo2));
                Intrinsics.checkNotNullExpressionValue(dVarC6, "createTitleItem(...)");
                arrayList.add(dVarC6);
                SHSettingMainAdapter.d dVarB16 = SHSettingMainAdapter.d.b(31, SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB16, "createSettingItem(...)");
                arrayList.add(dVarB16);
            }
            if (j5()) {
                SHSettingMainAdapter.d dVarA5 = SHSettingMainAdapter.d.a(2);
                Intrinsics.checkNotNullExpressionValue(dVarA5, "createDataItem(...)");
                arrayList.add(dVarA5);
                SHSettingMainAdapter.d dVarC7 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_menstrual_cycle));
                Intrinsics.checkNotNullExpressionValue(dVarC7, "createTitleItem(...)");
                arrayList.add(dVarC7);
                SHSettingMainAdapter.d dVarB17 = SHSettingMainAdapter.d.b(41, SportHealthSetting.MENSTRUAL_CYCLE_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB17, "createSettingItem(...)");
                arrayList.add(dVarB17);
            }
            if (g2()) {
                SHSettingMainAdapter.d dVarA6 = SHSettingMainAdapter.d.a(2);
                Intrinsics.checkNotNullExpressionValue(dVarA6, "createDataItem(...)");
                arrayList.add(dVarA6);
                SHSettingMainAdapter.d dVarC8 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.settings.R$string.settings_sleep));
                Intrinsics.checkNotNullExpressionValue(dVarC8, "createTitleItem(...)");
                arrayList.add(dVarC8);
            }
            if (U3() || x4()) {
                SHSettingMainAdapter.d dVarB18 = SHSettingMainAdapter.d.b(29, x4() ? SportHealthSetting.OXIMETRY : SportHealthSetting.OSA_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB18, "createSettingItem(...)");
                arrayList.add(dVarB18);
            }
            if (c3()) {
                SHSettingMainAdapter.d dVarB19 = SHSettingMainAdapter.d.b(9, SportHealthSetting.OXIMETRY);
                Intrinsics.checkNotNullExpressionValue(dVarB19, "createSettingItem(...)");
                arrayList.add(dVarB19);
            }
            if (l3()) {
                SHSettingMainAdapter.d dVarB20 = SHSettingMainAdapter.d.b(30, SportHealthSetting.SLEEP_BREATHING_RATE_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB20, "createSettingItem(...)");
                arrayList.add(dVarB20);
            }
            if (j2()) {
                SHSettingMainAdapter.d dVarB21 = SHSettingMainAdapter.d.b(15, SportHealthSetting.SLEEP_REM_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB21, "createSettingItem(...)");
                arrayList.add(dVarB21);
            }
            SHSettingMainAdapter.d dVarA7 = SHSettingMainAdapter.d.a(100);
            Intrinsics.checkNotNullExpressionValue(dVarA7, "createDataItem(...)");
            arrayList.add(dVarA7);
            SHSettingMainAdapter.d dVarA8 = SHSettingMainAdapter.d.a(2);
            Intrinsics.checkNotNullExpressionValue(dVarA8, "createDataItem(...)");
            arrayList.add(dVarA8);
            SHSettingMainAdapter.d dVarC9 = SHSettingMainAdapter.d.c(jf8.a().getString(com.heytap.health.device_settings.impl.R$string.device_settings_sports));
            Intrinsics.checkNotNullExpressionValue(dVarC9, "createTitleItem(...)");
            arrayList.add(dVarC9);
            if (f6()) {
                SHSettingMainAdapter.d dVarB22 = SHSettingMainAdapter.d.b(8, SportHealthSetting.AUTO_PAUSE_SPORT_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB22, "createSettingItem(...)");
                arrayList.add(dVarB22);
            }
            if (k() || O2()) {
                SHSettingMainAdapter.d dVarB23 = SHSettingMainAdapter.d.b(7, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB23, "createSettingItem(...)");
                arrayList.add(dVarB23);
            }
            if (A0()) {
                SHSettingMainAdapter.d dVarB24 = SHSettingMainAdapter.d.b(46, SportHealthSetting.CONTINUE_SPORT_REMINDER_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB24, "createSettingItem(...)");
                arrayList.add(dVarB24);
                SHSettingMainAdapter.d dVarB25 = SHSettingMainAdapter.d.b(45, SportHealthSetting.END_SPORT_REMINDER_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB25, "createSettingItem(...)");
                arrayList.add(dVarB25);
            }
            if (g0()) {
                SHSettingMainAdapter.d dVarB26 = SHSettingMainAdapter.d.b(32, SportHealthSetting.SPORTS_VOICE_BROADCAST_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB26, "createSettingItem(...)");
                arrayList.add(dVarB26);
            }
            if (W2()) {
                SHSettingMainAdapter.d dVarB27 = SHSettingMainAdapter.d.b(37, SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB27, "createSettingItem(...)");
                arrayList.add(dVarB27);
            }
            if (p5()) {
                SHSettingMainAdapter.d dVarB28 = SHSettingMainAdapter.d.b(33, SportHealthSetting.BUTTON_TO_PAUSE_OR_RESUME_ENABLE);
                Intrinsics.checkNotNullExpressionValue(dVarB28, "createSettingItem(...)");
                arrayList.add(dVarB28);
            }
            SHSettingMainAdapter.d dVarB29 = SHSettingMainAdapter.d.b(6, SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE);
            Intrinsics.checkNotNullExpressionValue(dVarB29, "createSettingItem(...)");
            arrayList.add(dVarB29);
            if (a1()) {
                SHSettingMainAdapter.d dVarB30 = SHSettingMainAdapter.d.b(42, SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE);
                Intrinsics.checkNotNullExpressionValue(dVarB30, "createSettingItem(...)");
                arrayList.add(dVarB30);
            }
            if (y5()) {
                if (n3()) {
                    SHSettingMainAdapter.d dVarA9 = SHSettingMainAdapter.d.a(19);
                    Intrinsics.checkNotNullExpressionValue(dVarA9, "createDataItem(...)");
                    arrayList.add(dVarA9);
                }
                SHSettingMainAdapter.d dVarA10 = SHSettingMainAdapter.d.a(20);
                Intrinsics.checkNotNullExpressionValue(dVarA10, "createDataItem(...)");
                arrayList.add(dVarA10);
            }
            if (z5()) {
                SHSettingMainAdapter.d dVarB31 = SHSettingMainAdapter.d.b(48, SportHealthSetting.SPORT_CAST_QUERY_MODE);
                Intrinsics.checkNotNullExpressionValue(dVarB31, "createSettingItem(...)");
                arrayList.add(dVarB31);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean H5() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean I3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean I4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.u8() || uv5Var.R7()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean O2() {
        if (this instanceof uv5) {
            return ((uv5) this).i8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean P0() {
        if (this instanceof uv5) {
            return !((uv5) this).i8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    default boolean P3() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean S0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean U3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.f8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean U4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.R7() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean V4() {
        if (this instanceof uv5) {
            return ((uv5) this).u8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default List<SportHealthSetting> V5() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(SportHealthSetting.STEP_GOAL_VALUE);
        arrayList.add(SportHealthSetting.CALORIE_GOAL_VALUE);
        if (l6()) {
            arrayList.add(SportHealthSetting.EXERCISE_TIME_GOAL_VALUE);
            arrayList.add(SportHealthSetting.ACTIVITY_GOAL_VALUE);
        }
        arrayList.add(SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE);
        arrayList.add(SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE);
        arrayList.add(SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE);
        if (g1()) {
            arrayList.add(SportHealthSetting.USER_REST);
            arrayList.add(SportHealthSetting.SLEEP_MODEL_SETTINGS);
        }
        if (a1()) {
            arrayList.add(SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE);
            arrayList.add(SportHealthSetting.CONSUME_UNIT_VALUE);
            arrayList.add(SportHealthSetting.WEIGHT_UNIT_VALUE);
        }
        if (c0()) {
            arrayList.add(SportHealthSetting.HEIGHT_UNIT_VALUE);
        }
        if (I3()) {
            arrayList.add(SportHealthSetting.TEMPERATURE_UNIT_VALUE);
        }
        if (j5()) {
            arrayList.add(SportHealthSetting.MENSTRUAL_CYCLE_ENABLE);
        }
        if (b0()) {
            arrayList.add(SportHealthSetting.NAP_NEWGOALSETTINGSELECTED);
            arrayList.add(SportHealthSetting.NAP_SUNSHINEDURATION);
            arrayList.add(SportHealthSetting.NAP_REGULAREARLYBEDTIME);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean W2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean W4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean X1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean a1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean a2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean b() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean b0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean b3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.R7() || uv5Var.j8() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean f6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.F7() || uv5Var.j8() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.J7() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean g0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean g1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.j8()) {
                UserDeviceInfo userDeviceInfoW8 = uv5Var.getDeviceInfo();
                if (pcj.d(userDeviceInfoW8 != null ? userDeviceInfoW8.getFirmwareVersion() : null) >= 65619) {
                    return true;
                }
            }
            return uv5Var.I7() || uv5Var.o8() || uv5Var.p8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean g2() {
        if (this instanceof uv5) {
            return !((uv5) this).R7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean h2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean i5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getWatch3() || uv5Var.getWatch4() || uv5Var.getWatchStar();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean k() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.j8() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.J7() || uv5Var.e8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean n() {
        if (this instanceof uv5) {
            return ((uv5) this).i8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.getWatch3() || uv5Var.getWatch4();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default List<HeartRateSettingBean> q0() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        ArrayList arrayList = new ArrayList();
        if (uv5Var.F7() || uv5Var.j8() || uv5Var.I7()) {
            String string = jf8.a().getString(com.heytap.health.settings.R$string.settings_heart_rate_detech_per_six_minute);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = jf8.a().getString(com.heytap.health.settings.R$string.settings_heart_rate_detech_per_six_minute_desc_v2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new HeartRateSettingBean(string, string2, 2, false));
            String string3 = jf8.a().getString(com.heytap.health.settings.R$string.settings_heart_rate_detech_per_two_minute);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = jf8.a().getString(com.heytap.health.settings.R$string.settings_heart_rate_detech_per_two_minute_desc_v2);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            arrayList.add(new HeartRateSettingBean(string3, string4, 1, false));
            if (uv5Var.F7()) {
                String string5 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_title);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_desc);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                arrayList.add(new HeartRateSettingBean(string5, string6, 0, false));
                return arrayList;
            }
            String string7 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_title);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            String string8 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_desc);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            arrayList.add(new HeartRateSettingBean(string7, string8, 4, false));
            return arrayList;
        }
        if (uv5Var.R7()) {
            String string9 = jf8.a().getString(com.heytap.health.settings.R$string.settings_interval_monitor_title);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            String string10 = jf8.a().getString(com.heytap.health.settings.R$string.settings_heart_rate_detech_per_two_minute_desc_v2);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            HeartRateSettingBean h89Var = new HeartRateSettingBean(string9, string10, 1, false);
            String string11 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_title);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            String string12 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_desc);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            HeartRateSettingBean h89Var2 = new HeartRateSettingBean(string11, string12, 4, false);
            arrayList.add(h89Var);
            arrayList.add(h89Var2);
            return arrayList;
        }
        String string13 = jf8.a().getString(com.heytap.health.settings.R$string.settings_monitor_ai);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        String string14 = jf8.a().getString(com.heytap.health.settings.R$string.settings_monitor_ai_desc_v2);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        HeartRateSettingBean h89Var3 = new HeartRateSettingBean(string13, string14, 3, false);
        String string15 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_title);
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
        String string16 = jf8.a().getString(com.heytap.health.settings.R$string.settings_real_time_monitor_desc);
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
        HeartRateSettingBean h89Var4 = new HeartRateSettingBean(string15, string16, 4, false);
        arrayList.add(h89Var3);
        arrayList.add(h89Var4);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default List<SportHealthSetting> r2() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        ArrayList arrayList = new ArrayList();
        if (b0()) {
            arrayList.add(SportHealthSetting.NAP_NEWGOALSETTINGSELECTED);
            arrayList.add(SportHealthSetting.NAP_SUNSHINEDURATION);
            arrayList.add(SportHealthSetting.NAP_REGULAREARLYBEDTIME);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default MessageEvent t1(@NotNull Function1<? super Boolean, ? extends MessageEvent> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this instanceof uv5) {
            return block.invoke(Boolean.valueOf(((uv5) this).F7()));
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean w3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean x3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean x4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.F7() || uv5Var.j8() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean y() {
        if (this instanceof uv5) {
            return ((uv5) this).m9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean z2() {
        if (this instanceof uv5) {
            return ((uv5) this).b8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    default boolean z5() {
        return com.heytap.health.sport.cast.a.a.g();
    }
}
