package com.heytap.health.settings.watch;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$style;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.watch.BaseSettingActivity;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.helper.PrefScreenFragment;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sporthealth.blib.weiget.DeviceDisconnectFragment;
import com.oplus.aiunit.vision.DeviceSettingUIState;
import com.oplus.aiunit.vision.cue;
import com.oplus.aiunit.vision.xd1;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/settings/watch/BaseSettingActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "<init>", "()V", "Landroidx/fragment/app/FragmentTransaction;", "", "sa", "(Landroidx/fragment/app/FragmentTransaction;)V", "", "ta", "()I", "Lcom/oplus/aiunit/vision/cue;", "ra", "()Lcom/oplus/aiunit/vision/cue;", "", DBHealthReviewPlan.TITLE, "setTitle", "(Ljava/lang/CharSequence;)V", "", "isFullScreen", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/settings/watch/PrefDeviceViewModel;", "pa", "()Lcom/heytap/health/settings/watch/PrefDeviceViewModel;", "vm", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSettingActivity.kt\ncom/heytap/health/settings/watch/BaseSettingActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,162:1\n28#2,12:163\n*S KotlinDebug\n*F\n+ 1 BaseSettingActivity.kt\ncom/heytap/health/settings/watch/BaseSettingActivity\n*L\n145#1:163,12\n*E\n"})
/* loaded from: classes11.dex */
public abstract class BaseSettingActivity extends BaseActivity implements ViewDsl {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<?, Boolean> {
        public static final a i = new a();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DeviceSettingUIState<? extends Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(it.getConnected());
        }
    }

    public static final Unit qa(BaseSettingActivity baseSettingActivity, Boolean bool) {
        FragmentManager supportFragmentManager = baseSettingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction()");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            fragmentTransactionBeginTransaction.replace(R$id.fragment_container, PrefScreenFragment.INSTANCE.a(baseSettingActivity, baseSettingActivity.ta(), baseSettingActivity.ra()));
        } else {
            baseSettingActivity.sa(fragmentTransactionBeginTransaction);
        }
        fragmentTransactionBeginTransaction.commit();
        return Unit.INSTANCE;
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

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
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
    @NotNull
    public <X, Y> LiveData<Y> mapChangeNoNull(@NotNull LiveData<X> liveData, @NotNull Function1<? super X, ? extends Y> function1) {
        return super.mapChangeNoNull(liveData, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <R, T> LiveData<R> observerOne(@NotNull LiveData<T> liveData, @NotNull Function1<? super T, ? extends R> function1) {
        return super.observerOne(liveData, function1);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        setTheme(R$style.lib_base_uikit_preference);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.lib_ui_activity_preference);
        observerOne(pa().y(), a.i).observe(this, new xd1(new Function1() { // from class: com.oplus.aiunit.vision.wd1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSettingActivity.qa(this.i, (Boolean) obj);
            }
        }));
    }

    @NotNull
    public abstract PrefDeviceViewModel<?> pa();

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
    public abstract cue ra();

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    public final void sa(FragmentTransaction fragmentTransaction) {
        fragmentTransaction.replace(R$id.fragment_container, new DeviceDisconnectFragment(ta(), null, 2, null));
    }

    @Override // android.app.Activity
    public void setTitle(@Nullable CharSequence title) {
        super.setTitle(getString(ta()));
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    public abstract int ta();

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
