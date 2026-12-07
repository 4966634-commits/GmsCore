package io.grpc;

import com.oplus.aiunit.vision.jse;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes12.dex */
public final class MethodDescriptor<ReqT, RespT> {
    public final MethodType a;
    public final String b;
    public final String c;
    public final c<ReqT> d;
    public final c<RespT> e;
    public final Object f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final AtomicReferenceArray<Object> j;

    public enum MethodType {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN;

        public final boolean clientSendsOneMessage() {
            return this == UNARY || this == SERVER_STREAMING;
        }

        public final boolean serverSendsOneMessage() {
            return this == UNARY || this == CLIENT_STREAMING;
        }
    }

    public static final class b<ReqT, RespT> {
        public c<ReqT> a;
        public c<RespT> b;
        public MethodType c;
        public String d;
        public boolean e;
        public boolean f;
        public Object g;
        public boolean h;

        public MethodDescriptor<ReqT, RespT> a() {
            return new MethodDescriptor<>(this.c, this.d, this.a, this.b, this.g, this.e, this.f, this.h);
        }

        public b<ReqT, RespT> b(String str) {
            this.d = str;
            return this;
        }

        public b<ReqT, RespT> c(c<ReqT> cVar) {
            this.a = cVar;
            return this;
        }

        public b<ReqT, RespT> d(c<RespT> cVar) {
            this.b = cVar;
            return this;
        }

        public b<ReqT, RespT> e(boolean z) {
            this.h = z;
            return this;
        }

        public b<ReqT, RespT> f(MethodType methodType) {
            this.c = methodType;
            return this;
        }

        public b() {
        }
    }

    public interface c<T> {
        T parse(InputStream inputStream);

        InputStream stream(T t);
    }

    public static String a(String str) {
        int iLastIndexOf = ((String) jse.t(str, "fullMethodName")).lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String b(String str, String str2) {
        return ((String) jse.t(str, "fullServiceName")) + "/" + ((String) jse.t(str2, "methodName"));
    }

    public static <ReqT, RespT> b<ReqT, RespT> f() {
        return g(null, null);
    }

    public static <ReqT, RespT> b<ReqT, RespT> g(c<ReqT> cVar, c<RespT> cVar2) {
        return new b().c(cVar).d(cVar2);
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public MethodType e() {
        return this.a;
    }

    public RespT h(InputStream inputStream) {
        return this.e.parse(inputStream);
    }

    public InputStream i(ReqT reqt) {
        return this.d.stream(reqt);
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("fullMethodName", this.b).d("type", this.a).e("idempotent", this.g).e("safe", this.h).e("sampledToLocalTracing", this.i).d("requestMarshaller", this.d).d("responseMarshaller", this.e).d("schemaDescriptor", this.f).m().toString();
    }

    public MethodDescriptor(MethodType methodType, String str, c<ReqT> cVar, c<RespT> cVar2, Object obj, boolean z, boolean z2, boolean z3) {
        this.j = new AtomicReferenceArray<>(2);
        this.a = (MethodType) jse.t(methodType, "type");
        this.b = (String) jse.t(str, "fullMethodName");
        this.c = a(str);
        this.d = (c) jse.t(cVar, "requestMarshaller");
        this.e = (c) jse.t(cVar2, "responseMarshaller");
        this.f = obj;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }
}
