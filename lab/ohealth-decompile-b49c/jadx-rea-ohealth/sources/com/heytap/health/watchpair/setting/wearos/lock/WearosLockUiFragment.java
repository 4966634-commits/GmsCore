package com.heytap.health.watchpair.setting.wearos.lock;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.health.watchpair.setting.wearos.lock.WearosLockUiFragment;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/lock/WearosLockUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "Lcom/heytap/health/watchpair/setting/wearos/lock/WearosLockActivity;", "v1", "()Lcom/heytap/health/watchpair/setting/wearos/lock/WearosLockActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosLockUiFragment extends OobeUiPrefFragment {
    public static final Unit A1(final WearosLockUiFragment wearosLockUiFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F5(wearosLockUiFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.g9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockUiFragment.B1(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit B1(final WearosLockUiFragment wearosLockUiFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setIcon(R$drawable.device_pair_oobe_pass_number);
        jump.setTitle(R$string.oobe_wearos_lock_select_pin);
        wearosLockUiFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.j9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockUiFragment.C1(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit C1(WearosLockUiFragment wearosLockUiFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosLockUiFragment.v1().Sb();
        return Unit.INSTANCE;
    }

    public static final Unit L1(final WearosLockUiFragment wearosLockUiFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F5(wearosLockUiFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.h9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockUiFragment.N1(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit N1(final WearosLockUiFragment wearosLockUiFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setIcon(R$drawable.device_pair_oobe_pass_pin);
        jump.setTitle(R$string.oobe_wearos_lock_select_pattern);
        wearosLockUiFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.i9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockUiFragment.R1(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit R1(WearosLockUiFragment wearosLockUiFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosLockUiFragment.v1().Rb();
        return Unit.INSTANCE;
    }

    public static final Unit z1(WearosLockUiFragment wearosLockUiFragment) {
        wearosLockUiFragment.v1().Tb();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        String string = getString(R$string.oobe_setting_next);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        OobeUiPrefFragment.H0(this, frameLayout, string, null, new Function0() { // from class: com.oplus.aiunit.vision.d9p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosLockUiFragment.z1(this.i);
            }
        }, 2, null);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.e9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockUiFragment.A1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.f9p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosLockUiFragment.L1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        String string = getString(R$string.oobe_wearos_lock_titletip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PrefDsl.l1(this, preferenceScreen, false, string, 1, null);
    }

    public final WearosLockActivity v1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.setting.wearos.lock.WearosLockActivity");
        return (WearosLockActivity) fragmentActivityRequireActivity;
    }
}
