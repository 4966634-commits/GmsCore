package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.heytap.epona.interceptor.CallIPCComponentInterceptor;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class cmf {
    public final w6h a;
    public final Request b;
    public AtomicBoolean c = new AtomicBoolean(false);

    public class b implements Runnable {
        public final zn2 i;

        public b(zn2 zn2Var) {
            this.i = zn2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    cmf.this.f(this.i, true);
                    cmf.this.a.f(this, true);
                } catch (Exception e) {
                    o2b.c("RealCall", "AsyncCall run failed and exception is %s", e.toString());
                    this.i.onReceive(Response.defaultErrorResponse());
                    cmf.this.a.f(this, false);
                }
            } catch (Throwable th) {
                cmf.this.a.f(this, false);
                throw th;
            }
        }
    }

    public static class c implements zn2 {
        public Response a;

        public c() {
            this.a = null;
        }

        public Response a() {
            return this.a;
        }

        @Override // com.oplus.aiunit.vision.zn2
        public void onReceive(Response response) {
            this.a = response;
        }
    }

    public cmf(w6h w6hVar, Request request) {
        this.a = w6hVar;
        this.b = request;
    }

    public static cmf e(w6h w6hVar, Request request) {
        return new cmf(w6hVar, request);
    }

    public void c(zn2 zn2Var) {
        b bVar = new b(zn2Var);
        if (this.c.getAndSet(true)) {
            o2b.f("RealCall", "asyncExecute has been executed", new Object[0]);
            zn2Var.onReceive(Response.defaultErrorResponse());
        }
        this.a.b(bVar);
    }

    public Response d() {
        if (this.c.getAndSet(true)) {
            o2b.f("RealCall", "execute has been executed", new Object[0]);
            return Response.defaultErrorResponse();
        }
        try {
            this.a.d(this);
            c cVar = new c();
            f(cVar, false);
            return cVar.a();
        } finally {
            this.a.g(this);
        }
    }

    public final void f(zn2 zn2Var, boolean z) {
        ArrayList arrayList = new ArrayList(bz6.h());
        arrayList.add(new mo2());
        arrayList.add(new vo2());
        arrayList.add(new ora());
        arrayList.add(new CallIPCComponentInterceptor());
        new mmf(arrayList, 0, this.b, zn2Var, z).a();
    }
}
