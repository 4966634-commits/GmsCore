package com.heytap.sporthealth.blib.basic.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.preference.COUICheckBoxPreference;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIMarkWithDividerPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.HCOUISwitchPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.w0h;
import com.platform.account.webview.constant.Constants;
import com.support.preference.R$id;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2.\u0010\u0015\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00120\u0011\"\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0007J!\u0010#\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u0007J\u0011\u0010&\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020\f*\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0013\u0010,\u001a\u00020\f*\u00020+H&¢\u0006\u0004\b,\u0010-R\u001b\u00102\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "VM", "Lcom/coui/appcompat/preference/COUIPreferenceWithAppbarFragment;", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "Lcom/heytap/sporthealth/blib/helper/PrefDsl;", "<init>", "()V", "D", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/Observer;", "observer", "", "r0", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/Observer;)V", "", DBHealthReviewPlan.TITLE, "", "Lkotlin/Pair;", "", "", "pairs", "A0", "(I[Lkotlin/Pair;)Lcom/coui/appcompat/preference/COUIPreferenceWithAppbarFragment;", "k0", "()Ljava/lang/String;", "", "isVisible", "x0", "(Z)V", "u0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "s0", "()Ljava/lang/Integer;", "Landroid/widget/FrameLayout;", "p0", "(Landroid/widget/FrameLayout;)V", "Landroidx/preference/PreferenceScreen;", "w0", "(Landroidx/preference/PreferenceScreen;)V", "o", "Lkotlin/Lazy;", "q0", "()Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "vm", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,130:1\n1#2:131\n37#3:132\n36#3,3:133\n256#4,2:136\n157#4,8:139\n200#5:138\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n35#1:132\n35#1:133,3\n50#1:136,2\n79#1:139,8\n74#1:138\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BasicPreferenceFragment<VM extends BasicStateViewModel<?>> extends COUIPreferenceWithAppbarFragment implements BaseViewSizeControl, PrefDsl {
    public static final int p = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ii1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BasicPreferenceFragment.y0(this.i);
        }
    });

    public static final Unit t0(BasicPreferenceFragment basicPreferenceFragment, PreferenceScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "$this$screen");
        try {
            basicPreferenceFragment.w0(screen);
        } catch (Exception e) {
            f2b.g("BasicPreferenceFragment", e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static final BasicStateViewModel y0(BasicPreferenceFragment basicPreferenceFragment) {
        FragmentActivity fragmentActivityRequireActivity = basicPreferenceFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.sporthealth.blib.basic.ui.BasicStateActivity<VM of com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment>");
        return ((BasicStateActivity) fragmentActivityRequireActivity).ua();
    }

    @NotNull
    public final COUIPreferenceWithAppbarFragment A0(int title, @NotNull Pair<String, ? extends Object>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        List mutableList = ArraysKt.toMutableList(pairs);
        mutableList.add(TuplesKt.to(DBHealthReviewPlan.TITLE, Integer.valueOf(title)));
        Pair[] pairArr = (Pair[]) mutableList.toArray(new Pair[0]);
        setArguments(BundleKt.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return this;
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void E1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIMenuPreference, Unit> function1) {
        super.E1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void F1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICardInstructionPreference, Unit> function1) {
        super.F1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void G7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull String str) {
        super.G7(preferenceScreen, z, str);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void H6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.H6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchPreference, Unit> function1) {
        super.I2(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I3(@NotNull PreferenceScreen preferenceScreen, boolean z, boolean z2, @NotNull CharSequence charSequence) {
        super.I3(preferenceScreen, z, z2, charSequence);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void M7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function1<? super COUINumberPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.M7(cOUIPreferenceCategory, str, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public int N0(@NotNull Object obj) {
        return super.N0(obj);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void P1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super HCOUIJumpPreference, Unit> function1) {
        super.P1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void V9(@NotNull TwoStatePreference twoStatePreference, @NotNull Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super.V9(twoStatePreference, function2);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void W2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, boolean z2, @NotNull Function1<? super HCOUIPreference, Unit> function1) {
        super.W2(cOUIPreferenceCategory, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void Y8(@NotNull PreferenceFragmentCompat preferenceFragmentCompat, boolean z, @NotNull Function1<? super PreferenceScreen, Unit> function1) {
        super.Y8(preferenceFragmentCompat, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void b7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull Function1<? super COUITimeLimitPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.b7(cOUIPreferenceCategory, str, function0, i, function02, function03, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICheckBoxPreference, Unit> function1) {
        super.d1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull Function1<? super HCOUIPreferenceCategory, Unit> function1) {
        super.d7(preferenceScreen, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void editTextView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super EditText, Unit> function1) {
        super.editTextView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int errorColor(@NotNull Context context) {
        return super.errorColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void h1(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, @NotNull Function1<? super ViewGroup, Unit> function1) {
        super.h1(preferenceGroup, i, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void icon(@NotNull ViewGroup viewGroup, @NotNull Function1<? super ImageView, Unit> function1) {
        super.icon(viewGroup, function1);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    @NotNull
    public String k0() {
        int i = requireArguments().getInt(DBHealthReviewPlan.TITLE);
        if (i == 0) {
            return "";
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void l6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUISwitchWithDividerPreference, Unit> function1) {
        super.l6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void m6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIListPreference, Unit> function1) {
        super.m6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void m7(@NotNull Preference preference, @NotNull Function1<? super Preference, Unit> function1) {
        super.m7(preference, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <X, Y> LiveData<Y> mapChangeNoNull(@NotNull LiveData<X> liveData, @NotNull Function1<? super X, ? extends Y> function1) {
        return super.mapChangeNoNull(liveData, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void navigation(@NotNull T t, @NotNull Function1<? super COUINavigationView, Unit> function1) {
        super.navigation(t, function1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RecyclerView listView = getListView();
        Intrinsics.checkNotNullExpressionValue(listView, "getListView(...)");
        listView.setPadding(listView.getPaddingLeft(), listView.getPaddingTop(), listView.getPaddingRight(), w0h.b(16.0f));
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleContentView(getListView());
        Integer numS0 = s0();
        if (numS0 != null) {
            getToolbar().inflateMenu(numS0.intValue());
            getToolbar().setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.ji1
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return this.a.onOptionsItemSelected(menuItem);
                }
            });
        }
        getListView().setVerticalScrollBarEnabled(false);
        PrefDsl.b8(this, this, false, new Function1() { // from class: com.oplus.aiunit.vision.ki1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BasicPreferenceFragment.t0(this.i, (PreferenceScreen) obj);
            }
        }, 1, null);
        ViewParent parent = getListView().getParent();
        if (!(parent instanceof FrameLayout)) {
            parent = null;
        }
        FrameLayout frameLayout = (FrameLayout) parent;
        if (frameLayout != null) {
            p0(frameLayout);
        }
    }

    public void p0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @NotNull
    public final VM q0() {
        return (VM) this.vm.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D> void r0(@NotNull LiveData<D> liveData, @NotNull Observer<D> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        liveData.observe(getViewLifecycleOwner(), observer);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void r5(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Calendar calendar, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.r5(cOUIPreferenceCategory, str, calendar, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void recycleView(@NotNull ViewGroup viewGroup, @NotNull List<? extends JViewBean> list, @Nullable OnViewClickListener<JViewBean> onViewClickListener, @NotNull Function1<? super COUIRecyclerView, Unit> function1) {
        super.recycleView(viewGroup, list, onViewClickListener, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUIRotateView rotate(@NotNull T t, @NotNull Function1<? super COUIRotateView, Unit> function1) {
        return super.rotate(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @Nullable
    public Integer s0() {
        return null;
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void s4(@NotNull Preference preference, @NotNull Function1<Object, Unit> function1) {
        super.s4(preference, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public TextView textView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super TextView, Unit> function1) {
        return super.textView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeColor(@NotNull Context context) {
        return super.themeColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void timeLimitPicker(@NotNull T t, @NotNull Function1<? super COUITimeLimitPicker, Unit> function1) {
        super.timeLimitPicker(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Pair<Integer, Integer> toHourMinute(@NotNull String str) {
        return super.toHourMinute(str);
    }

    public final void u0() {
        View view = getView();
        AppBarLayout appBarLayout = view != null ? (AppBarLayout) view.findViewById(R$id.appbar_layout) : null;
        Intrinsics.checkNotNull(appBarLayout);
        appBarLayout.removeViewAt(0);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void v9(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkWithDividerPreference, Unit> function1) {
        super.v9(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    public abstract void w0(@NotNull PreferenceScreen preferenceScreen);

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void w1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkPreference, Unit> function1) {
        super.w1(cOUIPreferenceCategory, z, function1);
    }

    public final void x0(boolean isVisible) {
        View viewFindViewById = getToolbar().findViewById(com.support.toolbar.R$id.coui_toolbar_back_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(isVisible ? 0 : 8);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void x1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIInputPreference, Unit> function1) {
        super.x1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    @Nullable
    public PrefDsl.LayoutPreference x3(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, boolean z2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        return super.x3(preferenceGroup, i, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void z0(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchLoadingPreference, Unit> function1) {
        super.z0(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void z3(@NotNull COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, @NotNull Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super.z3(cOUIMarkWithDividerPreference, function2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
