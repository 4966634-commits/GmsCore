package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.oplus.aiunit.vision.nq9;

/* loaded from: classes8.dex */
public class sc5 implements nq9 {
    @Override // com.oplus.aiunit.vision.nq9
    public void a(View view, nq9.a aVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        aVar.a(bitmapCreateBitmap);
    }
}
