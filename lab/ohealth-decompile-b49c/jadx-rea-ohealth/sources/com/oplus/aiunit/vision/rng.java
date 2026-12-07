package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.oplus.aiunit.vision.nq9;

/* loaded from: classes8.dex */
public class rng implements nq9 {
    public Rect a;

    public rng(Rect rect) {
        this.a = rect;
        f2b.b("RectCropper---mRect: " + this.a.toString());
    }

    @Override // com.oplus.aiunit.vision.nq9
    public void a(View view, nq9.a aVar) {
        f2b.c("RectCropper", "view.getMeasuredHeight(): " + view.getMeasuredHeight());
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        f2b.c("RectCropper", "view.getMeasuredHeight(): " + view.getMeasuredHeight());
        view.layout(view.getLeft(), view.getTop(), view.getMeasuredWidth(), view.getHeight() + view.getTop());
        Rect rect = this.a;
        int i = rect.right;
        int i2 = rect.bottom;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.draw(canvas);
        Rect rect2 = this.a;
        Rect rect3 = new Rect(0, 0, rect2.right - rect2.left, rect2.bottom - rect2.top);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(rect3.width(), rect3.height(), config);
        canvas.setBitmap(bitmapCreateBitmap2);
        canvas.drawBitmap(bitmapCreateBitmap, this.a, rect3, new Paint());
        aVar.a(bitmapCreateBitmap2);
    }
}
