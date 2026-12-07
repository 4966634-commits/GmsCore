package com.heytap.health.watchpair.setting.ui;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.PreferenceScreen;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.health.watchpair.setting.ui.NotificationUiFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchpair/setting/ui/NotificationUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "z1", "()Z", "isIWatch", "Lcom/heytap/health/watchpair/setting/ui/SetNotificationPermissionActivity;", "v1", "()Lcom/heytap/health/watchpair/setting/ui/SetNotificationPermissionActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationUiFragment extends OobeUiPrefFragment {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy isIWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c1d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(NotificationUiFragment.A1());
        }
    });

    public static final boolean A1() {
        return ((Boolean) ur5.b(lo4.managerApi.h()).a(new Function1() { // from class: com.oplus.aiunit.vision.h1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NotificationUiFragment.B1((uv5) obj));
            }
        })).booleanValue();
    }

    public static final boolean B1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M();
    }

    public static final Unit C1(NotificationUiFragment notificationUiFragment) throws SecurityException {
        notificationUiFragment.v1().ub();
        return Unit.INSTANCE;
    }

    public static final Unit L1(NotificationUiFragment notificationUiFragment) {
        notificationUiFragment.v1().rb();
        return Unit.INSTANCE;
    }

    public static final Unit N1(NotificationUiFragment notificationUiFragment) throws SecurityException {
        notificationUiFragment.v1().ub();
        return Unit.INSTANCE;
    }

    public static final Unit R1(NotificationUiFragment notificationUiFragment, final Integer[] numArr, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.w6(notificationUiFragment, category, false, true, new Function1() { // from class: com.oplus.aiunit.vision.i1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationUiFragment.S1(numArr, (HCOUIPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit S1(Integer[] numArr, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setIcon(R$drawable.oobe_notification_step_icon);
        Integer num = numArr[0];
        text.setTitle(num != null ? num.intValue() : R$string.oobe_notify_title);
        Integer num2 = numArr[1];
        text.setSummary(num2 != null ? num2.intValue() : R$string.oobe_notify_tip);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        if (z1()) {
            String string = getString(R$string.oobe_permission_allow);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            OobeUiPrefFragment.H0(this, frameLayout, string, null, new Function0() { // from class: com.oplus.aiunit.vision.d1d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NotificationUiFragment.C1(this.i);
                }
            }, 2, null);
        } else {
            String string2 = getString(R$string.oobe_setting_next);
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.e1d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NotificationUiFragment.L1(this.i);
                }
            };
            String string3 = getString(R$string.oobe_permission_allow);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            OobeUiPrefFragment.a1(this, frameLayout, string2, function0, string3, new Function0() { // from class: com.oplus.aiunit.vision.f1d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NotificationUiFragment.N1(this.i);
                }
            }, null, 16, null);
        }
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) throws SecurityException {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        NotificationListenerUtil.INSTANCE.w(requireContext());
        final Integer[] numArrC5 = gjd.c(v1().l).C5();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.g1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationUiFragment.R1(this.i, numArrC5, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final SetNotificationPermissionActivity v1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.setting.ui.SetNotificationPermissionActivity");
        return (SetNotificationPermissionActivity) fragmentActivityRequireActivity;
    }

    public final boolean z1() {
        return ((Boolean) this.isIWatch.getValue()).booleanValue();
    }
}
