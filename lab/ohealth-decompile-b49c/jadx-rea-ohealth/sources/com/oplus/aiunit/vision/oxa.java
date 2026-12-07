package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.p93;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes12.dex */
public abstract class oxa {
    public static final fr0.c<Map<String, ?>> b = fr0.c.a("internal:health-checking-config");
    public static final b.C0549b<l> c = b.C0549b.b("internal:health-check-consumer-listener");
    public static final b.C0549b<Boolean> d = b.C0549b.c("internal:disable-subchannel-reconnect", Boolean.FALSE);
    public static final fr0.c<Boolean> e = fr0.c.a("internal:has-health-check-producer-listener");
    public static final fr0.c<Boolean> f = fr0.c.a("io.grpc.IS_PETIOLE_POLICY");

    @Deprecated
    public static final k g = new a();
    public int a;

    public class a extends k {
        @Override // com.oplus.aiunit.vision.oxa.k
        public g a(h hVar) {
            return g.i();
        }

        public String toString() {
            return "EMPTY_PICKER";
        }
    }

    public static final class b {
        public final List<dz6> a;
        public final fr0 b;
        public final Object[][] c;

        public static final class a {
            public List<dz6> a;
            public fr0 b = fr0.c;
            public Object[][] c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

            public <T> a b(C0549b<T> c0549b, T t) {
                jse.t(c0549b, "key");
                jse.t(t, "value");
                int length = 0;
                while (true) {
                    Object[][] objArr = this.c;
                    if (length >= objArr.length) {
                        length = -1;
                        break;
                    }
                    if (c0549b.equals(objArr[length][0])) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.c.length + 1, 2);
                    Object[][] objArr3 = this.c;
                    System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
                    this.c = objArr2;
                    length = objArr2.length - 1;
                }
                this.c[length] = new Object[]{c0549b, t};
                return this;
            }

            public b c() {
                return new b(this.a, this.b, this.c, null);
            }

            public final a d(Object[][] objArr) {
                Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
                this.c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                return this;
            }

            public a e(List<dz6> list) {
                jse.e(!list.isEmpty(), "addrs is empty");
                this.a = Collections.unmodifiableList(new ArrayList(list));
                return this;
            }

            public a f(fr0 fr0Var) {
                this.b = (fr0) jse.t(fr0Var, "attrs");
                return this;
            }
        }

        /* renamed from: com.oplus.aiunit.vision.oxa$b$b, reason: collision with other inner class name */
        public static final class C0549b<T> {
            public final String a;
            public final T b;

            public C0549b(String str, T t) {
                this.a = str;
                this.b = t;
            }

            public static <T> C0549b<T> b(String str) {
                jse.t(str, "debugString");
                return new C0549b<>(str, null);
            }

            public static <T> C0549b<T> c(String str, T t) {
                jse.t(str, "debugString");
                return new C0549b<>(str, t);
            }

            public String toString() {
                return this.a;
            }
        }

        public /* synthetic */ b(List list, fr0 fr0Var, Object[][] objArr, a aVar) {
            this(list, fr0Var, objArr);
        }

        public static a d() {
            return new a();
        }

        public List<dz6> a() {
            return this.a;
        }

        public fr0 b() {
            return this.b;
        }

        public <T> T c(C0549b<T> c0549b) {
            jse.t(c0549b, "key");
            int i = 0;
            while (true) {
                Object[][] objArr = this.c;
                if (i >= objArr.length) {
                    return (T) c0549b.b;
                }
                if (c0549b.equals(objArr[i][0])) {
                    return (T) this.c[i][1];
                }
                i++;
            }
        }

        public a e() {
            return d().e(this.a).f(this.b).d(this.c);
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("addrs", this.a).d("attrs", this.b).d("customOptions", Arrays.deepToString(this.c)).toString();
        }

        public b(List<dz6> list, fr0 fr0Var, Object[][] objArr) {
            this.a = (List) jse.t(list, "addresses are not set");
            this.b = (fr0) jse.t(fr0Var, "attrs");
            this.c = (Object[][]) jse.t(objArr, "customOptions");
        }
    }

    public static abstract class c {
        public abstract oxa a(e eVar);
    }

    public static final class d extends k {
        public final g a;

        public d(g gVar) {
            this.a = (g) jse.t(gVar, "result");
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public g a(h hVar) {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "FixedResultPicker(" + this.a + ")";
        }
    }

    public static abstract class e {
        public j a(b bVar) {
            throw new UnsupportedOperationException();
        }

        public ChannelLogger b() {
            throw new UnsupportedOperationException();
        }

        public ScheduledExecutorService c() {
            throw new UnsupportedOperationException();
        }

        public yhm d() {
            throw new UnsupportedOperationException();
        }

        public void e() {
            throw new UnsupportedOperationException();
        }

        public abstract void f(ConnectivityState connectivityState, k kVar);
    }

    public interface f {
    }

    public static final class g {
        public static final g f = new g(null, null, Status.e, false);
        public final j a;
        public final p93.a b;
        public final Status c;
        public final boolean d;
        public final String e = null;

        public g(j jVar, p93.a aVar, Status status, boolean z) {
            this.a = jVar;
            this.b = aVar;
            this.c = (Status) jse.t(status, "status");
            this.d = z;
        }

        public static g g(Status status) {
            jse.e(!status.p(), "drop status shouldn't be OK");
            return new g(null, null, status, true);
        }

        public static g h(Status status) {
            jse.e(!status.p(), "error status shouldn't be OK");
            return new g(null, null, status, false);
        }

        public static g i() {
            return f;
        }

        public static g j(j jVar) {
            return k(jVar, null);
        }

        public static g k(j jVar, p93.a aVar) {
            return new g((j) jse.t(jVar, "subchannel"), aVar, Status.e, false);
        }

        public String a() {
            return this.e;
        }

        public Status b() {
            return this.c;
        }

        public p93.a c() {
            return this.b;
        }

        public j d() {
            return this.a;
        }

        public boolean e() {
            return (this.a == null && this.c.p()) ? false : true;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return jcd.a(this.a, gVar.a) && jcd.a(this.c, gVar.c) && jcd.a(this.b, gVar.b) && this.d == gVar.d;
        }

        public boolean f() {
            return this.d;
        }

        public int hashCode() {
            return jcd.b(this.a, this.c, this.b, Boolean.valueOf(this.d));
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("subchannel", this.a).d("streamTracerFactory", this.b).d("status", this.c).e("drop", this.d).d("authority-override", this.e).toString();
        }
    }

    public static abstract class h {
        public abstract ro2 a();

        public abstract io.grpc.g b();

        public abstract MethodDescriptor<?, ?> c();
    }

    public static final class i {
        public final List<dz6> a;
        public final fr0 b;
        public final Object c;

        public static final class a {
            public List<dz6> a;
            public fr0 b = fr0.c;
            public Object c;

            public i a() {
                return new i(this.a, this.b, this.c, null);
            }

            public a b(List<dz6> list) {
                this.a = list;
                return this;
            }

            public a c(fr0 fr0Var) {
                this.b = fr0Var;
                return this;
            }

            public a d(Object obj) {
                this.c = obj;
                return this;
            }
        }

        public /* synthetic */ i(List list, fr0 fr0Var, Object obj, a aVar) {
            this(list, fr0Var, obj);
        }

        public static a d() {
            return new a();
        }

        public List<dz6> a() {
            return this.a;
        }

        public fr0 b() {
            return this.b;
        }

        public Object c() {
            return this.c;
        }

        public a e() {
            return d().b(this.a).c(this.b).d(this.c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return jcd.a(this.a, iVar.a) && jcd.a(this.b, iVar.b) && jcd.a(this.c, iVar.c);
        }

        public int hashCode() {
            return jcd.b(this.a, this.b, this.c);
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("addresses", this.a).d("attributes", this.b).d("loadBalancingPolicyConfig", this.c).toString();
        }

        public i(List<dz6> list, fr0 fr0Var, Object obj) {
            this.a = Collections.unmodifiableList(new ArrayList((Collection) jse.t(list, "addresses")));
            this.b = (fr0) jse.t(fr0Var, "attributes");
            this.c = obj;
        }
    }

    public static abstract class j {
        /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final dz6 a() {
            boolean z;
            List<dz6> listB = b();
            if (listB != null) {
                z = listB.size() == 1;
            }
            jse.C(z, "%s does not have exactly one group", listB);
            return listB.get(0);
        }

        public List<dz6> b() {
            throw new UnsupportedOperationException();
        }

        public abstract fr0 c();

        public ChannelLogger d() {
            throw new UnsupportedOperationException();
        }

        public Object e() {
            throw new UnsupportedOperationException();
        }

        public abstract void f();

        public abstract void g();

        public void h(l lVar) {
            throw new UnsupportedOperationException("Not implemented");
        }

        public void i(List<dz6> list) {
            throw new UnsupportedOperationException();
        }
    }

    public static abstract class k {
        public abstract g a(h hVar);
    }

    public interface l {
        void a(az3 az3Var);
    }

    public Status a(i iVar) {
        if (!iVar.a().isEmpty() || b()) {
            int i2 = this.a;
            this.a = i2 + 1;
            if (i2 == 0) {
                d(iVar);
            }
            this.a = 0;
            return Status.e;
        }
        Status statusR = Status.t.r("NameResolver returned no usable address. addrs=" + iVar.a() + ", attrs=" + iVar.b());
        c(statusR);
        return statusR;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(Status status);

    public void d(i iVar) {
        int i2 = this.a;
        this.a = i2 + 1;
        if (i2 == 0) {
            a(iVar);
        }
        this.a = 0;
    }

    public void e() {
    }

    public abstract void f();
}
