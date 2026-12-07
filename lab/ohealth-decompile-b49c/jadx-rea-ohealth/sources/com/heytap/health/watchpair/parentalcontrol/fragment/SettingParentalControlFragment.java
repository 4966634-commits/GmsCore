package com.heytap.health.watchpair.parentalcontrol.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.preference.HealthGreyPreferenceCategory;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
import com.oplus.aiunit.vision.ResultWrapper;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ub2;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/fragment/SettingParentalControlFragment;", "Lcom/heytap/health/watchpair/parentalcontrol/fragment/BaseParentalControlPreferenceFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", XmlReader.VALUE_ENABLE, "Lkotlin/Function1;", "positiveClick", "y0", "(ZLkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/preference/HealthGreyPreferenceCategory;", "preferenceCategory", "h0", "(Lcom/heytap/health/preference/HealthGreyPreferenceCategory;)V", "Lcom/oplus/aiunit/vision/k8e;", "itemBean", "Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;", "itemPreference", "isCheck", "i0", "(Lcom/oplus/aiunit/vision/k8e;Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;Z)V", "", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SettingParentalControlFragment extends BaseParentalControlPreferenceFragment {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SettingParentalControlFragment";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final void A0(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(Boolean.TRUE);
    }

    public static final void B0(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(Boolean.FALSE);
    }

    public static final Unit w0(final SettingParentalControlFragment settingParentalControlFragment, ResultWrapper resultWrapper) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) resultWrapper.a()).booleanValue();
        gp4.d(settingParentalControlFragment.TAG, "getEnableStatusLiveData " + zBooleanValue);
        HealthGreyPreferenceCategory healthGreyPreferenceCategory = (HealthGreyPreferenceCategory) settingParentalControlFragment.getPreferenceScreen().findPreference(settingParentalControlFragment.getPREFERENCE_ENABLE());
        if (healthGreyPreferenceCategory != null) {
            settingParentalControlFragment.getPreferenceScreen().removePreference(healthGreyPreferenceCategory);
        }
        HealthGreyPreferenceCategory healthGreyPreferenceCategory2 = new HealthGreyPreferenceCategory(settingParentalControlFragment.requireContext(), null);
        healthGreyPreferenceCategory2.setKey(settingParentalControlFragment.getPREFERENCE_ENABLE());
        settingParentalControlFragment.getPreferenceScreen().addPreference(healthGreyPreferenceCategory2);
        COUISwitchLoadingPreference cOUISwitchLoadingPreference = new COUISwitchLoadingPreference(settingParentalControlFragment.requireContext());
        cOUISwitchLoadingPreference.i(true);
        cOUISwitchLoadingPreference.setChecked(zBooleanValue);
        cOUISwitchLoadingPreference.setTitle(settingParentalControlFragment.getString(R$string.setting_parental_controls));
        String string = settingParentalControlFragment.getResources().getString(R$string.oobe_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = settingParentalControlFragment.getResources().getString(R$string.oobe_parental_control_enable_tips, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        ub2 ub2Var = new ub2(settingParentalControlFragment.getActivity());
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null);
        spannableString.setSpan(ub2Var, iIndexOf$default, string.length() + iIndexOf$default, 33);
        ub2Var.b(new ub2.a() { // from class: com.oplus.aiunit.vision.l7i
            @Override // com.oplus.aiunit.vision.ub2.a
            public final void a() {
                SettingParentalControlFragment.x0(this.a);
            }
        });
        cOUISwitchLoadingPreference.setSummary(spannableString);
        cOUISwitchLoadingPreference.setOnLoadingStateChangedListener(new SettingParentalControlFragment$onViewCreated$1$3(cOUISwitchLoadingPreference, settingParentalControlFragment, resultWrapper));
        healthGreyPreferenceCategory2.addPreference(cOUISwitchLoadingPreference);
        if (zBooleanValue) {
            settingParentalControlFragment.p0();
        }
        return Unit.INSTANCE;
    }

    public static final void x0(SettingParentalControlFragment settingParentalControlFragment) {
        u1.c().a("/operation/report/OperationWebViewActivity").withString("jumpUrl", gjd.a(lo4.managerApi.h()).Q2()).navigation(settingParentalControlFragment.getContext());
    }

    @Override // com.heytap.health.watchpair.parentalcontrol.fragment.BaseParentalControlPreferenceFragment
    public void h0(@NotNull HealthGreyPreferenceCategory preferenceCategory) {
        Intrinsics.checkNotNullParameter(preferenceCategory, "preferenceCategory");
        super.h0(preferenceCategory);
        preferenceCategory.setTitle(getString(R$string.setting_parental_controls_applist_title));
    }

    @Override // com.heytap.health.watchpair.parentalcontrol.fragment.BaseParentalControlPreferenceFragment
    public void i0(@NotNull ParentalControlsItemBean itemBean, @NotNull COUISwitchLoadingPreference itemPreference, boolean isCheck) {
        Intrinsics.checkNotNullParameter(itemBean, "itemBean");
        Intrinsics.checkNotNullParameter(itemPreference, "itemPreference");
        super.i0(itemBean, itemPreference, isCheck);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(n0()), Dispatchers.getIO(), null, new SettingParentalControlFragment$applistPreferenceConfigItemChange$1(itemBean, this, itemPreference, null), 2, null);
    }

    @Override // com.heytap.health.watchpair.parentalcontrol.fragment.BaseParentalControlPreferenceFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        n0().p().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.oplus.aiunit.vision.k7i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SettingParentalControlFragment.w0(this.i, (ResultWrapper) obj);
            }
        }));
    }

    public final void y0(boolean enable, @NotNull final Function1<? super Boolean, Unit> positiveClick) throws Resources.NotFoundException {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(positiveClick, "positiveClick");
        Context context = getContext();
        if (context == null) {
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context);
        if (enable) {
            i = R$string.oobe_dialog_title_enable_parentalcontrol;
            i2 = R$string.oobe_dialog_msg_enable_parentalcontrol;
            i3 = R$string.oobe_permmision_bluetooth_enable_positive_button;
        } else {
            i = R$string.oobe_dialog_title_disable_parentalcontrol;
            i2 = R$string.oobe_dialog_msg_disable_parentalcontrol;
            i3 = R$string.oobe_dialog_title_disable_parentalcontrol_turnoff;
        }
        cOUIAlertDialogBuilder.setTitle(i).setMessage(i2);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.setPositiveButton(i3, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.m7i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                SettingParentalControlFragment.A0(positiveClick, dialogInterface, i4);
            }
        }).setNegativeButton(R$string.oobe_phone_wear_cancle, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n7i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                SettingParentalControlFragment.B0(positiveClick, dialogInterface, i4);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
        cOUIAlertDialogBuilder.k0();
    }
}
