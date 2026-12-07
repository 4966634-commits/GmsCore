package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.work.WorkInfo;
import com.google.firebase.encoders.EncodingException;
import com.oplus.aiunit.vision.hl7;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class whr implements ecd {
    public static final Charset f = Charset.forName("UTF-8");
    public static final hl7 g;
    public static final hl7 h;
    public static final dcd i;
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final dcd d;
    public final nir e = new nir(this);

    static {
        hl7.b bVarA = hl7.a("key");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        g = bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("value");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        h = bVarA2.b(wgrVar2.b()).a();
        i = new dcd() { // from class: com.oplus.aiunit.vision.rhr
            @Override // com.oplus.aiunit.vision.lw6
            public final void a(Object obj, ecd ecdVar) throws IOException {
                whr.l((Map.Entry) obj, ecdVar);
            }
        };
    }

    public whr(OutputStream outputStream, Map map, Map map2, dcd dcdVar) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = dcdVar;
    }

    public static /* synthetic */ void l(Map.Entry entry, ecd ecdVar) throws IOException {
        ecdVar.g(g, entry.getKey());
        ecdVar.g(h, entry.getValue());
    }

    public static int m(hl7 hl7Var) {
        qhr qhrVar = (qhr) hl7Var.c(qhr.class);
        if (qhrVar != null) {
            return qhrVar.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static qhr o(hl7 hl7Var) {
        qhr qhrVar = (qhr) hl7Var.c(qhr.class);
        if (qhrVar != null) {
            return qhrVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static ByteBuffer r(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    public final ecd a(@NonNull hl7 hl7Var, double d, boolean z) throws IOException {
        if (z && d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return this;
        }
        s((m(hl7Var) << 3) | 1);
        this.a.write(r(8).putDouble(d).array());
        return this;
    }

    public final ecd b(@NonNull hl7 hl7Var, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        s((m(hl7Var) << 3) | 5);
        this.a.write(r(4).putFloat(f2).array());
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public final /* synthetic */ ecd c(@NonNull hl7 hl7Var, long j) throws IOException {
        j(hl7Var, j, true);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public final /* synthetic */ ecd d(@NonNull hl7 hl7Var, int i2) throws IOException {
        i(hl7Var, i2, true);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public final /* synthetic */ ecd e(@NonNull hl7 hl7Var, boolean z) throws IOException {
        i(hl7Var, z ? 1 : 0, true);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public final ecd f(@NonNull hl7 hl7Var, double d) throws IOException {
        a(hl7Var, d, true);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public final ecd g(@NonNull hl7 hl7Var, @Nullable Object obj) throws IOException {
        h(hl7Var, obj, true);
        return this;
    }

    public final ecd h(@NonNull hl7 hl7Var, @Nullable Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    s((m(hl7Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    s(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(hl7Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    p(i, hl7Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    a(hl7Var, ((Double) obj).doubleValue(), z);
                    return this;
                }
                if (obj instanceof Float) {
                    b(hl7Var, ((Float) obj).floatValue(), z);
                    return this;
                }
                if (obj instanceof Number) {
                    j(hl7Var, ((Number) obj).longValue(), z);
                    return this;
                }
                if (obj instanceof Boolean) {
                    i(hl7Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    dcd dcdVar = (dcd) this.b.get(obj.getClass());
                    if (dcdVar != null) {
                        p(dcdVar, hl7Var, obj, z);
                        return this;
                    }
                    tao taoVar = (tao) this.c.get(obj.getClass());
                    if (taoVar != null) {
                        q(taoVar, hl7Var, obj, z);
                        return this;
                    }
                    if (obj instanceof jhr) {
                        i(hl7Var, ((jhr) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        i(hl7Var, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.d, hl7Var, obj, z);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    s((m(hl7Var) << 3) | 2);
                    s(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final whr i(@NonNull hl7 hl7Var, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            qhr qhrVarO = o(hl7Var);
            int iOrdinal = qhrVarO.zzb().ordinal();
            if (iOrdinal == 0) {
                s(qhrVarO.zza() << 3);
                s(i2);
                return this;
            }
            if (iOrdinal == 1) {
                s(qhrVarO.zza() << 3);
                s((i2 + i2) ^ (i2 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                s((qhrVarO.zza() << 3) | 5);
                this.a.write(r(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    public final whr j(@NonNull hl7 hl7Var, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            qhr qhrVarO = o(hl7Var);
            int iOrdinal = qhrVarO.zzb().ordinal();
            if (iOrdinal == 0) {
                s(qhrVarO.zza() << 3);
                t(j);
                return this;
            }
            if (iOrdinal == 1) {
                s(qhrVarO.zza() << 3);
                t((j >> 63) ^ (j + j));
                return this;
            }
            if (iOrdinal == 2) {
                s((qhrVarO.zza() << 3) | 1);
                this.a.write(r(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    public final whr k(@Nullable Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        dcd dcdVar = (dcd) this.b.get(obj.getClass());
        if (dcdVar == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        dcdVar.a(obj, this);
        return this;
    }

    public final long n(dcd dcdVar, Object obj) throws IOException {
        bhr bhrVar = new bhr();
        try {
            OutputStream outputStream = this.a;
            this.a = bhrVar;
            try {
                dcdVar.a(obj, this);
                this.a = outputStream;
                long jH = bhrVar.h();
                bhrVar.close();
                return jH;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bhrVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final whr p(dcd dcdVar, hl7 hl7Var, Object obj, boolean z) throws IOException {
        long jN = n(dcdVar, obj);
        if (z && jN == 0) {
            return this;
        }
        s((m(hl7Var) << 3) | 2);
        t(jN);
        dcdVar.a(obj, this);
        return this;
    }

    public final whr q(tao taoVar, hl7 hl7Var, Object obj, boolean z) throws IOException {
        this.e.c(hl7Var, z);
        taoVar.a(obj, this.e);
        return this;
    }

    public final void s(int i2) throws IOException {
        while (true) {
            int i3 = i2 & 127;
            if ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                this.a.write(i3);
                return;
            } else {
                this.a.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void t(long j) throws IOException {
        while (true) {
            int i2 = ((int) j) & 127;
            if (((-128) & j) == 0) {
                this.a.write(i2);
                return;
            } else {
                this.a.write(i2 | 128);
                j >>>= 7;
            }
        }
    }
}
