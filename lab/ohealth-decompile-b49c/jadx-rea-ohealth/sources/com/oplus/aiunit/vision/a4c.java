package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public class a4c implements px9 {
    public Bitmap a;
    public boolean b;

    public a4c(Bitmap bitmap) {
        this(bitmap, false);
    }

    @Override // com.oplus.aiunit.vision.px9
    public Bitmap a(Bitmap bitmap) {
        if (this.a == null) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(bitmap.getWidth(), this.a.getWidth()), Math.max(bitmap.getHeight(), this.a.getHeight()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (this.b) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
            return bitmapCreateBitmap;
        }
        canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public a4c(Bitmap bitmap, boolean z) {
        this.a = bitmap;
        this.b = z;
    }
}
