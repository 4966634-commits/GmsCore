package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class jb1<K, A> {
    public final d<K> c;

    @Nullable
    public uu6<A> e;
    public final List<b> a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;

    @Nullable
    public A f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public interface b {
        void d();
    }

    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public gla<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public float b() {
            return 0.0f;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean c(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean d(float f) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public float e() {
            return 1.0f;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean isEmpty() {
            return true;
        }
    }

    public interface d<T> {
        gla<T> a();

        @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
        float b();

        boolean c(float f);

        boolean d(float f);

        @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    public static final class e<T> implements d<T> {
        public final List<? extends gla<T>> a;
        public gla<T> c = null;
        public float d = -1.0f;

        @NonNull
        public gla<T> b = f(0.0f);

        public e(List<? extends gla<T>> list) {
            this.a = list;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        @NonNull
        public gla<T> a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public float b() {
            return this.a.get(0).f();
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean c(float f) {
            gla<T> glaVar = this.c;
            gla<T> glaVar2 = this.b;
            if (glaVar == glaVar2 && this.d == f) {
                return true;
            }
            this.c = glaVar2;
            this.d = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean d(float f) {
            if (this.b.a(f)) {
                return !this.b.i();
            }
            this.b = f(f);
            return true;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public float e() {
            return this.a.get(r1.size() - 1).c();
        }

        public final gla<T> f(float f) {
            List<? extends gla<T>> list = this.a;
            gla<T> glaVar = list.get(list.size() - 1);
            if (f >= glaVar.f()) {
                return glaVar;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                gla<T> glaVar2 = this.a.get(size);
                if (this.b != glaVar2 && glaVar2.a(f)) {
                    return glaVar2;
                }
            }
            return this.a.get(0);
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean isEmpty() {
            return false;
        }
    }

    public static final class f<T> implements d<T> {

        @NonNull
        public final gla<T> a;
        public float b = -1.0f;

        public f(List<? extends gla<T>> list) {
            this.a = list.get(0);
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public gla<T> a() {
            return this.a;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public float b() {
            return this.a.f();
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean c(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean d(float f) {
            return !this.a.i();
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public float e() {
            return this.a.c();
        }

        @Override // com.oplus.aiunit.vision.jb1.d
        public boolean isEmpty() {
            return false;
        }
    }

    public jb1(List<? extends gla<K>> list) {
        this.c = o(list);
    }

    public static <T> d<T> o(List<? extends gla<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    public gla<K> b() {
        ima.a("BaseKeyframeAnimation#getCurrentKeyframe");
        gla<K> glaVarA = this.c.a();
        ima.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return glaVarA;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.e();
        }
        return this.h;
    }

    public float d() {
        gla<K> glaVarB = b();
        if (glaVarB == null || glaVarB.i()) {
            return 0.0f;
        }
        return glaVarB.d.getInterpolation(e());
    }

    public float e() {
        if (this.b) {
            return 0.0f;
        }
        gla<K> glaVarB = b();
        if (glaVarB.i()) {
            return 0.0f;
        }
        return (this.d - glaVarB.f()) / (glaVarB.c() - glaVarB.f());
    }

    public float f() {
        return this.d;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public final float g() {
        if (this.g == -1.0f) {
            this.g = this.c.b();
        }
        return this.g;
    }

    public A h() {
        float fE = e();
        if (this.e == null && this.c.c(fE)) {
            return this.f;
        }
        gla<K> glaVarB = b();
        Interpolator interpolator = glaVarB.e;
        A aI = (interpolator == null || glaVarB.f == null) ? i(glaVarB, d()) : j(glaVarB, fE, interpolator.getInterpolation(fE), glaVarB.f.getInterpolation(fE));
        this.f = aI;
        return aI;
    }

    public abstract A i(gla<K> glaVar, float f2);

    public A j(gla<K> glaVar, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).d();
        }
    }

    public void l() {
        this.b = true;
    }

    public void m(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f2) {
        if (this.c.isEmpty()) {
            return;
        }
        if (f2 < g()) {
            f2 = g();
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.d) {
            return;
        }
        this.d = f2;
        if (this.c.d(f2)) {
            k();
        }
    }

    public void n(@Nullable uu6<A> uu6Var) {
        uu6<A> uu6Var2 = this.e;
        if (uu6Var2 != null) {
            uu6Var2.c(null);
        }
        this.e = uu6Var;
        if (uu6Var != null) {
            uu6Var.c(this);
        }
    }
}
