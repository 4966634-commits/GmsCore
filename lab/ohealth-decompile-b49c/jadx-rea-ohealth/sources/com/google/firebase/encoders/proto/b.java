package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.work.WorkInfo;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.Protobuf;
import com.oplus.aiunit.vision.cta;
import com.oplus.aiunit.vision.d2f;
import com.oplus.aiunit.vision.dcd;
import com.oplus.aiunit.vision.ecd;
import com.oplus.aiunit.vision.hl7;
import com.oplus.aiunit.vision.t1f;
import com.oplus.aiunit.vision.tao;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class b implements ecd {
    public static final Charset f = Charset.forName("UTF-8");
    public static final hl7 g = hl7.a("key").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
    public static final hl7 h = hl7.a("value").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();
    public static final dcd<Map.Entry<Object, Object>> i = new dcd() { // from class: com.oplus.aiunit.vision.a2f
        @Override // com.oplus.aiunit.vision.lw6
        public final void a(Object obj, ecd ecdVar) throws IOException {
            com.google.firebase.encoders.proto.b.a((Map.Entry) obj, ecdVar);
        }
    };
    public OutputStream a;
    public final Map<Class<?>, dcd<?>> b;
    public final Map<Class<?>, tao<?>> c;
    public final dcd<Object> d;
    public final d2f e = new d2f(this);

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(OutputStream outputStream, Map<Class<?>, dcd<?>> map, Map<Class<?>, tao<?>> map2, dcd<Object> dcdVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = dcdVar;
    }

    public static /* synthetic */ void a(Map.Entry entry, ecd ecdVar) throws IOException {
        ecdVar.g(g, entry.getKey());
        ecdVar.g(h, entry.getValue());
    }

    public static ByteBuffer p(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static Protobuf u(hl7 hl7Var) {
        Protobuf protobuf = (Protobuf) hl7Var.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static int v(hl7 hl7Var) {
        Protobuf protobuf = (Protobuf) hl7Var.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b d(@NonNull hl7 hl7Var, int i2) throws IOException {
        return h(hl7Var, i2, true);
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd f(@NonNull hl7 hl7Var, double d) throws IOException {
        return m(hl7Var, d, true);
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd g(@NonNull hl7 hl7Var, @Nullable Object obj) throws IOException {
        return o(hl7Var, obj, true);
    }

    public b h(@NonNull hl7 hl7Var, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            Protobuf protobufU = u(hl7Var);
            int i3 = a.a[protobufU.intEncoding().ordinal()];
            if (i3 == 1) {
                w(protobufU.tag() << 3);
                w(i2);
                return this;
            }
            if (i3 == 2) {
                w(protobufU.tag() << 3);
                w((i2 << 1) ^ (i2 >> 31));
                return this;
            }
            if (i3 == 3) {
                w((protobufU.tag() << 3) | 5);
                this.a.write(p(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public b c(@NonNull hl7 hl7Var, long j) throws IOException {
        return j(hl7Var, j, true);
    }

    public b j(@NonNull hl7 hl7Var, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            Protobuf protobufU = u(hl7Var);
            int i2 = a.a[protobufU.intEncoding().ordinal()];
            if (i2 == 1) {
                w(protobufU.tag() << 3);
                x(j);
                return this;
            }
            if (i2 == 2) {
                w(protobufU.tag() << 3);
                x((j >> 63) ^ (j << 1));
                return this;
            }
            if (i2 == 3) {
                w((protobufU.tag() << 3) | 1);
                this.a.write(p(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public b e(@NonNull hl7 hl7Var, boolean z) throws IOException {
        return l(hl7Var, z, true);
    }

    public b l(@NonNull hl7 hl7Var, boolean z, boolean z2) throws IOException {
        return h(hl7Var, z ? 1 : 0, z2);
    }

    public ecd m(@NonNull hl7 hl7Var, double d, boolean z) throws IOException {
        if (z && d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return this;
        }
        w((v(hl7Var) << 3) | 1);
        this.a.write(p(8).putDouble(d).array());
        return this;
    }

    public ecd n(@NonNull hl7 hl7Var, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        w((v(hl7Var) << 3) | 5);
        this.a.write(p(4).putFloat(f2).array());
        return this;
    }

    public ecd o(@NonNull hl7 hl7Var, @Nullable Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    w((v(hl7Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    w(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    o(hl7Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    r(i, hl7Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m(hl7Var, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return n(hl7Var, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return j(hl7Var, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return l(hl7Var, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    dcd<?> dcdVar = this.b.get(obj.getClass());
                    if (dcdVar != null) {
                        return r(dcdVar, hl7Var, obj, z);
                    }
                    tao<?> taoVar = this.c.get(obj.getClass());
                    return taoVar != null ? s(taoVar, hl7Var, obj, z) : obj instanceof t1f ? d(hl7Var, ((t1f) obj).getNumber()) : obj instanceof Enum ? d(hl7Var, ((Enum) obj).ordinal()) : r(this.d, hl7Var, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    w((v(hl7Var) << 3) | 2);
                    w(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final <T> long q(dcd<T> dcdVar, T t) throws IOException {
        cta ctaVar = new cta();
        try {
            OutputStream outputStream = this.a;
            this.a = ctaVar;
            try {
                dcdVar.a(t, this);
                this.a = outputStream;
                long jH = ctaVar.h();
                ctaVar.close();
                return jH;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                ctaVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final <T> b r(dcd<T> dcdVar, hl7 hl7Var, T t, boolean z) throws IOException {
        long jQ = q(dcdVar, t);
        if (z && jQ == 0) {
            return this;
        }
        w((v(hl7Var) << 3) | 2);
        x(jQ);
        dcdVar.a(t, this);
        return this;
    }

    public final <T> b s(tao<T> taoVar, hl7 hl7Var, T t, boolean z) throws IOException {
        this.e.d(hl7Var, z);
        taoVar.a(t, this.e);
        return this;
    }

    public b t(@Nullable Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        dcd<?> dcdVar = this.b.get(obj.getClass());
        if (dcdVar != null) {
            dcdVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    public final void w(int i2) throws IOException {
        while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    public final void x(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }
}
