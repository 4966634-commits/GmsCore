package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.be7;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes9.dex */
public class uoh {
    public final g6b<nka, String> a = new g6b<>(1000);
    public final Pools.Pool<b> b = be7.d(10, new a());

    public class a implements be7.d<b> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.be7.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements be7.f {
        public final MessageDigest i;
        public final x5l j = x5l.a();

        public b(MessageDigest messageDigest) {
            this.i = messageDigest;
        }

        @Override // com.oplus.aiunit.vision.be7.f
        @NonNull
        public x5l f() {
            return this.j;
        }
    }

    public final String a(nka nkaVar) {
        b bVar = (b) pse.d(this.b.acquire());
        try {
            nkaVar.a(bVar.i);
            return e9o.y(bVar.i.digest());
        } finally {
            this.b.release(bVar);
        }
    }

    public String b(nka nkaVar) {
        String strG;
        synchronized (this.a) {
            strG = this.a.g(nkaVar);
        }
        if (strG == null) {
            strG = a(nkaVar);
        }
        synchronized (this.a) {
            this.a.k(nkaVar, strG);
        }
        return strG;
    }
}
