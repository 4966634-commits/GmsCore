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
import com.heytap.health.settings.watch.sporthealthsettings2.ui.FallDownFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.qe7;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/FallDownFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/FallDownViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFallDownUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallDownUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/FallDownFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,98:1\n107#2,7:99\n*S KotlinDebug\n*F\n+ 1 FallDownUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/FallDownFragment\n*L\n42#1:99,7\n*E\n"})
/* loaded from: classes11.dex */
public final class FallDownFragment extends BasicPreferenceFragment<FallDownViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 FallDownUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/FallDownFragment\n*L\n1#1,130:1\n200#2:131\n42#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof qe7)) {
                obj = null;
            }
            qe7 qe7Var = (qe7) obj;
            Intrinsics.checkNotNull(qe7Var);
            return Boolean.valueOf(qe7Var.getSwitchEnable());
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

    public static final Unit T0(final FallDownFragment fallDownFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        fallDownFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.oe7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.U0(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit U0(FallDownFragment fallDownFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.settings_device_fall_down);
        ViewDsl.I1(fallDownFragment, icon, -1, w0h.b(256.0f), null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit V0(final FallDownFragment fallDownFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        fallDownFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        fallDownFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.je7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.Z0(this.i, (TextView) obj);
            }
        });
        fallDownFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.ke7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.a1(this.i, (TextView) obj);
            }
        });
        fallDownFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.le7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.c1(this.i, (TextView) obj);
            }
        });
        fallDownFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.me7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.W0(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit W0(FallDownFragment fallDownFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        fallDownFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(fallDownFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.pe7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.X0((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setText(R$string.settings_fall_down_notice_2);
        return Unit.INSTANCE;
    }

    public static final Unit X0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(7.0f);
        return Unit.INSTANCE;
    }

    public static final Unit Z0(FallDownFragment fallDownFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        fallDownFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setText(R$string.settings_fall_down_sos_call_v2);
        return Unit.INSTANCE;
    }

    public static final Unit a1(FallDownFragment fallDownFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        fallDownFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(fallDownFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.ge7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.b1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setText(R$string.settings_fall_down_notice);
        return Unit.INSTANCE;
    }

    public static final Unit b1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(16.0f);
        return Unit.INSTANCE;
    }

    public static final Unit c1(FallDownFragment fallDownFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        fallDownFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(fallDownFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.fe7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.e1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setText(R$string.settings_fall_down_notice_1);
        return Unit.INSTANCE;
    }

    public static final Unit e1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(7.0f);
        return Unit.INSTANCE;
    }

    public static final Unit f1(final FallDownFragment fallDownFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(fallDownFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ne7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.i1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit i1(FallDownFragment fallDownFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setSummary(R$string.settings_fall_down_tips);
        LiveData<Y> liveDataX = fallDownFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new FallDownFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new FallDownFragment$showScreen$2$1$2(fallDownFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        int i = R$layout.lib_ui_layout_linearlayout_preference;
        PrefDsl.W5(this, preferenceScreen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.ee7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.T0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.he7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.f1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.ie7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallDownFragment.V0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
