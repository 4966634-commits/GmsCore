package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import android.content.Context;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskAssessmentActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.SleepSpo2IntervalMonitorFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/SleepSpo2IntervalMonitorFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/SleepSpo2IntervalMonitorViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepSpo2IntervalMonitorUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepSpo2IntervalMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/SleepSpo2IntervalMonitorFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n+ 3 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n*L\n1#1,98:1\n107#2,7:99\n780#3,2:106\n*S KotlinDebug\n*F\n+ 1 SleepSpo2IntervalMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/SleepSpo2IntervalMonitorFragment\n*L\n37#1:99,7\n58#1:106,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepSpo2IntervalMonitorFragment extends BasicPreferenceFragment<SleepSpo2IntervalMonitorViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepSpo2IntervalMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/SleepSpo2IntervalMonitorFragment\n*L\n1#1,130:1\n200#2:131\n37#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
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

    public static final Unit M0(final SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(sleepSpo2IntervalMonitorFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.qdj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepSpo2IntervalMonitorFragment.P0(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit P0(SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.band_sleep_spo2_interval_monitor);
        switchLoading.setSummary(R$string.band_interval_monitor_desc);
        LiveData<Y> liveDataX = sleepSpo2IntervalMonitorFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SleepSpo2IntervalMonitorFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new SleepSpo2IntervalMonitorFragment$showScreen$1$1$2(sleepSpo2IntervalMonitorFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit Q0(final SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        sleepSpo2IntervalMonitorFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        sleepSpo2IntervalMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.rdj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepSpo2IntervalMonitorFragment.R0(this.i, (TextView) obj);
            }
        });
        sleepSpo2IntervalMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.sdj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepSpo2IntervalMonitorFragment.S0(this.i, (TextView) obj);
            }
        });
        sleepSpo2IntervalMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.tdj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepSpo2IntervalMonitorFragment.T0(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit R0(SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_interval_monitor_tip1);
        sleepSpo2IntervalMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit S0(SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_interval_monitor_tip2);
        sleepSpo2IntervalMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit T0(final SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        sleepSpo2IntervalMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        String strJ = w0h.j(R$string.settings_health_snoring_risk_assessment);
        String strM = w0h.m(R$string.band_interval_monitor_tip3, strJ);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        puj.b(textView, strM, strJ, sleepSpo2IntervalMonitorFragment.themeColor(context), new Function0() { // from class: com.oplus.aiunit.vision.udj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SleepSpo2IntervalMonitorFragment.U0(this.i);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit U0(SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment) {
        FragmentActivity fragmentActivityRequireActivity = sleepSpo2IntervalMonitorFragment.requireActivity();
        Intent intent = new Intent(sleepSpo2IntervalMonitorFragment.requireActivity(), (Class<?>) SnoringRiskAssessmentActivity.class);
        intent.putExtra("setting_device_params", sleepSpo2IntervalMonitorFragment.q0().F0());
        fragmentActivityRequireActivity.startActivity(intent);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.odj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepSpo2IntervalMonitorFragment.M0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, R$layout.lib_ui_layout_linearlayout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.pdj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepSpo2IntervalMonitorFragment.Q0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
