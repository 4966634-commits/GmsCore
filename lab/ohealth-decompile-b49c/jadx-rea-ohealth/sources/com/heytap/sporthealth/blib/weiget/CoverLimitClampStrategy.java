package com.heytap.sporthealth.blib.weiget;

import android.graphics.Paint;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.weiget.CoverLimitClampStrategy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J?\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010'R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010'R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/CoverLimitClampStrategy;", "Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;", "Landroid/graphics/RectF;", "maskLimitRect", "", "maskBaseWidth", "maskBaseHeight", "Lkotlin/Function0;", "maxScaleFactorProvider", "<init>", "(Landroid/graphics/RectF;FFLkotlin/jvm/functions/Function0;)V", "value", "min", "max", CmcdData.STREAMING_FORMAT_HLS, "(FFF)F", "", "viewW", "viewH", "imageW", "imageH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIFF)V", "c", "()F", "b", "scale", "tx", "ty", "Lcom/heytap/sporthealth/blib/weiget/TranslateClampResult;", "e", "(FFF)Lcom/heytap/sporthealth/blib/weiget/TranslateClampResult;", "proposedScale", "focusX", "focusY", "Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", "d", "(FFFFFF)Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", UserInfo.SEX_FEMALE, "Lkotlin/jvm/functions/Function0;", "Landroid/graphics/RectF;", "limitRect", "f", "I", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "cachedMinScale", "k", "cachedMaxScale", "Landroid/graphics/Paint;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Paint;", "debugPaint", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZoomImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZoomImageView.kt\ncom/heytap/sporthealth/blib/weiget/CoverLimitClampStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,795:1\n1#2:796\n*E\n"})
/* loaded from: classes10.dex */
public final class CoverLimitClampStrategy implements TransformClampStrategy {

    /* renamed from: a, reason: from kotlin metadata */
    public final float maskBaseWidth;

    /* renamed from: b, reason: from kotlin metadata */
    public final float maskBaseHeight;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> maxScaleFactorProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final RectF maskLimitRect;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RectF limitRect;

    /* renamed from: f, reason: from kotlin metadata */
    public int viewW;

    /* renamed from: g, reason: from kotlin metadata */
    public int viewH;

    /* renamed from: h, reason: from kotlin metadata */
    public float imageW;

    /* renamed from: i, reason: from kotlin metadata */
    public float imageH;

    /* renamed from: j, reason: from kotlin metadata */
    public float cachedMinScale;

    /* renamed from: k, reason: from kotlin metadata */
    public float cachedMaxScale;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Paint debugPaint;

    public CoverLimitClampStrategy() {
        this(null, 0.0f, 0.0f, null, 15, null);
    }

    public static final float g() {
        return 3.0f;
    }

    private final float h(float value, float min, float max) {
        return min <= max ? RangesKt.coerceIn(value, min, max) : (min + max) / 2.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int viewW, int viewH, float imageW, float imageH) {
        this.viewW = viewW;
        this.viewH = viewH;
        this.imageW = imageW;
        this.imageH = imageH;
        if (viewW <= 0 || viewH <= 0 || imageW <= 0.0f || imageH <= 0.0f) {
            this.limitRect.setEmpty();
            this.cachedMinScale = 1.0f;
            this.cachedMaxScale = 1.0f;
            return;
        }
        RectF rectF = this.maskLimitRect;
        if (rectF != null) {
            float f = this.maskBaseWidth;
            if (f > 0.0f) {
                float f2 = this.maskBaseHeight;
                if (f2 > 0.0f) {
                    float f3 = viewW / f;
                    float f4 = viewH / f2;
                    this.limitRect.set(rectF.left * f3, rectF.top * f4, rectF.right * f3, rectF.bottom * f4);
                } else {
                    this.limitRect.set(0.0f, 0.0f, viewW, viewH);
                }
            }
        }
        if (this.limitRect.width() <= 0.0f || this.limitRect.height() <= 0.0f) {
            this.limitRect.setEmpty();
            this.cachedMinScale = 1.0f;
            this.cachedMaxScale = 1.0f;
        } else {
            this.cachedMinScale = Math.max(this.limitRect.width() / imageW, this.limitRect.height() / imageH);
            float fCoerceAtLeast = RangesKt.coerceAtLeast(this.maxScaleFactorProvider.invoke().floatValue(), 0.01f);
            this.cachedMaxScale = RangesKt.coerceAtLeast(Math.min((viewW * fCoerceAtLeast) / imageW, (fCoerceAtLeast * viewH) / imageH), this.cachedMinScale);
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    /* renamed from: b, reason: from getter */
    public float getCachedMaxScale() {
        return this.cachedMaxScale;
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    /* renamed from: c, reason: from getter */
    public float getCachedMinScale() {
        return this.cachedMinScale;
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    @NotNull
    public ScaleClampResult d(float scale, float tx, float ty, float proposedScale, float focusX, float focusY) {
        float fCoerceIn = RangesKt.coerceIn(proposedScale, this.cachedMinScale, this.cachedMaxScale);
        float f = scale == 0.0f ? 1.0f : fCoerceIn / scale;
        TranslateClampResult translateClampResultE = e(fCoerceIn, focusX - ((focusX - tx) * f), focusY - ((focusY - ty) * f));
        return new ScaleClampResult(fCoerceIn, translateClampResultE.getTx(), translateClampResultE.getTy());
    }

    @Override // com.heytap.sporthealth.blib.weiget.TransformClampStrategy
    @NotNull
    public TranslateClampResult e(float scale, float tx, float ty) {
        if (this.imageW <= 0.0f || this.imageH <= 0.0f || this.limitRect.isEmpty()) {
            return new TranslateClampResult(tx, ty);
        }
        float f = this.imageW * scale;
        float f2 = this.imageH * scale;
        RectF rectF = this.limitRect;
        float f3 = rectF.left;
        float f4 = rectF.right - f;
        float f5 = rectF.top;
        float f6 = rectF.bottom - f2;
        return new TranslateClampResult(f < rectF.width() ? (f3 + f4) / 2.0f : h(tx, f4, f3), f2 < this.limitRect.height() ? (f5 + f6) / 2.0f : h(ty, f6, f5));
    }

    public CoverLimitClampStrategy(@Nullable RectF rectF, float f, float f2, @NotNull Function0<Float> maxScaleFactorProvider) {
        Intrinsics.checkNotNullParameter(maxScaleFactorProvider, "maxScaleFactorProvider");
        this.maskBaseWidth = f;
        this.maskBaseHeight = f2;
        this.maxScaleFactorProvider = maxScaleFactorProvider;
        this.maskLimitRect = rectF != null ? new RectF(rectF) : null;
        this.limitRect = new RectF();
        this.cachedMinScale = 1.0f;
        this.cachedMaxScale = 1.0f;
        Paint paint = new Paint(1);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        this.debugPaint = paint;
    }

    public /* synthetic */ CoverLimitClampStrategy(RectF rectF, float f, float f2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : rectF, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.h94
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(CoverLimitClampStrategy.g());
            }
        } : function0);
    }
}
