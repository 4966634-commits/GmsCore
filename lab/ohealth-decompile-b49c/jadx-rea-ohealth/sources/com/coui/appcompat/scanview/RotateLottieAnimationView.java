package com.coui.appcompat.scanview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.gs2;
import com.oplus.anim.EffectiveAnimationView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001:B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0018J\r\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0016J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u0016\u0010(\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R!\u00109\u001a\b\u0012\u0004\u0012\u000204038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/coui/appcompat/scanview/RotateLottieAnimationView;", "Lcom/oplus/anim/EffectiveAnimationView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onKeyUp", "visibility", "", "onWindowVisibilityChanged", "(I)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "degree", "setOrientation", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "z", "I", "currentDegree", "startDegree", "Z", "clockwise", "D", "enableAnimation", "", ExifInterface.LONGITUDE_EAST, "J", "animationStartTime", UserInfo.SEX_FEMALE, "animationEndTime", "G", "forceDisable", "Ljava/lang/ref/WeakReference;", "Lcom/oplus/aiunit/vision/gs2;", "H", "Lkotlin/Lazy;", "getOrientationListener", "()Ljava/lang/ref/WeakReference;", "orientationListener", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRotateLottieAnimationView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotateLottieAnimationView.kt\ncom/coui/appcompat/scanview/RotateLottieAnimationView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,202:1\n252#2:203\n*S KotlinDebug\n*F\n+ 1 RotateLottieAnimationView.kt\ncom/coui/appcompat/scanview/RotateLottieAnimationView\n*L\n127#1:203\n*E\n"})
/* loaded from: classes9.dex */
public final class RotateLottieAnimationView extends EffectiveAnimationView {

    /* renamed from: A, reason: from kotlin metadata */
    public int startDegree;

    /* renamed from: B, reason: from kotlin metadata */
    public int degree;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean clockwise;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean enableAnimation;

    /* renamed from: E, reason: from kotlin metadata */
    public long animationStartTime;

    /* renamed from: F, reason: from kotlin metadata */
    public long animationEndTime;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean forceDisable;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Lazy orientationListener;

    /* renamed from: z, reason: from kotlin metadata */
    public int currentDegree;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotateLottieAnimationView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enableAnimation = true;
        this.orientationListener = LazyKt.lazy(new Function0<WeakReference<gs2>>() { // from class: com.coui.appcompat.scanview.RotateLottieAnimationView$orientationListener$2

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/coui/appcompat/scanview/RotateLottieAnimationView$orientationListener$2$a", "Lcom/oplus/aiunit/vision/gs2;", "", "orientation", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a extends gs2 {
                public final /* synthetic */ RotateLottieAnimationView c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(RotateLottieAnimationView rotateLottieAnimationView, Context applicationContext) {
                    super(applicationContext);
                    this.c = rotateLottieAnimationView;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                }

                @Override // com.oplus.aiunit.vision.gs2
                public void a(int orientation) {
                    this.c.setOrientation(orientation);
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeakReference<gs2> invoke() {
                return new WeakReference<>(new a(this.this$0, this.this$0.getContext().getApplicationContext()));
            }
        });
    }

    private final WeakReference<gs2> getOrientationListener() {
        return (WeakReference) this.orientationListener.getValue();
    }

    public final void A() {
        this.forceDisable = true;
        gs2 gs2Var = getOrientationListener().get();
        if (gs2Var != null) {
            gs2Var.disable();
        }
    }

    public final void B() {
        this.forceDisable = false;
        gs2 gs2Var = getOrientationListener().get();
        if (gs2Var != null) {
            gs2Var.enable();
        }
    }

    public final void C() {
        setOrientation(0);
    }

    @Override // com.oplus.anim.EffectiveAnimationView, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        gs2 gs2Var;
        super.onAttachedToWindow();
        if (this.forceDisable || (gs2Var = getOrientationListener().get()) == null) {
            return;
        }
        gs2Var.enable();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        gs2 gs2Var;
        super.onDetachedFromWindow();
        if (this.forceDisable || (gs2Var = getOrientationListener().get()) == null) {
            return;
        }
        gs2Var.disable();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "drawable.bounds");
        int i = bounds.right - bounds.left;
        int i2 = bounds.bottom - bounds.top;
        if (i == 0 || i2 == 0) {
            return;
        }
        if (this.currentDegree != this.degree) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (jCurrentAnimationTimeMillis < this.animationEndTime) {
                int i3 = (int) (jCurrentAnimationTimeMillis - this.animationStartTime);
                int i4 = this.startDegree;
                if (!this.clockwise) {
                    i3 = -i3;
                }
                int i5 = i4 + ((i3 * 270) / 1000);
                this.currentDegree = i5 >= 0 ? i5 % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE : (i5 % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
                invalidate();
            } else {
                this.currentDegree = this.degree;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int width = (getWidth() - paddingLeft) - paddingRight;
        int height = (getHeight() - paddingTop) - paddingBottom;
        int saveCount = canvas.getSaveCount();
        if (getScaleType() == ImageView.ScaleType.FIT_CENTER && (width < i || height < i2)) {
            float f = width;
            float f2 = height;
            float fCoerceAtMost = RangesKt.coerceAtMost(f / i, f2 / i2);
            canvas.scale(fCoerceAtMost, fCoerceAtMost, f / 2.0f, f2 / 2.0f);
        }
        canvas.translate(paddingLeft + (width / 2.0f), paddingTop + (height / 2.0f));
        canvas.rotate(-this.currentDegree);
        canvas.translate((-i) / 2.0f, (-i2) / 2.0f);
        drawable.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (this.forceDisable) {
            return;
        }
        if (visibility == 0) {
            gs2 gs2Var = getOrientationListener().get();
            if (gs2Var != null) {
                gs2Var.enable();
                return;
            }
            return;
        }
        gs2 gs2Var2 = getOrientationListener().get();
        if (gs2Var2 != null) {
            gs2Var2.disable();
        }
    }

    public final void setOrientation(int degree) {
        boolean z = getVisibility() == 0;
        this.enableAnimation = z;
        int i = degree >= 0 ? degree % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE : (degree % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        if (i == this.degree) {
            return;
        }
        this.degree = i;
        if (z) {
            this.startDegree = this.currentDegree;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.animationStartTime = jCurrentAnimationTimeMillis;
            int i2 = this.degree - this.currentDegree;
            if (i2 < 0) {
                i2 += LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
            }
            if (i2 > 180) {
                i2 -= 360;
            }
            this.clockwise = i2 >= 0;
            this.animationEndTime = jCurrentAnimationTimeMillis + ((Math.abs(i2) * 1000) / 270);
        } else {
            this.currentDegree = i;
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotateLottieAnimationView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.enableAnimation = true;
        this.orientationListener = LazyKt.lazy(new Function0<WeakReference<gs2>>() { // from class: com.coui.appcompat.scanview.RotateLottieAnimationView$orientationListener$2

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/coui/appcompat/scanview/RotateLottieAnimationView$orientationListener$2$a", "Lcom/oplus/aiunit/vision/gs2;", "", "orientation", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a extends gs2 {
                public final /* synthetic */ RotateLottieAnimationView c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(RotateLottieAnimationView rotateLottieAnimationView, Context applicationContext) {
                    super(applicationContext);
                    this.c = rotateLottieAnimationView;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                }

                @Override // com.oplus.aiunit.vision.gs2
                public void a(int orientation) {
                    this.c.setOrientation(orientation);
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeakReference<gs2> invoke() {
                return new WeakReference<>(new a(this.this$0, this.this$0.getContext().getApplicationContext()));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotateLottieAnimationView(@NotNull Context context, @NotNull AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.enableAnimation = true;
        this.orientationListener = LazyKt.lazy(new Function0<WeakReference<gs2>>() { // from class: com.coui.appcompat.scanview.RotateLottieAnimationView$orientationListener$2

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/coui/appcompat/scanview/RotateLottieAnimationView$orientationListener$2$a", "Lcom/oplus/aiunit/vision/gs2;", "", "orientation", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a extends gs2 {
                public final /* synthetic */ RotateLottieAnimationView c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(RotateLottieAnimationView rotateLottieAnimationView, Context applicationContext) {
                    super(applicationContext);
                    this.c = rotateLottieAnimationView;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                }

                @Override // com.oplus.aiunit.vision.gs2
                public void a(int orientation) {
                    this.c.setOrientation(orientation);
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeakReference<gs2> invoke() {
                return new WeakReference<>(new a(this.this$0, this.this$0.getContext().getApplicationContext()));
            }
        });
    }
}
