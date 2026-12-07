package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import androidx.annotation.NonNull;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* loaded from: classes9.dex */
public class ng2 extends MaterialShapeDrawable {
    public int i;

    public ng2(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        super(shapeAppearanceModel);
        this.i = 0;
    }

    public void a(int i) {
        this.i = i;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    @SuppressLint({"RestrictedApi"})
    public void draw(@NonNull Canvas canvas) {
        setShadowVerticalOffset(this.i);
        super.draw(canvas);
    }
}
