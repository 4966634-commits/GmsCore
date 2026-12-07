package com.heytap.health.settings.watch.sporthealthsettings2.ui;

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
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SleepRapidEyeMonitorSettingFragment;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SleepRapidEyeMonitorSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SleepRapidEyeMonitorSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "", "q", "I", "SLEEP_REM_INDEX", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRapidEyeMonitorSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRapidEyeMonitorSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SleepRapidEyeMonitorSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,103:1\n107#2,7:104\n*S KotlinDebug\n*F\n+ 1 SleepRapidEyeMonitorSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SleepRapidEyeMonitorSettingFragment\n*L\n32#1:104,7\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepRapidEyeMonitorSettingFragment extends BasicPreferenceFragment<SleepRapidEyeMonitorSettingViewModel> {
    public static final int r = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    public final int SLEEP_REM_INDEX = 4;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepRapidEyeMonitorSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SleepRapidEyeMonitorSettingFragment\n*L\n1#1,130:1\n200#2:131\n32#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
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

    public static final Unit V0(final SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        sleepRapidEyeMonitorSettingFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        sleepRapidEyeMonitorSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.b9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.c1(this.i, (TextView) obj);
            }
        });
        sleepRapidEyeMonitorSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.c9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.e1(this.i, (TextView) obj);
            }
        });
        sleepRapidEyeMonitorSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.d9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.i1(this.i, (TextView) obj);
            }
        });
        sleepRapidEyeMonitorSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.e9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.j1(this.i, (TextView) obj);
            }
        });
        sleepRapidEyeMonitorSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.f9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.W0(this.i, (TextView) obj);
            }
        });
        sleepRapidEyeMonitorSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.g9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.Z0(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit W0(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_rapid_eye_movement_desc3);
        sleepRapidEyeMonitorSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(sleepRapidEyeMonitorSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.i9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.X0((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit X0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final Unit Z0(final SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_understand_more_tips);
        sleepRapidEyeMonitorSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(sleepRapidEyeMonitorSettingFragment.themeColor(context));
        ViewDsl.I1(sleepRapidEyeMonitorSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.x8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.a1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y8j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepRapidEyeMonitorSettingFragment.b1(this.i, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit a1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final void b1(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, View view) {
        u1.c().a("/sleep/SleepStageDescriptionActivity").withInt("sleep_show_index", sleepRapidEyeMonitorSettingFragment.SLEEP_REM_INDEX).navigation();
    }

    public static final Unit c1(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_rapid_eye_movement_monitor_desc1_title);
        sleepRapidEyeMonitorSettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit e1(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_rapid_eye_movement_desc1);
        sleepRapidEyeMonitorSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(sleepRapidEyeMonitorSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.z8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.f1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit f1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final Unit i1(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_rapid_eye_movement_desc2);
        sleepRapidEyeMonitorSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit j1(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_sleep_rapid_eye_movement_monitor_desc2_title);
        sleepRapidEyeMonitorSettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(sleepRapidEyeMonitorSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.w8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.k1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit k1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(16.0f);
        return Unit.INSTANCE;
    }

    public static final Unit n1(final SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(sleepRapidEyeMonitorSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.h9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.o1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit o1(SleepRapidEyeMonitorSettingFragment sleepRapidEyeMonitorSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_sleep_rapid_eye_movement_monitor);
        switchLoading.setSummary(R$string.settings_sleep_rem_monitor_desc);
        LiveData<Y> liveDataX = sleepRapidEyeMonitorSettingFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SleepRapidEyeMonitorSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new SleepRapidEyeMonitorSettingFragment$showScreen$1$1$2(sleepRapidEyeMonitorSettingFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.v8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.n1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, R$layout.lib_ui_layout_linearlayout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.a9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRapidEyeMonitorSettingFragment.V0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
