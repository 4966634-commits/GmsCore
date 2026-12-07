package io.grpc.internal;

import com.oplus.aiunit.vision.len;
import com.oplus.aiunit.vision.m3b;
import com.oplus.aiunit.vision.n3b;

/* loaded from: classes12.dex */
public final class d {
    public static final b f = new a();
    public final len a;
    public final m3b b = n3b.a();
    public final m3b c = n3b.a();
    public final m3b d = n3b.a();
    public volatile long e;

    public class a implements b {
        @Override // io.grpc.internal.d.b
        public d create() {
            return new d(len.a);
        }
    }

    public interface b {
        d create();
    }

    public d(len lenVar) {
        this.a = lenVar;
    }

    public void a(boolean z) {
        if (z) {
            this.c.add(1L);
        } else {
            this.d.add(1L);
        }
    }

    public void b() {
        this.b.add(1L);
        this.e = this.a.a();
    }
}
