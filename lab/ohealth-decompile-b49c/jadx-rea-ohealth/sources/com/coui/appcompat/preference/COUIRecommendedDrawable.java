package com.coui.appcompat.preference;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.oplus.aiunit.vision.jf2;

/* loaded from: classes9.dex */
public class COUIRecommendedDrawable extends MaterialShapeDrawable {
    public float i;
    public int j;
    public Paint k = new Paint(1);
    public Path l = new Path();

    public COUIRecommendedDrawable(float f, int i) {
        this.i = f;
        this.j = i;
        this.k.setColor(this.j);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.l.reset();
        Path pathB = jf2.a().b(getBounds(), this.i);
        this.l = pathB;
        canvas.drawPath(pathB, this.k);
    }
}
