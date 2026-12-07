package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.in1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dJa\u0010)\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020 ¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/i;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "", "textSizePx", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;F)F", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/Pair;", "g", "(Landroid/graphics/Bitmap;F)Lkotlin/Pair;", "", "path", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "", "color", "b", "(Ljava/lang/String;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "textWidth", "leftBitmap", "rightBitmap", "spacingPx", "Lcom/heytap/health/watchface/business/creation/category/template/preview/i$a;", "d", "(FFLcom/heytap/health/watchface/business/creation/category/template/preview/k;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/Float;)Lcom/heytap/health/watchface/business/creation/category/template/preview/i$a;", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Paint;", "paint", "text", "cx", "cy", "baseline", "measured", "bitmapPaint", "", "c", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/lang/String;FFFLcom/heytap/health/watchface/business/creation/category/template/preview/i$a;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Paint;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateTextSideDecorLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateTextSideDecorLayout.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTextSideDecorLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
/* loaded from: classes2.dex */
public final class i {

    @NotNull
    public static final i a = new i();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010!\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0016\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/i$a;", "", "", "textWidth", "spacing", "leftWidth", "leftHeight", "rightWidth", "rightHeight", "totalWidth", "<init>", "(FFFFFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "g", "()F", "b", "f", "c", "d", "e", CmcdData.STREAMING_FORMAT_HLS, "()Z", "hasSideDecor", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.i$a, reason: from toString */
    public static final /* data */ class Measured {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float textWidth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float spacing;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float leftWidth;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float leftHeight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float rightWidth;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float rightHeight;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float totalWidth;

        public Measured(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.textWidth = f;
            this.spacing = f2;
            this.leftWidth = f3;
            this.leftHeight = f4;
            this.rightWidth = f5;
            this.rightHeight = f6;
            this.totalWidth = f7;
        }

        public final boolean a() {
            return this.leftWidth > 0.0f || this.rightWidth > 0.0f;
        }

        /* renamed from: b, reason: from getter */
        public final float getLeftHeight() {
            return this.leftHeight;
        }

        /* renamed from: c, reason: from getter */
        public final float getLeftWidth() {
            return this.leftWidth;
        }

        /* renamed from: d, reason: from getter */
        public final float getRightHeight() {
            return this.rightHeight;
        }

        /* renamed from: e, reason: from getter */
        public final float getRightWidth() {
            return this.rightWidth;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Measured)) {
                return false;
            }
            Measured measured = (Measured) other;
            return Float.compare(this.textWidth, measured.textWidth) == 0 && Float.compare(this.spacing, measured.spacing) == 0 && Float.compare(this.leftWidth, measured.leftWidth) == 0 && Float.compare(this.leftHeight, measured.leftHeight) == 0 && Float.compare(this.rightWidth, measured.rightWidth) == 0 && Float.compare(this.rightHeight, measured.rightHeight) == 0 && Float.compare(this.totalWidth, measured.totalWidth) == 0;
        }

        /* renamed from: f, reason: from getter */
        public final float getSpacing() {
            return this.spacing;
        }

        /* renamed from: g, reason: from getter */
        public final float getTextWidth() {
            return this.textWidth;
        }

        /* renamed from: h, reason: from getter */
        public final float getTotalWidth() {
            return this.totalWidth;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.textWidth) * 31) + Float.hashCode(this.spacing)) * 31) + Float.hashCode(this.leftWidth)) * 31) + Float.hashCode(this.leftHeight)) * 31) + Float.hashCode(this.rightWidth)) * 31) + Float.hashCode(this.rightHeight)) * 31) + Float.hashCode(this.totalWidth);
        }

        @NotNull
        public String toString() {
            return "Measured(textWidth=" + this.textWidth + ", spacing=" + this.spacing + ", leftWidth=" + this.leftWidth + ", leftHeight=" + this.leftHeight + ", rightWidth=" + this.rightWidth + ", rightHeight=" + this.rightHeight + ", totalWidth=" + this.totalWidth + ")";
        }
    }

    public static /* synthetic */ Measured e(i iVar, float f, float f2, TemplateTopOverlayData templateTopOverlayData, Bitmap bitmap, Bitmap bitmap2, Float f3, int i, Object obj) {
        if ((i & 32) != 0) {
            f3 = null;
        }
        return iVar.d(f, f2, templateTopOverlayData, bitmap, bitmap2, f3);
    }

    @Nullable
    public final Bitmap a(@Nullable String path) {
        Object objM4889constructorimpl;
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(path));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @Nullable
    public final Bitmap b(@Nullable String path, @Nullable Integer color) {
        Object objM4889constructorimpl;
        Bitmap bitmapA = a(path);
        if (bitmapA == null) {
            return null;
        }
        if (color != null) {
            int iIntValue = color.intValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(in1.d(bitmapA, iIntValue));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Bitmap bitmap = (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
            if (bitmap != null && bitmap != bitmapA) {
                if (!bitmapA.isRecycled()) {
                    bitmapA.recycle();
                }
                return bitmap;
            }
        }
        return bitmapA;
    }

    public final void c(@NotNull Canvas canvas, @NotNull Paint paint, @NotNull String text, float cx2, float cy, float baseline, @NotNull Measured measured, @Nullable Bitmap leftBitmap, @Nullable Bitmap rightBitmap, @NotNull Paint bitmapPaint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(measured, "measured");
        Intrinsics.checkNotNullParameter(bitmapPaint, "bitmapPaint");
        float totalWidth = cx2 - (measured.getTotalWidth() / 2.0f);
        if (leftBitmap != null) {
            Bitmap bitmap = measured.getLeftWidth() > 0.0f ? leftBitmap : null;
            if (bitmap != null) {
                float leftHeight = cy - (measured.getLeftHeight() / 2.0f);
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(totalWidth, leftHeight, measured.getLeftWidth() + totalWidth, measured.getLeftHeight() + leftHeight), bitmapPaint);
                totalWidth += measured.getLeftWidth() + measured.getSpacing();
            }
        }
        canvas.drawText(text, (measured.getTextWidth() / 2.0f) + totalWidth, baseline, paint);
        float textWidth = totalWidth + measured.getTextWidth();
        if (rightBitmap != null) {
            Bitmap bitmap2 = measured.getRightWidth() > 0.0f ? rightBitmap : null;
            if (bitmap2 != null) {
                float spacing = textWidth + measured.getSpacing();
                float rightHeight = cy - (measured.getRightHeight() / 2.0f);
                canvas.drawBitmap(bitmap2, (Rect) null, new RectF(spacing, rightHeight, measured.getRightWidth() + spacing, measured.getRightHeight() + rightHeight), bitmapPaint);
            }
        }
    }

    @NotNull
    public final Measured d(float textWidth, float textSizePx, @NotNull TemplateTopOverlayData overlay, @Nullable Bitmap leftBitmap, @Nullable Bitmap rightBitmap, @Nullable Float spacingPx) {
        Pair<Float, Float> pairG;
        Pair<Float, Float> pairG2;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        float fFloatValue = spacingPx != null ? spacingPx.floatValue() : f(overlay, textSizePx);
        if (leftBitmap == null || (pairG = a.g(leftBitmap, textSizePx)) == null) {
            pairG = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        float fFloatValue2 = pairG.component1().floatValue();
        float fFloatValue3 = pairG.component2().floatValue();
        if (rightBitmap == null || (pairG2 = a.g(rightBitmap, textSizePx)) == null) {
            pairG2 = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        float fFloatValue4 = pairG2.component1().floatValue();
        float fFloatValue5 = pairG2.component2().floatValue();
        float f = fFloatValue2 > 0.0f ? fFloatValue2 + fFloatValue + textWidth : textWidth;
        if (fFloatValue4 > 0.0f) {
            f += fFloatValue4 + fFloatValue;
        }
        return new Measured(textWidth, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, f);
    }

    public final float f(@NotNull TemplateTopOverlayData overlay, float textSizePx) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Float drawableSpacing = overlay.getDrawableSpacing();
        return (drawableSpacing == null || drawableSpacing.floatValue() < 0.0f) ? RangesKt.coerceAtLeast(textSizePx, 1.0f) * 0.12f : drawableSpacing.floatValue();
    }

    @NotNull
    public final Pair<Float, Float> g(@NotNull Bitmap bitmap, float textSizePx) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(textSizePx, 1.0f);
        if (bitmap.getHeight() <= 0) {
            return TuplesKt.to(Float.valueOf(fCoerceAtLeast), Float.valueOf(fCoerceAtLeast));
        }
        return TuplesKt.to(Float.valueOf(bitmap.getWidth() * (fCoerceAtLeast / bitmap.getHeight())), Float.valueOf(fCoerceAtLeast));
    }
}
