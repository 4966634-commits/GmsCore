package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n4i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class qxa {
    public static qxa d;
    public final LinkedHashSet<pxa> a = new LinkedHashSet<>();
    public final LinkedHashMap<String, pxa> b = new LinkedHashMap<>();
    public static final Logger c = Logger.getLogger(qxa.class.getName());
    public static final Iterable<Class<?>> e = c();

    public static final class a implements n4i.b<pxa> {
        @Override // com.oplus.aiunit.vision.n4i.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(pxa pxaVar) {
            return pxaVar.c();
        }

        @Override // com.oplus.aiunit.vision.n4i.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(pxa pxaVar) {
            return pxaVar.d();
        }
    }

    public static synchronized qxa b() {
        try {
            if (d == null) {
                List<pxa> listE = n4i.e(pxa.class, e, pxa.class.getClassLoader(), new a());
                d = new qxa();
                for (pxa pxaVar : listE) {
                    c.fine("Service loader found " + pxaVar);
                    d.a(pxaVar);
                }
                d.e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    public static List<Class<?>> c() {
        ArrayList arrayList = new ArrayList();
        try {
            boolean z = io.grpc.internal.x.b;
            arrayList.add(io.grpc.internal.x.class);
        } catch (ClassNotFoundException e2) {
            c.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e2);
        }
        try {
            int i = tuh.b;
            arrayList.add(tuh.class);
        } catch (ClassNotFoundException e3) {
            c.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized void a(pxa pxaVar) {
        jse.e(pxaVar.d(), "isAvailable() returned false");
        this.a.add(pxaVar);
    }

    public synchronized pxa d(String str) {
        return this.b.get(jse.t(str, "policy"));
    }

    public final synchronized void e() {
        try {
            this.b.clear();
            Iterator<pxa> it = this.a.iterator();
            while (it.hasNext()) {
                pxa next = it.next();
                String strB = next.b();
                pxa pxaVar = this.b.get(strB);
                if (pxaVar == null || pxaVar.c() < next.c()) {
                    this.b.put(strB, next);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
