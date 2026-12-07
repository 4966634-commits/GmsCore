package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.AspectDeviceLayout;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.w0h;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001d\u0010 \u001a\u0004\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001d\u0010#\u001a\u0004\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019¨\u0006$"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/AspectDeviceLayout;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/AspectFrameLayout;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFinishInflate", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "Landroidx/lifecycle/MutableLiveData;", "j", "Landroidx/lifecycle/MutableLiveData;", "getTemplate", "()Landroidx/lifecycle/MutableLiveData;", "Landroid/graphics/drawable/Drawable;", "k", "Lkotlin/Lazy;", "getCircleLivePhoto", "()Landroid/graphics/drawable/Drawable;", "circleLivePhoto", CmcdData.STREAM_TYPE_LIVE, "getCircleVideo", "circleVideo", CmcdData.OBJECT_TYPE_MANIFEST, "getRoundLivePhoto", "roundLivePhoto", "n", "getRoundVideo", "roundVideo", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAspectDeviceLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectDeviceLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/AspectDeviceLayout\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,93:1\n200#2:94\n256#3,2:95\n256#3,2:97\n*S KotlinDebug\n*F\n+ 1 AspectDeviceLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/AspectDeviceLayout\n*L\n47#1:94\n52#1:95,2\n54#1:97,2\n*E\n"})
/* loaded from: classes2.dex */
public final class AspectDeviceLayout extends AspectFrameLayout implements ViewDsl {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<TemplateImageItem> template;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy circleLivePhoto;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy circleVideo;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy roundLivePhoto;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy roundVideo;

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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AspectDeviceLayout(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Drawable i() {
        return w0h.g(R$drawable.watch_face_circle_live_photo_icon);
    }

    public static final Drawable j() {
        return w0h.g(R$drawable.watch_face_circle_video_icon);
    }

    public static final Unit k(final AspectDeviceLayout aspectDeviceLayout, LifecycleOwner lifecycleOwner, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        aspectDeviceLayout.template.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.tn0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AspectDeviceLayout.l(icon, aspectDeviceLayout, (TemplateImageItem) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit l(ImageView imageView, AspectDeviceLayout aspectDeviceLayout, TemplateImageItem templateImageItem) {
        if (templateImageItem == null || !templateImageItem.getMediaType().isVideoLike()) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            final boolean z = ((int) aspectDeviceLayout.getRatio()) == 1;
            if (z) {
                if (templateImageItem.getMediaType() == TemplateSlotMediaType.LIVEPHOTO) {
                    imageView.setImageDrawable(aspectDeviceLayout.getCircleLivePhoto());
                } else {
                    imageView.setImageDrawable(aspectDeviceLayout.getCircleVideo());
                }
            } else if (templateImageItem.getMediaType() == TemplateSlotMediaType.LIVEPHOTO) {
                imageView.setImageDrawable(aspectDeviceLayout.getRoundLivePhoto());
            } else {
                imageView.setImageDrawable(aspectDeviceLayout.getRoundVideo());
            }
            imageView.setSelected(templateImageItem.getMotionEnabled());
            ViewDsl.w5(aspectDeviceLayout, imageView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.un0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AspectDeviceLayout.m(z, (FrameLayout.LayoutParams) obj);
                }
            }, 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit m(boolean z, FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 83;
        if (z) {
            frameLayoutParam.width = w0h.b(24.0f);
            frameLayoutParam.height = w0h.b(24.0f);
            frameLayoutParam.leftMargin = w0h.b(4.0f);
            frameLayoutParam.bottomMargin = w0h.b(6.0f);
        } else {
            frameLayoutParam.width = w0h.b(18.0f);
            frameLayoutParam.height = w0h.b(18.0f);
            frameLayoutParam.leftMargin = w0h.b(9.0f);
            frameLayoutParam.bottomMargin = w0h.b(9.0f);
        }
        return Unit.INSTANCE;
    }

    public static final Drawable n() {
        return w0h.g(R$drawable.watch_face_round_live_photo_icon);
    }

    public static final Drawable o() {
        return w0h.g(R$drawable.watch_face_round_video_icon);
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

    @Nullable
    public final Drawable getCircleLivePhoto() {
        return (Drawable) this.circleLivePhoto.getValue();
    }

    @Nullable
    public final Drawable getCircleVideo() {
        return (Drawable) this.circleVideo.getValue();
    }

    @Nullable
    public final Drawable getRoundLivePhoto() {
        return (Drawable) this.roundLivePhoto.getValue();
    }

    @Nullable
    public final Drawable getRoundVideo() {
        return (Drawable) this.roundVideo.getValue();
    }

    @NotNull
    public final MutableLiveData<TemplateImageItem> getTemplate() {
        return this.template;
    }

    public final void h(@Nullable TemplateImageItem template) {
        this.template.setValue(template);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void icon(@NotNull ViewGroup viewGroup, @NotNull Function1<? super ImageView, Unit> function1) {
        super.icon(viewGroup, function1);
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

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Object context = getContext();
        if (!(context instanceof LifecycleOwner)) {
            context = null;
        }
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        Intrinsics.checkNotNull(lifecycleOwner);
        icon(this, new Function1() { // from class: com.oplus.aiunit.vision.on0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AspectDeviceLayout.k(this.i, lifecycleOwner, (ImageView) obj);
            }
        });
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

    public /* synthetic */ AspectDeviceLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AspectDeviceLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.template = new MutableLiveData<>(null);
        this.circleLivePhoto = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pn0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AspectDeviceLayout.i();
            }
        });
        this.circleVideo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qn0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AspectDeviceLayout.j();
            }
        });
        this.roundLivePhoto = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rn0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AspectDeviceLayout.n();
            }
        });
        this.roundVideo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sn0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AspectDeviceLayout.o();
            }
        });
    }
}
