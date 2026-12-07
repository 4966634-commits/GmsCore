package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001NB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0019\u0010!\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u0010\u0017J\u000f\u00100\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u0010\u0017R\u0016\u00103\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00107\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/MimicImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/heytap/sporthealth/blib/weiget/MimicFollower;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "scale", "translateX", "translateY", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFF)V", "Lcom/heytap/sporthealth/blib/weiget/MimicTarget;", "anchor", "setAnchor", "(Lcom/heytap/sporthealth/blib/weiget/MimicTarget;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Landroid/graphics/Bitmap;", "mask", "setMaskBitmap", "(Landroid/graphics/Bitmap;)V", "bm", "setImageBitmap", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "f", "(Landroid/util/AttributeSet;)I", "d", "e", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "mScale", "j", "mTranslateX", "k", "mTranslateY", "Landroid/graphics/Matrix;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Matrix;", "mMatrix", CmcdData.OBJECT_TYPE_MANIFEST, "I", "anchorViewId", "n", "Lcom/heytap/sporthealth/blib/weiget/MimicTarget;", "mimicTarget", "o", "Landroid/graphics/Bitmap;", "maskBitmap", "Landroid/graphics/RectF;", TtmlNode.TAG_P, "Landroid/graphics/RectF;", "maskBounds", "Landroid/graphics/Paint;", "q", "Landroid/graphics/Paint;", "maskPaint", "r", "Companion", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMimicImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MimicImageView.kt\ncom/heytap/sporthealth/blib/weiget/MimicImageView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,172:1\n1#2:173\n200#3:174\n*S KotlinDebug\n*F\n+ 1 MimicImageView.kt\ncom/heytap/sporthealth/blib/weiget/MimicImageView\n*L\n154#1:174\n*E\n"})
/* loaded from: classes10.dex */
public final class MimicImageView extends AppCompatImageView implements MimicFollower {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public float mScale;

    /* renamed from: j, reason: from kotlin metadata */
    public float mTranslateX;

    /* renamed from: k, reason: from kotlin metadata */
    public float mTranslateY;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Matrix mMatrix;

    /* renamed from: m, reason: from kotlin metadata */
    public int anchorViewId;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public MimicTarget mimicTarget;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Bitmap maskBitmap;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final RectF maskBounds;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Paint maskPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MimicImageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicFollower
    public void a(float scale, float translateX, float translateY) {
        if (this.mScale == scale && this.mTranslateX == translateX && this.mTranslateY == translateY) {
            return;
        }
        this.mScale = scale;
        this.mTranslateX = translateX;
        this.mTranslateY = translateY;
        d();
    }

    public final void d() {
        this.mMatrix.reset();
        Matrix matrix = this.mMatrix;
        float f = this.mScale;
        matrix.postScale(f, f);
        this.mMatrix.postTranslate(this.mTranslateX, this.mTranslateY);
        setImageMatrix(this.mMatrix);
    }

    public final void e() {
        View rootView;
        KeyEvent.Callback callbackFindViewById;
        if (this.anchorViewId == -1 || this.mimicTarget != null || (rootView = getRootView()) == null || (callbackFindViewById = rootView.findViewById(this.anchorViewId)) == null || callbackFindViewById == this || !(callbackFindViewById instanceof MimicTarget)) {
            return;
        }
        setAnchor((MimicTarget) callbackFindViewById);
    }

    public final int f(AttributeSet attrs) {
        int attributeCount = attrs.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (Intrinsics.areEqual(attrs.getAttributeName(i), "layout_anchor")) {
                return attrs.getAttributeResourceValue(i, -1);
            }
        }
        return -1;
    }

    public final void g() {
        MimicTarget mimicTarget = this.mimicTarget;
        if (mimicTarget != null) {
            mimicTarget.b(this);
        }
        this.mimicTarget = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        g();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.maskBitmap;
        if (bitmap == null || getWidth() <= 0 || getHeight() <= 0) {
            super.onDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.onDraw(canvas);
        this.maskBounds.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(bitmap, (Rect) null, this.maskBounds, this.maskPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (isEnabled() && (obj = this.mimicTarget) != null) {
            if (!(obj instanceof View)) {
                obj = null;
            }
            View view = (View) obj;
            if (view != null) {
                View view2 = view.isShown() ? view : null;
                if (view2 != null) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(event);
                    try {
                        getLocationOnScreen(new int[2]);
                        view2.getLocationOnScreen(new int[2]);
                        motionEventObtain.offsetLocation(r2[0] - r0[0], r2[1] - r0[1]);
                        return view2.onTouchEvent(motionEventObtain);
                    } finally {
                        motionEventObtain.recycle();
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setAnchor(@Nullable MimicTarget anchor) {
        if (anchor == this.mimicTarget) {
            return;
        }
        g();
        View view = anchor instanceof View ? (View) anchor : null;
        this.anchorViewId = view != null ? view.getId() : -1;
        this.mimicTarget = anchor;
        if (anchor != 0) {
            anchor.c(this);
            a(anchor.getMimicScale(), anchor.getMimicTranslateX(), anchor.getMimicTranslateY());
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bm) {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        setImageDrawable(PixelSpaceBitmapDrawableKt.a(resources, bm));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        super.setImageDrawable(PixelSpaceBitmapDrawableKt.b(resources, drawable));
    }

    public final void setMaskBitmap(@Nullable Bitmap mask) {
        if (this.maskBitmap == mask) {
            return;
        }
        this.maskBitmap = mask;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MimicImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MimicImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MimicImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mScale = 1.0f;
        this.mMatrix = new Matrix();
        this.anchorViewId = -1;
        this.maskBounds = new RectF();
        Paint paint = new Paint(3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.maskPaint = paint;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        setLayerType(2, null);
        if (attributeSet != null) {
            setEnabled(attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "enabled", isEnabled()));
        }
        this.anchorViewId = attributeSet != null ? f(attributeSet) : -1;
    }
}
