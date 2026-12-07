package com.heytap.health.sunshine.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.oth;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 52\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010*\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010,\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/heytap/health/sunshine/view/SunshineCardProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "progress", "goal", "", "hasData", "", "b", "(FIZ)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "j", "I", "k", "Z", "Landroid/graphics/Paint;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Paint;", "bgPaint", CmcdData.OBJECT_TYPE_MANIFEST, "fillPaint", "n", "arrowPaint", "o", "textPaint", "Landroid/graphics/RectF;", TtmlNode.TAG_P, "Landroid/graphics/RectF;", "bgRect", "Landroid/graphics/Path;", "q", "Landroid/graphics/Path;", "trianglePath", "r", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SunshineCardProgressView extends View {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public float progress;

    /* renamed from: j, reason: from kotlin metadata */
    public int goal;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean hasData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Paint bgPaint;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Paint fillPaint;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint arrowPaint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint textPaint;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final RectF bgRect;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Path trianglePath;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SunshineCardProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float a(float value) {
        return oth.a(getContext(), value);
    }

    public final void b(float progress, int goal, boolean hasData) {
        this.progress = RangesKt.coerceIn(progress, 0.0f, 1.0f);
        this.goal = RangesKt.coerceAtLeast(goal, 0);
        this.hasData = hasData;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fA = a(6.0f);
        float fA2 = a(16.0f);
        float width = getWidth();
        float f = fA2 + fA;
        this.bgRect.set(0.0f, fA, width, f);
        canvas.drawRoundRect(this.bgRect, a(2.0f), a(2.0f), this.bgPaint);
        if (this.hasData) {
            float f2 = this.progress;
            if (f2 > 0.0f) {
                float f3 = f2 * width;
                this.bgRect.set(0.0f, fA, f3, f);
                canvas.drawRoundRect(this.bgRect, a(2.0f), a(2.0f), this.fillPaint);
                float fA3 = a(8.0f);
                float fA4 = a(6.0f);
                float f4 = fA3 / 2.0f;
                float fCoerceIn = RangesKt.coerceIn(f3, f4, width - f4);
                this.trianglePath.reset();
                this.trianglePath.moveTo(fCoerceIn, fA4);
                this.trianglePath.lineTo(fCoerceIn - f4, 0.0f);
                this.trianglePath.lineTo(fCoerceIn + f4, 0.0f);
                this.trianglePath.close();
                canvas.drawPath(this.trianglePath, this.arrowPaint);
            }
        }
        float fA5 = (f + a(2.0f)) - this.textPaint.getFontMetrics().ascent;
        canvas.drawText(c3d.h(0), 0.0f, fA5, this.textPaint);
        String strH = c3d.h(this.goal);
        canvas.drawText(strH, width - this.textPaint.measureText(strH), fA5, this.textPaint);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), (int) (a(30.0f) + a(13.0f)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SunshineCardProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SunshineCardProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SunshineCardProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.goal = 30;
        Paint paint = new Paint(1);
        paint.setColor(-986896);
        this.bgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-19968);
        this.fillPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.arrowPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint4.setAlpha(66);
        paint4.setTextSize(oth.n(context, 10.0f));
        this.textPaint = paint4;
        this.bgRect = new RectF();
        this.trianglePath = new Path();
    }
}
