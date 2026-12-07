package com.heytap.health.watchpair.parentalcontrol;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceScreen;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.parentalcontrol.ParentalGuideUiFragment;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/ParentalGuideUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlGuideActivity;", "u1", "()Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlGuideActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ParentalGuideUiFragment extends OobeUiPrefFragment {
    public static final Unit A1(final ParentalGuideUiFragment parentalGuideUiFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        parentalGuideUiFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.p8e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParentalGuideUiFragment.B1(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit B1(ParentalGuideUiFragment parentalGuideUiFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.oobe_family_statement);
        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
        parentalGuideUiFragment.linearParam(icon, w0h.b(280.0f), -2, new Function1() { // from class: com.oplus.aiunit.vision.q8e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParentalGuideUiFragment.C1((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit C1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.gravity = 1;
        linearParam.topMargin = w0h.b(20.0f);
        linearParam.bottomMargin = w0h.b(20.0f);
        return Unit.INSTANCE;
    }

    public static final Unit L1(ParentalGuideUiFragment parentalGuideUiFragment) {
        u1.c().a("/operation/report/OperationWebViewActivity").withString("jumpUrl", gjd.a(lo4.managerApi.h()).Q2()).navigation(parentalGuideUiFragment.u1());
        return Unit.INSTANCE;
    }

    public static final Unit v1(ParentalGuideUiFragment parentalGuideUiFragment) {
        parentalGuideUiFragment.u1().rb();
        return Unit.INSTANCE;
    }

    public static final Unit z1(final ParentalGuideUiFragment parentalGuideUiFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.W5(parentalGuideUiFragment, category, 0, true, false, new Function1() { // from class: com.oplus.aiunit.vision.o8e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParentalGuideUiFragment.A1(this.i, (LinearLayout) obj);
            }
        }, 5, null);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        String string = getString(R$string.oobe_clause_comtinue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        OobeUiPrefFragment.H0(this, frameLayout, string, null, new Function0() { // from class: com.oplus.aiunit.vision.l8e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ParentalGuideUiFragment.v1(this.i);
            }
        }, 2, null);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.m8e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParentalGuideUiFragment.z1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        String string = getString(R$string.oobe_parental_control_guide_jump);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.oobe_parental_control_guide_content, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iA = zb2.a(requireContext(), R$attr.couiColorPrimary);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PrefDsl.f8(this, preferenceScreen, false, true, puj.a(contextRequireContext, string2, string, iA, new Function0() { // from class: com.oplus.aiunit.vision.n8e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ParentalGuideUiFragment.L1(this.i);
            }
        }), 1, null);
    }

    public final ParentalControlGuideActivity u1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.parentalcontrol.ParentalControlGuideActivity");
        return (ParentalControlGuideActivity) fragmentActivityRequireActivity;
    }
}
