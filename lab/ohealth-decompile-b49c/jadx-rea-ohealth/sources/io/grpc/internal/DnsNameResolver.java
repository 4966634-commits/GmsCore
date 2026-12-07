package io.grpc.internal;

import androidx.core.app.NotificationCompat;
import com.google.common.base.VerifyException;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.fcn;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.hcd;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.mfl;
import com.oplus.aiunit.vision.obo;
import com.oplus.aiunit.vision.sia;
import com.oplus.aiunit.vision.u3f;
import com.oplus.aiunit.vision.via;
import com.oplus.aiunit.vision.vv7;
import com.oplus.aiunit.vision.yhm;
import io.grpc.ProxiedSocketAddress;
import io.grpc.Status;
import io.grpc.internal.DnsNameResolver;
import io.grpc.internal.b0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public class DnsNameResolver extends kpc {
    public static String A;
    public static final Logger r = Logger.getLogger(DnsNameResolver.class.getName());
    public static final Set<String> s = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
    public static final String t;
    public static final String u;
    public static final String v;
    public static boolean w;
    public static boolean x;
    public static boolean y;
    public static final f z;
    public final u3f a;
    public final Random b = new Random();
    public volatile b c = JdkAddressResolver.INSTANCE;
    public final AtomicReference<e> d = new AtomicReference<>();
    public final String e;
    public final String f;
    public final int g;
    public final hcd<Executor> h;
    public final long i;
    public final yhm j;
    public final kpc.h k;
    public final mfl l;
    public boolean m;
    public boolean n;
    public Executor o;
    public boolean p;
    public kpc.e q;

    public enum JdkAddressResolver implements b {
        INSTANCE;

        @Override // io.grpc.internal.DnsNameResolver.b
        public List<InetAddress> resolveAddress(String str) throws UnknownHostException {
            return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        }
    }

    public interface b {
        List<InetAddress> resolveAddress(String str) throws Exception;
    }

    public static final class c {
        public Status a;
        public List<dz6> b;
        public kpc.c c;
        public fr0 d;

        public c() {
        }
    }

    public final class d implements Runnable {
        public final kpc.e i;

        public class a implements Runnable {
            public final /* synthetic */ boolean i;

            public a(boolean z) {
                this.i = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.i) {
                    DnsNameResolver dnsNameResolver = DnsNameResolver.this;
                    dnsNameResolver.m = true;
                    if (dnsNameResolver.i > 0) {
                        DnsNameResolver.this.l.g().h();
                    }
                }
                DnsNameResolver.this.p = false;
            }
        }

        public d(kpc.e eVar) {
            this.i = (kpc.e) jse.t(eVar, "savedListener");
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            yhm yhmVar;
            a aVar;
            Logger logger = DnsNameResolver.r;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                DnsNameResolver.r.finer("Attempting DNS resolution of " + DnsNameResolver.this.f);
            }
            final c cVarJ = null;
            try {
                try {
                    dz6 dz6VarI = DnsNameResolver.this.i();
                    final kpc.g.a aVarD = kpc.g.d();
                    if (dz6VarI != null) {
                        if (DnsNameResolver.r.isLoggable(level)) {
                            DnsNameResolver.r.finer("Using proxy address " + dz6VarI);
                        }
                        aVarD.c(i7l.b(Collections.singletonList(dz6VarI)));
                    } else {
                        cVarJ = DnsNameResolver.this.j(false);
                        if (cVarJ.a != null) {
                            DnsNameResolver.this.j.execute(new Runnable() { // from class: com.oplus.aiunit.vision.mg6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.i.i.d(kpc.g.d().c(i7l.a(cVarJ.a)).a());
                                }
                            });
                            z = cVarJ != null && cVarJ.a == null;
                            yhmVar = DnsNameResolver.this.j;
                            aVar = new a(z);
                            yhmVar.execute(aVar);
                        }
                        if (cVarJ.b != null) {
                            aVarD.c(i7l.b(cVarJ.b));
                        }
                        if (cVarJ.c != null) {
                            aVarD.e(cVarJ.c);
                        }
                        fr0 fr0Var = cVarJ.d;
                        if (fr0Var != null) {
                            aVarD.d(fr0Var);
                        }
                    }
                    DnsNameResolver.this.j.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ng6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.i.d(aVarD.a());
                        }
                    });
                    z = cVarJ != null && cVarJ.a == null;
                    yhmVar = DnsNameResolver.this.j;
                    aVar = new a(z);
                    yhmVar.execute(aVar);
                } catch (IOException e) {
                    DnsNameResolver.this.j.execute(new Runnable() { // from class: com.oplus.aiunit.vision.og6
                        @Override // java.lang.Runnable
                        public final void run() {
                            DnsNameResolver.d dVar = this.i;
                            dVar.i.d(kpc.g.d().c(i7l.a(Status.t.r("Unable to resolve host " + DnsNameResolver.this.f).q(e))).a());
                        }
                    });
                    DnsNameResolver.this.j.execute(new a(0 != 0 && null.a == null));
                }
            } catch (Throwable th) {
                DnsNameResolver.this.j.execute(new a(0 != 0 && null.a == null));
                throw th;
            }
        }
    }

    public interface e {
        List<String> a(String str) throws Exception;
    }

    public interface f {
        e a();

        Throwable b();
    }

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        t = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        u = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        v = property3;
        w = Boolean.parseBoolean(property);
        x = Boolean.parseBoolean(property2);
        y = Boolean.parseBoolean(property3);
        z = q(DnsNameResolver.class.getClassLoader());
    }

    public DnsNameResolver(String str, String str2, kpc.b bVar, b0.d<Executor> dVar, mfl mflVar, boolean z2) {
        jse.t(bVar, "args");
        URI uriCreate = URI.create("//" + ((String) jse.t(str2, "name")));
        jse.m(uriCreate.getHost() != null, "Invalid DNS name: %s", str2);
        this.e = (String) jse.u(uriCreate.getAuthority(), "nameUri (%s) doesn't have an authority", uriCreate);
        this.f = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.g = bVar.a();
        } else {
            this.g = uriCreate.getPort();
        }
        this.a = (u3f) jse.t(bVar.c(), "proxyDetector");
        Executor executorB = bVar.b();
        if (executorB != null) {
            this.h = new vv7(executorB);
        } else {
            this.h = c0.c(dVar);
        }
        this.i = n(z2);
        this.l = (mfl) jse.t(mflVar, NotificationCompat.CATEGORY_STOPWATCH);
        this.j = (yhm) jse.t(bVar.f(), "syncContext");
        this.k = (kpc.h) jse.t(bVar.e(), "serviceConfigParser");
    }

    public static final List<String> k(Map<String, ?> map) {
        return via.g(map, "clientLanguage");
    }

    public static final List<String> l(Map<String, ?> map) {
        return via.g(map, "clientHostname");
    }

    public static String m() {
        if (A == null) {
            try {
                A = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e2) {
                throw new RuntimeException(e2);
            }
        }
        return A;
    }

    public static long n(boolean z2) throws NumberFormatException {
        if (z2) {
            return 0L;
        }
        String property = System.getProperty("networkaddress.cache.ttl");
        long j = 30;
        if (property != null) {
            try {
                j = Long.parseLong(property);
            } catch (NumberFormatException unused) {
                r.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
            }
        }
        return j > 0 ? TimeUnit.SECONDS.toNanos(j) : j;
    }

    public static final Double o(Map<String, ?> map) {
        return via.h(map, "percentage");
    }

    public static f q(ClassLoader classLoader) {
        try {
            try {
                try {
                    f fVar = (f) Class.forName("io.grpc.internal.p", true, classLoader).asSubclass(f.class).getConstructor(null).newInstance(null);
                    if (fVar.b() == null) {
                        return fVar;
                    }
                    r.log(Level.FINE, "JndiResourceResolverFactory not available, skipping.", fVar.b());
                    return null;
                } catch (Exception e2) {
                    r.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e2);
                    return null;
                }
            } catch (Exception e3) {
                r.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e3);
                return null;
            }
        } catch (ClassCastException e4) {
            r.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e4);
            return null;
        } catch (ClassNotFoundException e5) {
            r.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e5);
            return null;
        }
    }

    public static Map<String, ?> r(Map<String, ?> map, Random random, String str) {
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            obo.a(s.contains(entry.getKey()), "Bad key: %s", entry);
        }
        List<String> listK = k(map);
        if (listK != null && !listK.isEmpty()) {
            Iterator<String> it = listK.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase(it.next())) {
                }
            }
            return null;
        }
        Double dO = o(map);
        if (dO != null) {
            int iIntValue = dO.intValue();
            obo.a(iIntValue >= 0 && iIntValue <= 100, "Bad percentage: %s", dO);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List<String> listL = l(map);
        if (listL != null && !listL.isEmpty()) {
            Iterator<String> it2 = listL.iterator();
            while (it2.hasNext()) {
                if (it2.next().equals(str)) {
                }
            }
            return null;
        }
        Map<String, ?> mapJ = via.j(map, "serviceConfig");
        if (mapJ != null) {
            return mapJ;
        }
        throw new VerifyException(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
    }

    public static kpc.c s(List<String> list, Random random, String str) {
        try {
            Iterator<Map<String, ?>> it = t(list).iterator();
            Map<String, ?> mapR = null;
            while (it.hasNext()) {
                try {
                    mapR = r(it.next(), random, str);
                    if (mapR != null) {
                        break;
                    }
                } catch (RuntimeException e2) {
                    return kpc.c.b(Status.g.r("failed to pick service config choice").q(e2));
                }
            }
            if (mapR == null) {
                return null;
            }
            return kpc.c.a(mapR);
        } catch (IOException | RuntimeException e3) {
            return kpc.c.b(Status.g.r("failed to parse TXT records").q(e3));
        }
    }

    public static List<Map<String, ?>> t(List<String> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith("grpc_config=")) {
                Object objA = sia.a(str.substring(12));
                if (!(objA instanceof List)) {
                    throw new ClassCastException("wrong type " + objA);
                }
                arrayList.addAll(via.a((List) objA));
            } else {
                r.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    public static boolean x(boolean z2, boolean z3, String str) {
        if (!z2) {
            return false;
        }
        if ("localhost".equalsIgnoreCase(str)) {
            return z3;
        }
        if (str.contains(":")) {
            return false;
        }
        boolean z4 = true;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '.') {
                z4 &= cCharAt >= '0' && cCharAt <= '9';
            }
        }
        return true ^ z4;
    }

    @Override // com.oplus.aiunit.vision.kpc
    public String getServiceAuthority() {
        return this.e;
    }

    public final boolean h() {
        if (!this.m) {
            return true;
        }
        long j = this.i;
        if (j != 0) {
            return j > 0 && this.l.e(TimeUnit.NANOSECONDS) > this.i;
        }
        return true;
    }

    public final dz6 i() throws IOException {
        ProxiedSocketAddress proxiedSocketAddressA = this.a.a(InetSocketAddress.createUnresolved(this.f, this.g));
        if (proxiedSocketAddressA != null) {
            return new dz6(proxiedSocketAddressA);
        }
        return null;
    }

    public c j(boolean z2) {
        c cVar = new c();
        try {
            cVar.b = v();
        } catch (Exception e2) {
            if (!z2) {
                cVar.a = Status.t.r("Unable to resolve host " + this.f).q(e2);
                return cVar;
            }
        }
        if (y) {
            cVar.c = w();
        }
        return cVar;
    }

    public e p() {
        f fVar;
        if (!x(w, x, this.f)) {
            return null;
        }
        e eVar = this.d.get();
        return (eVar != null || (fVar = z) == null) ? eVar : fVar.a();
    }

    @Override // com.oplus.aiunit.vision.kpc
    public void refresh() {
        jse.z(this.q != null, "not started");
        u();
    }

    @Override // com.oplus.aiunit.vision.kpc
    public void shutdown() {
        if (this.n) {
            return;
        }
        this.n = true;
        Executor executor = this.o;
        if (executor != null) {
            this.o = this.h.b(executor);
        }
    }

    @Override // com.oplus.aiunit.vision.kpc
    public void start(kpc.e eVar) {
        jse.z(this.q == null, "already started");
        this.o = this.h.a();
        this.q = (kpc.e) jse.t(eVar, "listener");
        u();
    }

    public final void u() {
        if (this.p || this.n || !h()) {
            return;
        }
        this.p = true;
        this.o.execute(new d(this.q));
    }

    public final List<dz6> v() {
        Exception exc = null;
        try {
            try {
                List<InetAddress> listResolveAddress = this.c.resolveAddress(this.f);
                ArrayList arrayList = new ArrayList(listResolveAddress.size());
                Iterator<InetAddress> it = listResolveAddress.iterator();
                while (it.hasNext()) {
                    arrayList.add(new dz6(new InetSocketAddress(it.next(), this.g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e2) {
                exc = e2;
                fcn.f(exc);
                throw new RuntimeException(exc);
            }
        } catch (Throwable th) {
            if (exc != null) {
                r.log(Level.FINE, "Address resolution failure", (Throwable) exc);
            }
            throw th;
        }
    }

    public final kpc.c w() {
        List<String> listA = Collections.EMPTY_LIST;
        e eVarP = p();
        if (eVarP != null) {
            try {
                listA = eVarP.a("_grpc_config." + this.f);
            } catch (Exception e2) {
                r.log(Level.FINE, "ServiceConfig resolution failure", (Throwable) e2);
            }
        }
        if (listA.isEmpty()) {
            r.log(Level.FINE, "No TXT records found for {0}", new Object[]{this.f});
            return null;
        }
        kpc.c cVarS = s(listA, this.b, m());
        if (cVarS == null) {
            return null;
        }
        if (cVarS.d() != null) {
            return kpc.c.b(cVarS.d());
        }
        return this.k.a((Map) cVarS.c());
    }
}
