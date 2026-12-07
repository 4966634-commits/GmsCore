package io.grpc.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.cfa;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.f43;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.g93;
import com.oplus.aiunit.vision.hcd;
import com.oplus.aiunit.vision.i43;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.len;
import com.oplus.aiunit.vision.lpc;
import com.oplus.aiunit.vision.mpc;
import com.oplus.aiunit.vision.n8b;
import com.oplus.aiunit.vision.o8b;
import com.oplus.aiunit.vision.oo2;
import com.oplus.aiunit.vision.p8b;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.rq3;
import com.oplus.aiunit.vision.s85;
import com.oplus.aiunit.vision.u3f;
import com.oplus.aiunit.vision.u93;
import io.grpc.InternalChannelz;
import io.grpc.MethodDescriptor;
import io.grpc.internal.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* loaded from: classes12.dex */
public final class q extends o8b<q> {
    public static final Logger K = Logger.getLogger(q.class.getName());
    public static final long L = TimeUnit.MINUTES.toMillis(30);
    public static final long M = TimeUnit.SECONDS.toMillis(1);
    public static final hcd<? extends Executor> N = c0.c(GrpcUtil.u);
    public static final s85 O = s85.c();
    public static final rq3 P = rq3.a();
    public static final Pattern Q = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
    public static final Method R;
    public u3f A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public List<Object> H;
    public final c I;
    public final b J;
    public hcd<? extends Executor> a;
    public hcd<? extends Executor> b;
    public final List<g93> c;
    public mpc d;
    public final List<u93> e;
    public final String f;
    public final i43 g;
    public final oo2 h;
    public IdentityHashMap<kpc.b.C0540b<?>, Object> i;
    public final SocketAddress j;
    public String k;
    public String l;
    public String m;
    public boolean n;
    public s85 o;
    public rq3 p;
    public long q;
    public int r;
    public int s;
    public long t;
    public long u;
    public boolean v;
    public InternalChannelz w;
    public int x;
    public Map<String, ?> y;
    public boolean z;

    public interface b {
        int a();
    }

    public interface c {
        io.grpc.internal.f a();
    }

    public static class d extends lpc {
        public final SocketAddress a;
        public final String b;
        public final Collection<Class<? extends SocketAddress>> c;

        public class a extends kpc {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.kpc
            public String getServiceAuthority() {
                return d.this.b;
            }

            @Override // com.oplus.aiunit.vision.kpc
            public void shutdown() {
            }

            @Override // com.oplus.aiunit.vision.kpc
            public void start(kpc.e eVar) {
                eVar.d(kpc.g.d().c(i7l.b(Collections.singletonList(new dz6(d.this.a)))).d(fr0.c).a());
            }
        }

        public d(SocketAddress socketAddress, String str) {
            this.a = socketAddress;
            this.b = str;
            this.c = Collections.singleton(socketAddress.getClass());
        }

        @Override // com.oplus.aiunit.vision.kpc.d
        public String getDefaultScheme() {
            return "directaddress";
        }

        @Override // com.oplus.aiunit.vision.lpc
        public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.lpc
        public boolean isAvailable() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.kpc.d
        public kpc newNameResolver(URI uri, kpc.b bVar) {
            return new a();
        }

        @Override // com.oplus.aiunit.vision.lpc
        public int priority() {
            return 5;
        }
    }

    public static final class e implements g93 {
        @Override // com.oplus.aiunit.vision.g93
        public <ReqT, RespT> io.grpc.a<ReqT, RespT> a(MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var, f43 f43Var) {
            throw new AssertionError("Should have been replaced with real instance");
        }
    }

    public static final class f implements b {
        public f() {
        }

        @Override // io.grpc.internal.q.b
        public int a() {
            return 443;
        }
    }

    public static class g {
        public final URI a;
        public final lpc b;

        public g(URI uri, lpc lpcVar) {
            this.a = (URI) jse.t(uri, "targetUri");
            this.b = (lpc) jse.t(lpcVar, "provider");
        }
    }

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e2) {
            K.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
            R = declaredMethod;
        } catch (NoSuchMethodException e3) {
            K.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            declaredMethod = null;
            R = declaredMethod;
        }
        R = declaredMethod;
    }

    public q(String str, c cVar, b bVar) {
        this(str, null, null, cVar, bVar);
    }

    public static g f(String str, mpc mpcVar, Collection<Class<? extends SocketAddress>> collection) {
        URI uri;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e2) {
            sb.append(e2.getMessage());
            uri = null;
        }
        lpc lpcVarE = uri != null ? mpcVar.e(uri.getScheme()) : null;
        String str2 = "";
        if (lpcVarE == null && !Q.matcher(str).matches()) {
            try {
                uri = new URI(mpcVar.c(), "", "/" + str, null);
                lpcVarE = mpcVar.e(uri.getScheme());
            } catch (URISyntaxException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        if (lpcVarE != null) {
            if (collection == null || collection.containsAll(lpcVarE.getProducedSocketAddressTypes())) {
                return new g(uri, lpcVarE);
            }
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
        }
        if (sb.length() > 0) {
            str2 = " (" + ((Object) sb) + ")";
        }
        throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, str2));
    }

    public static String i(SocketAddress socketAddress) {
        try {
            return new URI("directaddress", "", "/" + socketAddress, null).toString();
        } catch (URISyntaxException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.oplus.aiunit.vision.o8b
    public n8b a() {
        io.grpc.internal.f fVarA = this.I.a();
        g gVarF = f(this.f, this.d, fVarA.H());
        return new p8b(new ManagedChannelImpl(this, fVarA, gVarF.a, gVarF.b, new j.a(), c0.c(GrpcUtil.u), GrpcUtil.w, e(gVarF.a.toString()), len.a));
    }

    public void c(kpc.b.a aVar) {
        IdentityHashMap<kpc.b.C0540b<?>, Object> identityHashMap = this.i;
        if (identityHashMap != null) {
            for (Map.Entry<kpc.b.C0540b<?>, Object> entry : identityHashMap.entrySet()) {
                aVar.l(entry.getKey(), entry.getValue());
            }
        }
    }

    public int d() {
        return this.J.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<g93> e(String str) {
        g93 g93Var;
        ArrayList arrayList = new ArrayList(this.c);
        int i = 0;
        while (true) {
            g93 g93Var2 = null;
            if (i >= arrayList.size()) {
                if (!cfa.b()) {
                    if (this.B) {
                        Method method = R;
                        if (method != null) {
                            try {
                                g93Var = (g93) method.invoke(null, Boolean.valueOf(this.C), Boolean.valueOf(this.D), Boolean.valueOf(this.E), Boolean.valueOf(this.F));
                            } catch (IllegalAccessException e2) {
                                K.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
                            } catch (InvocationTargetException e3) {
                                K.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
                            }
                            if (g93Var != null) {
                                arrayList.add(0, g93Var);
                            }
                        } else {
                            g93Var = null;
                            if (g93Var != null) {
                            }
                        }
                    }
                    if (this.G) {
                        try {
                            g93Var2 = (g93) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                        } catch (ClassNotFoundException e4) {
                            K.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
                        } catch (IllegalAccessException e5) {
                            K.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
                        } catch (NoSuchMethodException e6) {
                            K.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
                        } catch (InvocationTargetException e7) {
                            K.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
                        }
                        if (g93Var2 != null) {
                            arrayList.add(0, g93Var2);
                        }
                    }
                }
                return arrayList;
            }
            if (arrayList.get(i) instanceof e) {
                ((e) arrayList.get(i)).getClass();
                throw null;
            }
            i++;
        }
    }

    public hcd<? extends Executor> g() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.o8b
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public q b(long j, TimeUnit timeUnit) {
        jse.j(j > 0, "idle timeout is %s, but must be positive", j);
        if (timeUnit.toDays(j) >= 30) {
            this.q = -1L;
            return this;
        }
        this.q = Math.max(timeUnit.toMillis(j), M);
        return this;
    }

    public q(String str, i43 i43Var, oo2 oo2Var, c cVar, b bVar) {
        hcd<? extends Executor> hcdVar = N;
        this.a = hcdVar;
        this.b = hcdVar;
        this.c = new ArrayList();
        this.d = mpc.b();
        this.e = new ArrayList();
        this.m = "pick_first";
        this.o = O;
        this.p = P;
        this.q = L;
        this.r = 5;
        this.s = 5;
        this.t = 16777216L;
        this.u = 1048576L;
        this.v = true;
        this.w = InternalChannelz.f();
        this.z = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.E = false;
        this.F = true;
        this.G = true;
        this.H = new ArrayList();
        this.f = (String) jse.t(str, TypedValues.AttributesType.S_TARGET);
        this.g = i43Var;
        this.h = oo2Var;
        this.I = (c) jse.t(cVar, "clientTransportFactoryBuilder");
        this.j = null;
        if (bVar != null) {
            this.J = bVar;
        } else {
            this.J = new f();
        }
        cfa.a(this);
    }

    public q(SocketAddress socketAddress, String str, c cVar, b bVar) {
        this(socketAddress, str, null, null, cVar, bVar);
    }

    public q(SocketAddress socketAddress, String str, i43 i43Var, oo2 oo2Var, c cVar, b bVar) {
        hcd<? extends Executor> hcdVar = N;
        this.a = hcdVar;
        this.b = hcdVar;
        this.c = new ArrayList();
        this.d = mpc.b();
        this.e = new ArrayList();
        this.m = "pick_first";
        this.o = O;
        this.p = P;
        this.q = L;
        this.r = 5;
        this.s = 5;
        this.t = 16777216L;
        this.u = 1048576L;
        this.v = true;
        this.w = InternalChannelz.f();
        this.z = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.E = false;
        this.F = true;
        this.G = true;
        this.H = new ArrayList();
        this.f = i(socketAddress);
        this.g = i43Var;
        this.h = oo2Var;
        this.I = (c) jse.t(cVar, "clientTransportFactoryBuilder");
        this.j = socketAddress;
        mpc mpcVar = new mpc();
        mpcVar.h(new d(socketAddress, str));
        this.d = mpcVar;
        if (bVar != null) {
            this.J = bVar;
        } else {
            this.J = new f();
        }
        cfa.a(this);
    }
}
