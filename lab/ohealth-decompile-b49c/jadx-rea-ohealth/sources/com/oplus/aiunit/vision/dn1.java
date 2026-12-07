package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class dn1 implements cn1 {
    @Override // com.oplus.aiunit.vision.cn1
    public void a(int i) {
    }

    @Override // com.oplus.aiunit.vision.cn1
    public void b() {
    }

    @Override // com.oplus.aiunit.vision.cn1
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.oplus.aiunit.vision.cn1
    @NonNull
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.oplus.aiunit.vision.cn1
    @NonNull
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
