package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.a;
import com.oplus.aiunit.vision.pse;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class b {
    public static final a.InterfaceC0155a<?> b = new a();
    public final Map<Class<?>, a.InterfaceC0155a<?>> a = new HashMap();

    public class a implements a.InterfaceC0155a<Object> {
        @Override // com.bumptech.glide.load.data.a.InterfaceC0155a
        @NonNull
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0155a
        @NonNull
        public com.bumptech.glide.load.data.a<Object> b(@NonNull Object obj) {
            return new C0156b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.b$b, reason: collision with other inner class name */
    public static final class C0156b implements com.bumptech.glide.load.data.a<Object> {
        public final Object a;

        public C0156b(@NonNull Object obj) {
            this.a = obj;
        }

        @Override // com.bumptech.glide.load.data.a
        @NonNull
        public Object a() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.data.a
        public void cleanup() {
        }
    }

    @NonNull
    public synchronized <T> com.bumptech.glide.load.data.a<T> a(@NonNull T t) {
        a.InterfaceC0155a<?> interfaceC0155a;
        try {
            pse.d(t);
            interfaceC0155a = this.a.get(t.getClass());
            if (interfaceC0155a == null) {
                Iterator<a.InterfaceC0155a<?>> it = this.a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a.InterfaceC0155a<?> next = it.next();
                    if (next.a().isAssignableFrom(t.getClass())) {
                        interfaceC0155a = next;
                        break;
                    }
                }
            }
            if (interfaceC0155a == null) {
                interfaceC0155a = b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (com.bumptech.glide.load.data.a<T>) interfaceC0155a.b(t);
    }

    public synchronized void b(@NonNull a.InterfaceC0155a<?> interfaceC0155a) {
        this.a.put(interfaceC0155a.a(), interfaceC0155a);
    }
}
