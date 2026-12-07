package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public class wm1 extends p4a<Bitmap> {
    public wm1(ImageView imageView) {
        super(imageView);
    }

    @Override // com.oplus.aiunit.vision.p4a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void o(Bitmap bitmap) {
        ((ImageView) this.j).setImageBitmap(bitmap);
    }
}
