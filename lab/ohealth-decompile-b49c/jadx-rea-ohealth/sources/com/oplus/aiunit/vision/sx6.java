package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class sx6 implements nka {
    public final Object b;
    public final int c;
    public final int d;
    public final Class<?> e;
    public final Class<?> f;
    public final nka g;
    public final Map<Class<?>, gtn<?>> h;
    public final npd i;
    public int j;

    public sx6(Object obj, nka nkaVar, int i, int i2, Map<Class<?>, gtn<?>> map, Class<?> cls, Class<?> cls2, npd npdVar) {
        this.b = pse.d(obj);
        this.g = (nka) pse.e(nkaVar, "Signature must not be null");
        this.c = i;
        this.d = i2;
        this.h = (Map) pse.d(map);
        this.e = (Class) pse.e(cls, "Resource class must not be null");
        this.f = (Class) pse.e(cls2, "Transcode class must not be null");
        this.i = (npd) pse.d(npdVar);
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof sx6) {
            sx6 sx6Var = (sx6) obj;
            if (this.b.equals(sx6Var.b) && this.g.equals(sx6Var.g) && this.d == sx6Var.d && this.c == sx6Var.c && this.h.equals(sx6Var.h) && this.e.equals(sx6Var.e) && this.f.equals(sx6Var.f) && this.i.equals(sx6Var.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.g.hashCode()) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.h.hashCode();
            this.j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.e.hashCode();
            this.j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f.hashCode();
            this.j = iHashCode5;
            this.j = (iHashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + AbstractJsonLexerKt.END_OBJ;
    }
}
