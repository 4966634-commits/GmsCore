package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001<B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0014\u0010\u001aR*\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010*\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\"\u00101\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b/\u0010'\"\u0004\b0\u0010)R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010%R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u000608R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/View;", "child", "onViewAdded", "(Landroid/view/View;)V", "onFinishInflate", "()V", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "isToneSelected", "()Z", "setToneSelected", "(Z)V", "j", "I", "getRingColor", "()I", "setRingColor", "(I)V", "ringColor", "k", "getRingStrokeWidthDp", "setRingStrokeWidthDp", "ringStrokeWidthDp", "getContentSizeDp", "setContentSizeDp", "contentSizeDp", CmcdData.OBJECT_TYPE_MANIFEST, "defaultCellSizePx", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "ringPaint", "Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView$a;", "o", "Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView$a;", "selectionRingView", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDominantToneSwatchView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DominantToneSwatchView.kt\ncom/heytap/health/watch/watchface/business/view/DominantToneSwatchView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,130:1\n470#2:131\n*S KotlinDebug\n*F\n+ 1 DominantToneSwatchView.kt\ncom/heytap/health/watch/watchface/business/view/DominantToneSwatchView\n*L\n33#1:131\n*E\n"})
/* loaded from: classes2.dex */
public final class DominantToneSwatchView extends ViewGroup {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isToneSelected;

    /* renamed from: j, reason: from kotlin metadata */
    public int ringColor;

    /* renamed from: k, reason: from kotlin metadata */
    public int ringStrokeWidthDp;

    /* renamed from: l, reason: from kotlin metadata */
    public int contentSizeDp;

    /* renamed from: m, reason: from kotlin metadata */
    public final int defaultCellSizePx;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint ringPaint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final a selectionRingView;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView$a;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Lcom/heytap/health/watch/watchface/business/view/DominantToneSwatchView;Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends View {
        public final /* synthetic */ DominantToneSwatchView i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull DominantToneSwatchView dominantToneSwatchView, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.i = dominantToneSwatchView;
        }

        @Override // android.view.View
        public void onDraw(@NotNull Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            super.onDraw(canvas);
            this.i.ringPaint.setColor(this.i.getRingColor());
            this.i.ringPaint.setStrokeWidth(this.i.getRingStrokeWidthDp());
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (RangesKt.coerceAtMost(getWidth(), getHeight()) / 2.0f) - (this.i.ringPaint.getStrokeWidth() / 2.0f), this.i.ringPaint);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DominantToneSwatchView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void b(View child) {
        int measuredWidth = child.getMeasuredWidth();
        int measuredHeight = child.getMeasuredHeight();
        int width = (getWidth() - measuredWidth) / 2;
        int height = (getHeight() - measuredHeight) / 2;
        child.layout(width, height, measuredWidth + width, measuredHeight + height);
    }

    public final int getContentSizeDp() {
        return this.contentSizeDp;
    }

    public final int getRingColor() {
        return this.ringColor;
    }

    public final int getRingStrokeWidthDp() {
        return this.ringStrokeWidthDp;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.selectionRingView.bringToFront();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt == this.selectionRingView) {
                ((a) childAt).layout(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.checkNotNull(childAt);
                b(childAt);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i = this.defaultCellSizePx;
        int iResolveSize = View.resolveSize(i, widthMeasureSpec);
        int iResolveSize2 = View.resolveSize(i, heightMeasureSpec);
        setMeasuredDimension(iResolveSize, iResolveSize2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.contentSizeDp, 1073741824);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt == this.selectionRingView) {
                ((a) childAt).measure(View.MeasureSpec.makeMeasureSpec(iResolveSize, 1073741824), View.MeasureSpec.makeMeasureSpec(iResolveSize2, 1073741824));
            } else {
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(@NotNull View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.onViewAdded(child);
        this.selectionRingView.bringToFront();
    }

    public final void setContentSizeDp(int i) {
        this.contentSizeDp = i;
    }

    public final void setRingColor(int i) {
        this.ringColor = i;
        this.ringPaint.setColor(i);
        invalidate();
    }

    public final void setRingStrokeWidthDp(int i) {
        this.ringStrokeWidthDp = i;
    }

    public final void setToneSelected(boolean z) {
        if (this.isToneSelected == z) {
            return;
        }
        this.isToneSelected = z;
        this.selectionRingView.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DominantToneSwatchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DominantToneSwatchView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DominantToneSwatchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ringColor = Color.parseColor("#0066FF");
        this.ringStrokeWidthDp = oth.a(jf8.b(), 1.6f);
        this.contentSizeDp = oth.a(jf8.b(), 32.0f);
        this.defaultCellSizePx = oth.a(jf8.b(), 36.0f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.ringStrokeWidthDp);
        paint.setColor(this.ringColor);
        this.ringPaint = paint;
        a aVar = new a(this, context);
        aVar.setVisibility(8);
        aVar.setImportantForAccessibility(2);
        this.selectionRingView = aVar;
        addView(aVar, new ViewGroup.LayoutParams(-1, -1));
    }
}
