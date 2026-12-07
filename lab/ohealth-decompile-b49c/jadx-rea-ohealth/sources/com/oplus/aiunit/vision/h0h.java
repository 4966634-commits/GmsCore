package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class h0h implements nka {
    public static final g6b<Class<?>, byte[]> j = new g6b<>(50);
    public final en0 b;
    public final nka c;
    public final nka d;
    public final int e;
    public final int f;
    public final Class<?> g;
    public final npd h;
    public final gtn<?> i;

    public h0h(en0 en0Var, nka nkaVar, nka nkaVar2, int i, int i2, gtn<?> gtnVar, Class<?> cls, npd npdVar) {
        this.b = en0Var;
        this.c = nkaVar;
        this.d = nkaVar2;
        this.e = i;
        this.f = i2;
        this.i = gtnVar;
        this.g = cls;
        this.h = npdVar;
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.a(messageDigest);
        this.c.a(messageDigest);
        messageDigest.update(bArr);
        gtn<?> gtnVar = this.i;
        if (gtnVar != null) {
            gtnVar.a(messageDigest);
        }
        this.h.a(messageDigest);
        messageDigest.update(c());
        this.b.e(bArr);
    }

    public final byte[] c() {
        g6b<Class<?>, byte[]> g6bVar = j;
        byte[] bArrG = g6bVar.g(this.g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.g.getName().getBytes(nka.a);
        g6bVar.k(this.g, bytes);
        return bytes;
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof h0h) {
            h0h h0hVar = (h0h) obj;
            if (this.f == h0hVar.f && this.e == h0hVar.e && e9o.e(this.i, h0hVar.i) && this.g.equals(h0hVar.g) && this.c.equals(h0hVar.c) && this.d.equals(h0hVar.d) && this.h.equals(h0hVar.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        int iHashCode = (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        gtn<?> gtnVar = this.i;
        if (gtnVar != null) {
            iHashCode = (iHashCode * 31) + gtnVar.hashCode();
        }
        return (((iHashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}
