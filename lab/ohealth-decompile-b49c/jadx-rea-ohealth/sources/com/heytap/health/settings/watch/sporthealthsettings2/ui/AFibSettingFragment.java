package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.AFibSettingFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.s0;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/AFibSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/AFibSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAFibSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFibSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/AFibSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,105:1\n107#2,7:106\n*S KotlinDebug\n*F\n+ 1 AFibSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/AFibSettingFragment\n*L\n37#1:106,7\n*E\n"})
/* loaded from: classes11.dex */
public final class AFibSettingFragment extends BasicPreferenceFragment<AFibSettingViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 AFibSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/AFibSettingFragment\n*L\n1#1,130:1\n200#2:131\n37#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof s0)) {
                obj = null;
            }
            s0 s0Var = (s0) obj;
            Intrinsics.checkNotNull(s0Var);
            return Boolean.valueOf(s0Var.getSwitchEnable());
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

    public static final Unit W0(final AFibSettingFragment aFibSettingFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        aFibSettingFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.X0(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit X0(AFibSettingFragment aFibSettingFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.settings_device_afib);
        ViewDsl.I1(aFibSettingFragment, icon, -1, w0h.b(256.0f), null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit Z0(final AFibSettingFragment aFibSettingFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        ViewDsl.o3(aFibSettingFragment, layoutDsl, w0h.b(32.0f), 0, 2, null);
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.i1(this.i, (TextView) obj);
            }
        });
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.k1(this.i, (TextView) obj);
            }
        });
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.n1(this.i, (TextView) obj);
            }
        });
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.a1(this.i, (TextView) obj);
            }
        });
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.b1(this.i, (TextView) obj);
            }
        });
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.e1(this.i, (TextView) obj);
            }
        });
        aFibSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.f1(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit a1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_about_desc);
        aFibSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit b1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_more_desc);
        aFibSettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(aFibSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.c1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit c1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(14.0f);
        linearParam.bottomMargin = w0h.b(4.0f);
        return Unit.INSTANCE;
    }

    public static final Unit e1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_more_desc_1);
        aFibSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit f1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_more_desc_2);
        aFibSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit i1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_heart_rhythm_abnormal);
        aFibSettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(aFibSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.j1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit j1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(26.0f);
        linearParam.bottomMargin = w0h.b(4.0f);
        return Unit.INSTANCE;
    }

    public static final Unit k1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_heart_rhythm_abnormal_desc);
        aFibSettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit n1(AFibSettingFragment aFibSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.settings_afib_about);
        aFibSettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(aFibSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.o1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit o1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(14.0f);
        linearParam.bottomMargin = w0h.b(4.0f);
        return Unit.INSTANCE;
    }

    public static final Unit q1(final AFibSettingFragment aFibSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(aFibSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.r1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit r1(AFibSettingFragment aFibSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_afib_heart_rhythm_abnormal_warn);
        switchLoading.setSummary(R$string.settings_afib_heart_rhythm_abnormal_warn_switch_desc);
        LiveData<Y> liveDataX = aFibSettingFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new AFibSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new AFibSettingFragment$showScreen$2$1$2(aFibSettingFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        int i = R$layout.lib_ui_layout_linearlayout_preference;
        PrefDsl.W5(this, preferenceScreen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.W0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.q1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFibSettingFragment.Z0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
