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
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SportHeartRateFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zyk;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Lkotlin/Pair;", "", "q", "Lkotlin/Pair;", "SPORT_HEART_LIMIT", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportHeartRateUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHeartRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,102:1\n107#2,7:103\n124#2,6:110\n*S KotlinDebug\n*F\n+ 1 SportHeartRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateFragment\n*L\n38#1:103,7\n59#1:110,6\n*E\n"})
/* loaded from: classes11.dex */
public final class SportHeartRateFragment extends BasicPreferenceFragment<SportHeartRateViewModel> {
    public static final int r = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> SPORT_HEART_LIMIT = TuplesKt.to(100, 220);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SportHeartRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateFragment\n*L\n1#1,130:1\n200#2:131\n38#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof zyk)) {
                obj = null;
            }
            zyk zykVar = (zyk) obj;
            Intrinsics.checkNotNull(zykVar);
            return Boolean.valueOf(zykVar.getHighRateNotificationEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public b(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SportHeartRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateFragment\n*L\n1#1,130:1\n200#2:131\n59#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof zyk)) {
                obj = null;
            }
            zyk zykVar = (zyk) obj;
            Intrinsics.checkNotNull(zykVar);
            return Boolean.valueOf(zykVar.getHighRateNotificationEnable());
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

    public static final Unit P0(final SportHeartRateFragment sportHeartRateFragment, final zyk zykVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(sportHeartRateFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.adk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.Q0(this.i, zykVar, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q0(SportHeartRateFragment sportHeartRateFragment, zyk zykVar, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_watch_high_rate_notification_01);
        switchLoading.setSummary(R$string.settings_sports_heart_rate_warning_desc);
        LiveData<Y> liveDataX = sportHeartRateFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SportHeartRateFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new SportHeartRateFragment$showScreen$1$1$2(sportHeartRateFragment, zykVar, null));
        return Unit.INSTANCE;
    }

    public static final Unit R0(final SportHeartRateFragment sportHeartRateFragment, final zyk zykVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.s6(sportHeartRateFragment, category, "sport_heartrate", new Function1() { // from class: com.oplus.aiunit.vision.yck
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.S0(this.i, zykVar, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.zck
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.T0(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit S0(SportHeartRateFragment sportHeartRateFragment, zyk zykVar, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(sportHeartRateFragment.SPORT_HEART_LIMIT.getFirst().intValue());
        valuePicker.setMaxValue(sportHeartRateFragment.SPORT_HEART_LIMIT.getSecond().intValue());
        valuePicker.setValue(zykVar.getHighHeartRateValue());
        valuePicker.setSelectedValueWidth(w0h.b(26.0f));
        valuePicker.setUnitText(w0h.j(R$string.settings_times_per_minute));
        return Unit.INSTANCE;
    }

    public static final Unit T0(final SportHeartRateFragment sportHeartRateFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i = R$string.settings_watch_high_rate_value_str;
        valuePicker.setDialogTitle(i);
        valuePicker.setTitle(i);
        valuePicker.setSummary(R$string.settings_high_heart_rate_hint_msg_v2);
        sportHeartRateFragment.r0(sportHeartRateFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.bdk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.U0((zyk) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.cdk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SportHeartRateFragment.V0(valuePicker, ((Integer) obj).intValue());
            }
        });
        LiveData<Y> liveDataX = sportHeartRateFragment.q0().x(new c());
        Object context = valuePicker.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SportHeartRateFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(valuePicker)));
        sportHeartRateFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.ddk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.W0(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer U0(zyk changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getHighHeartRateValue());
    }

    public static final void V0(DialogCOUIPreference dialogCOUIPreference, int i) {
        dialogCOUIPreference.l(w0h.k(R$string.settings_watch_high_rate_value, i));
    }

    public static final Unit W0(SportHeartRateFragment sportHeartRateFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sportHeartRateFragment), null, null, new SportHeartRateFragment$showScreen$2$2$4$1(sportHeartRateFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final zyk zykVarX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.wck
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.P0(this.i, zykVarX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.xck
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportHeartRateFragment.R0(this.i, zykVarX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
