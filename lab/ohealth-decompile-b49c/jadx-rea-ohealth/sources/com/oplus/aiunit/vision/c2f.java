package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import com.oplus.aiunit.vision.c2f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class c2f {
    public final Map<Class<?>, dcd<?>> a;
    public final Map<Class<?>, tao<?>> b;
    public final dcd<Object> c;

    public static final class a implements nw6<a> {
        public static final dcd<Object> d = new dcd() { // from class: com.oplus.aiunit.vision.b2f
            @Override // com.oplus.aiunit.vision.lw6
            public final void a(Object obj, ecd ecdVar) {
                c2f.a.b(obj, ecdVar);
            }
        };
        public final Map<Class<?>, dcd<?>> a = new HashMap();
        public final Map<Class<?>, tao<?>> b = new HashMap();
        public dcd<Object> c = d;

        public static /* synthetic */ void b(Object obj, ecd ecdVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public c2f c() {
            return new c2f(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        @NonNull
        public a d(@NonNull ts3 ts3Var) {
            ts3Var.a(this);
            return this;
        }

        @Override // com.oplus.aiunit.vision.nw6
        @NonNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public <U> a a(@NonNull Class<U> cls, @NonNull dcd<? super U> dcdVar) {
            this.a.put(cls, dcdVar);
            this.b.remove(cls);
            return this;
        }
    }

    public c2f(Map<Class<?>, dcd<?>> map, Map<Class<?>, tao<?>> map2, dcd<Object> dcdVar) {
        this.a = map;
        this.b = map2;
        this.c = dcdVar;
    }

    public static a a() {
        return new a();
    }

    public void b(@NonNull Object obj, @NonNull OutputStream outputStream) throws IOException {
        new com.google.firebase.encoders.proto.b(outputStream, this.a, this.b, this.c).t(obj);
    }

    @NonNull
    public byte[] c(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
