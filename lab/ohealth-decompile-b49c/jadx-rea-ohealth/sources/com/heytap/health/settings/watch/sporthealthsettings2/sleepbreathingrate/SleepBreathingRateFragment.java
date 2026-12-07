package com.heytap.health.settings.watch.sporthealthsettings2.sleepbreathingrate;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepbreathingrate.SleepBreathingRateFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepbreathingrate/SleepBreathingRateFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepbreathingrate/SleepBreathingRateViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepBreathingRateUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepBreathingRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepbreathingrate/SleepBreathingRateFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,85:1\n107#2,7:86\n*S KotlinDebug\n*F\n+ 1 SleepBreathingRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepbreathingrate/SleepBreathingRateFragment\n*L\n33#1:86,7\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepBreathingRateFragment extends BasicPreferenceFragment<SleepBreathingRateViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepBreathingRateUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepbreathingrate/SleepBreathingRateFragment\n*L\n1#1,130:1\n200#2:131\n33#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            Intrinsics.checkNotNull(bool);
            bool.booleanValue();
            return bool;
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

    public static final Unit P0(final SleepBreathingRateFragment sleepBreathingRateFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(sleepBreathingRateFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.fvi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.Q0(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q0(SleepBreathingRateFragment sleepBreathingRateFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_sleep_breathing_rate_monitor);
        switchLoading.setSummary(R$string.settings_health_sleep_breathing_rate_des);
        LiveData<Y> liveDataX = sleepBreathingRateFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SleepBreathingRateFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new SleepBreathingRateFragment$showScreen$1$1$2(sleepBreathingRateFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit R0(final SleepBreathingRateFragment sleepBreathingRateFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        sleepBreathingRateFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        sleepBreathingRateFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.gvi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.S0(this.i, (TextView) obj);
            }
        });
        sleepBreathingRateFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.hvi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.T0(this.i, (TextView) obj);
            }
        });
        sleepBreathingRateFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.ivi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.U0(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit S0(SleepBreathingRateFragment sleepBreathingRateFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_health_sleep_breathing_rate_tip1);
        sleepBreathingRateFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit T0(SleepBreathingRateFragment sleepBreathingRateFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_health_sleep_breathing_rate_tip2);
        sleepBreathingRateFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit U0(SleepBreathingRateFragment sleepBreathingRateFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_understand_more_tips);
        sleepBreathingRateFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(sleepBreathingRateFragment.themeColor(context));
        ViewDsl.I1(sleepBreathingRateFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.jvi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.V0((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kvi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepBreathingRateFragment.W0(view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit V0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final void W0(View view) {
        u1.c().a("/sleep/SleepBreathRateDescriptionActivity").navigation();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.dvi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.P0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, R$layout.lib_ui_layout_linearlayout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.evi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepBreathingRateFragment.R0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
