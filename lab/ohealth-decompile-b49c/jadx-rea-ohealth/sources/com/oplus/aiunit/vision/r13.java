package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* loaded from: classes9.dex */
public class r13 extends fn1 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(nka.a);

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // com.oplus.aiunit.vision.fn1
    public Bitmap c(@NonNull cn1 cn1Var, @NonNull Bitmap bitmap, int i, int i2) {
        return htn.c(cn1Var, bitmap, i, i2);
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        return obj instanceof r13;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return -670243078;
    }
}
