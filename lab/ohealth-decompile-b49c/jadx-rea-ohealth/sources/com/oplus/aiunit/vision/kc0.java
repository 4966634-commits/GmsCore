package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes9.dex */
public final class kc0 implements nka {
    public final int b;
    public final nka c;

    public kc0(int i, nka nkaVar) {
        this.b = i;
        this.c = nkaVar;
    }

    @NonNull
    public static nka c(@NonNull Context context) {
        return new kc0(context.getResources().getConfiguration().uiMode & 48, wl0.c(context));
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        this.c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof kc0) {
            kc0 kc0Var = (kc0) obj;
            if (this.b == kc0Var.b && this.c.equals(kc0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return e9o.q(this.c, this.b);
    }
}
