package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class gcd implements nka {
    public final Object b;

    public gcd(@NonNull Object obj) {
        this.b = pse.d(obj);
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(nka.a));
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof gcd) {
            return this.b.equals(((gcd) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
