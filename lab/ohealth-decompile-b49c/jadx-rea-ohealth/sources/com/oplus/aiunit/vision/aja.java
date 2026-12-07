package com.oplus.aiunit.vision;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class aja implements ecd, uao {
    public aja a = null;
    public boolean b = true;
    public final JsonWriter c;
    public final Map<Class<?>, dcd<?>> d;
    public final Map<Class<?>, tao<?>> e;
    public final dcd<Object> f;
    public final boolean g;

    public aja(@NonNull Writer writer, @NonNull Map<Class<?>, dcd<?>> map, @NonNull Map<Class<?>, tao<?>> map2, dcd<Object> dcdVar, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = dcdVar;
        this.g = z;
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd c(@NonNull hl7 hl7Var, long j) throws IOException {
        return o(hl7Var.b(), j);
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd d(@NonNull hl7 hl7Var, int i) throws IOException {
        return n(hl7Var.b(), i);
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd e(@NonNull hl7 hl7Var, boolean z) throws IOException {
        return q(hl7Var.b(), z);
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd f(@NonNull hl7 hl7Var, double d) throws IOException {
        return m(hl7Var.b(), d);
    }

    @Override // com.oplus.aiunit.vision.ecd
    @NonNull
    public ecd g(@NonNull hl7 hl7Var, @Nullable Object obj) throws IOException {
        return p(hl7Var.b(), obj);
    }

    @NonNull
    public aja h(double d) throws IOException {
        y();
        this.c.value(d);
        return this;
    }

    @NonNull
    public aja i(int i) throws IOException {
        y();
        this.c.value(i);
        return this;
    }

    @NonNull
    public aja j(long j) throws IOException {
        y();
        this.c.value(j);
        return this;
    }

    @NonNull
    public aja k(@Nullable Object obj, boolean z) throws IOException {
        if (z && t(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        int i = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    k(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        p((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            dcd<?> dcdVar = this.d.get(obj.getClass());
            if (dcdVar != null) {
                return v(dcdVar, obj, z);
            }
            tao<?> taoVar = this.e.get(obj.getClass());
            if (taoVar != null) {
                taoVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return v(this.f, obj, z);
            }
            if (obj instanceof h3d) {
                i(((h3d) obj).getNumber());
                return this;
            }
            a(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return s((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                this.c.value(r6[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                j(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                k(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                k(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    @Override // com.oplus.aiunit.vision.uao
    @NonNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public aja a(@Nullable String str) throws IOException {
        y();
        this.c.value(str);
        return this;
    }

    @NonNull
    public aja m(@NonNull String str, double d) throws IOException {
        y();
        this.c.name(str);
        return h(d);
    }

    @NonNull
    public aja n(@NonNull String str, int i) throws IOException {
        y();
        this.c.name(str);
        return i(i);
    }

    @NonNull
    public aja o(@NonNull String str, long j) throws IOException {
        y();
        this.c.name(str);
        return j(j);
    }

    @NonNull
    public aja p(@NonNull String str, @Nullable Object obj) throws IOException {
        return this.g ? x(str, obj) : w(str, obj);
    }

    @NonNull
    public aja q(@NonNull String str, boolean z) throws IOException {
        y();
        this.c.name(str);
        return b(z);
    }

    @Override // com.oplus.aiunit.vision.uao
    @NonNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public aja b(boolean z) throws IOException {
        y();
        this.c.value(z);
        return this;
    }

    @NonNull
    public aja s(@Nullable byte[] bArr) throws IOException {
        y();
        if (bArr == null) {
            this.c.nullValue();
            return this;
        }
        this.c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    public final boolean t(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    public void u() throws IOException {
        y();
        this.c.flush();
    }

    public aja v(dcd<Object> dcdVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        dcdVar.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    public final aja w(@NonNull String str, @Nullable Object obj) throws EncodingException, IOException {
        y();
        this.c.name(str);
        if (obj != null) {
            return k(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    public final aja x(@NonNull String str, @Nullable Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        y();
        this.c.name(str);
        return k(obj, false);
    }

    public final void y() throws IOException {
        if (!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        aja ajaVar = this.a;
        if (ajaVar != null) {
            ajaVar.y();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }
}
