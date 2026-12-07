package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.e9o;
import com.oplus.aiunit.vision.gcd;
import com.oplus.aiunit.vision.gtn;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.kd8;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.qf4;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.tyg;
import com.oplus.aiunit.vision.utn;
import com.oplus.aiunit.vision.xyg;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class a {
    public final kd8 a;
    public final Handler b;
    public final List<b> c;
    public final tyg d;
    public final cn1 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public hxg<Bitmap> i;
    public C0162a j;
    public boolean k;
    public C0162a l;
    public Bitmap m;
    public gtn<Bitmap> n;
    public C0162a o;
    public int p;
    public int q;
    public int r;

    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    public static class C0162a extends qf4<Bitmap> {
        public final Handler l;
        public final int m;
        public final long n;
        public Bitmap o;

        public C0162a(Handler handler, int i, long j) {
            this.l = handler;
            this.m = i;
            this.n = j;
        }

        public Bitmap b() {
            return this.o;
        }

        @Override // com.oplus.aiunit.vision.ikm
        public void c(@Nullable Drawable drawable) {
            this.o = null;
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) {
            this.o = bitmap;
            this.l.sendMessageAtTime(this.l.obtainMessage(1, this), this.n);
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                a.this.m((C0162a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            a.this.d.m((C0162a) message.obj);
            return false;
        }
    }

    @VisibleForTesting
    public interface d {
    }

    public a(com.bumptech.glide.a aVar, kd8 kd8Var, int i, int i2, gtn<Bitmap> gtnVar, Bitmap bitmap) {
        this(aVar.f(), com.bumptech.glide.a.t(aVar.h()), kd8Var, null, i(com.bumptech.glide.a.t(aVar.h()), i, i2), gtnVar, bitmap);
    }

    public static nka g() {
        return new gcd(Double.valueOf(Math.random()));
    }

    public static hxg<Bitmap> i(tyg tygVar, int i, int i2) {
        return tygVar.e().a(xyg.y0(ta6.b).v0(true).o0(true).c0(i, i2));
    }

    public void a() {
        this.c.clear();
        n();
        q();
        C0162a c0162a = this.j;
        if (c0162a != null) {
            this.d.m(c0162a);
            this.j = null;
        }
        C0162a c0162a2 = this.l;
        if (c0162a2 != null) {
            this.d.m(c0162a2);
            this.l = null;
        }
        C0162a c0162a3 = this.o;
        if (c0162a3 != null) {
            this.d.m(c0162a3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    public Bitmap c() {
        C0162a c0162a = this.j;
        return c0162a != null ? c0162a.b() : this.m;
    }

    public int d() {
        C0162a c0162a = this.j;
        if (c0162a != null) {
            return c0162a.m;
        }
        return -1;
    }

    public Bitmap e() {
        return this.m;
    }

    public int f() {
        return this.a.g();
    }

    public int h() {
        return this.r;
    }

    public int j() {
        return this.a.d() + this.p;
    }

    public int k() {
        return this.q;
    }

    public final void l() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            pse.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.b();
            this.h = false;
        }
        C0162a c0162a = this.o;
        if (c0162a != null) {
            this.o = null;
            m(c0162a);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.a.h();
        this.a.f();
        this.l = new C0162a(this.b, this.a.c(), jUptimeMillis);
        this.i.a(xyg.z0(g())).P0(this.a).F0(this.l);
    }

    @VisibleForTesting
    public void m(C0162a c0162a) {
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, c0162a).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, c0162a).sendToTarget();
                return;
            } else {
                this.o = c0162a;
                return;
            }
        }
        if (c0162a.b() != null) {
            n();
            C0162a c0162a2 = this.j;
            this.j = c0162a;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                this.c.get(size).a();
            }
            if (c0162a2 != null) {
                this.b.obtainMessage(2, c0162a2).sendToTarget();
            }
        }
        l();
    }

    public final void n() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.c(bitmap);
            this.m = null;
        }
    }

    public void o(gtn<Bitmap> gtnVar, Bitmap bitmap) {
        this.n = (gtn) pse.d(gtnVar);
        this.m = (Bitmap) pse.d(bitmap);
        this.i = this.i.a(new xyg().s0(gtnVar));
        this.p = e9o.i(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    public final void p() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        l();
    }

    public final void q() {
        this.f = false;
    }

    public void r(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    public void s(b bVar) {
        this.c.remove(bVar);
        if (this.c.isEmpty()) {
            q();
        }
    }

    @VisibleForTesting
    public void setOnEveryFrameReadyListener(@Nullable d dVar) {
    }

    public a(cn1 cn1Var, tyg tygVar, kd8 kd8Var, Handler handler, hxg<Bitmap> hxgVar, gtn<Bitmap> gtnVar, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = tygVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = cn1Var;
        this.b = handler;
        this.i = hxgVar;
        this.a = kd8Var;
        o(gtnVar, bitmap);
    }
}
