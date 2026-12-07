package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.View;
import com.oplus.aiunit.vision.nq9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class ojo {
    public View a;
    public nq9 b;
    public List<px9> c;
    public d d;

    public class a implements nq9.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.nq9.a
        public void a(Bitmap bitmap) {
            ojo.this.f(bitmap);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Bitmap i;

        public class a implements Runnable {
            public final /* synthetic */ Bitmap i;

            public a(Bitmap bitmap) {
                this.i = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                ojo.this.d.a(this.i);
            }
        }

        public b(Bitmap bitmap) {
            this.i = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapA = this.i;
            if (bitmapA != null && ojo.this.c.size() > 0) {
                Iterator it = ojo.this.c.iterator();
                while (it.hasNext()) {
                    bitmapA = ((px9) it.next()).a(bitmapA);
                }
            }
            if (ojo.this.d != null) {
                ojo.this.a.post(new a(bitmapA));
            }
        }
    }

    public static class c {
        public View a;
        public nq9 b;
        public List<px9> c = new ArrayList();
        public d d;

        public c(View view) {
            this.a = view;
        }

        public c e(px9 px9Var) {
            if (!this.c.contains(px9Var)) {
                this.c.add(px9Var);
            }
            return this;
        }

        public ojo f() {
            return new ojo(this);
        }

        public c g(nq9 nq9Var) {
            this.b = nq9Var;
            return this;
        }

        public c h(d dVar) {
            this.d = dVar;
            return this;
        }
    }

    public interface d {
        void a(Bitmap bitmap);
    }

    public void e() {
        f2b.b("ViewCapturer---capture");
        if (this.b == null) {
            this.b = new sc5();
        }
        this.b.a(this.a, new a());
    }

    public final void f(Bitmap bitmap) {
        new Thread(new b(bitmap)).start();
    }

    public ojo(c cVar) {
        this.c = new ArrayList();
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        this.d = cVar.d;
    }
}
