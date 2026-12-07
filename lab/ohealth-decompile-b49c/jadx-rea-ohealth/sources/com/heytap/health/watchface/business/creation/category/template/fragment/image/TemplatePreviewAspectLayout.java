package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.l1p;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010$\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\nJ\u001f\u0010-\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\nJ?\u00103\u001a\u00020\b2\u0006\u0010 \u001a\u00020,2\u0006\u0010!\u001a\u00020,2\u0006\u0010\"\u001a\u00020,2\u0006\u0010#\u001a\u00020,2\u0006\u00100\u001a\u00020,2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J+\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b072\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u00109R\u0016\u0010<\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010D\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010;R\u0016\u0010H\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010;R\u0016\u0010J\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010;R\u0014\u0010M\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0014\u0010Q\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u0014\u0010S\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010LR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010VR\u0014\u0010[\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010V¨\u0006\\"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplatePreviewAspectLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "radius", "d", "(IILjava/lang/Integer;)V", "", "enabled", "setCirclePreviewEnabled", "(Z)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "invalidate", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "f", "", "c", "(FF)F", "e", "corner", "Landroid/graphics/Path;", "dst", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFFFLandroid/graphics/Path;)V", "availW", "availH", "Lkotlin/Pair;", "b", "(II)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "ratio", "j", "I", "deviceWidthPx", "k", "deviceRadius", CmcdData.STREAM_TYPE_LIVE, "Z", "circlePreviewEnabled", CmcdData.OBJECT_TYPE_MANIFEST, "builtWidth", "n", "builtHeight", "o", "builtCorner", TtmlNode.TAG_P, "Landroid/graphics/Path;", "contentPath", "q", "maskPath", "r", "borderPath", CmcdData.STREAMING_FORMAT_SS, "rectPath", "Landroid/graphics/Paint;", "t", "Landroid/graphics/Paint;", "cornerPaint", "u", "maskPaint", "v", "borderPaint", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewAspectLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewAspectLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplatePreviewAspectLayout\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,275:1\n470#2:276\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewAspectLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplatePreviewAspectLayout\n*L\n54#1:276\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewAspectLayout extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    public float ratio;

    /* renamed from: j, reason: from kotlin metadata */
    public int deviceWidthPx;

    /* renamed from: k, reason: from kotlin metadata */
    public int deviceRadius;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean circlePreviewEnabled;

    /* renamed from: m, reason: from kotlin metadata */
    public float builtWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public float builtHeight;

    /* renamed from: o, reason: from kotlin metadata */
    public float builtCorner;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Path contentPath;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Path maskPath;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Path borderPath;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Path rectPath;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Paint cornerPaint;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Paint maskPaint;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Paint borderPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TemplatePreviewAspectLayout(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(float left, float top, float right, float bottom, float corner, Path dst) {
        this.rectPath.reset();
        Path path = this.rectPath;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(left, top, right, bottom, direction);
        if (corner <= 0.0f) {
            dst.set(this.rectPath);
            return;
        }
        float f = right - left;
        float f2 = bottom - top;
        if (corner < Math.min(f, f2) / 2.0f || Math.abs(f - f2) >= 0.5f) {
            this.cornerPaint.setPathEffect(new CornerPathEffect(corner));
            this.cornerPaint.getFillPath(this.rectPath, dst);
        } else {
            dst.reset();
            dst.addOval(left, top, right, bottom, direction);
        }
    }

    public final Pair<Integer, Integer> b(int availW, int availH) {
        float f = this.ratio;
        if (f <= 0.0f) {
            return TuplesKt.to(Integer.valueOf(availW), Integer.valueOf(availH));
        }
        int iRoundToInt = MathKt.roundToInt(availW * f);
        if (iRoundToInt > availH) {
            availW = RangesKt.coerceAtMost(MathKt.roundToInt(availH / this.ratio), availW);
        } else {
            availH = iRoundToInt;
        }
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(availW, 0)), Integer.valueOf(RangesKt.coerceAtLeast(availH, 0)));
    }

    public final float c(float w, float h) {
        int i;
        if (this.circlePreviewEnabled) {
            return Math.min(w, h) / 2.0f;
        }
        int i2 = this.deviceRadius;
        if (i2 <= 0 || (i = this.deviceWidthPx) <= 0) {
            return 0.0f;
        }
        return i2 * 2 >= i ? Math.min(w, h) / 2.0f : RangesKt.coerceIn(l1p.k(getContext(), w, this.deviceWidthPx, this.deviceRadius), 0.0f, Math.min(w, h) / 2.0f);
    }

    public final void d(int width, int height, @Nullable Integer radius) {
        if (width == 0 || height == 0) {
            return;
        }
        float f = height / width;
        this.deviceWidthPx = width;
        if (radius != null) {
            this.deviceRadius = RangesKt.coerceAtLeast(radius.intValue(), 0);
        }
        if (this.ratio != f) {
            this.ratio = f;
            requestLayout();
        }
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.contentPath);
        super.dispatchDraw(canvas);
        canvas.restore();
        canvas.drawPath(this.maskPath, this.maskPaint);
        canvas.drawPath(this.borderPath, this.borderPaint);
    }

    public final void e() {
        float width;
        float height;
        float f;
        float f2;
        float width2 = getWidth();
        float height2 = getHeight();
        if (width2 <= 0.0f || height2 <= 0.0f) {
            return;
        }
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            width = width2;
            height = height2;
            f = 0.0f;
            f2 = 0.0f;
        } else {
            float f3 = -getLeft();
            float f4 = -getTop();
            f2 = f4;
            width = viewGroup.getWidth() + f3;
            f = f3;
            height = viewGroup.getHeight() + f4;
        }
        this.maskPath.reset();
        this.maskPath.setFillType(Path.FillType.EVEN_ODD);
        this.maskPath.addRect(f, f2, width, height, Path.Direction.CW);
        this.maskPath.addPath(this.contentPath);
    }

    public final void f() {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fC = c(width, height);
        if (width == this.builtWidth && height == this.builtHeight && fC == this.builtCorner) {
            return;
        }
        this.builtWidth = width;
        this.builtHeight = height;
        this.builtCorner = fC;
        a(0.0f, 0.0f, width, height, fC, this.contentPath);
        float strokeWidth = this.borderPaint.getStrokeWidth() / 2.0f;
        float f = -strokeWidth;
        a(f, f, width + strokeWidth, height + strokeWidth, fC + strokeWidth, this.borderPath);
        e();
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(View.MeasureSpec.getSize(widthMeasureSpec), 0), w0h.b(320.0f));
        if (iCoerceAtMost <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int iCoerceAtLeast = View.MeasureSpec.getMode(heightMeasureSpec) != 0 ? RangesKt.coerceAtLeast(View.MeasureSpec.getSize(heightMeasureSpec), 0) : 0;
        Pair<Integer, Integer> pairB = iCoerceAtLeast > 0 ? b(iCoerceAtMost, iCoerceAtLeast) : TuplesKt.to(Integer.valueOf(iCoerceAtMost), Integer.valueOf(MathKt.roundToInt(iCoerceAtMost * this.ratio)));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pairB.component1().intValue(), 1073741824), View.MeasureSpec.makeMeasureSpec(pairB.component2().intValue(), 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        f();
    }

    public final void setCirclePreviewEnabled(boolean enabled) {
        if (this.circlePreviewEnabled == enabled) {
            return;
        }
        this.circlePreviewEnabled = enabled;
        setClipToOutline(false);
        f();
    }

    public /* synthetic */ TemplatePreviewAspectLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TemplatePreviewAspectLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ratio = 1.0f;
        this.builtWidth = -1.0f;
        this.builtHeight = -1.0f;
        this.builtCorner = -1.0f;
        this.contentPath = new Path();
        this.maskPath = new Path();
        this.borderPath = new Path();
        this.rectPath = new Path();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.cornerPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.argb(217, 0, 0, 0));
        paint2.setStyle(style);
        this.maskPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#333333"));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(w0h.c(3.0f));
        this.borderPaint = paint3;
    }
}
