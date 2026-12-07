package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class yk6 extends p4a<Drawable> {
    public yk6(ImageView imageView) {
        super(imageView);
    }

    @Override // com.oplus.aiunit.vision.p4a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void o(@Nullable Drawable drawable) {
        ((ImageView) this.j).setImageDrawable(drawable);
    }
}
