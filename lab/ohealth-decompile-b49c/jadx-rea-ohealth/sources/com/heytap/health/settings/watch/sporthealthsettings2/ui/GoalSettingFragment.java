package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.picker.COUINumberPicker;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.GoalSettingFragment;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/GoalSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Lkotlin/Pair;", "", "q", "Lkotlin/Pair;", "getSTEP_LIMIT", "()Lkotlin/Pair;", "STEP_LIMIT", "r", "getACTIVITY_LIMIT", "ACTIVITY_LIMIT", CmcdData.STREAMING_FORMAT_SS, "getBREATH_LIMIT", "BREATH_LIMIT", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class GoalSettingFragment extends BasicPreferenceFragment<WellbeingGoalSettingViewModel> {
    public static final int t = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> STEP_LIMIT = TuplesKt.to(2, 20);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> ACTIVITY_LIMIT = TuplesKt.to(3, 12);

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> BREATH_LIMIT = TuplesKt.to(1, 60);

    public static final Unit Z0(final GoalSettingFragment goalSettingFragment, final DeviceSettings deviceSettings, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_physical_mental_health_tips);
        PrefDsl.s6(goalSettingFragment, category, "step_goal", new Function1() { // from class: com.oplus.aiunit.vision.kh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.a1(this.i, deviceSettings, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.lh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.r1(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        PrefDsl.s6(goalSettingFragment, category, "activity_goal", new Function1() { // from class: com.oplus.aiunit.vision.mh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.v1(this.i, deviceSettings, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.nh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.c1(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        PrefDsl.s6(goalSettingFragment, category, "breath_goal", new Function1() { // from class: com.oplus.aiunit.vision.oh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.j1(this.i, deviceSettings, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.ph8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.k1(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit a1(GoalSettingFragment goalSettingFragment, DeviceSettings deviceSettings, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(goalSettingFragment.STEP_LIMIT.getFirst().intValue());
        valuePicker.setMaxValue(goalSettingFragment.STEP_LIMIT.getSecond().intValue());
        valuePicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.dh8
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i) {
                return GoalSettingFragment.b1(i);
            }
        });
        valuePicker.setSelectedValueWidth(w0h.b(53.0f));
        valuePicker.setUnitText(w0h.j(R$string.settings_step));
        valuePicker.setValue(deviceSettings.getStepGoal().getSettingValue() / 1000);
        return Unit.INSTANCE;
    }

    public static final String b1(int i) {
        return String.valueOf(i * 1000);
    }

    public static final Unit c1(final GoalSettingFragment goalSettingFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i = R$string.settings_watch_activity_goal;
        valuePicker.setDialogTitle(i);
        valuePicker.setTitle(i);
        goalSettingFragment.r0(goalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.qh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.e1((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.rh8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoalSettingFragment.f1(valuePicker, ((Integer) obj).intValue());
            }
        });
        goalSettingFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.sh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.i1(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer e1(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getActivityGoal().getSettingValue());
    }

    public static final void f1(DialogCOUIPreference dialogCOUIPreference, int i) {
        dialogCOUIPreference.l(w0h.h(R$plurals.settings_watch_activity_goal_value, i));
    }

    public static final Unit i1(GoalSettingFragment goalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(goalSettingFragment), null, null, new GoalSettingFragment$showScreen$1$4$3$1(goalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit j1(GoalSettingFragment goalSettingFragment, DeviceSettings deviceSettings, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(goalSettingFragment.BREATH_LIMIT.getFirst().intValue());
        valuePicker.setMaxValue(goalSettingFragment.BREATH_LIMIT.getSecond().intValue());
        valuePicker.setUnitText(w0h.h(R$plurals.settings_watch_minute, deviceSettings.getMeditationBreathSettings().getSettingValue()));
        valuePicker.setValue(deviceSettings.getMeditationBreathSettings().getSettingValue());
        return Unit.INSTANCE;
    }

    public static final Unit k1(final GoalSettingFragment goalSettingFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i = R$string.settings_physical_mental_health_meditation_breath_goal;
        valuePicker.setDialogTitle(i);
        valuePicker.setTitle(i);
        goalSettingFragment.r0(goalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.eh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.n1((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.fh8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoalSettingFragment.o1(valuePicker, ((Integer) obj).intValue());
            }
        });
        goalSettingFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.gh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.q1(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer n1(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getMeditationBreathSettings().getSettingValue());
    }

    public static final void o1(DialogCOUIPreference dialogCOUIPreference, int i) {
        dialogCOUIPreference.l(w0h.h(R$plurals.settings_watch_exercise_time_goal_value, i));
    }

    public static final Unit q1(GoalSettingFragment goalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(goalSettingFragment), null, null, new GoalSettingFragment$showScreen$1$6$3$1(goalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit r1(final GoalSettingFragment goalSettingFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i = R$string.settings_watch_step_goal;
        valuePicker.setDialogTitle(i);
        valuePicker.setTitle(i);
        goalSettingFragment.r0(goalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.hh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.s1((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ih8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoalSettingFragment.t1(valuePicker, ((Integer) obj).intValue());
            }
        });
        goalSettingFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.jh8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.u1(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer s1(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getStepGoal().getSettingValue());
    }

    public static final void t1(DialogCOUIPreference dialogCOUIPreference, int i) {
        dialogCOUIPreference.l(w0h.k(R$string.settings_watch_step_goal_value, i));
    }

    public static final Unit u1(GoalSettingFragment goalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(goalSettingFragment), null, null, new GoalSettingFragment$showScreen$1$2$3$1(goalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit v1(GoalSettingFragment goalSettingFragment, DeviceSettings deviceSettings, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(goalSettingFragment.ACTIVITY_LIMIT.getFirst().intValue());
        valuePicker.setMaxValue(goalSettingFragment.ACTIVITY_LIMIT.getSecond().intValue());
        valuePicker.setUnitText(w0h.h(R$plurals.settings_watch_rate, 1));
        valuePicker.setValue(deviceSettings.getActivityGoal().getSettingValue());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final DeviceSettings deviceSettingsX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ch8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoalSettingFragment.Z0(this.i, deviceSettingsX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
