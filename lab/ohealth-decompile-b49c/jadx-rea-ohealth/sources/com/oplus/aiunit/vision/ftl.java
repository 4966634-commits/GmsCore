package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.weiget.ScaleClampResult;
import com.heytap.sporthealth.blib.weiget.TransformClampStrategy;
import com.heytap.sporthealth.blib.weiget.TranslateClampResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010\u001eJ'\u0010&\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010-R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010-R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010-R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010.R\u0014\u00100\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R\u0016\u00106\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010-R\u0016\u00108\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010-R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/ftl;", "Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;", "", "subjectCenterX", "subjectCenterY", "configuredMinScale", "configuredMaxScale", "Landroid/graphics/RectF;", "maskLimitRect", "maskBaseWidth", "maskBaseHeight", "contentRefWidth", "<init>", "(FFFFLandroid/graphics/RectF;FFF)V", "", "viewW", "viewH", "imageW", "imageH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIFF)V", "c", "()F", "b", "scale", "tx", "ty", "Lcom/heytap/sporthealth/blib/weiget/TranslateClampResult;", "e", "(FFF)Lcom/heytap/sporthealth/blib/weiget/TranslateClampResult;", "proposedScale", "focusX", "focusY", "Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", "d", "(FFFFFF)Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", "f", CmcdData.STREAMING_FORMAT_HLS, "(FFF)V", "value", "min", "max", "g", "(FFF)F", UserInfo.SEX_FEMALE, "Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "viewLimitRect", "j", "viewMinScale", "k", "viewMaxScale", CmcdData.STREAM_TYPE_LIVE, "lastCenterViewX", CmcdData.OBJECT_TYPE_MANIFEST, "lastCenterViewY", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "limitPaint", "o", "centerPaint", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubjectCenterClampStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubjectCenterClampStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/widget/SubjectCenterClampStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
/* loaded from: classes2.dex */
public final class ftl implements TransformClampStrategy {

    /* renamed from: a, reason: from kotlin metadata */
    public final float subjectCenterX;

    /* renamed from: b, reason: from kotlin metadata */
    public final float subjectCenterY;

    /* renamed from: c, reason: from kotlin metadata */
    public final float configuredMinScale;

    /* renamed from: d, reason: from kotlin metadata */
    public final float configuredMaxScale;

    /* renamed from: e, reason: from kotlin metadata */
    public final float maskBaseWidth;

    /* renamed from: f, reason: from kotlin metadata */
    public final float maskBaseHeight;

    /* renamed from: g, reason: from kotlin metadata */
    public final float contentRefWidth;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final RectF maskLimitRect;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final RectF viewLimitRect;

    /* renamed from: j, reason: from kotlin metadata */
    public float viewMinScale;

    /* renamed from: k, reason: from kotlin metadata */
    public float viewMaxScale;

    /* renamed from: l, reason: from kotlin metadata */
    public float lastCenterViewX;

    /* renamed from: m, reason: from kotlin metadata */
    public float lastCenterViewY;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint limitPaint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint centerPaint;

    public ftl(float f, float f2, float f3, float f4, @NotNull RectF maskLimitRect, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter(maskLimitRect, "maskLimitRect");
        this.subjectCenterX = f;
        this.subjectCenterY = f2;
        this.configuredMinScale = f3;
        this.configuredMaxScale = f4;
        this.maskBaseWidth = f5;
        this.maskBaseHeight = f6;
        this.contentRefWidth = f7;
        this.maskLimitRect = new RectF(maskLimitRect);
        this.viewLimitRect = new RectF();
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f3, 0.01f);
        this.viewMinScale = fCoerceAtLeast;
        this.viewMaxScale = RangesKt.coerceAtLeast(f4, fCoerceAtLeast);
        this.lastCenterViewX = Float.NaN;
        this.lastCenterViewY = Float.NaN;
        Paint paint = new Paint(1);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(9.0f);
        this.limitPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(SupportMenu.CATEGORY_MASK);
        paint2.setStyle(Paint.Style.FILL);
        this.centerPaint = paint2;
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    public void a(int viewW, int viewH, float imageW, float imageH) {
        this.viewLimitRect.setEmpty();
        this.lastCenterViewX = Float.NaN;
        this.lastCenterViewY = Float.NaN;
        if (viewW <= 0 || viewH <= 0) {
            return;
        }
        float f = this.maskBaseWidth;
        if (f > 0.0f) {
            float f2 = this.maskBaseHeight;
            if (f2 <= 0.0f) {
                return;
            }
            float f3 = viewW;
            float f4 = f3 / f;
            float f5 = viewH / f2;
            RectF rectF = this.viewLimitRect;
            RectF rectF2 = this.maskLimitRect;
            rectF.set(rectF2.left * f4, rectF2.top * f5, rectF2.right * f4, rectF2.bottom * f5);
            Float fValueOf = Float.valueOf(this.contentRefWidth);
            if (fValueOf.floatValue() <= 0.0f) {
                fValueOf = null;
            }
            float fFloatValue = f3 / (fValueOf != null ? fValueOf.floatValue() : f3);
            float fCoerceAtLeast = RangesKt.coerceAtLeast(this.configuredMinScale * fFloatValue, 0.01f);
            this.viewMinScale = fCoerceAtLeast;
            this.viewMaxScale = RangesKt.coerceAtLeast(this.configuredMaxScale * fFloatValue, fCoerceAtLeast);
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    /* renamed from: b, reason: from getter */
    public float getViewMaxScale() {
        return this.viewMaxScale;
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    /* renamed from: c, reason: from getter */
    public float getViewMinScale() {
        return this.viewMinScale;
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    @NotNull
    public ScaleClampResult d(float scale, float tx, float ty, float proposedScale, float focusX, float focusY) {
        float fCoerceIn = RangesKt.coerceIn(proposedScale, this.viewMinScale, this.viewMaxScale);
        float f = this.subjectCenterX;
        float f2 = (f * scale) + tx;
        float f3 = this.subjectCenterY;
        TranslateClampResult translateClampResultE = e(fCoerceIn, f2 - (f * fCoerceIn), ((scale * f3) + ty) - (f3 * fCoerceIn));
        return new ScaleClampResult(fCoerceIn, translateClampResultE.getTx(), translateClampResultE.getTy());
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    @NotNull
    public TranslateClampResult e(float scale, float tx, float ty) {
        TranslateClampResult translateClampResultF = f(scale, tx, ty);
        h(scale, translateClampResultF.getTx(), translateClampResultF.getTy());
        return translateClampResultF;
    }

    public final TranslateClampResult f(float scale, float tx, float ty) {
        if (this.viewLimitRect.isEmpty()) {
            return new TranslateClampResult(tx, ty);
        }
        RectF rectF = this.viewLimitRect;
        float f = rectF.left;
        float f2 = this.subjectCenterX;
        float f3 = f - (f2 * scale);
        float f4 = rectF.right - (f2 * scale);
        float f5 = rectF.top;
        float f6 = this.subjectCenterY;
        return new TranslateClampResult(g(tx, f3, f4), g(ty, f5 - (f6 * scale), rectF.bottom - (f6 * scale)));
    }

    public final float g(float value, float min, float max) {
        return min <= max ? RangesKt.coerceIn(value, min, max) : (min + max) / 2.0f;
    }

    public final void h(float scale, float tx, float ty) {
        this.lastCenterViewX = (this.subjectCenterX * scale) + tx;
        this.lastCenterViewY = (this.subjectCenterY * scale) + ty;
    }
}
