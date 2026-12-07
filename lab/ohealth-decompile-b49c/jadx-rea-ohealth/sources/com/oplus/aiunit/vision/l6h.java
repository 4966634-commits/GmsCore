package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes9.dex */
public final class l6h extends fn1 {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(nka.a);
    public final int b;

    public l6h(int i) {
        pse.a(i > 0, "roundingRadius must be greater than 0.");
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // com.oplus.aiunit.vision.fn1
    public Bitmap c(@NonNull cn1 cn1Var, @NonNull Bitmap bitmap, int i, int i2) {
        return htn.o(cn1Var, bitmap, this.b);
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        return (obj instanceof l6h) && this.b == ((l6h) obj).b;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return e9o.p(-569625254, e9o.o(this.b));
    }
}
