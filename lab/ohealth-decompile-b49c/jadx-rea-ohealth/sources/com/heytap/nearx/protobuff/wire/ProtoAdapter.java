package com.heytap.nearx.protobuff.wire;

import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.mse;
import com.oplus.aiunit.vision.w1f;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.y22;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes8.dex */
public abstract class ProtoAdapter<E> {
    public static final ProtoAdapter<Boolean> d;
    public static final ProtoAdapter<Integer> e;
    public static final ProtoAdapter<Integer> f;
    public static final ProtoAdapter<Integer> g;
    public static final ProtoAdapter<Integer> h;
    public static final ProtoAdapter<Integer> i;
    public static final ProtoAdapter<Long> j;
    public static final ProtoAdapter<Long> k;
    public static final ProtoAdapter<Long> l;
    public static final ProtoAdapter<Long> m;
    public static final ProtoAdapter<Long> n;
    public static final ProtoAdapter<Float> o;
    public static final ProtoAdapter<Double> p;
    public static final ProtoAdapter<String> q;
    public static final ProtoAdapter<ByteString> r;
    public final FieldEncoding a;
    public final Class<?> b;
    public ProtoAdapter<List<E>> c;

    public static final class EnumConstantNotFoundException extends IllegalArgumentException {
        public final int value;

        public EnumConstantNotFoundException(int i, Class<?> cls) {
            super("Unknown enum tag " + i + " for " + cls.getCanonicalName());
            this.value = i;
        }
    }

    public static class a extends ProtoAdapter<Float> {
        public a(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Float d(w1f w1fVar) throws IOException {
            return Float.valueOf(Float.intBitsToFloat(w1fVar.h()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Float f) throws IOException {
            aVar.l(Float.floatToIntBits(f.floatValue()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Float f) {
            return 4;
        }
    }

    public static class b extends ProtoAdapter<Double> {
        public b(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Double d(w1f w1fVar) throws IOException {
            return Double.valueOf(Double.longBitsToDouble(w1fVar.i()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Double d) throws IOException {
            aVar.m(Double.doubleToLongBits(d.doubleValue()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Double d) {
            return 8;
        }
    }

    public static class c extends ProtoAdapter<String> {
        public c(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public String d(w1f w1fVar) throws IOException {
            return w1fVar.j();
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, String str) throws IOException {
            aVar.o(str);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(String str) {
            return com.heytap.nearx.protobuff.wire.a.h(str);
        }
    }

    public static class d extends ProtoAdapter<ByteString> {
        public d(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public ByteString d(w1f w1fVar) throws IOException {
            return w1fVar.g();
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, ByteString byteString) throws IOException {
            aVar.k(byteString);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(ByteString byteString) {
            return byteString.size();
        }
    }

    public class e extends ProtoAdapter<List<E>> {
        public e(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public List<E> d(w1f w1fVar) throws IOException {
            return Collections.singletonList(ProtoAdapter.this.d(w1fVar));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, List<E> list) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public void j(com.heytap.nearx.protobuff.wire.a aVar, int i, List<E> list) throws IOException {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ProtoAdapter.this.j(aVar, i, list.get(i2));
            }
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public int k(List<E> list) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(int i, List<E> list) {
            int size = list.size();
            int iL = 0;
            for (int i2 = 0; i2 < size; i2++) {
                iL += ProtoAdapter.this.l(i, list.get(i2));
            }
            return iL;
        }
    }

    public static class f extends ProtoAdapter<Boolean> {
        public f(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Boolean d(w1f w1fVar) throws IOException {
            int iK = w1fVar.k();
            if (iK == 0) {
                return Boolean.FALSE;
            }
            if (iK == 1) {
                return Boolean.TRUE;
            }
            throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(iK)));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Boolean bool) throws IOException {
            aVar.q(bool.booleanValue() ? 1 : 0);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Boolean bool) {
            return 1;
        }
    }

    public static class g extends ProtoAdapter<Integer> {
        public g(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer d(w1f w1fVar) throws IOException {
            return Integer.valueOf(w1fVar.k());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Integer num) throws IOException {
            aVar.n(num.intValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Integer num) {
            return com.heytap.nearx.protobuff.wire.a.e(num.intValue());
        }
    }

    public static class h extends ProtoAdapter<Integer> {
        public h(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer d(w1f w1fVar) throws IOException {
            return Integer.valueOf(w1fVar.k());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Integer num) throws IOException {
            aVar.q(num.intValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Integer num) {
            return com.heytap.nearx.protobuff.wire.a.i(num.intValue());
        }
    }

    public static class i extends ProtoAdapter<Integer> {
        public i(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer d(w1f w1fVar) throws IOException {
            return Integer.valueOf(com.heytap.nearx.protobuff.wire.a.a(w1fVar.k()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Integer num) throws IOException {
            aVar.q(com.heytap.nearx.protobuff.wire.a.c(num.intValue()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Integer num) {
            return com.heytap.nearx.protobuff.wire.a.i(com.heytap.nearx.protobuff.wire.a.c(num.intValue()));
        }
    }

    public static class j extends ProtoAdapter<Integer> {
        public j(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer d(w1f w1fVar) throws IOException {
            return Integer.valueOf(w1fVar.h());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Integer num) throws IOException {
            aVar.l(num.intValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Integer num) {
            return 4;
        }
    }

    public static class k extends ProtoAdapter<Long> {
        public k(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Long d(w1f w1fVar) throws IOException {
            return Long.valueOf(w1fVar.l());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Long l) throws IOException {
            aVar.r(l.longValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Long l) {
            return com.heytap.nearx.protobuff.wire.a.j(l.longValue());
        }
    }

    public static class l extends ProtoAdapter<Long> {
        public l(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Long d(w1f w1fVar) throws IOException {
            return Long.valueOf(w1fVar.l());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Long l) throws IOException {
            aVar.r(l.longValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Long l) {
            return com.heytap.nearx.protobuff.wire.a.j(l.longValue());
        }
    }

    public static class m extends ProtoAdapter<Long> {
        public m(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Long d(w1f w1fVar) throws IOException {
            return Long.valueOf(com.heytap.nearx.protobuff.wire.a.b(w1fVar.l()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Long l) throws IOException {
            aVar.r(com.heytap.nearx.protobuff.wire.a.d(l.longValue()));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Long l) {
            return com.heytap.nearx.protobuff.wire.a.j(com.heytap.nearx.protobuff.wire.a.d(l.longValue()));
        }
    }

    public static class n extends ProtoAdapter<Long> {
        public n(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Long d(w1f w1fVar) throws IOException {
            return Long.valueOf(w1fVar.i());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Long l) throws IOException {
            aVar.m(l.longValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Long l) {
            return 8;
        }
    }

    public static final class o<K, V> extends ProtoAdapter<Map.Entry<K, V>> {
        public final ProtoAdapter<K> s;
        public final ProtoAdapter<V> t;

        public o(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.s = protoAdapter;
            this.t = protoAdapter2;
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> d(w1f w1fVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Map.Entry<K, V> entry) throws IOException {
            this.s.j(aVar, 1, entry.getKey());
            this.t.j(aVar, 2, entry.getValue());
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public int k(Map.Entry<K, V> entry) {
            return this.s.l(1, entry.getKey()) + this.t.l(2, entry.getValue());
        }
    }

    public static final class p<K, V> extends ProtoAdapter<Map<K, V>> {
        public final o<K, V> s;

        public p(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.s = new o<>(protoAdapter, protoAdapter2);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Map<K, V> d(w1f w1fVar) throws IOException {
            long jC = w1fVar.c();
            K kD = null;
            V vD = null;
            while (true) {
                int iF = w1fVar.f();
                if (iF == -1) {
                    break;
                }
                if (iF == 1) {
                    kD = this.s.s.d(w1fVar);
                } else if (iF == 2) {
                    vD = this.s.t.d(w1fVar);
                }
            }
            w1fVar.d(jC);
            if (kD == null) {
                throw new IllegalStateException("Map entry with null key");
            }
            if (vD != null) {
                return Collections.singletonMap(kD, vD);
            }
            throw new IllegalStateException("Map entry with null value");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void f(com.heytap.nearx.protobuff.wire.a aVar, Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public void j(com.heytap.nearx.protobuff.wire.a aVar, int i, Map<K, V> map) throws IOException {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                this.s.j(aVar, i, it.next());
            }
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public int k(Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(int i, Map<K, V> map) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            int iL = 0;
            while (it.hasNext()) {
                iL += this.s.l(i, it.next());
            }
            return iL;
        }
    }

    static {
        FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        d = new f(fieldEncoding, Boolean.class);
        e = new g(fieldEncoding, Integer.class);
        f = new h(fieldEncoding, Integer.class);
        g = new i(fieldEncoding, Integer.class);
        FieldEncoding fieldEncoding2 = FieldEncoding.FIXED32;
        j jVar = new j(fieldEncoding2, Integer.class);
        h = jVar;
        i = jVar;
        j = new k(fieldEncoding, Long.class);
        k = new l(fieldEncoding, Long.class);
        l = new m(fieldEncoding, Long.class);
        FieldEncoding fieldEncoding3 = FieldEncoding.FIXED64;
        n nVar = new n(fieldEncoding3, Long.class);
        m = nVar;
        n = nVar;
        o = new a(fieldEncoding2, Float.class);
        p = new b(fieldEncoding3, Double.class);
        FieldEncoding fieldEncoding4 = FieldEncoding.LENGTH_DELIMITED;
        q = new c(fieldEncoding4, String.class);
        r = new d(fieldEncoding4, ByteString.class);
    }

    public ProtoAdapter(FieldEncoding fieldEncoding, Class<?> cls) {
        this.a = fieldEncoding;
        this.b = cls;
    }

    public static <M> ProtoAdapter<M> m(Class<M> cls) {
        try {
            return (ProtoAdapter) cls.getField("ADAPTER").get(null);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            throw new IllegalArgumentException("failed to access " + cls.getName() + "#ADAPTER", e2);
        }
    }

    public static <K, V> ProtoAdapter<Map<K, V>> n(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
        return new p(protoAdapter, protoAdapter2);
    }

    public final ProtoAdapter<List<E>> a() {
        ProtoAdapter<List<E>> protoAdapter = this.c;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<List<E>> protoAdapterB = b();
        this.c = protoAdapterB;
        return protoAdapterB;
    }

    public final ProtoAdapter<List<E>> b() {
        return new e(this.a, List.class);
    }

    public final E c(y22 y22Var) throws IOException {
        mse.a(y22Var, "source == null");
        return d(new w1f(y22Var));
    }

    public abstract E d(w1f w1fVar) throws IOException;

    public final E e(byte[] bArr) throws IOException {
        mse.a(bArr, "bytes == null");
        return c(new l22().write(bArr));
    }

    public abstract void f(com.heytap.nearx.protobuff.wire.a aVar, E e2) throws IOException;

    public final void g(x22 x22Var, E e2) throws IOException {
        mse.a(e2, "value == null");
        mse.a(x22Var, "sink == null");
        f(new com.heytap.nearx.protobuff.wire.a(x22Var), e2);
    }

    public final void h(OutputStream outputStream, E e2) throws IOException {
        mse.a(e2, "value == null");
        mse.a(outputStream, "stream == null");
        x22 x22VarC = xed.c(xed.h(outputStream));
        g(x22VarC, e2);
        x22VarC.J();
    }

    public final byte[] i(E e2) {
        mse.a(e2, "value == null");
        l22 l22Var = new l22();
        try {
            g(l22Var, e2);
            return l22Var.s();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public void j(com.heytap.nearx.protobuff.wire.a aVar, int i2, E e2) throws IOException {
        aVar.p(i2, this.a);
        if (this.a == FieldEncoding.LENGTH_DELIMITED) {
            aVar.q(k(e2));
        }
        f(aVar, e2);
    }

    public abstract int k(E e2);

    public int l(int i2, E e2) {
        int iK = k(e2);
        if (this.a == FieldEncoding.LENGTH_DELIMITED) {
            iK += com.heytap.nearx.protobuff.wire.a.i(iK);
        }
        return iK + com.heytap.nearx.protobuff.wire.a.g(i2);
    }

    public String o(E e2) {
        return e2.toString();
    }
}
