package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroid/graphics/Bitmap;", "", "color", "c", "(Landroid/graphics/Bitmap;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "dp36", "b", "dp1", "", "Lcom/oplus/aiunit/vision/hxg;", "Landroid/graphics/drawable/Drawable;", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/hxg;", "glide", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class hsl {
    public static final int a = w0h.b(36.0f);
    public static final int b = w0h.b(1.5f);

    public static final Bitmap c(Bitmap bitmap, Integer num) {
        float width;
        float strokeWidth;
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapCopy);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(b);
        if (num == null) {
            width = canvas.getWidth() / 2.0f;
            strokeWidth = paint.getStrokeWidth();
        } else {
            width = (canvas.getWidth() / 2.0f) - paint.getStrokeWidth();
            strokeWidth = paint.getStrokeWidth();
        }
        canvas.drawCircle(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, width - (strokeWidth / 2), paint);
        if (num != null) {
            float width2 = (canvas.getWidth() / 2.0f) - (paint.getStrokeWidth() / 2);
            paint.setColor(num.intValue());
            canvas.drawCircle(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, width2, paint);
        }
        Intrinsics.checkNotNull(bitmapCopy);
        return bitmapCopy;
    }

    public static /* synthetic */ Bitmap d(Bitmap bitmap, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return c(bitmap, num);
    }

    public static final hxg<Drawable> e(String str) {
        if (StringsKt.startsWith$default(str, "http", false, 2, (Object) null)) {
            hxg<Drawable> hxgVarX = com.bumptech.glide.a.t(jf8.a()).x(str);
            Intrinsics.checkNotNull(hxgVarX);
            return hxgVarX;
        }
        hxg<Drawable> hxgVarV = com.bumptech.glide.a.t(jf8.a()).v(Integer.valueOf(Integer.parseInt(str)));
        Intrinsics.checkNotNull(hxgVarV);
        return hxgVarV;
    }
}
