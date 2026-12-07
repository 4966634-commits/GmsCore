package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public class p3l {
    public static int o;
    public r3l a;
    public boolean b;
    public final String c;
    public final b d;
    public final b e;
    public final b f;
    public double g;
    public double h;
    public boolean i = true;
    public double j = 0.005d;
    public double k = 0.005d;
    public CopyOnWriteArraySet<u3l> l = new CopyOnWriteArraySet<>();
    public double m = AudioStats.AUDIO_AMPLITUDE_NONE;
    public final ce1 n;

    public static class b {
        public double a;
        public double b;

        public b() {
        }
    }

    public p3l(ce1 ce1Var) {
        this.d = new b();
        this.e = new b();
        this.f = new b();
        if (ce1Var == null) {
            throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
        }
        this.n = ce1Var;
        StringBuilder sb = new StringBuilder();
        sb.append("spring:");
        int i = o;
        o = i + 1;
        sb.append(i);
        this.c = sb.toString();
        o(r3l.c);
    }

    public p3l a(u3l u3lVar) {
        if (u3lVar == null) {
            throw new IllegalArgumentException("newListener is required");
        }
        this.l.add(u3lVar);
        return this;
    }

    public void b(double d) {
        double d2;
        boolean z;
        boolean z2;
        boolean zI = i();
        if (zI && this.i) {
            return;
        }
        this.m += d <= 0.064d ? d : 0.064d;
        r3l r3lVar = this.a;
        double d3 = r3lVar.b;
        double d4 = r3lVar.a;
        b bVar = this.d;
        double d5 = bVar.a;
        double d6 = bVar.b;
        b bVar2 = this.f;
        double d7 = bVar2.a;
        double d8 = bVar2.b;
        while (true) {
            d2 = this.m;
            if (d2 < 0.001d) {
                break;
            }
            double d9 = d2 - 0.001d;
            this.m = d9;
            if (d9 < 0.001d) {
                b bVar3 = this.e;
                bVar3.a = d5;
                bVar3.b = d6;
            }
            double d10 = this.h;
            double d11 = ((d10 - d7) * d3) - (d4 * d6);
            double d12 = d6 + (d11 * 0.001d * 0.5d);
            double d13 = ((d10 - (((d6 * 0.001d) * 0.5d) + d5)) * d3) - (d4 * d12);
            double d14 = d6 + (d13 * 0.001d * 0.5d);
            double d15 = ((d10 - (d5 + ((d12 * 0.001d) * 0.5d))) * d3) - (d4 * d14);
            double d16 = d5 + (d14 * 0.001d);
            double d17 = d6 + (d15 * 0.001d);
            d5 += (d6 + ((d12 + d14) * 2.0d) + d17) * 0.16666666666666666d * 0.001d;
            d6 += (d11 + ((d13 + d15) * 2.0d) + (((d10 - d16) * d3) - (d4 * d17))) * 0.16666666666666666d * 0.001d;
            d7 = d16;
            d8 = d17;
        }
        b bVar4 = this.f;
        bVar4.a = d7;
        bVar4.b = d8;
        b bVar5 = this.d;
        bVar5.a = d5;
        bVar5.b = d6;
        if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            h(d2 / 0.001d);
        }
        boolean z3 = true;
        if (i() || (this.b && j())) {
            if (d3 > AudioStats.AUDIO_AMPLITUDE_NONE) {
                double d18 = this.h;
                this.g = d18;
                this.d.a = d18;
            } else {
                double d19 = this.d.a;
                this.h = d19;
                this.g = d19;
            }
            p(AudioStats.AUDIO_AMPLITUDE_NONE);
            z = true;
        } else {
            z = zI;
        }
        if (this.i) {
            this.i = false;
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            this.i = true;
        } else {
            z3 = false;
        }
        Iterator<u3l> it = this.l.iterator();
        while (it.hasNext()) {
            u3l next = it.next();
            if (z2) {
                next.onSpringActivate(this);
            }
            next.onSpringUpdate(this);
            if (z3) {
                next.onSpringAtRest(this);
            }
        }
    }

    public double c() {
        return this.d.a;
    }

    public final double d(b bVar) {
        return Math.abs(this.h - bVar.a);
    }

    public double e() {
        return this.h;
    }

    public String f() {
        return this.c;
    }

    public double g() {
        return this.d.b;
    }

    public final void h(double d) {
        b bVar = this.d;
        double d2 = bVar.a * d;
        b bVar2 = this.e;
        double d3 = 1.0d - d;
        bVar.a = d2 + (bVar2.a * d3);
        bVar.b = (bVar.b * d) + (bVar2.b * d3);
    }

    public boolean i() {
        if (Math.abs(this.d.b) <= this.j) {
            return d(this.d) <= this.k || this.a.b == AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        return false;
    }

    public boolean j() {
        if (this.a.b <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return false;
        }
        if (this.g >= this.h || c() <= this.h) {
            return this.g > this.h && c() < this.h;
        }
        return true;
    }

    public p3l k() {
        b bVar = this.d;
        double d = bVar.a;
        this.h = d;
        this.f.a = d;
        bVar.b = AudioStats.AUDIO_AMPLITUDE_NONE;
        return this;
    }

    public p3l l(double d) {
        return m(d, true);
    }

    public p3l m(double d, boolean z) {
        this.g = d;
        this.d.a = d;
        this.n.a(f());
        Iterator<u3l> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onSpringUpdate(this);
        }
        if (z) {
            k();
        }
        return this;
    }

    public p3l n(double d) {
        if (this.h != d || !i()) {
            this.g = c();
            this.h = d;
            this.n.a(f());
            Iterator<u3l> it = this.l.iterator();
            while (it.hasNext()) {
                it.next().onSpringEndStateChange(this);
            }
        }
        return this;
    }

    public p3l o(r3l r3lVar) {
        if (r3lVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.a = r3lVar;
        return this;
    }

    public p3l p(double d) {
        b bVar = this.d;
        if (d == bVar.b) {
            return this;
        }
        bVar.b = d;
        this.n.a(f());
        return this;
    }

    public boolean q() {
        return (i() && r()) ? false : true;
    }

    public boolean r() {
        return this.i;
    }
}
