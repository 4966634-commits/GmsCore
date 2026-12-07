package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.QuietHRSettingFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.QuietHeartRateSetting;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Lkotlin/Pair;", "", "q", "Lkotlin/Pair;", "LIMIT_HIGH", "r", "LIMIT_LOW", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuietHRSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuietHRSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,142:1\n107#2,7:143\n124#2,6:150\n124#2,6:156\n*S KotlinDebug\n*F\n+ 1 QuietHRSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingFragment\n*L\n40#1:143,7\n61#1:150,6\n83#1:156,6\n*E\n"})
/* loaded from: classes11.dex */
public final class QuietHRSettingFragment extends BasicPreferenceFragment<QuietHRSettingViewModel> {
    public static final int s = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> LIMIT_HIGH = TuplesKt.to(10, 15);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> LIMIT_LOW = TuplesKt.to(40, 50);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 QuietHRSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingFragment\n*L\n1#1,130:1\n200#2:131\n61#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof QuietHeartRateSetting)) {
                obj = null;
            }
            QuietHeartRateSetting quietHeartRateSetting = (QuietHeartRateSetting) obj;
            Intrinsics.checkNotNull(quietHeartRateSetting);
            return Boolean.valueOf(quietHeartRateSetting.getQuietSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public b(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setVisible(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 QuietHRSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingFragment\n*L\n1#1,130:1\n200#2:131\n83#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof QuietHeartRateSetting)) {
                obj = null;
            }
            QuietHeartRateSetting quietHeartRateSetting = (QuietHeartRateSetting) obj;
            Intrinsics.checkNotNull(quietHeartRateSetting);
            return Boolean.valueOf(quietHeartRateSetting.getQuietSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public d(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setVisible(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 QuietHRSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingFragment\n*L\n1#1,130:1\n200#2:131\n40#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof QuietHeartRateSetting)) {
                obj = null;
            }
            QuietHeartRateSetting quietHeartRateSetting = (QuietHeartRateSetting) obj;
            Intrinsics.checkNotNull(quietHeartRateSetting);
            return Boolean.valueOf(quietHeartRateSetting.getQuietSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class f implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public f(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.i = cOUISwitchLoadingPreference;
        }

        public final void a(Boolean bool) {
            this.i.j();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.i;
            Intrinsics.checkNotNull(bool);
            cOUISwitchLoadingPreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    public static final Unit W0(final QuietHRSettingFragment quietHRSettingFragment, final QuietHeartRateSetting quietHeartRateSetting, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.s6(quietHRSettingFragment, category, "high_heart_rate", new Function1() { // from class: com.oplus.aiunit.vision.akf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.X0(this.i, quietHeartRateSetting, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.bkf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.a1(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit X0(QuietHRSettingFragment quietHRSettingFragment, QuietHeartRateSetting quietHeartRateSetting, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(quietHRSettingFragment.LIMIT_HIGH.getFirst().intValue());
        valuePicker.setMaxValue(quietHRSettingFragment.LIMIT_HIGH.getSecond().intValue());
        valuePicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.sjf
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i) {
                return QuietHRSettingFragment.Z0(i);
            }
        });
        valuePicker.setSelectedValueWidth(w0h.b(26.0f));
        valuePicker.setValue(quietHeartRateSetting.getHighValue() / 10);
        valuePicker.setUnitText(w0h.j(R$string.settings_times_per_minute));
        return Unit.INSTANCE;
    }

    public static final String Z0(int i) {
        return String.valueOf(i * 10);
    }

    public static final Unit a1(final QuietHRSettingFragment quietHRSettingFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i = R$string.settings_watch_quiet_rate_value_str;
        valuePicker.setTitle(i);
        valuePicker.setSummary(R$string.settings_quite_heart_rate_high_warning_desc);
        valuePicker.setDialogTitle(i);
        quietHRSettingFragment.r0(quietHRSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.dkf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.b1((QuietHeartRateSetting) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ekf
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QuietHRSettingFragment.c1(valuePicker, ((Integer) obj).intValue());
            }
        });
        LiveData<Y> liveDataX = quietHRSettingFragment.q0().x(new a());
        Object context = valuePicker.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new QuietHRSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(valuePicker)));
        quietHRSettingFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.rjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.e1(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer b1(QuietHeartRateSetting changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getHighValue());
    }

    public static final void c1(DialogCOUIPreference dialogCOUIPreference, int i) {
        dialogCOUIPreference.l(w0h.k(R$string.settings_watch_high_rate_value, i));
    }

    public static final Unit e1(QuietHRSettingFragment quietHRSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(quietHRSettingFragment), null, null, new QuietHRSettingFragment$showScreen$2$2$4$1(quietHRSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit f1(final QuietHRSettingFragment quietHRSettingFragment, final QuietHeartRateSetting quietHeartRateSetting, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.s6(quietHRSettingFragment, category, "low_heart_rate", new Function1() { // from class: com.oplus.aiunit.vision.yjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.i1(this.i, quietHeartRateSetting, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.zjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.j1(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit i1(QuietHRSettingFragment quietHRSettingFragment, QuietHeartRateSetting quietHeartRateSetting, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(quietHRSettingFragment.LIMIT_LOW.getFirst().intValue());
        valuePicker.setMaxValue(quietHRSettingFragment.LIMIT_LOW.getSecond().intValue());
        valuePicker.setValue(quietHeartRateSetting.getLowValue());
        valuePicker.setUnitText(w0h.j(R$string.settings_times_per_minute));
        return Unit.INSTANCE;
    }

    public static final Unit j1(final QuietHRSettingFragment quietHRSettingFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i = R$string.settings_watch_quiet_rate_low_value_str;
        valuePicker.setTitle(i);
        valuePicker.setSummary(R$string.settings_watch_quiet_rate_low_value_desc);
        valuePicker.setDialogTitle(i);
        quietHRSettingFragment.r0(quietHRSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.tjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.k1((QuietHeartRateSetting) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ujf
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QuietHRSettingFragment.n1(valuePicker, ((Integer) obj).intValue());
            }
        });
        LiveData<Y> liveDataX = quietHRSettingFragment.q0().x(new c());
        Object context = valuePicker.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new QuietHRSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(valuePicker)));
        quietHRSettingFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.vjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.o1(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer k1(QuietHeartRateSetting changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getLowValue());
    }

    public static final void n1(DialogCOUIPreference dialogCOUIPreference, int i) {
        dialogCOUIPreference.l(w0h.k(R$string.settings_watch_high_rate_value, i));
    }

    public static final Unit o1(QuietHRSettingFragment quietHRSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(quietHRSettingFragment), null, null, new QuietHRSettingFragment$showScreen$3$2$4$1(quietHRSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit q1(final QuietHRSettingFragment quietHRSettingFragment, final QuietHeartRateSetting quietHeartRateSetting, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(quietHRSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ckf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.r1(this.i, quietHeartRateSetting, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit r1(QuietHRSettingFragment quietHRSettingFragment, QuietHeartRateSetting quietHeartRateSetting, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_quite_heart_rate_warning);
        switchLoading.setSummary(R$string.settings_quite_heart_rate_warning_desc);
        LiveData<Y> liveDataX = quietHRSettingFragment.q0().x(new e());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new QuietHRSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        switchLoading.m(new QuietHRSettingFragment$showScreen$1$1$2(quietHRSettingFragment, quietHeartRateSetting, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final QuietHeartRateSetting quietHeartRateSettingX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.qjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.q1(this.i, quietHeartRateSettingX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.wjf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuietHRSettingFragment.W0(this.i, quietHeartRateSettingX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        if (q0().h0().W4()) {
            PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.xjf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return QuietHRSettingFragment.f1(this.i, quietHeartRateSettingX, (HCOUIPreferenceCategory) obj);
                }
            }, 1, null);
        }
    }
}
