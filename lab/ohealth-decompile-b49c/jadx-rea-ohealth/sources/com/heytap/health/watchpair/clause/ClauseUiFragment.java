package com.heytap.health.watchpair.clause;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.clause.ClauseUiFragment;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J!\u0010\r\u001a\u00020\u0006*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0006*\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00108\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/heytap/health/watchpair/clause/ClauseUiFragment;", "Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "<init>", "()V", "", "checked", "", "m2", "(Z)V", "U2", "Lcom/coui/appcompat/button/COUIButton;", "Lkotlin/Function0;", Constants.EXTRA_INTENT_ACTION, "J2", "(Lcom/coui/appcompat/button/COUIButton;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "Landroid/widget/FrameLayout;", "B0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", CmcdData.STREAM_TYPE_LIVE, "Z", "userAgreement", CmcdData.OBJECT_TYPE_MANIFEST, "privacy", "n", "autoUpdate", "Lcom/heytap/sporthealth/blib/helper/HCOUISwitchPreference;", "o", "Lcom/heytap/sporthealth/blib/helper/HCOUISwitchPreference;", "agreementPref", TtmlNode.TAG_P, "privacyPref", "q", "otaPref", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "r", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "agreeAllBox", CmcdData.STREAMING_FORMAT_SS, "Lcom/coui/appcompat/button/COUIButton;", "continueBtn", "t", "Lkotlin/Lazy;", "p2", "()Z", "showAutoOta", "Lcom/heytap/health/watchpair/clause/ClauseActivity;", "n2", "()Lcom/heytap/health/watchpair/clause/ClauseActivity;", "host", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ClauseUiFragment extends OobeUiPrefFragment {

    /* renamed from: l, reason: from kotlin metadata */
    public boolean userAgreement;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean privacy;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean autoUpdate;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public HCOUISwitchPreference agreementPref;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public HCOUISwitchPreference privacyPref;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public HCOUISwitchPreference otaPref;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public COUICheckBox agreeAllBox;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public COUIButton continueBtn;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy showAutoOta = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u73
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ClauseUiFragment.L2(this.i));
        }
    });

    public static final Unit B2(ClauseUiFragment clauseUiFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.oobe_agree_text);
        clauseUiFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit E2(final ClauseUiFragment clauseUiFragment, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        clauseUiFragment.continueBtn = button;
        button.setText(R$string.oobe_clause_comtinue);
        button.setEnabled(false);
        clauseUiFragment.J2(button, new Function0() { // from class: com.oplus.aiunit.vision.h83
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ClauseUiFragment.G2(this.i);
            }
        });
        ViewDsl.I1(clauseUiFragment, button, 0, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.i83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.H2((LinearLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit G2(ClauseUiFragment clauseUiFragment) {
        clauseUiFragment.n2().ub(clauseUiFragment.autoUpdate);
        return Unit.INSTANCE;
    }

    public static final Unit H2(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final void K2(COUIButton cOUIButton, Function0 function0, View view) {
        if (cOUIButton.isEnabled()) {
            function0.invoke();
        }
    }

    public static final boolean L2(ClauseUiFragment clauseUiFragment) {
        return gjd.c(clauseUiFragment.n2().l).h6();
    }

    public static final Unit M2(final ClauseUiFragment clauseUiFragment, final String str, final int i, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.r3(clauseUiFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.j83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.N2(this.i, str, i, (HCOUISwitchPreference) obj);
            }
        }, 3, null);
        PrefDsl.r3(clauseUiFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.k83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.P2(this.i, str, i, (HCOUISwitchPreference) obj);
            }
        }, 3, null);
        PrefDsl.r3(clauseUiFragment, category, null, clauseUiFragment.p2(), new Function1() { // from class: com.oplus.aiunit.vision.v73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.T2(this.i, (HCOUISwitchPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit N2(final ClauseUiFragment clauseUiFragment, String str, int i, HCOUISwitchPreference hCOUISwitchPreference) {
        Intrinsics.checkNotNullParameter(hCOUISwitchPreference, "$this$switch");
        clauseUiFragment.agreementPref = hCOUISwitchPreference;
        hCOUISwitchPreference.setTitle(R$string.oobe_clause_user_agreement);
        hCOUISwitchPreference.i(true);
        Context contextRequireContext = clauseUiFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        hCOUISwitchPreference.setSummary(puj.a(contextRequireContext, str, str, i, new Function0() { // from class: com.oplus.aiunit.vision.y73
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ClauseUiFragment.O2(this.i);
            }
        }));
        clauseUiFragment.V9(hCOUISwitchPreference, new ClauseUiFragment$showScreen$1$1$2(clauseUiFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit O2(ClauseUiFragment clauseUiFragment) {
        clauseUiFragment.n2().vb(0);
        return Unit.INSTANCE;
    }

    public static final Unit P2(final ClauseUiFragment clauseUiFragment, String str, int i, HCOUISwitchPreference hCOUISwitchPreference) {
        Intrinsics.checkNotNullParameter(hCOUISwitchPreference, "$this$switch");
        clauseUiFragment.privacyPref = hCOUISwitchPreference;
        hCOUISwitchPreference.setTitle(R$string.oobe_clause_privacy);
        hCOUISwitchPreference.i(true);
        Context contextRequireContext = clauseUiFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        hCOUISwitchPreference.setSummary(puj.a(contextRequireContext, str, str, i, new Function0() { // from class: com.oplus.aiunit.vision.b83
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ClauseUiFragment.S2(this.i);
            }
        }));
        clauseUiFragment.V9(hCOUISwitchPreference, new ClauseUiFragment$showScreen$1$2$2(clauseUiFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit S2(ClauseUiFragment clauseUiFragment) {
        clauseUiFragment.n2().vb(1);
        return Unit.INSTANCE;
    }

    public static final Unit T2(ClauseUiFragment clauseUiFragment, HCOUISwitchPreference hCOUISwitchPreference) {
        Intrinsics.checkNotNullParameter(hCOUISwitchPreference, "$this$switch");
        clauseUiFragment.otaPref = hCOUISwitchPreference;
        hCOUISwitchPreference.setTitle(R$string.oobe_auto_update_title);
        hCOUISwitchPreference.setSummary(gjd.b(clauseUiFragment.n2().k).y0());
        clauseUiFragment.V9(hCOUISwitchPreference, new ClauseUiFragment$showScreen$1$3$1(clauseUiFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit s2(final ClauseUiFragment clauseUiFragment, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        column.setClipToPadding(false);
        OobeUiPrefFragment.Companion companion = OobeUiPrefFragment.INSTANCE;
        clauseUiFragment.pading(column, companion.c(), column.getPaddingTop(), companion.c(), companion.a());
        ViewDsl.w5(clauseUiFragment, column, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.d83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.t2((FrameLayout.LayoutParams) obj);
            }
        }, 3, null);
        column.setGravity(1);
        ViewDsl.B8(clauseUiFragment, column, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.e83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.w2(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        clauseUiFragment.button(column, new Function1() { // from class: com.oplus.aiunit.vision.f83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.E2(this.i, (COUIButton) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit t2(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 80;
        return Unit.INSTANCE;
    }

    public static final Unit w2(final ClauseUiFragment clauseUiFragment, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        ViewDsl.x7(clauseUiFragment, row, 0, 0, 0, w0h.b(26.0f), 7, null);
        row.setGravity(16);
        clauseUiFragment.checkBox(row, w0h.b(40.0f), new Function1() { // from class: com.oplus.aiunit.vision.w73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.x2(this.i, (COUICheckBox) obj);
            }
        });
        clauseUiFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.x73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.B2(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit x2(final ClauseUiFragment clauseUiFragment, final COUICheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "$this$checkBox");
        clauseUiFragment.agreeAllBox = checkBox;
        cc2.c(checkBox, true);
        checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z73
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClauseUiFragment.z2(this.i, checkBox, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void z2(ClauseUiFragment clauseUiFragment, COUICheckBox cOUICheckBox, View view) {
        clauseUiFragment.m2(cOUICheckBox.isChecked());
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        column(frameLayout, -1, -2, new Function1() { // from class: com.oplus.aiunit.vision.c83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.s2(this.i, (COUICheckedLinearLayout) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment
    public void F0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final String string = getString(R$string.oobe_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final int iA = zb2.a(requireContext(), R$attr.couiColorPrimary);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.g83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ClauseUiFragment.M2(this.i, string, iA, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void J2(final COUIButton cOUIButton, final Function0<Unit> function0) {
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a83
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClauseUiFragment.K2(cOUIButton, function0, view);
            }
        });
    }

    public final void U2() {
        HCOUISwitchPreference hCOUISwitchPreference = this.agreementPref;
        if (hCOUISwitchPreference != null) {
            hCOUISwitchPreference.setChecked(this.userAgreement);
        }
        HCOUISwitchPreference hCOUISwitchPreference2 = this.privacyPref;
        if (hCOUISwitchPreference2 != null) {
            hCOUISwitchPreference2.setChecked(this.privacy);
        }
        HCOUISwitchPreference hCOUISwitchPreference3 = this.otaPref;
        if (hCOUISwitchPreference3 != null) {
            hCOUISwitchPreference3.setChecked(this.autoUpdate);
        }
        boolean z = false;
        boolean z2 = this.userAgreement && this.privacy;
        COUICheckBox cOUICheckBox = this.agreeAllBox;
        if (cOUICheckBox != null) {
            if (z2 && (!p2() || this.autoUpdate)) {
                z = true;
            }
            cOUICheckBox.setChecked(z);
        }
        COUIButton cOUIButton = this.continueBtn;
        if (cOUIButton != null) {
            cOUIButton.setEnabled(z2);
        }
    }

    public final void m2(boolean checked) {
        this.userAgreement = checked;
        this.privacy = checked;
        if (p2()) {
            this.autoUpdate = checked;
        }
        U2();
    }

    public final ClauseActivity n2() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchpair.clause.ClauseActivity");
        return (ClauseActivity) fragmentActivityRequireActivity;
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("clause_ui_agreement", this.userAgreement);
        outState.putBoolean("clause_ui_privacy", this.privacy);
        outState.putBoolean("clause_ui_ota", this.autoUpdate);
    }

    @Override // com.heytap.health.watchpair.setting.OobeUiPrefFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (savedInstanceState != null) {
            this.userAgreement = savedInstanceState.getBoolean("clause_ui_agreement", false);
            this.privacy = savedInstanceState.getBoolean("clause_ui_privacy", false);
            this.autoUpdate = savedInstanceState.getBoolean("clause_ui_ota", false);
        }
        super.onViewCreated(view, savedInstanceState);
        U2();
    }

    public final boolean p2() {
        return ((Boolean) this.showAutoOta.getValue()).booleanValue();
    }
}
