package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class ye2 extends if2 {
    public int j;

    public ye2(int i) {
        this.j = i;
    }

    @Override // com.oplus.aiunit.vision.if2, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        j(this.j);
        super.draw(canvas);
    }
}
