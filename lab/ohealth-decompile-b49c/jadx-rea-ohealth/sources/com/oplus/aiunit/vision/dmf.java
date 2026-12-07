package com.oplus.aiunit.vision;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class dmf {
    public final v6h a;
    public final Request b;
    public AtomicBoolean c = new AtomicBoolean(false);

    public class b implements Runnable {
        public final Call$Callback i;

        public b(Call$Callback call$Callback) {
            this.i = call$Callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    dmf.this.f(this.i, true);
                    dmf.this.a.f(this, true);
                } catch (Exception e) {
                    s2b.d("Epona->RealCall", "AsyncCall run failed and exception is %s", e.toString());
                    this.i.onReceive(Response.defaultErrorResponse());
                    dmf.this.a.f(this, false);
                }
            } catch (Throwable th) {
                dmf.this.a.f(this, false);
                throw th;
            }
        }
    }

    public static class c implements Call$Callback {
        public Response a;

        public c() {
            this.a = null;
        }

        public Response a() {
            return this.a;
        }

        @Override // com.oplus.epona.Call$Callback
        public void onReceive(Response response) {
            this.a = response;
        }
    }

    public dmf(v6h v6hVar, Request request) {
        this.a = v6hVar;
        this.b = request;
    }

    public static dmf e(v6h v6hVar, Request request) {
        return new dmf(v6hVar, request);
    }

    public void c(Call$Callback call$Callback) {
        b bVar = new b(call$Callback);
        if (this.c.getAndSet(true)) {
            s2b.i("Epona->RealCall", "asyncExecute has been executed", new Object[0]);
            call$Callback.onReceive(Response.defaultErrorResponse());
        }
        this.a.b(bVar);
    }

    public Response d() {
        Response responseErrorResponse;
        try {
            if (this.c.getAndSet(true)) {
                s2b.i("Epona->RealCall", "execute has been executed", new Object[0]);
                return Response.defaultErrorResponse();
            }
            try {
                this.a.d(this);
                c cVar = new c();
                f(cVar, false);
                responseErrorResponse = cVar.a();
            } catch (Exception e) {
                s2b.d("Epona->RealCall", "call has exception:" + e.toString() + ", message:" + e.getMessage(), new Object[0]);
                responseErrorResponse = Response.errorResponse(e.getMessage());
            }
            return responseErrorResponse;
        } finally {
            this.a.g(this);
        }
    }

    public final void f(Call$Callback call$Callback, boolean z) {
        ArrayList arrayList = new ArrayList(az6.k());
        arrayList.add(new lo2());
        arrayList.add(new uo2());
        arrayList.add(new nra());
        arrayList.add(az6.i());
        new lmf(arrayList, 0, this.b, call$Callback, z).a();
    }
}
