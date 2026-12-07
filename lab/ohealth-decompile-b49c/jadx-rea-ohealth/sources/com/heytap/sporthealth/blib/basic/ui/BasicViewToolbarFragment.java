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
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.completeview.COUICompleteStateView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicViewToolbarFragment;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.oth;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\f*\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/sporthealth/blib/basic/ui/BasicViewToolbarFragment;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "<init>", "()V", "D", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/Observer;", "observer", "", "i0", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/Observer;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "j0", "()Ljava/lang/Integer;", "Landroid/widget/LinearLayout;", "k0", "(Landroid/widget/LinearLayout;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "h0", "()Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "vm", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicViewToolbarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicViewToolbarFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicViewToolbarFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,61:1\n157#2,8:62\n200#3:70\n200#3:71\n*S KotlinDebug\n*F\n+ 1 BasicViewToolbarFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicViewToolbarFragment\n*L\n29#1:62,8\n32#1:70\n33#1:71\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BasicViewToolbarFragment<VM extends BasicStateViewModel<?>> extends Fragment implements BaseViewSizeControl, ViewDsl {
    public static final int j = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm;

    public BasicViewToolbarFragment() {
        super(R$layout.lib_ui_activity_view);
        this.vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ej1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BasicViewToolbarFragment.l0(this.i);
            }
        });
    }

    public static final BasicStateViewModel l0(BasicViewToolbarFragment basicViewToolbarFragment) {
        FragmentActivity fragmentActivityRequireActivity = basicViewToolbarFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.sporthealth.blib.basic.ui.BasicStateActivity<VM of com.heytap.sporthealth.blib.basic.ui.BasicViewToolbarFragment>");
        return ((BasicStateActivity) fragmentActivityRequireActivity).ua();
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

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @NotNull
    public final VM h0() {
        return (VM) this.vm.getValue();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void horizontalProgressBar(@NotNull T t, int i, int i2, @NotNull Function1<? super COUIHorizontalProgressBar, Unit> function1) {
        super.horizontalProgressBar(t, i, i2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D> void i0(@NotNull LiveData<D> liveData, @NotNull Observer<D> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        liveData.observe(getViewLifecycleOwner(), observer);
    }

    @Nullable
    public Integer j0() {
        return null;
    }

    public abstract void k0(@NotNull LinearLayout linearLayout);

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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ActionBar supportActionBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.setPadding(view.getPaddingLeft(), oth.g(), view.getPaddingRight(), view.getPaddingBottom());
        handleContentView(view);
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.lib_base_toolbar);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        if (!(fragmentActivityRequireActivity instanceof AppCompatActivity)) {
            fragmentActivityRequireActivity = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityRequireActivity;
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(cOUIToolbar);
        }
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) (fragmentActivityRequireActivity2 instanceof AppCompatActivity ? fragmentActivityRequireActivity2 : null);
        if (appCompatActivity2 != null && (supportActionBar = appCompatActivity2.getSupportActionBar()) != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        Integer numJ0 = j0();
        if (numJ0 != null) {
            cOUIToolbar.inflateMenu(numJ0.intValue());
            cOUIToolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.dj1
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return this.a.onOptionsItemSelected(menuItem);
                }
            });
        }
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt(DBHealthReviewPlan.TITLE) : 0;
        if (i != 0) {
            cOUIToolbar.setTitle(i);
        } else {
            cOUIToolbar.setTitle("");
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.lib_ui_base_view_content);
        Intrinsics.checkNotNull(linearLayout);
        k0(linearLayout);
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

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void resultStateView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUICompleteStateView, Unit> function1) {
        super.resultStateView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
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
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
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

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
