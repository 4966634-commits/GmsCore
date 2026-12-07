package com.heytap.health.watchpair.clause;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceScreen;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.clause.ExperienceUiFragment;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchpair/clause/ExperienceUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "Lcom/heytap/health/watchpair/clause/ExperienceActivity;", "t1", "()Lcom/heytap/health/watchpair/clause/ExperienceActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ExperienceUiFragment extends OobeUiPrefFragment {
    public static final Unit A1(final ExperienceUiFragment experienceUiFragment, String str, String str2, int i, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setIcon(R$drawable.device_pair_oobe_experience);
        text.setTitle(R$string.oobe_clause_experience_title);
        text.m(true);
        Context contextRequireContext = experienceUiFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        text.setSummary(puj.a(contextRequireContext, str, str2, i, new Function0() { // from class: com.oplus.aiunit.vision.f97
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExperienceUiFragment.B1(this.i);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit B1(ExperienceUiFragment experienceUiFragment) {
        experienceUiFragment.t1().sb();
        return Unit.INSTANCE;
    }

    public static final Unit u1(ExperienceUiFragment experienceUiFragment) {
        experienceUiFragment.t1().rb(false);
        return Unit.INSTANCE;
    }

    public static final Unit v1(ExperienceUiFragment experienceUiFragment) {
        experienceUiFragment.t1().rb(true);
        return Unit.INSTANCE;
    }

    public static final Unit z1(final ExperienceUiFragment experienceUiFragment, final String str, final String str2, final int i, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.w6(experienceUiFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.e97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExperienceUiFragment.A1(this.i, str, str2, i, (HCOUIPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        String string = getString(R$string.oobe_not_join);
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.b97
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExperienceUiFragment.u1(this.i);
            }
        };
        String string2 = getString(R$string.oobe_join);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        OobeUiPrefFragment.a1(this, frameLayout, string, function0, string2, new Function0() { // from class: com.oplus.aiunit.vision.c97
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExperienceUiFragment.v1(this.i);
            }
        }, null, 16, null);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final String string = getString(R$string.oobe_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final String str = getString(R$string.oobe_clause_experience_dsp_new) + string;
        final int iA = zb2.a(requireContext(), R$attr.couiColorPrimary);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.d97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExperienceUiFragment.z1(this.i, str, string, iA, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final ExperienceActivity t1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.clause.ExperienceActivity");
        return (ExperienceActivity) fragmentActivityRequireActivity;
    }
}
