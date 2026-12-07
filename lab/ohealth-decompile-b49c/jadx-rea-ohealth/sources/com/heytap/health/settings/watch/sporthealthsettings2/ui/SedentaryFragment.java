package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SedentaryFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSedentaryUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SedentaryUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,71:1\n107#2,7:72\n124#2,6:79\n107#2,7:85\n*S KotlinDebug\n*F\n+ 1 SedentaryUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryFragment\n*L\n28#1:72,7\n37#1:79,6\n38#1:85,7\n*E\n"})
/* loaded from: classes11.dex */
public final class SedentaryFragment extends BasicPreferenceFragment<SedentaryViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SedentaryUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryFragment\n*L\n1#1,130:1\n200#2:131\n28#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(deviceSettings.getSedentary().getSedentaryRemindEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SedentaryUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryFragment\n*L\n1#1,130:1\n200#2:131\n38#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(deviceSettings.getSedentary().getDisableInLunchBreak());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public d(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SedentaryUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryFragment\n*L\n1#1,130:1\n200#2:131\n37#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(deviceSettings.getSedentary().getSedentaryRemindEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class f implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public f(Preference preference) {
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

    public static final Unit G0(final SedentaryFragment sedentaryFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(sedentaryFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.nvh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SedentaryFragment.H0(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        if (sedentaryFragment.q0().h0().S0()) {
            PrefDsl.F9(sedentaryFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ovh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SedentaryFragment.I0(this.i, (HCOUISwitchLoadingPreference) obj);
                }
            }, 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit H0(SedentaryFragment sedentaryFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        LiveData<Y> liveDataX = sedentaryFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SedentaryFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.setTitle(R$string.settings_watch_sedentary_remind);
        switchLoading.setSummary(R$string.settings_watch_sedentary_remind_description_v2);
        switchLoading.m(new SedentaryFragment$showScreen$1$1$2(sedentaryFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit I0(SedentaryFragment sedentaryFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        LiveData<Y> liveDataX = sedentaryFragment.q0().x(new e());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SedentaryFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        LiveData<Y> liveDataX2 = sedentaryFragment.q0().x(new c());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new SedentaryFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(switchLoading)));
        switchLoading.setTitle(R$string.settings_not_notify_between_12_and_14);
        switchLoading.m(new SedentaryFragment$showScreen$1$2$3(sedentaryFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.mvh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SedentaryFragment.G0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
