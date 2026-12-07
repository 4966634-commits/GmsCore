package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class sv4 implements nka {
    public final nka b;
    public final nka c;

    public sv4(nka nkaVar, nka nkaVar2) {
        this.b = nkaVar;
        this.c = nkaVar2;
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
        this.c.a(messageDigest);
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof sv4) {
            sv4 sv4Var = (sv4) obj;
            if (this.b.equals(sv4Var.b) && this.c.equals(sv4Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
