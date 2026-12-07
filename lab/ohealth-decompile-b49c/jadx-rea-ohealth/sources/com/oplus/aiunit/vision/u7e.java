package com.oplus.aiunit.vision;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public abstract class u7e<T> {

    public class a extends u7e<Iterable<T>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                u7e.this.a(ixgVar, it.next());
            }
        }
    }

    public class b extends u7e<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                u7e.this.a(ixgVar, Array.get(obj, i));
            }
        }
    }

    public static final class c<T> extends u7e<T> {
        public final Method a;
        public final int b;
        public final x74<T, RequestBody> c;

        public c(Method method, int i, x74<T, RequestBody> x74Var) {
            this.a = method;
            this.b = i;
            this.c = x74Var;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) {
            if (t == null) {
                throw Utils.o(this.a, this.b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                ixgVar.l(this.c.convert(t));
            } catch (IOException e) {
                throw Utils.p(this.a, e, this.b, "Unable to convert " + t + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class d<T> extends u7e<T> {
        public final String a;
        public final x74<T, String> b;
        public final boolean c;

        public d(String str, x74<T, String> x74Var, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = x74Var;
            this.c = z;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.b.convert(t)) == null) {
                return;
            }
            ixgVar.a(this.a, strConvert, this.c);
        }
    }

    public static final class e<T> extends u7e<Map<String, T>> {
        public final Method a;
        public final int b;
        public final x74<T, String> c;
        public final boolean d;

        public e(Method method, int i, x74<T, String> x74Var, boolean z) {
            this.a = method;
            this.b = i;
            this.c = x74Var;
            this.d = z;
        }

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.o(this.a, this.b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.o(this.a, this.b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.o(this.a, this.b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.c.convert(value);
                if (strConvert == null) {
                    throw Utils.o(this.a, this.b, "Field map value '" + value + "' converted to null by " + this.c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                ixgVar.a(key, strConvert, this.d);
            }
        }
    }

    public static final class f<T> extends u7e<T> {
        public final String a;
        public final x74<T, String> b;

        public f(String str, x74<T, String> x74Var) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = x74Var;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.b.convert(t)) == null) {
                return;
            }
            ixgVar.b(this.a, strConvert);
        }
    }

    public static final class g<T> extends u7e<Map<String, T>> {
        public final Method a;
        public final int b;
        public final x74<T, String> c;

        public g(Method method, int i, x74<T, String> x74Var) {
            this.a = method;
            this.b = i;
            this.c = x74Var;
        }

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.o(this.a, this.b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.o(this.a, this.b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.o(this.a, this.b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                ixgVar.b(key, this.c.convert(value));
            }
        }
    }

    public static final class h extends u7e<Headers> {
        public final Method a;
        public final int b;

        public h(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, Headers headers) {
            if (headers == null) {
                throw Utils.o(this.a, this.b, "Headers parameter must not be null.", new Object[0]);
            }
            ixgVar.c(headers);
        }
    }

    public static final class i<T> extends u7e<T> {
        public final Method a;
        public final int b;
        public final Headers c;
        public final x74<T, RequestBody> d;

        public i(Method method, int i, Headers headers, x74<T, RequestBody> x74Var) {
            this.a = method;
            this.b = i;
            this.c = headers;
            this.d = x74Var;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) {
            if (t == null) {
                return;
            }
            try {
                ixgVar.d(this.c, this.d.convert(t));
            } catch (IOException e) {
                throw Utils.o(this.a, this.b, "Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    public static final class j<T> extends u7e<Map<String, T>> {
        public final Method a;
        public final int b;
        public final x74<T, RequestBody> c;
        public final String d;

        public j(Method method, int i, x74<T, RequestBody> x74Var, String str) {
            this.a = method;
            this.b = i;
            this.c = x74Var;
            this.d = str;
        }

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.o(this.a, this.b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.o(this.a, this.b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.o(this.a, this.b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                ixgVar.d(Headers.of("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.d), this.c.convert(value));
            }
        }
    }

    public static final class k<T> extends u7e<T> {
        public final Method a;
        public final int b;
        public final String c;
        public final x74<T, String> d;
        public final boolean e;

        public k(Method method, int i, String str, x74<T, String> x74Var, boolean z) {
            this.a = method;
            this.b = i;
            Objects.requireNonNull(str, "name == null");
            this.c = str;
            this.d = x74Var;
            this.e = z;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) throws IOException {
            if (t != null) {
                ixgVar.f(this.c, this.d.convert(t), this.e);
                return;
            }
            throw Utils.o(this.a, this.b, "Path parameter \"" + this.c + "\" value must not be null.", new Object[0]);
        }
    }

    public static final class l<T> extends u7e<T> {
        public final String a;
        public final x74<T, String> b;
        public final boolean c;

        public l(String str, x74<T, String> x74Var, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = x74Var;
            this.c = z;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.b.convert(t)) == null) {
                return;
            }
            ixgVar.g(this.a, strConvert, this.c);
        }
    }

    public static final class m<T> extends u7e<Map<String, T>> {
        public final Method a;
        public final int b;
        public final x74<T, String> c;
        public final boolean d;

        public m(Method method, int i, x74<T, String> x74Var, boolean z) {
            this.a = method;
            this.b = i;
            this.c = x74Var;
            this.d = z;
        }

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw Utils.o(this.a, this.b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.o(this.a, this.b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.o(this.a, this.b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.c.convert(value);
                if (strConvert == null) {
                    throw Utils.o(this.a, this.b, "Query map value '" + value + "' converted to null by " + this.c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                ixgVar.g(key, strConvert, this.d);
            }
        }
    }

    public static final class n<T> extends u7e<T> {
        public final x74<T, String> a;
        public final boolean b;

        public n(x74<T, String> x74Var, boolean z) {
            this.a = x74Var;
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) throws IOException {
            if (t == null) {
                return;
            }
            ixgVar.g(this.a.convert(t), null, this.b);
        }
    }

    public static final class o extends u7e<MultipartBody.Part> {
        public static final o a = new o();

        @Override // com.oplus.aiunit.vision.u7e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ixg ixgVar, MultipartBody.Part part) {
            if (part != null) {
                ixgVar.e(part);
            }
        }
    }

    public static final class p extends u7e<Object> {
        public final Method a;
        public final int b;

        public p(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, Object obj) {
            if (obj == null) {
                throw Utils.o(this.a, this.b, "@Url parameter is null.", new Object[0]);
            }
            ixgVar.m(obj);
        }
    }

    public static final class q<T> extends u7e<T> {
        public final Class<T> a;

        public q(Class<T> cls) {
            this.a = cls;
        }

        @Override // com.oplus.aiunit.vision.u7e
        public void a(ixg ixgVar, T t) {
            ixgVar.h(this.a, t);
        }
    }

    public abstract void a(ixg ixgVar, T t) throws IOException;

    public final u7e<Object> b() {
        return new b();
    }

    public final u7e<Iterable<T>> c() {
        return new a();
    }
}
