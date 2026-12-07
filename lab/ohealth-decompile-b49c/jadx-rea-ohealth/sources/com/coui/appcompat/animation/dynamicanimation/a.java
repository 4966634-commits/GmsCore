package com.coui.appcompat.animation.dynamicanimation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a {
    public static final ThreadLocal<a> g = new ThreadLocal<>();
    public c d;
    public final SimpleArrayMap<b, Long> a = new SimpleArrayMap<>();
    public final ArrayList<b> b = new ArrayList<>();
    public final C0165a c = new C0165a();
    public long e = 0;
    public boolean f = false;

    /* renamed from: com.coui.appcompat.animation.dynamicanimation.a$a, reason: collision with other inner class name */
    public class C0165a {
        public C0165a() {
        }

        public void a() {
            a.this.e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.e);
            if (a.this.b.size() > 0) {
                a.this.e().a();
            }
        }
    }

    public interface b {
        boolean doAnimationFrame(long j);
    }

    public static abstract class c {
        public final C0165a a;

        public c(C0165a c0165a) {
            this.a = c0165a;
        }

        public abstract void a();
    }

    @RequiresApi(16)
    public static class d extends c {
        public final Choreographer b;
        public final Choreographer.FrameCallback c;

        /* renamed from: com.coui.appcompat.animation.dynamicanimation.a$d$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0166a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0166a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                d.this.a.a();
            }
        }

        public d(C0165a c0165a) {
            super(c0165a);
            this.b = Choreographer.getInstance();
            this.c = new ChoreographerFrameCallbackC0166a();
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.a.c
        public void a() {
            this.b.postFrameCallback(this.c);
        }
    }

    public static a d() {
        ThreadLocal<a> threadLocal = g;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }

    public void a(b bVar, long j) {
        if (this.b.size() == 0) {
            e().a();
        }
        if (!this.b.contains(bVar)) {
            this.b.add(bVar);
        }
        if (j > 0) {
            this.a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    public final void b() {
        if (this.f) {
            for (int size = this.b.size() - 1; size >= 0; size--) {
                if (this.b.get(size) == null) {
                    this.b.remove(size);
                }
            }
            this.f = false;
        }
    }

    public void c(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.b.size(); i++) {
            b bVar = this.b.get(i);
            if (bVar != null && f(bVar, jUptimeMillis)) {
                bVar.doAnimationFrame(j);
            }
        }
        b();
    }

    public c e() {
        if (this.d == null) {
            this.d = new d(this.c);
        }
        return this.d;
    }

    public final boolean f(b bVar, long j) {
        Long l = this.a.get(bVar);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.a.remove(bVar);
        return true;
    }

    public void g(b bVar) {
        this.a.remove(bVar);
        int iIndexOf = this.b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.b.set(iIndexOf, null);
            this.f = true;
        }
    }
}
