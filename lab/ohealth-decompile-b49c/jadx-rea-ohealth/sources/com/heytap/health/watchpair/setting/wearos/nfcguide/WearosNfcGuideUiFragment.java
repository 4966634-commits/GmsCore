package com.heytap.health.watchpair.setting.wearos.nfcguide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.PreferenceScreen;
import com.airbnb.lottie.LottieAnimationView;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.health.watchpair.setting.wearos.nfcguide.WearosNfcGuideUiFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.j4b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.w0h;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/nfcguide/WearosNfcGuideUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", Constants.JS_ACTION_ON_RESUME, "onPause", "onDestroyView", "Lcom/airbnb/lottie/LottieAnimationView;", CmcdData.STREAM_TYPE_LIVE, "Lcom/airbnb/lottie/LottieAnimationView;", "nfcLottie", "Lcom/heytap/health/watchpair/setting/wearos/nfcguide/WearosNfcGuideActivity;", "r1", "()Lcom/heytap/health/watchpair/setting/wearos/nfcguide/WearosNfcGuideActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosNfcGuideUiFragment extends OobeUiPrefFragment {

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public LottieAnimationView nfcLottie;

    public static final Unit s1(WearosNfcGuideUiFragment wearosNfcGuideUiFragment) {
        wearosNfcGuideUiFragment.r1().rb();
        return Unit.INSTANCE;
    }

    public static final Unit t1(final WearosNfcGuideUiFragment wearosNfcGuideUiFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.W5(wearosNfcGuideUiFragment, category, 0, true, false, new Function1() { // from class: com.oplus.aiunit.vision.r9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosNfcGuideUiFragment.u1(this.i, (LinearLayout) obj);
            }
        }, 5, null);
        return Unit.INSTANCE;
    }

    public static final Unit u1(WearosNfcGuideUiFragment wearosNfcGuideUiFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        View viewInflate = LayoutInflater.from(layoutDsl.getContext()).inflate(R$layout.layout_nfc_guid, (ViewGroup) layoutDsl, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate;
        wearosNfcGuideUiFragment.nfcLottie = lottieAnimationView;
        ml0.v(lottieAnimationView, false);
        lottieAnimationView.setCacheComposition(false);
        lottieAnimationView.v();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(w0h.b(280.0f), w0h.b(280.0f));
        layoutParams.gravity = 1;
        layoutParams.topMargin = w0h.b(20.0f);
        layoutParams.bottomMargin = w0h.b(20.0f);
        Unit unit = Unit.INSTANCE;
        layoutDsl.addView(lottieAnimationView, layoutParams);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        String string = getString(R$string.oobe_clause_comtinue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        OobeUiPrefFragment.H0(this, frameLayout, string, null, new Function0() { // from class: com.oplus.aiunit.vision.p9p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosNfcGuideUiFragment.s1(this.i);
            }
        }, 2, null);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.q9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosNfcGuideUiFragment.t1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        String string = getString(R$string.oobe_wearos_nfcguide_tips);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PrefDsl.l1(this, preferenceScreen, false, string, 1, null);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onDestroyView() {
        LottieAnimationView lottieAnimationView = this.nfcLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.l();
        }
        j4b.l(requireContext());
        this.nfcLottie = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        LottieAnimationView lottieAnimationView = this.nfcLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.u();
        }
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        LottieAnimationView lottieAnimationView = this.nfcLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.x();
        }
    }

    public final WearosNfcGuideActivity r1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.setting.wearos.nfcguide.WearosNfcGuideActivity");
        return (WearosNfcGuideActivity) fragmentActivityRequireActivity;
    }
}
