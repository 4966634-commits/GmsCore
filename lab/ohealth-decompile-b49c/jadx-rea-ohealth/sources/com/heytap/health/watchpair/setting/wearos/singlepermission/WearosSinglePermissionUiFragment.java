package com.heytap.health.watchpair.setting.wearos.singlepermission;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceScreen;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.health.watchpair.setting.wearos.singlepermission.WearosSinglePermissionUiFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.gjd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/singlepermission/WearosSinglePermissionUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "Lcom/heytap/health/watchpair/setting/wearos/singlepermission/WearosSinglePermissionActivity;", "s1", "()Lcom/heytap/health/watchpair/setting/wearos/singlepermission/WearosSinglePermissionActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosSinglePermissionUiFragment extends OobeUiPrefFragment {
    public static final Unit t1(WearosSinglePermissionUiFragment wearosSinglePermissionUiFragment) {
        wearosSinglePermissionUiFragment.s1().Pb();
        return Unit.INSTANCE;
    }

    public static final Unit u1(WearosSinglePermissionUiFragment wearosSinglePermissionUiFragment) {
        wearosSinglePermissionUiFragment.s1().Ob();
        return Unit.INSTANCE;
    }

    public static final Unit v1(WearosSinglePermissionUiFragment wearosSinglePermissionUiFragment, final Integer[] numArr, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.w6(wearosSinglePermissionUiFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.zap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosSinglePermissionUiFragment.z1(numArr, (HCOUIPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z1(Integer[] numArr, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setIcon(R$drawable.oobe_icon_permission);
        Integer num = numArr[0];
        text.setTitle(num != null ? num.intValue() : R$string.oobe_permission_title);
        Integer num2 = numArr[1];
        text.setSummary(num2 != null ? num2.intValue() : R$string.oobe_permission_tip);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        String string = getString(R$string.oobe_setting_next);
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.wap
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosSinglePermissionUiFragment.t1(this.i);
            }
        };
        String string2 = getString(R$string.oobe_permission_allow);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        OobeUiPrefFragment.a1(this, frameLayout, string, function0, string2, new Function0() { // from class: com.oplus.aiunit.vision.xap
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosSinglePermissionUiFragment.u1(this.i);
            }
        }, null, 16, null);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final Integer[] numArrK5 = gjd.c(s1().l).K5();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.yap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosSinglePermissionUiFragment.v1(this.i, numArrK5, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final WearosSinglePermissionActivity s1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.setting.wearos.singlepermission.WearosSinglePermissionActivity");
        return (WearosSinglePermissionActivity) fragmentActivityRequireActivity;
    }
}
