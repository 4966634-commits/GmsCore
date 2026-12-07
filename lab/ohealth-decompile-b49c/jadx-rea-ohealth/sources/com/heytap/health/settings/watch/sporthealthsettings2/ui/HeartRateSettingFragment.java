package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.HeartRateSettingFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.HeartRateDetect;
import com.oplus.aiunit.vision.HeartRateSettingBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n107#2,7:144\n99#2,6:151\n124#2,6:157\n1869#3,2:163\n*S KotlinDebug\n*F\n+ 1 HeartRateSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingFragment\n*L\n44#1:144,7\n56#1:151,6\n57#1:157,6\n52#1:163,2\n*E\n"})
/* loaded from: classes11.dex */
public final class HeartRateSettingFragment extends BasicPreferenceFragment<HeartRateSettingViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 HeartRateSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingFragment\n*L\n1#1,130:1\n200#2:131\n44#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof HeartRateDetect)) {
                obj = null;
            }
            HeartRateDetect heartRateDetect = (HeartRateDetect) obj;
            Intrinsics.checkNotNull(heartRateDetect);
            return Boolean.valueOf(heartRateDetect.getAutoSwitch().getAutoMeasureHeartRateEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 HeartRateSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingFragment\n*L\n1#1,130:1\n200#2:131\n56#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        public final /* synthetic */ HeartRateSettingBean i;

        public c(HeartRateSettingBean heartRateSettingBean) {
            this.i = heartRateSettingBean;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof HeartRateDetect)) {
                obj = null;
            }
            HeartRateDetect heartRateDetect = (HeartRateDetect) obj;
            Intrinsics.checkNotNull(heartRateDetect);
            return Boolean.valueOf(this.i.getType() == heartRateDetect.getAutoSwitch().getHeartRateInterval());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public d(TwoStatePreference twoStatePreference) {
            this.i = twoStatePreference;
        }

        public final void a(Boolean bool) {
            TwoStatePreference twoStatePreference = this.i;
            Intrinsics.checkNotNull(bool);
            twoStatePreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 HeartRateSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingFragment\n*L\n1#1,130:1\n200#2:131\n57#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof HeartRateDetect)) {
                obj = null;
            }
            HeartRateDetect heartRateDetect = (HeartRateDetect) obj;
            Intrinsics.checkNotNull(heartRateDetect);
            return Boolean.valueOf(heartRateDetect.getAutoSwitch().getAutoMeasureHeartRateEnable());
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

    public static final Unit H0(final HeartRateSettingFragment heartRateSettingFragment, final boolean z, PreferenceScreen preferenceScreen, final HeartRateDetect heartRateDetect, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(heartRateSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.j89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateSettingFragment.I0(z, heartRateSettingFragment, heartRateDetect, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        if (!z) {
            PrefDsl.c5(heartRateSettingFragment, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.k89
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeartRateSettingFragment.L0(heartRateDetect, heartRateSettingFragment, (HCOUIPreferenceCategory) obj);
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit I0(boolean z, HeartRateSettingFragment heartRateSettingFragment, HeartRateDetect heartRateDetect, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_watch_auto_measure_heart_rate);
        if (z) {
            switchLoading.setSummary(R$string.settings_device_auto_measure_heart_rate_watch4_desc);
        } else {
            switchLoading.setSummary(R$string.settings_device_auto_measure_heart_rate_desc);
        }
        LiveData<Y> liveDataX = heartRateSettingFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new HeartRateSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new HeartRateSettingFragment$showScreen$1$1$2(heartRateSettingFragment, heartRateDetect, null));
        return Unit.INSTANCE;
    }

    public static final Unit L0(HeartRateDetect heartRateDetect, final HeartRateSettingFragment heartRateSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        for (final HeartRateSettingBean heartRateSettingBean : heartRateDetect.b()) {
            PrefDsl.T3(heartRateSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.l89
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HeartRateSettingFragment.M0(heartRateSettingBean, heartRateSettingFragment, (COUIMarkPreference) obj);
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit M0(HeartRateSettingBean heartRateSettingBean, HeartRateSettingFragment heartRateSettingFragment, COUIMarkPreference mark) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        mark.setTitle(heartRateSettingBean.getTitle());
        mark.setSummary(heartRateSettingBean.getText());
        LiveData<Y> liveDataX = heartRateSettingFragment.q0().x(new c(heartRateSettingBean));
        Object context = mark.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new HeartRateSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(mark)));
        LiveData<Y> liveDataX2 = heartRateSettingFragment.q0().x(new e());
        Object context2 = mark.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new HeartRateSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(mark)));
        heartRateSettingFragment.V9(mark, new HeartRateSettingFragment$showScreen$1$2$1$1$3(heartRateSettingFragment, heartRateSettingBean, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull final PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final HeartRateDetect heartRateDetectX = q0().X();
        final boolean zI0 = q0().I0();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.i89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartRateSettingFragment.H0(this.i, zI0, preferenceScreen, heartRateDetectX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
