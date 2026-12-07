package io.grpc;

import com.google.common.io.BaseEncoding;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.o52;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public final class g {
    public static final Logger c = Logger.getLogger(g.class.getName());
    public static final e<byte[]> d = new a();
    public static final d<String> e = new b();
    public static final BaseEncoding f = BaseEncoding.a().f();
    public Object[] a;
    public int b;

    public class a implements e<byte[]> {
    }

    public class b implements d<String> {
        @Override // io.grpc.g.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String b(String str) {
            return str;
        }

        @Override // io.grpc.g.d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a(String str) {
            return str;
        }
    }

    public static class c<T> extends AbstractC0611g<T> {
        public final d<T> f;

        public /* synthetic */ c(String str, boolean z, d dVar, a aVar) {
            this(str, z, dVar);
        }

        @Override // io.grpc.g.AbstractC0611g
        public T g(byte[] bArr) {
            return this.f.b(new String(bArr, StandardCharsets.US_ASCII));
        }

        @Override // io.grpc.g.AbstractC0611g
        public byte[] i(T t) {
            return ((String) jse.t(this.f.a(t), "null marshaller.toAsciiString()")).getBytes(StandardCharsets.US_ASCII);
        }

        public c(String str, boolean z, d<T> dVar) {
            super(str, z, dVar, null);
            jse.n(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f = (d) jse.t(dVar, "marshaller");
        }
    }

    public interface d<T> {
        String a(T t);

        T b(String str);
    }

    public interface e<T> {
    }

    public interface f<T> {
        InputStream a(T t);

        T b(InputStream inputStream);
    }

    /* renamed from: io.grpc.g$g, reason: collision with other inner class name */
    public static abstract class AbstractC0611g<T> {
        public static final BitSet e = b();
        public final String a;
        public final String b;
        public final byte[] c;
        public final Object d;

        public /* synthetic */ AbstractC0611g(String str, boolean z, Object obj, a aVar) {
            this(str, z, obj);
        }

        public static BitSet b() {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
                bitSet.set(c);
            }
            for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
                bitSet.set(c2);
            }
            return bitSet;
        }

        public static <T> AbstractC0611g<T> d(String str, d<T> dVar) {
            return e(str, false, dVar);
        }

        public static <T> AbstractC0611g<T> e(String str, boolean z, d<T> dVar) {
            return new c(str, z, dVar, null);
        }

        public static <T> AbstractC0611g<T> f(String str, boolean z, j<T> jVar) {
            return new i(str, z, jVar, null);
        }

        public static String j(String str, boolean z) {
            jse.t(str, "name");
            jse.e(!str.isEmpty(), "token must have at least 1 tchar");
            if (str.equals("connection")) {
                g.c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!z || cCharAt != ':' || i != 0) {
                    jse.g(e.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, str);
                }
            }
            return str;
        }

        public byte[] a() {
            return this.c;
        }

        public final <M> M c(Class<M> cls) {
            if (cls.isInstance(this.d)) {
                return cls.cast(this.d);
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.b.equals(((AbstractC0611g) obj).b);
        }

        public abstract T g(byte[] bArr);

        public boolean h() {
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public abstract byte[] i(T t);

        public String toString() {
            return "Key{name='" + this.b + "'}";
        }

        public AbstractC0611g(String str, boolean z, Object obj) {
            String str2 = (String) jse.t(str, "name");
            this.a = str2;
            String strJ = j(str2.toLowerCase(Locale.ROOT), z);
            this.b = strJ;
            this.c = strJ.getBytes(StandardCharsets.US_ASCII);
            this.d = obj;
        }
    }

    public static final class h<T> {
        public final f<T> a;
        public final T b;
        public volatile byte[] c;

        public h(f<T> fVar, T t) {
            this.a = fVar;
            this.b = t;
        }

        public static <T> h<T> a(AbstractC0611g<T> abstractC0611g, T t) {
            return new h<>((f) jse.s(b(abstractC0611g)), t);
        }

        public static <T> f<T> b(AbstractC0611g<T> abstractC0611g) {
            return (f) abstractC0611g.c(f.class);
        }

        public byte[] c() {
            if (this.c == null) {
                synchronized (this) {
                    try {
                        if (this.c == null) {
                            this.c = g.q(e());
                        }
                    } finally {
                    }
                }
            }
            return this.c;
        }

        public <T2> T2 d(AbstractC0611g<T2> abstractC0611g) {
            f fVarB;
            return (!abstractC0611g.h() || (fVarB = b(abstractC0611g)) == null) ? abstractC0611g.g(c()) : (T2) fVarB.b(e());
        }

        public InputStream e() {
            return (InputStream) jse.t(this.a.a(this.b), "null marshaller.toStream()");
        }
    }

    public static final class i<T> extends AbstractC0611g<T> {
        public final j<T> f;

        public /* synthetic */ i(String str, boolean z, j jVar, a aVar) {
            this(str, z, jVar);
        }

        @Override // io.grpc.g.AbstractC0611g
        public T g(byte[] bArr) {
            return this.f.b(bArr);
        }

        @Override // io.grpc.g.AbstractC0611g
        public byte[] i(T t) {
            return (byte[]) jse.t(this.f.a(t), "null marshaller.toAsciiString()");
        }

        public i(String str, boolean z, j<T> jVar) {
            super(str, z, jVar, null);
            jse.n(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f = (j) jse.t(jVar, "marshaller");
        }
    }

    public interface j<T> {
        byte[] a(T t);

        T b(byte[] bArr);
    }

    public g(int i2, Object[] objArr) {
        this.b = i2;
        this.a = objArr;
    }

    public static byte[] q(InputStream inputStream) {
        try {
            return o52.b(inputStream);
        } catch (IOException e2) {
            throw new RuntimeException("failure reading serialized stream", e2);
        }
    }

    public final boolean c(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public final int d() {
        Object[] objArr = this.a;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    public <T> void e(AbstractC0611g<T> abstractC0611g) {
        if (i()) {
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            if (!c(abstractC0611g.a(), n(i3))) {
                m(i2, n(i3));
                s(i2, r(i3));
                i2++;
            }
        }
        Arrays.fill(this.a, i2 * 2, j(), (Object) null);
        this.b = i2;
    }

    public final void f(int i2) {
        Object[] objArr = new Object[i2];
        if (!i()) {
            System.arraycopy(this.a, 0, objArr, 0, j());
        }
        this.a = objArr;
    }

    public <T> T g(AbstractC0611g<T> abstractC0611g) {
        for (int i2 = this.b - 1; i2 >= 0; i2--) {
            if (c(abstractC0611g.a(), n(i2))) {
                return (T) w(i2, abstractC0611g);
            }
        }
        return null;
    }

    public int h() {
        return this.b;
    }

    public final boolean i() {
        return this.b == 0;
    }

    public final int j() {
        return this.b * 2;
    }

    public final void k() {
        if (j() == 0 || j() == d()) {
            f(Math.max(j() * 2, 8));
        }
    }

    public void l(g gVar) {
        if (gVar.i()) {
            return;
        }
        int iD = d() - j();
        if (i() || iD < gVar.j()) {
            f(j() + gVar.j());
        }
        System.arraycopy(gVar.a, 0, this.a, j(), gVar.j());
        this.b += gVar.b;
    }

    public final void m(int i2, byte[] bArr) {
        this.a[i2 * 2] = bArr;
    }

    public final byte[] n(int i2) {
        return (byte[]) this.a[i2 * 2];
    }

    public <T> void o(AbstractC0611g<T> abstractC0611g, T t) {
        jse.t(abstractC0611g, "key");
        jse.t(t, "value");
        k();
        m(this.b, abstractC0611g.a());
        if (abstractC0611g.h()) {
            s(this.b, h.a(abstractC0611g, t));
        } else {
            t(this.b, abstractC0611g.i(t));
        }
        this.b++;
    }

    public Object[] p() {
        Object[] objArr = new Object[j()];
        for (int i2 = 0; i2 < this.b; i2++) {
            int i3 = i2 * 2;
            objArr[i3] = n(i2);
            objArr[i3 + 1] = v(i2);
        }
        return objArr;
    }

    public final Object r(int i2) {
        return this.a[(i2 * 2) + 1];
    }

    public final void s(int i2, Object obj) {
        if (this.a instanceof byte[][]) {
            f(d());
        }
        this.a[(i2 * 2) + 1] = obj;
    }

    public final void t(int i2, byte[] bArr) {
        this.a[(i2 * 2) + 1] = bArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i2 = 0; i2 < this.b; i2++) {
            if (i2 != 0) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            byte[] bArrN = n(i2);
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArrN, charset);
            sb.append(str);
            sb.append('=');
            if (str.endsWith("-bin")) {
                sb.append(f.b(u(i2)));
            } else {
                sb.append(new String(u(i2), charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public final byte[] u(int i2) {
        Object objR = r(i2);
        return objR instanceof byte[] ? (byte[]) objR : ((h) objR).c();
    }

    public final Object v(int i2) {
        Object objR = r(i2);
        return objR instanceof byte[] ? objR : ((h) objR).e();
    }

    public final <T> T w(int i2, AbstractC0611g<T> abstractC0611g) {
        Object objR = r(i2);
        return objR instanceof byte[] ? abstractC0611g.g((byte[]) objR) : (T) ((h) objR).d(abstractC0611g);
    }

    public g() {
    }
}
