package com.oplus.aiunit.vision;

import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public final class red<T> implements bo2<T> {
    public final pyg i;
    public final Object[] j;
    public final Call.Factory k;
    public final x74<ResponseBody, T> l;
    public volatile boolean m;
    public Call n;
    public Throwable o;
    public boolean p;

    public class a implements Callback {
        public final /* synthetic */ yo2 a;

        public a(yo2 yo2Var) {
            this.a = yo2Var;
        }

        public final void a(Throwable th) {
            try {
                this.a.onFailure(red.this, th);
            } catch (Throwable th2) {
                Utils.s(th2);
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.a.onResponse(red.this, red.this.d(response));
                } catch (Throwable th) {
                    Utils.s(th);
                }
            } catch (Throwable th2) {
                Utils.s(th2);
                a(th2);
            }
        }
    }

    public static final class b extends ResponseBody {
        public final ResponseBody i;
        public final y22 j;
        public IOException k;

        public class a extends u58 {
            public a(ztj ztjVar) {
                super(ztjVar);
            }

            @Override // com.oplus.aiunit.vision.u58, com.oplus.aiunit.vision.ztj
            public long read(l22 l22Var, long j) throws IOException {
                try {
                    return super.read(l22Var, j);
                } catch (IOException e) {
                    b.this.k = e;
                    throw e;
                }
            }
        }

        public b(ResponseBody responseBody) {
            this.i = responseBody;
            this.j = xed.d(new a(responseBody.getBodySource()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.i.close();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentLength */
        public long getContentLength() {
            return this.i.getContentLength();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentType */
        public MediaType get$contentType() {
            return this.i.get$contentType();
        }

        public void h() throws IOException {
            IOException iOException = this.k;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: source */
        public y22 getBodySource() {
            return this.j;
        }
    }

    public static final class c extends ResponseBody {
        public final MediaType i;
        public final long j;

        public c(MediaType mediaType, long j) {
            this.i = mediaType;
            this.j = j;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentLength */
        public long getContentLength() {
            return this.j;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentType */
        public MediaType get$contentType() {
            return this.i;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: source */
        public y22 getBodySource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public red(pyg pygVar, Object[] objArr, Call.Factory factory, x74<ResponseBody, T> x74Var) {
        this.i = pygVar;
        this.j = objArr;
        this.k = factory;
        this.l = x74Var;
    }

    @Override // com.oplus.aiunit.vision.bo2
    /* renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public red<T> m4855clone() {
        return new red<>(this.i, this.j, this.k, this.l);
    }

    public final Call b() throws IOException {
        Call callNewCall = this.k.newCall(this.i.a(this.j));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    public final Call c() throws IOException {
        Call call = this.n;
        if (call != null) {
            return call;
        }
        Throwable th = this.o;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            Call callB = b();
            this.n = callB;
            return callB;
        } catch (IOException | Error | RuntimeException e) {
            Utils.s(e);
            this.o = e;
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.bo2
    public void cancel() {
        Call call;
        this.m = true;
        synchronized (this) {
            call = this.n;
        }
        if (call != null) {
            call.cancel();
        }
    }

    public f1h<T> d(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.get$contentType(), responseBodyBody.getContentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return f1h.c(Utils.a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return f1h.h(null, responseBuild);
        }
        b bVar = new b(responseBodyBody);
        try {
            return f1h.h(this.l.convert(bVar), responseBuild);
        } catch (RuntimeException e) {
            bVar.h();
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.bo2
    public f1h<T> execute() throws IOException {
        Call callC;
        synchronized (this) {
            if (this.p) {
                throw new IllegalStateException("Already executed.");
            }
            this.p = true;
            callC = c();
        }
        if (this.m) {
            callC.cancel();
        }
        return d(callC.execute());
    }

    @Override // com.oplus.aiunit.vision.bo2
    public void h(yo2<T> yo2Var) {
        Call call;
        Throwable th;
        Objects.requireNonNull(yo2Var, "callback == null");
        synchronized (this) {
            try {
                if (this.p) {
                    throw new IllegalStateException("Already executed.");
                }
                this.p = true;
                call = this.n;
                th = this.o;
                if (call == null && th == null) {
                    try {
                        Call callB = b();
                        this.n = callB;
                        call = callB;
                    } catch (Throwable th2) {
                        th = th2;
                        Utils.s(th);
                        this.o = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            yo2Var.onFailure(this, th);
            return;
        }
        if (this.m) {
            call.cancel();
        }
        call.enqueue(new a(yo2Var));
    }

    @Override // com.oplus.aiunit.vision.bo2
    public boolean isCanceled() {
        boolean z = true;
        if (this.m) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.n;
                if (call == null || !call.getCanceled()) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.bo2
    public synchronized Request request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return c().request();
    }
}
