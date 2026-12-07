package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000bJG\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/j;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Z", "", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)F", "e", "d", "", "text", "preferredTextSizePx", "Landroid/graphics/Typeface;", "typeface", "maxFontSizePx", "minFontSizePx", "maxWidthPx", "Lcom/heytap/health/watchface/business/creation/category/template/preview/j$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Float;Landroid/graphics/Typeface;FFF)Lcom/heytap/health/watchface/business/creation/category/template/preview/j$a;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Landroid/graphics/Typeface;)Lcom/heytap/health/watchface/business/creation/category/template/preview/j$a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateTextWidthFitter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateTextWidthFitter.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateTextWidthFitter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes2.dex */
public final class j {

    @NotNull
    public static final j a = new j();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/j$a;", "", "", "textSizePx", "", "displayText", "maxWidthPx", "<init>", "(FLjava/lang/String;F)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "b", "()F", "Ljava/lang/String;", "c", "getMaxWidthPx", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.j$a, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float textSizePx;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float maxWidthPx;

        public Result(float f, @NotNull String displayText, float f2) {
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            this.textSizePx = f;
            this.displayText = displayText;
            this.maxWidthPx = f2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        /* renamed from: b, reason: from getter */
        public final float getTextSizePx() {
            return this.textSizePx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Float.compare(this.textSizePx, result.textSizePx) == 0 && Intrinsics.areEqual(this.displayText, result.displayText) && Float.compare(this.maxWidthPx, result.maxWidthPx) == 0;
        }

        public int hashCode() {
            return (((Float.hashCode(this.textSizePx) * 31) + this.displayText.hashCode()) * 31) + Float.hashCode(this.maxWidthPx);
        }

        @NotNull
        public String toString() {
            return "Result(textSizePx=" + this.textSizePx + ", displayText=" + this.displayText + ", maxWidthPx=" + this.maxWidthPx + ")";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Result a(@NotNull String text, @Nullable Float preferredTextSizePx, @Nullable Typeface typeface, float maxFontSizePx, float minFontSizePx, float maxWidthPx) {
        float fFloatValue;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(text, "text");
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(typeface);
        Float fValueOf = Float.valueOf(maxFontSizePx);
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 60.0f;
        Float fValueOf2 = Float.valueOf(minFontSizePx);
        if (fValueOf2.floatValue() <= 0.0f) {
            fValueOf2 = null;
        }
        float fCoerceAtMost = RangesKt.coerceAtMost(fValueOf2 != null ? fValueOf2.floatValue() : 44.0f, fFloatValue2);
        Float fValueOf3 = Float.valueOf(maxWidthPx);
        if (fValueOf3.floatValue() <= 0.0f) {
            fValueOf3 = null;
        }
        float fFloatValue3 = fValueOf3 != null ? fValueOf3.floatValue() : 270.0f;
        if (preferredTextSizePx == null) {
            fFloatValue = fFloatValue2;
        } else {
            if (preferredTextSizePx.floatValue() <= 0.0f) {
                preferredTextSizePx = null;
            }
            if (preferredTextSizePx != null) {
                fFloatValue = preferredTextSizePx.floatValue();
            }
        }
        float fCoerceIn = RangesKt.coerceIn(fFloatValue, fCoerceAtMost, fFloatValue2);
        textPaint.setTextSize(fCoerceIn);
        if (textPaint.measureText(text) <= fFloatValue3) {
            return new Result(fCoerceIn, text, fFloatValue3);
        }
        float f3 = fCoerceAtMost;
        loop0: while (true) {
            f = f3;
            while (fCoerceIn - f3 > 0.5f) {
                f2 = (f3 + fCoerceIn) / 2.0f;
                textPaint.setTextSize(f2);
                if (textPaint.measureText(text) <= fFloatValue3) {
                    break;
                }
                fCoerceIn = f2;
            }
            f3 = f2;
        }
        textPaint.setTextSize(f);
        if (textPaint.measureText(text) <= fFloatValue3) {
            return new Result(f, text, fFloatValue3);
        }
        textPaint.setTextSize(fCoerceAtMost);
        return new Result(fCoerceAtMost, TextUtils.ellipsize(text, textPaint, fFloatValue3, TextUtils.TruncateAt.END).toString(), fFloatValue3);
    }

    @NotNull
    public final Result b(@NotNull TemplateTopOverlayData overlay, @Nullable Typeface typeface) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        String text = overlay.getText();
        if (text == null) {
            text = "";
        }
        return a(text, overlay.getTextSize(), typeface, c(overlay), e(overlay), d(overlay));
    }

    public final float c(@NotNull TemplateTopOverlayData overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Float maxFontSize = overlay.getMaxFontSize();
        if (maxFontSize == null) {
            return 60.0f;
        }
        if (maxFontSize.floatValue() <= 0.0f) {
            maxFontSize = null;
        }
        if (maxFontSize != null) {
            return maxFontSize.floatValue();
        }
        return 60.0f;
    }

    public final float d(@NotNull TemplateTopOverlayData overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Float maxTextWidth = overlay.getMaxTextWidth();
        if (maxTextWidth == null) {
            return 270.0f;
        }
        if (maxTextWidth.floatValue() <= 0.0f) {
            maxTextWidth = null;
        }
        if (maxTextWidth != null) {
            return maxTextWidth.floatValue();
        }
        return 270.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float e(@NotNull TemplateTopOverlayData overlay) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        float fC = c(overlay);
        Float minFontSize = overlay.getMinFontSize();
        if (minFontSize == null) {
            fFloatValue = 44.0f;
        } else {
            if (minFontSize.floatValue() <= 0.0f) {
                minFontSize = null;
            }
            if (minFontSize != null) {
                fFloatValue = minFontSize.floatValue();
            }
        }
        return RangesKt.coerceAtMost(fFloatValue, fC);
    }

    public final boolean f(@NotNull TemplateTopOverlayData overlay) {
        String imagePath;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        String text = overlay.getText();
        if (text == null || StringsKt.isBlank(text) || !((imagePath = overlay.getImagePath()) == null || StringsKt.isBlank(imagePath))) {
            return false;
        }
        return (overlay.getMaxFontSize() == null && overlay.getMinFontSize() == null && overlay.getMaxTextWidth() == null) ? false : true;
    }
}
