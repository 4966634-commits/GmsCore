package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.oplus.aiunit.vision.nq9;

/* loaded from: classes8.dex */
public class o3b implements nq9 {
    @Override // com.oplus.aiunit.vision.nq9
    public void a(View view, nq9.a aVar) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, view.getMeasuredHeight(), new Paint());
        view.draw(canvas);
        view.requestLayout();
        aVar.a(bitmapCreateBitmap);
    }
}
