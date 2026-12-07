package com.heytap.health.watch.watchface.view;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.view.ColorPickerInvertSampling;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b \u0010\u001dJ*\u0010&\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$H\u0086@¢\u0006\u0004\b&\u0010'J1\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/view/ColorPickerInvertSampling;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "referenceWidth", "referenceHeight", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$c;", "e", "(Landroid/graphics/Bitmap;II)Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$c;", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "Lkotlin/Function0;", "bitmapProvider", "", "b", "(Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Landroid/graphics/RectF;", "", "centerX", "centerY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "g", "(FFFF)Landroid/graphics/RectF;", TtmlNode.LEFT, "top", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "areaRect", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$UnderlayCutoff;", "cutoff", "f", "(Lcom/oplus/aiunit/vision/azm;Landroid/graphics/RectF;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$UnderlayCutoff;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorPickerInvertSampling.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerInvertSampling.kt\ncom/heytap/health/watch/watchface/view/ColorPickerInvertSampling\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
/* loaded from: classes2.dex */
public final class ColorPickerInvertSampling {

    @NotNull
    public static final ColorPickerInvertSampling a = new ColorPickerInvertSampling();

    public static final ColorPickerView.InvertSamplingSource c(Function0 function0, Function0 function02, Function0 function03) {
        return a.e((Bitmap) function0.invoke(), ((Number) function02.invoke()).intValue(), ((Number) function03.invoke()).intValue());
    }

    public final void b(@NotNull ColorPickerView colorPickerView, @NotNull final Function0<Bitmap> bitmapProvider, @NotNull final Function0<Integer> referenceWidth, @NotNull final Function0<Integer> referenceHeight) {
        Intrinsics.checkNotNullParameter(colorPickerView, "<this>");
        Intrinsics.checkNotNullParameter(bitmapProvider, "bitmapProvider");
        Intrinsics.checkNotNullParameter(referenceWidth, "referenceWidth");
        Intrinsics.checkNotNullParameter(referenceHeight, "referenceHeight");
        colorPickerView.setInvertSamplingSourceProvider(new Function0() { // from class: com.oplus.aiunit.vision.cg3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerInvertSampling.c(bitmapProvider, referenceWidth, referenceHeight);
            }
        });
    }

    public final Bitmap d(Bitmap bitmap, RectF areaRect, int referenceWidth, int referenceHeight) {
        Object objM4889constructorimpl;
        if (bitmap.isRecycled() || areaRect.width() <= 0.0f || areaRect.height() <= 0.0f) {
            return null;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(referenceWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(referenceHeight, 1);
        float width = bitmap.getWidth() / iCoerceAtLeast;
        float height = bitmap.getHeight() / iCoerceAtLeast2;
        int iCoerceIn = RangesKt.coerceIn((int) Math.floor(areaRect.left * width), 0, bitmap.getWidth());
        int iCoerceIn2 = RangesKt.coerceIn((int) Math.floor(areaRect.top * height), 0, bitmap.getHeight());
        int iCoerceIn3 = RangesKt.coerceIn((int) Math.ceil(areaRect.right * width), 0, bitmap.getWidth());
        int iCoerceIn4 = RangesKt.coerceIn((int) Math.ceil(areaRect.bottom * height), 0, bitmap.getHeight());
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceIn3 - iCoerceIn, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(iCoerceIn4 - iCoerceIn2, 0);
        if (iCoerceAtLeast3 <= 0 || iCoerceAtLeast4 <= 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Bitmap.createBitmap(bitmap, iCoerceIn, iCoerceIn2, iCoerceAtLeast3, iCoerceAtLeast4));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @Nullable
    public final ColorPickerView.InvertSamplingSource e(@Nullable Bitmap bitmap, int referenceWidth, int referenceHeight) {
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(referenceWidth, 1);
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast(referenceHeight, 1);
                return new ColorPickerView.InvertSamplingSource(bitmap, new RectF(0.0f, 0.0f, iCoerceAtLeast, iCoerceAtLeast2), iCoerceAtLeast, iCoerceAtLeast2);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull TemplatePreviewFrame templatePreviewFrame, @NotNull RectF rectF, @NotNull TemplatePreviewComposer.UnderlayCutoff underlayCutoff, @NotNull Continuation<? super Bitmap> continuation) {
        ColorPickerInvertSampling$sampleVpPreviewRegion$1 colorPickerInvertSampling$sampleVpPreviewRegion$1;
        TemplatePreviewFrame templatePreviewFrame2;
        if (continuation instanceof ColorPickerInvertSampling$sampleVpPreviewRegion$1) {
            colorPickerInvertSampling$sampleVpPreviewRegion$1 = (ColorPickerInvertSampling$sampleVpPreviewRegion$1) continuation;
            int i = colorPickerInvertSampling$sampleVpPreviewRegion$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                colorPickerInvertSampling$sampleVpPreviewRegion$1.label = i - Integer.MIN_VALUE;
            } else {
                colorPickerInvertSampling$sampleVpPreviewRegion$1 = new ColorPickerInvertSampling$sampleVpPreviewRegion$1(this, continuation);
            }
        }
        ColorPickerInvertSampling$sampleVpPreviewRegion$1 colorPickerInvertSampling$sampleVpPreviewRegion$12 = colorPickerInvertSampling$sampleVpPreviewRegion$1;
        Object objG = colorPickerInvertSampling$sampleVpPreviewRegion$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = colorPickerInvertSampling$sampleVpPreviewRegion$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            TemplatePreviewComposer templatePreviewComposer = TemplatePreviewComposer.a;
            colorPickerInvertSampling$sampleVpPreviewRegion$12.L$0 = templatePreviewFrame;
            colorPickerInvertSampling$sampleVpPreviewRegion$12.L$1 = rectF;
            colorPickerInvertSampling$sampleVpPreviewRegion$12.L$2 = SpillingKt.nullOutSpilledVariable(underlayCutoff);
            colorPickerInvertSampling$sampleVpPreviewRegion$12.label = 1;
            objG = TemplatePreviewComposer.g(templatePreviewComposer, templatePreviewFrame, underlayCutoff, false, colorPickerInvertSampling$sampleVpPreviewRegion$12, 4, null);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            templatePreviewFrame2 = templatePreviewFrame;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rectF = (RectF) colorPickerInvertSampling$sampleVpPreviewRegion$12.L$1;
            templatePreviewFrame2 = (TemplatePreviewFrame) colorPickerInvertSampling$sampleVpPreviewRegion$12.L$0;
            ResultKt.throwOnFailure(objG);
        }
        Bitmap bitmap = (Bitmap) objG;
        if (bitmap == null) {
            return null;
        }
        try {
            Bitmap bitmapD = d(bitmap, rectF, templatePreviewFrame2.getScreenWidth(), templatePreviewFrame2.getScreenHeight());
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return bitmapD;
        } finally {
        }
    }

    @Nullable
    public final RectF g(float centerX, float centerY, float width, float height) {
        if (width <= 0.0f || height <= 0.0f) {
            return null;
        }
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        return new RectF(centerX - f, centerY - f2, centerX + f, centerY + f2);
    }

    @Nullable
    public final RectF h(float left, float top, float width, float height) {
        if (width <= 0.0f || height <= 0.0f) {
            return null;
        }
        return new RectF(left, top, width + left, height + top);
    }

    @Nullable
    public final RectF i(@NotNull TemplateTimeState time) {
        Intrinsics.checkNotNullParameter(time, "time");
        Float startX = time.getStartX();
        if (startX == null) {
            return null;
        }
        float fFloatValue = startX.floatValue();
        Float startY = time.getStartY();
        if (startY == null) {
            return null;
        }
        float fFloatValue2 = startY.floatValue();
        Float width = time.getWidth();
        if (width == null) {
            return null;
        }
        float fFloatValue3 = width.floatValue();
        Float height = time.getHeight();
        if (height == null) {
            return null;
        }
        float fFloatValue4 = height.floatValue();
        if (fFloatValue3 <= 0.0f || fFloatValue4 <= 0.0f) {
            return null;
        }
        return new RectF(fFloatValue, fFloatValue2, fFloatValue3 + fFloatValue, fFloatValue4 + fFloatValue2);
    }
}
