package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes2.dex */
public class j5p {
    public final Context a;
    public b b;
    public final mz0 c;
    public t1 d;

    public class a implements t1 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.t1
        public void a(int i) {
            if (j5p.this.b != null) {
                j5p.this.b.b();
            }
        }

        @Override // com.oplus.aiunit.vision.t1
        public void onConnected() {
            if (j5p.this.b != null) {
                j5p.this.b.a();
            }
        }
    }

    public interface b {
        void a();

        void b();
    }

    public j5p(Context context) {
        this.a = context;
        mz0 mz0VarH = mz0.h();
        this.c = mz0VarH;
        mz0VarH.k(context);
        b();
    }

    public final void b() {
        this.d = new a();
    }

    public synchronized void c(b bVar) {
        this.b = bVar;
        this.c.b(this.d);
    }
}
