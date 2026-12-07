package io.grpc;

import com.google.common.base.a;
import com.oplus.aiunit.vision.fcn;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import io.grpc.g;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes12.dex */
public final class Status {
    public static final List<Status> d = g();
    public static final Status e = Code.OK.toStatus();
    public static final Status f = Code.CANCELLED.toStatus();
    public static final Status g = Code.UNKNOWN.toStatus();
    public static final Status h = Code.INVALID_ARGUMENT.toStatus();
    public static final Status i = Code.DEADLINE_EXCEEDED.toStatus();
    public static final Status j = Code.NOT_FOUND.toStatus();
    public static final Status k = Code.ALREADY_EXISTS.toStatus();
    public static final Status l = Code.PERMISSION_DENIED.toStatus();
    public static final Status m = Code.UNAUTHENTICATED.toStatus();
    public static final Status n = Code.RESOURCE_EXHAUSTED.toStatus();
    public static final Status o = Code.FAILED_PRECONDITION.toStatus();
    public static final Status p = Code.ABORTED.toStatus();
    public static final Status q = Code.OUT_OF_RANGE.toStatus();
    public static final Status r = Code.UNIMPLEMENTED.toStatus();
    public static final Status s = Code.INTERNAL.toStatus();
    public static final Status t = Code.UNAVAILABLE.toStatus();
    public static final Status u = Code.DATA_LOSS.toStatus();
    public static final g.AbstractC0611g<Status> v;
    public static final g.j<String> w;
    public static final g.AbstractC0611g<String> x;
    public final Code a;
    public final String b;
    public final Throwable c;

    public enum Code {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private final int value;
        private final byte[] valueAscii;

        Code(int i) {
            this.value = i;
            this.valueAscii = Integer.toString(i).getBytes(StandardCharsets.US_ASCII);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] valueAscii() {
            return this.valueAscii;
        }

        public Status toStatus() {
            return (Status) Status.d.get(this.value);
        }

        public int value() {
            return this.value;
        }
    }

    public static final class b implements g.j<Status> {
        public b() {
        }

        @Override // io.grpc.g.j
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Status b(byte[] bArr) {
            return Status.j(bArr);
        }

        @Override // io.grpc.g.j
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public byte[] a(Status status) {
            return status.n().valueAscii();
        }
    }

    public static final class c implements g.j<String> {
        public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

        public c() {
        }

        public static boolean c(byte b) {
            return b < 32 || b >= 126 || b == 37;
        }

        public static String e(byte[] bArr) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            int i = 0;
            while (i < bArr.length) {
                if (bArr[i] == 37 && i + 2 < bArr.length) {
                    try {
                        byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i + 1, 2, StandardCharsets.US_ASCII), 16));
                        i += 3;
                    } catch (NumberFormatException unused) {
                    }
                }
                byteBufferAllocate.put(bArr[i]);
                i++;
            }
            return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
        }

        public static byte[] g(byte[] bArr, int i) {
            byte[] bArr2 = new byte[((bArr.length - i) * 3) + i];
            if (i != 0) {
                System.arraycopy(bArr, 0, bArr2, 0, i);
            }
            int i2 = i;
            while (i < bArr.length) {
                byte b = bArr[i];
                if (c(b)) {
                    bArr2[i2] = 37;
                    byte[] bArr3 = a;
                    bArr2[i2 + 1] = bArr3[(b >> 4) & 15];
                    bArr2[i2 + 2] = bArr3[b & 15];
                    i2 += 3;
                } else {
                    bArr2[i2] = b;
                    i2++;
                }
                i++;
            }
            return Arrays.copyOf(bArr2, i2);
        }

        @Override // io.grpc.g.j
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String b(byte[] bArr) {
            for (int i = 0; i < bArr.length; i++) {
                byte b = bArr[i];
                if (b < 32 || b >= 126 || (b == 37 && i + 2 < bArr.length)) {
                    return e(bArr);
                }
            }
            return new String(bArr, 0);
        }

        @Override // io.grpc.g.j
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public byte[] a(String str) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < bytes.length; i++) {
                if (c(bytes[i])) {
                    return g(bytes, i);
                }
            }
            return bytes;
        }
    }

    static {
        v = g.AbstractC0611g.f("grpc-status", false, new b());
        c cVar = new c();
        w = cVar;
        x = g.AbstractC0611g.f("grpc-message", false, cVar);
    }

    public Status(Code code) {
        this(code, null, null);
    }

    public static List<Status> g() {
        TreeMap treeMap = new TreeMap();
        for (Code code : Code.values()) {
            Status status = (Status) treeMap.put(Integer.valueOf(code.value()), new Status(code));
            if (status != null) {
                throw new IllegalStateException("Code value duplication between " + status.n().name() + " & " + code.name());
            }
        }
        return Collections.unmodifiableList(new ArrayList(treeMap.values()));
    }

    public static String h(Status status) {
        if (status.b == null) {
            return status.a.toString();
        }
        return status.a + ": " + status.b;
    }

    public static Status i(int i2) {
        if (i2 >= 0) {
            List<Status> list = d;
            if (i2 < list.size()) {
                return list.get(i2);
            }
        }
        return g.r("Unknown code " + i2);
    }

    public static Status j(byte[] bArr) {
        return (bArr.length == 1 && bArr[0] == 48) ? e : k(bArr);
    }

    public static Status k(byte[] bArr) {
        int i2;
        byte b2;
        int length = bArr.length;
        char c2 = 1;
        if (length != 1) {
            i2 = (length == 2 && (b2 = bArr[0]) >= 48 && b2 <= 57) ? (b2 - 48) * 10 : 0;
            return g.r("Unknown code " + new String(bArr, StandardCharsets.US_ASCII));
        }
        c2 = 0;
        byte b3 = bArr[c2];
        if (b3 >= 48 && b3 <= 57) {
            int i3 = i2 + (b3 - 48);
            List<Status> list = d;
            if (i3 < list.size()) {
                return list.get(i3);
            }
        }
        return g.r("Unknown code " + new String(bArr, StandardCharsets.US_ASCII));
    }

    public static Status l(Throwable th) {
        for (Throwable cause = (Throwable) jse.t(th, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof StatusException) {
                return ((StatusException) cause).getStatus();
            }
            if (cause instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) cause).getStatus();
            }
        }
        return g.q(th);
    }

    public StatusException c() {
        return new StatusException(this);
    }

    public StatusRuntimeException d() {
        return new StatusRuntimeException(this);
    }

    public StatusRuntimeException e(g gVar) {
        return new StatusRuntimeException(this, gVar);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Status f(String str) {
        if (str == null) {
            return this;
        }
        if (this.b == null) {
            return new Status(this.a, str, this.c);
        }
        return new Status(this.a, this.b + "\n" + str, this.c);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public Throwable m() {
        return this.c;
    }

    public Code n() {
        return this.a;
    }

    public String o() {
        return this.b;
    }

    public boolean p() {
        return Code.OK == this.a;
    }

    public Status q(Throwable th) {
        return jcd.a(this.c, th) ? this : new Status(this.a, this.b, th);
    }

    public Status r(String str) {
        return jcd.a(this.b, str) ? this : new Status(this.a, str, this.c);
    }

    public String toString() {
        a.b bVarD = com.google.common.base.a.c(this).d("code", this.a.name()).d("description", this.b);
        Throwable th = this.c;
        Object objE = th;
        if (th != null) {
            objE = fcn.e(th);
        }
        return bVarD.d("cause", objE).toString();
    }

    public Status(Code code, String str, Throwable th) {
        this.a = (Code) jse.t(code, "code");
        this.b = str;
        this.c = th;
    }
}
