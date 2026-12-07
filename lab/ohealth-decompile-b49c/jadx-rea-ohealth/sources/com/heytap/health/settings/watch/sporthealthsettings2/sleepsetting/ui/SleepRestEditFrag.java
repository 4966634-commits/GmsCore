package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.completeview.COUICompleteStateView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.picker.COUITimePicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sporthealth.blib.weiget.IndicatorViewPager2;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.anim.EffectiveAnimationView;
import com.support.panel.R$id;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "sleepRest", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "<init>", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;)V", "getSleepRest", "()Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "initView", "", "panelView", "Landroid/view/View;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRestEditFrag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFrag\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,228:1\n256#2,2:229\n28#3,12:231\n*S KotlinDebug\n*F\n+ 1 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFrag\n*L\n34#1:229,2\n36#1:231,12\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepRestEditFrag extends COUIPanelFragment implements ViewDsl {
    public static final int $stable = 8;

    @Nullable
    private final SleepSettingBean.SleepRest sleepRest;

    /* JADX WARN: Multi-variable type inference failed */
    public SleepRestEditFrag() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void active(@NotNull StateListDrawable stateListDrawable, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.active(stateListDrawable, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void add(@NotNull LinearLayout linearLayout, @NotNull View view, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        super.add(linearLayout, view, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void autoShapeCard(@NotNull T t, int i, int i2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.autoShapeCard(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void backgroundSelector(@NotNull T t, @NotNull Function1<? super StateListDrawable, Unit> function1) {
        super.backgroundSelector(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"CheckResult"})
    @NotNull
    public View bottomButton(@NotNull BaseActivity baseActivity, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.bottomButton(baseActivity, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, int i, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void canvas(@NotNull T t, int i, int i2, @NotNull Function1<? super ViewDsl.a, Unit> function1) {
        super.canvas(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void chip(@NotNull T t, int i, @NotNull Function1<? super COUIChip, Unit> function1) {
        super.chip(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public ConstraintLayout.LayoutParams constraintLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super ConstraintLayout.LayoutParams, Unit> function1) {
        return super.constraintLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void couiImageView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUIRoundImageView, Unit> function1) {
        super.couiImageView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    /* renamed from: default, reason: not valid java name */
    public void mo4843default(@NotNull StateListDrawable stateListDrawable, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.mo4843default(stateListDrawable, function1);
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
    public <T extends ViewGroup> void floatingButton(@NotNull T t, @NotNull Function1<? super COUIFloatingButton, Unit> function1) {
        super.floatingButton(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void fontFamily(@NotNull TextView textView, @NotNull String str) {
        super.fontFamily(textView, str);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void fontMedium(@NotNull TextView textView) {
        super.fontMedium(textView);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void fontRegular(@NotNull TextView textView) {
        super.fontRegular(textView);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Nullable
    public final SleepSettingBean.SleepRest getSleepRest() {
        return this.sleepRest;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void horizontalProgressBar(@NotNull T t, int i, int i2, @NotNull Function1<? super COUIHorizontalProgressBar, Unit> function1) {
        super.horizontalProgressBar(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void icon(@NotNull ViewGroup viewGroup, @NotNull Function1<? super ImageView, Unit> function1) {
        super.icon(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void indicatorViewPager(@NotNull ViewGroup viewGroup, int i, int i2, @Nullable Function1<? super IndicatorViewPager2, Unit> function1, @NotNull List<JViewBean> list, @Nullable OnViewClickListener<JViewBean> onViewClickListener) {
        super.indicatorViewPager(viewGroup, i, i2, function1, list, onViewClickListener);
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@NotNull View panelView) {
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        super.initView(panelView);
        View dragView = getDragView();
        Intrinsics.checkNotNullExpressionValue(dragView, "getDragView(...)");
        dragView.setVisibility(8);
        COUIPanelContentLayout draggableLinearLayout = getDraggableLinearLayout();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        draggableLinearLayout.setBackgroundColor(themeBgColor(contextRequireContext));
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction()");
        fragmentTransactionBeginTransaction.replace(R$id.panel_container, new SleepRestEditFragInner(this.sleepRest).A0(this.sleepRest != null ? R$string.settings_sleep_user_habit_edit_hasbit_title : R$string.settings_sleep_user_habit_add_hasbit_title, new Pair[0]));
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void inputView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUIInputView, Unit> function1) {
        super.inputView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void line(@NotNull T t, @NotNull Function1<? super View, Unit> function1) {
        super.line(t, function1);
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

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void lottie(@NotNull T t, @NotNull Function1<? super EffectiveAnimationView, Unit> function1) {
        super.lottie(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <X, Y> LiveData<Y> mapChangeNoNull(@NotNull LiveData<X> liveData, @NotNull Function1<? super X, ? extends Y> function1) {
        return super.mapChangeNoNull(liveData, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void multiInputView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUICardMultiInputView, Unit> function1) {
        super.multiInputView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void navigation(@NotNull T t, @NotNull Function1<? super COUINavigationView, Unit> function1) {
        super.navigation(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T> void observe(@NotNull Flow<? extends T> flow, @NotNull FlowCollector<? super T> flowCollector) {
        super.observe(flow, flowCollector);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <R, T> LiveData<R> observerOne(@NotNull LiveData<T> liveData, @NotNull Function1<? super T, ? extends R> function1) {
        return super.observerOne(liveData, function1);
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
    public void recycleView(@NotNull ViewGroup viewGroup, @NotNull List<? extends JViewBean> list, @Nullable OnViewClickListener<JViewBean> onViewClickListener, @NotNull Function1<? super COUIRecyclerView, Unit> function1) {
        super.recycleView(viewGroup, list, onViewClickListener, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void resultStateView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUICompleteStateView, Unit> function1) {
        super.resultStateView(viewGroup, function1);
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

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int summaryColor(@NotNull Context context) {
        return super.summaryColor(context);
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
    public <T extends ViewGroup> void timePicker(@NotNull T t, @NotNull Function1<? super COUITimePicker, Unit> function1) {
        super.timePicker(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Pair<Integer, Integer> toHourMinute(@NotNull String str) {
        return super.toHourMinute(str);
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

    public SleepRestEditFrag(@Nullable SleepSettingBean.SleepRest sleepRest) {
        this.sleepRest = sleepRest;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void canvas(@NotNull T t, @NotNull ViewGroup.LayoutParams layoutParams, @NotNull Function1<? super ViewDsl.a, Unit> function1) {
        super.canvas(t, layoutParams, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void spacer(@NotNull LinearLayout linearLayout, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        super.spacer(linearLayout, function1);
    }

    public /* synthetic */ SleepRestEditFrag(SleepSettingBean.SleepRest sleepRest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : sleepRest);
    }
}
