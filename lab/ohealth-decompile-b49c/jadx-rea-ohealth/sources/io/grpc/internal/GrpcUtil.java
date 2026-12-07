package io.grpc.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.oplus.aiunit.vision.cql;
import com.oplus.aiunit.vision.dvj;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lbn;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.mfl;
import com.oplus.aiunit.vision.nun;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.t93;
import com.oplus.aiunit.vision.u3f;
import com.oplus.aiunit.vision.v3f;
import io.grpc.MethodDescriptor;
import io.grpc.ProxiedSocketAddress;
import io.grpc.Status;
import io.grpc.f;
import io.grpc.g;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.b0;
import io.grpc.internal.d0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes12.dex */
public final class GrpcUtil {
    public static final Logger a = Logger.getLogger(GrpcUtil.class.getName());
    public static final Set<Status.Code> b = Collections.unmodifiableSet(EnumSet.of(Status.Code.OK, Status.Code.INVALID_ARGUMENT, Status.Code.NOT_FOUND, Status.Code.ALREADY_EXISTS, Status.Code.FAILED_PRECONDITION, Status.Code.ABORTED, Status.Code.OUT_OF_RANGE, Status.Code.DATA_LOSS));
    public static final Charset c = Charset.forName(CharEncoding.US_ASCII);
    public static final g.AbstractC0611g<Long> d = g.AbstractC0611g.d("grpc-timeout", new h());
    public static final g.AbstractC0611g<String> e;
    public static final g.AbstractC0611g<byte[]> f;
    public static final g.AbstractC0611g<String> g;
    public static final g.AbstractC0611g<byte[]> h;
    public static final g.AbstractC0611g<String> i;
    public static final g.AbstractC0611g<String> j;
    public static final g.AbstractC0611g<String> k;
    public static final g.AbstractC0611g<String> l;
    public static final dvj m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final u3f q;
    public static final u3f r;
    public static final ro2.c<Boolean> s;
    public static final p93 t;
    public static final b0.d<Executor> u;
    public static final b0.d<ScheduledExecutorService> v;
    public static final hxl<mfl> w;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ERROR' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Http2Error {
        private static final /* synthetic */ Http2Error[] $VALUES;
        public static final Http2Error CANCEL;
        public static final Http2Error COMPRESSION_ERROR;
        public static final Http2Error CONNECT_ERROR;
        public static final Http2Error ENHANCE_YOUR_CALM;
        public static final Http2Error FLOW_CONTROL_ERROR;
        public static final Http2Error FRAME_SIZE_ERROR;
        public static final Http2Error HTTP_1_1_REQUIRED;
        public static final Http2Error INADEQUATE_SECURITY;
        public static final Http2Error INTERNAL_ERROR;
        public static final Http2Error NO_ERROR;
        public static final Http2Error PROTOCOL_ERROR;
        public static final Http2Error REFUSED_STREAM;
        public static final Http2Error SETTINGS_TIMEOUT;
        public static final Http2Error STREAM_CLOSED;
        private static final Http2Error[] codeMap;
        private final int code;
        private final Status status;

        static {
            Status status = Status.t;
            Http2Error http2Error = new Http2Error("NO_ERROR", 0, 0, status);
            NO_ERROR = http2Error;
            Status status2 = Status.s;
            Http2Error http2Error2 = new Http2Error("PROTOCOL_ERROR", 1, 1, status2);
            PROTOCOL_ERROR = http2Error2;
            Http2Error http2Error3 = new Http2Error("INTERNAL_ERROR", 2, 2, status2);
            INTERNAL_ERROR = http2Error3;
            Http2Error http2Error4 = new Http2Error("FLOW_CONTROL_ERROR", 3, 3, status2);
            FLOW_CONTROL_ERROR = http2Error4;
            Http2Error http2Error5 = new Http2Error("SETTINGS_TIMEOUT", 4, 4, status2);
            SETTINGS_TIMEOUT = http2Error5;
            Http2Error http2Error6 = new Http2Error("STREAM_CLOSED", 5, 5, status2);
            STREAM_CLOSED = http2Error6;
            Http2Error http2Error7 = new Http2Error("FRAME_SIZE_ERROR", 6, 6, status2);
            FRAME_SIZE_ERROR = http2Error7;
            Http2Error http2Error8 = new Http2Error("REFUSED_STREAM", 7, 7, status);
            REFUSED_STREAM = http2Error8;
            Http2Error http2Error9 = new Http2Error(zzfgz.SMS_OTP_CANCEL, 8, 8, Status.f);
            CANCEL = http2Error9;
            Http2Error http2Error10 = new Http2Error("COMPRESSION_ERROR", 9, 9, status2);
            COMPRESSION_ERROR = http2Error10;
            Http2Error http2Error11 = new Http2Error("CONNECT_ERROR", 10, 10, status2);
            CONNECT_ERROR = http2Error11;
            Http2Error http2Error12 = new Http2Error("ENHANCE_YOUR_CALM", 11, 11, Status.n.r("Bandwidth exhausted"));
            ENHANCE_YOUR_CALM = http2Error12;
            Http2Error http2Error13 = new Http2Error("INADEQUATE_SECURITY", 12, 12, Status.l.r("Permission denied as protocol is not secure enough to call"));
            INADEQUATE_SECURITY = http2Error13;
            Http2Error http2Error14 = new Http2Error("HTTP_1_1_REQUIRED", 13, 13, Status.g);
            HTTP_1_1_REQUIRED = http2Error14;
            $VALUES = new Http2Error[]{http2Error, http2Error2, http2Error3, http2Error4, http2Error5, http2Error6, http2Error7, http2Error8, http2Error9, http2Error10, http2Error11, http2Error12, http2Error13, http2Error14};
            codeMap = buildHttp2CodeMap();
        }

        private Http2Error(String str, int i, int i2, Status status) {
            this.code = i2;
            String str2 = "HTTP/2 error code: " + name();
            if (status.o() != null) {
                str2 = str2 + " (" + status.o() + ")";
            }
            this.status = status.r(str2);
        }

        private static Http2Error[] buildHttp2CodeMap() {
            Http2Error[] http2ErrorArrValues = values();
            Http2Error[] http2ErrorArr = new Http2Error[((int) http2ErrorArrValues[http2ErrorArrValues.length - 1].code()) + 1];
            for (Http2Error http2Error : http2ErrorArrValues) {
                http2ErrorArr[(int) http2Error.code()] = http2Error;
            }
            return http2ErrorArr;
        }

        public static Http2Error forCode(long j) {
            Http2Error[] http2ErrorArr = codeMap;
            if (j >= http2ErrorArr.length || j < 0) {
                return null;
            }
            return http2ErrorArr[(int) j];
        }

        public static Status statusForCode(long j) {
            Http2Error http2ErrorForCode = forCode(j);
            if (http2ErrorForCode != null) {
                return http2ErrorForCode.status();
            }
            return Status.i(INTERNAL_ERROR.status().n().value()).r("Unrecognized HTTP/2 error code: " + j);
        }

        public static Http2Error valueOf(String str) {
            return (Http2Error) Enum.valueOf(Http2Error.class, str);
        }

        public static Http2Error[] values() {
            return (Http2Error[]) $VALUES.clone();
        }

        public long code() {
            return this.code;
        }

        public Status status() {
            return this.status;
        }
    }

    public class a implements u3f {
        @Override // com.oplus.aiunit.vision.u3f
        public ProxiedSocketAddress a(SocketAddress socketAddress) {
            return null;
        }
    }

    public class b extends p93 {
    }

    public class c implements b0.d<Executor> {
        @Override // io.grpc.internal.b0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // io.grpc.internal.b0.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Executor create() {
            return Executors.newCachedThreadPool(GrpcUtil.f("grpc-default-executor-%d", true));
        }

        public String toString() {
            return "grpc-default-executor";
        }
    }

    public class d implements b0.d<ScheduledExecutorService> {
        @Override // io.grpc.internal.b0.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        @Override // io.grpc.internal.b0.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService create() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, GrpcUtil.f("grpc-timer-%d", true));
            try {
                scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
            return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    }

    public class e implements hxl<mfl> {
        @Override // com.oplus.aiunit.vision.hxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public mfl get() {
            return mfl.d();
        }
    }

    public class f implements t93 {
        public final /* synthetic */ p93.a a;
        public final /* synthetic */ t93 b;

        public f(p93.a aVar, t93 t93Var) {
            this.a = aVar;
            this.b = t93Var;
        }

        @Override // com.oplus.aiunit.vision.pfa
        public lfa b() {
            return this.b.b();
        }

        @Override // com.oplus.aiunit.vision.t93
        public o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) {
            p93 p93VarA = this.a.a(p93.b.a().b(ro2Var).a(), gVar);
            jse.z(p93VarArr[p93VarArr.length - 1] == GrpcUtil.t, "lb tracer already assigned");
            p93VarArr[p93VarArr.length - 1] = p93VarA;
            return this.b.f(methodDescriptor, gVar, ro2Var, p93VarArr);
        }
    }

    public static final class g implements f.a<byte[]> {
        public g() {
        }

        @Override // io.grpc.g.j
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] b(byte[] bArr) {
            return bArr;
        }

        @Override // io.grpc.g.j
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public byte[] a(byte[] bArr) {
            return bArr;
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    public static class h implements g.d<Long> {
        @Override // io.grpc.g.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long b(String str) throws NumberFormatException {
            jse.e(str.length() > 0, "empty timeout");
            jse.e(str.length() <= 9, "bad timeout format");
            long j = Long.parseLong(str.substring(0, str.length() - 1));
            char cCharAt = str.charAt(str.length() - 1);
            if (cCharAt == 'H') {
                return Long.valueOf(TimeUnit.HOURS.toNanos(j));
            }
            if (cCharAt == 'M') {
                return Long.valueOf(TimeUnit.MINUTES.toNanos(j));
            }
            if (cCharAt == 'S') {
                return Long.valueOf(TimeUnit.SECONDS.toNanos(j));
            }
            if (cCharAt == 'u') {
                return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j));
            }
            if (cCharAt == 'm') {
                return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
            }
            if (cCharAt == 'n') {
                return Long.valueOf(j);
            }
            throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
        }

        @Override // io.grpc.g.d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a(Long l) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (l.longValue() < 0) {
                throw new IllegalArgumentException("Timeout too small");
            }
            if (l.longValue() < 100000000) {
                return l + "n";
            }
            if (l.longValue() < 100000000000L) {
                return timeUnit.toMicros(l.longValue()) + "u";
            }
            if (l.longValue() < 100000000000000L) {
                return timeUnit.toMillis(l.longValue()) + CmcdData.OBJECT_TYPE_MANIFEST;
            }
            if (l.longValue() < 100000000000000000L) {
                return timeUnit.toSeconds(l.longValue()) + "S";
            }
            if (l.longValue() < 6000000000000000000L) {
                return timeUnit.toMinutes(l.longValue()) + "M";
            }
            return timeUnit.toHours(l.longValue()) + "H";
        }
    }

    static {
        g.d<String> dVar = io.grpc.g.e;
        e = g.AbstractC0611g.d("grpc-encoding", dVar);
        a aVar = null;
        f = io.grpc.f.b("grpc-accept-encoding", new g(aVar));
        g = g.AbstractC0611g.d("content-encoding", dVar);
        h = io.grpc.f.b("accept-encoding", new g(aVar));
        i = g.AbstractC0611g.d("content-length", dVar);
        j = g.AbstractC0611g.d("content-type", dVar);
        k = g.AbstractC0611g.d("te", dVar);
        l = g.AbstractC0611g.d("user-agent", dVar);
        m = dvj.d(AbstractJsonLexerKt.COMMA).h();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        n = timeUnit.toNanos(20L);
        o = TimeUnit.HOURS.toNanos(2L);
        p = timeUnit.toNanos(20L);
        q = new v3f();
        r = new a();
        s = ro2.c.b("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        t = new b();
        u = new c();
        v = new d();
        w = new e();
    }

    public static void b(d0.a aVar) throws IOException {
        while (true) {
            InputStream next = aVar.next();
            if (next == null) {
                return;
            } else {
                c(next);
            }
        }
    }

    public static void c(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e2) {
            a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    public static p93[] d(ro2 ro2Var, io.grpc.g gVar, int i2, boolean z) {
        List<p93.a> listI = ro2Var.i();
        int size = listI.size();
        p93[] p93VarArr = new p93[size + 1];
        p93.b bVarA = p93.b.a().b(ro2Var).d(i2).c(z).a();
        for (int i3 = 0; i3 < listI.size(); i3++) {
            p93VarArr[i3] = listI.get(i3).a(bVarA, gVar);
        }
        p93VarArr[size] = t;
        return p93VarArr;
    }

    public static boolean e(String str, boolean z) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        return z ? cql.b(strTrim) || Boolean.parseBoolean(strTrim) : !cql.b(strTrim) && Boolean.parseBoolean(strTrim);
    }

    public static ThreadFactory f(String str, boolean z) {
        return new lbn().e(z).f(str).b();
    }

    public static t93 g(oxa.g gVar, boolean z) {
        oxa.j jVarD = gVar.d();
        t93 t93VarA = jVarD != null ? ((nun) jVarD.e()).a() : null;
        if (t93VarA != null) {
            p93.a aVarC = gVar.c();
            return aVarC == null ? t93VarA : new f(aVarC, t93VarA);
        }
        if (!gVar.b().p()) {
            if (gVar.f()) {
                return new l(h(gVar.b()), ClientStreamListener.RpcProgress.DROPPED);
            }
            if (!z) {
                return new l(h(gVar.b()), ClientStreamListener.RpcProgress.PROCESSED);
            }
        }
        return null;
    }

    public static Status h(Status status) {
        jse.d(status != null);
        if (!b.contains(status.n())) {
            return status;
        }
        return Status.s.r("Inappropriate status code from control plane: " + status.n() + " " + status.o()).q(status.m());
    }

    public static boolean i(ro2 ro2Var) {
        return !Boolean.TRUE.equals(ro2Var.h(s));
    }
}
