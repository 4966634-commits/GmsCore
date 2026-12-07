package com.heytap.sporthealth.blib.weiget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sporthealth.blib.weiget.IndicatorViewPager2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eR%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\n0\n0\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/IndicatorViewPager2;", "Landroid/widget/FrameLayout;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "data", "", "f", "(Ljava/util/List;)V", "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "getVadapter", "()Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "vadapter", "Lcom/coui/appcompat/indicator/COUIPageIndicator;", "j", "Lcom/coui/appcompat/indicator/COUIPageIndicator;", "getIndicator", "()Lcom/coui/appcompat/indicator/COUIPageIndicator;", "indicator", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndicatorViewPager2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndicatorViewPager2.kt\ncom/heytap/sporthealth/blib/weiget/IndicatorViewPager2\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,64:1\n200#2:65\n*S KotlinDebug\n*F\n+ 1 IndicatorViewPager2.kt\ncom/heytap/sporthealth/blib/weiget/IndicatorViewPager2\n*L\n33#1:65\n*E\n"})
/* loaded from: classes10.dex */
public final class IndicatorViewPager2 extends FrameLayout implements ViewDsl {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final JVBrecvAdapter<JViewBean> vadapter;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final COUIPageIndicator indicator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public IndicatorViewPager2(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(ViewPager2 viewPager2, int i) {
        viewPager2.setCurrentItem(i);
    }

    public static final View d(Context context, IndicatorViewPager2 indicatorViewPager2) {
        ViewPager2 viewPager2 = new ViewPager2(context);
        viewPager2.setAdapter(indicatorViewPager2.vadapter);
        return viewPager2;
    }

    public static final View e(Context context, IndicatorViewPager2 indicatorViewPager2, final ViewPager2 viewPager2) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.lib_ui_indicator, (ViewGroup) indicatorViewPager2, false);
        if (!(viewInflate instanceof COUIPageIndicator)) {
            viewInflate = null;
        }
        final COUIPageIndicator cOUIPageIndicator = (COUIPageIndicator) viewInflate;
        Intrinsics.checkNotNull(cOUIPageIndicator);
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        Intrinsics.checkNotNull(adapter);
        cOUIPageIndicator.setDotsCount(adapter.getJ());
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.sporthealth.blib.weiget.IndicatorViewPager2$1$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                cOUIPageIndicator.q(state);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                cOUIPageIndicator.r(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                cOUIPageIndicator.s(position);
            }
        });
        cOUIPageIndicator.setOnDotClickListener(new COUIPageIndicator.a() { // from class: com.oplus.aiunit.vision.g6a
            @Override // com.coui.appcompat.indicator.COUIPageIndicator.a
            public final void a(int i) {
                IndicatorViewPager2.a(viewPager2, i);
            }
        });
        return cOUIPageIndicator;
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

    public final void f(@NotNull List<? extends JViewBean> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.vadapter.refreshAllData(data);
        if (data.size() > 1) {
            this.indicator.setDotsCount(data.size());
        } else {
            this.indicator.setDotsCount(0);
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @NotNull
    public final COUIPageIndicator getIndicator() {
        return this.indicator;
    }

    @NotNull
    public final JVBrecvAdapter<JViewBean> getVadapter() {
        return this.vadapter;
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

    public /* synthetic */ IndicatorViewPager2(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IndicatorViewPager2(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.vadapter = new JVBrecvAdapter<>(new ArrayList());
        View view = view(this, -1, -1, new Function0() { // from class: com.oplus.aiunit.vision.e6a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IndicatorViewPager2.d(context, this);
            }
        });
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        final ViewPager2 viewPager2 = (ViewPager2) view;
        View viewF4 = ViewDsl.f4(this, this, 0, 0, new Function0() { // from class: com.oplus.aiunit.vision.f6a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IndicatorViewPager2.e(context, this, viewPager2);
            }
        }, 3, null);
        Intrinsics.checkNotNull(viewF4, "null cannot be cast to non-null type com.coui.appcompat.indicator.COUIPageIndicator");
        this.indicator = (COUIPageIndicator) viewF4;
    }
}
