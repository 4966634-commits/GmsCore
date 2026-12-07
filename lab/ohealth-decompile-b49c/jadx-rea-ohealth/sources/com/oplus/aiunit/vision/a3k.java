package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/a3k;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "iconRes", "Lcom/oplus/aiunit/vision/pdk;", "bgSpec", "", "sizeDp", "glyphColor", "paddingFraction", "fallbackSolidColor", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;ILcom/oplus/aiunit/vision/pdk;FIFI)Landroid/graphics/Bitmap;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a3k {

    @NotNull
    public static final a3k a = new a3k();

    public static /* synthetic */ Bitmap b(a3k a3kVar, Context context, int i, SportIconBackgroundSpec sportIconBackgroundSpec, float f, int i2, float f2, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            f = 24.0f;
        }
        float f3 = f;
        if ((i4 & 16) != 0) {
            i2 = ViewCompat.MEASURED_STATE_MASK;
        }
        int i5 = i2;
        if ((i4 & 32) != 0) {
            f2 = 0.0f;
        }
        return a3kVar.a(context, i, sportIconBackgroundSpec, f3, i5, f2, (i4 & 64) != 0 ? -14162584 : i3);
    }

    @NotNull
    public final Bitmap a(@NotNull Context context, int iconRes, @NotNull SportIconBackgroundSpec bgSpec, float sizeDp, int glyphColor, float paddingFraction, int fallbackSolidColor) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bgSpec, "bgSpec");
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (context.getResources().getDisplayMetrics().density * sizeDp), 1);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        if (bgSpec.d()) {
            float f = iCoerceAtLeast;
            float f2 = f / 2.0f;
            Integer gradientTopColor = bgSpec.getGradientTopColor();
            Intrinsics.checkNotNull(gradientTopColor);
            int iIntValue = gradientTopColor.intValue();
            Integer gradientBottomColor = bgSpec.getGradientBottomColor();
            Intrinsics.checkNotNull(gradientBottomColor);
            paint.setShader(new LinearGradient(f2, 0.0f, f2, f, iIntValue, gradientBottomColor.intValue(), Shader.TileMode.CLAMP));
        } else {
            Integer solidColor = bgSpec.getSolidColor();
            paint.setColor(solidColor != null ? solidColor.intValue() : fallbackSolidColor);
        }
        float f3 = iCoerceAtLeast;
        float f4 = f3 / 2.0f;
        canvas.drawCircle(f4, f4, f4, paint);
        try {
            Result.Companion companion = Result.INSTANCE;
            Drawable drawable = AppCompatResources.getDrawable(context, iconRes);
            objM4889constructorimpl = Result.m4889constructorimpl(drawable != null ? drawable.mutate() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Drawable drawable2 = (Drawable) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        if (drawable2 == null) {
            return bitmapCreateBitmap;
        }
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) (f3 * paddingFraction), 0);
        int i = iCoerceAtLeast - iCoerceAtLeast2;
        drawable2.setBounds(iCoerceAtLeast2, iCoerceAtLeast2, i, i);
        drawable2.setColorFilter(new PorterDuffColorFilter(glyphColor, PorterDuff.Mode.SRC_IN));
        drawable2.draw(canvas);
        return bitmapCreateBitmap;
    }
}
