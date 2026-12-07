package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableMap;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.n4i;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class mpc {
    public static final Logger e = Logger.getLogger(mpc.class.getName());
    public static mpc f;
    public final kpc.d a = new b();
    public String b = "unknown";
    public final LinkedHashSet<lpc> c = new LinkedHashSet<>();
    public ImmutableMap<String, lpc> d = ImmutableMap.of();

    public final class b extends kpc.d {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.kpc.d
        public String getDefaultScheme() {
            return mpc.this.c();
        }

        @Override // com.oplus.aiunit.vision.kpc.d
        public kpc newNameResolver(URI uri, kpc.b bVar) {
            lpc lpcVarE = mpc.this.e(uri.getScheme());
            if (lpcVarE == null) {
                return null;
            }
            return lpcVarE.newNameResolver(uri, bVar);
        }
    }

    public static final class c implements n4i.b<lpc> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.n4i.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(lpc lpcVar) {
            return lpcVar.priority();
        }

        @Override // com.oplus.aiunit.vision.n4i.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(lpc lpcVar) {
            return lpcVar.isAvailable();
        }
    }

    public static synchronized mpc b() {
        try {
            if (f == null) {
                List<lpc> listE = n4i.e(lpc.class, d(), lpc.class.getClassLoader(), new c());
                if (listE.isEmpty()) {
                    e.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                f = new mpc();
                for (lpc lpcVar : listE) {
                    e.fine("Service loader found " + lpcVar);
                    f.a(lpcVar);
                }
                f.g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public static List<Class<?>> d() {
        ArrayList arrayList = new ArrayList();
        try {
            boolean z = io.grpc.internal.i.a;
            arrayList.add(io.grpc.internal.i.class);
        } catch (ClassNotFoundException e2) {
            e.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e2);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized void a(lpc lpcVar) {
        jse.e(lpcVar.isAvailable(), "isAvailable() returned false");
        this.c.add(lpcVar);
    }

    public synchronized String c() {
        return this.b;
    }

    public lpc e(String str) {
        if (str == null) {
            return null;
        }
        return f().get(str.toLowerCase(Locale.US));
    }

    public synchronized Map<String, lpc> f() {
        return this.d;
    }

    public final synchronized void g() {
        try {
            HashMap map = new HashMap();
            String scheme = "unknown";
            Iterator<lpc> it = this.c.iterator();
            int iPriority = Integer.MIN_VALUE;
            while (it.hasNext()) {
                lpc next = it.next();
                String scheme2 = next.getScheme();
                lpc lpcVar = (lpc) map.get(scheme2);
                if (lpcVar == null || lpcVar.priority() < next.priority()) {
                    map.put(scheme2, next);
                }
                if (iPriority < next.priority()) {
                    iPriority = next.priority();
                    scheme = next.getScheme();
                }
            }
            this.d = ImmutableMap.copyOf((Map) map);
            this.b = scheme;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void h(lpc lpcVar) {
        a(lpcVar);
        g();
    }
}
