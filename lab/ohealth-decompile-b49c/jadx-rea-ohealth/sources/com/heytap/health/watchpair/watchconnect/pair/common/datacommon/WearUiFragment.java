package com.heytap.health.watchpair.watchconnect.pair.common.datacommon;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.WearUiFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchpair/watchconnect/pair/common/datacommon/WearUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "Landroid/widget/FrameLayout;", "", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "Z1", "", CmcdData.STREAM_TYPE_LIVE, "Z", "leftHand", "Lcom/coui/appcompat/preference/COUIMarkPreference;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/preference/COUIMarkPreference;", "leftPref", "n", "rightPref", "Lcom/heytap/health/watchpair/watchconnect/pair/common/datacommon/HandSettingActivity;", "A1", "()Lcom/heytap/health/watchpair/watchconnect/pair/common/datacommon/HandSettingActivity;", "host", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearUiFragment extends OobeUiPrefFragment {

    /* renamed from: l, reason: from kotlin metadata */
    public boolean leftHand = true;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public COUIMarkPreference leftPref;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public COUIMarkPreference rightPref;

    public static final Unit B1(WearUiFragment wearUiFragment) {
        wearUiFragment.A1().vb(wearUiFragment.leftHand);
        return Unit.INSTANCE;
    }

    public static final Unit C1(final WearUiFragment wearUiFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.W5(wearUiFragment, category, 0, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.L1(this.i, (LinearLayout) obj);
            }
        }, 5, null);
        PrefDsl.T3(wearUiFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.c6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.S1(this.i, (COUIMarkPreference) obj);
            }
        }, 1, null);
        PrefDsl.T3(wearUiFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.d6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.X1(this.i, (COUIMarkPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit L1(final WearUiFragment wearUiFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        wearUiFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.e6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.N1(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit N1(WearUiFragment wearUiFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.oobe_wear);
        wearUiFragment.linearParam(icon, w0h.b(270.0f), w0h.b(180.0f), new Function1() { // from class: com.oplus.aiunit.vision.h6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.R1((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit R1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.bottomMargin = w0h.b(17.0f);
        linearParam.gravity = 1;
        return Unit.INSTANCE;
    }

    public static final Unit S1(final WearUiFragment wearUiFragment, COUIMarkPreference mark) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        wearUiFragment.leftPref = mark;
        mark.setTitle(R$string.oobe_setting_hand_left);
        mark.setChecked(true);
        wearUiFragment.m7(mark, new Function1() { // from class: com.oplus.aiunit.vision.g6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.U1(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit U1(WearUiFragment wearUiFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearUiFragment.leftHand = true;
        wearUiFragment.Z1();
        return Unit.INSTANCE;
    }

    public static final Unit X1(final WearUiFragment wearUiFragment, COUIMarkPreference mark) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        wearUiFragment.rightPref = mark;
        mark.setTitle(R$string.oobe_setting_hand_right);
        mark.setChecked(false);
        wearUiFragment.m7(mark, new Function1() { // from class: com.oplus.aiunit.vision.f6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.Y1(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Y1(WearUiFragment wearUiFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearUiFragment.leftHand = false;
        wearUiFragment.Z1();
        return Unit.INSTANCE;
    }

    public final HandSettingActivity A1() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity");
        return (HandSettingActivity) fragmentActivityRequireActivity;
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        String string = getString(R$string.oobe_clause_comtinue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        OobeUiPrefFragment.H0(this, frameLayout, string, null, new Function0() { // from class: com.oplus.aiunit.vision.z5p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearUiFragment.B1(this.i);
            }
        }, 2, null);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.a6p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearUiFragment.C1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        Z1();
    }

    public final void Z1() {
        COUIMarkPreference cOUIMarkPreference = this.leftPref;
        if (cOUIMarkPreference != null) {
            cOUIMarkPreference.setChecked(this.leftHand);
        }
        COUIMarkPreference cOUIMarkPreference2 = this.rightPref;
        if (cOUIMarkPreference2 != null) {
            cOUIMarkPreference2.setChecked(!this.leftHand);
        }
    }
}
