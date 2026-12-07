package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class ib1<K, A> {
    public final d<K> c;

    @Nullable
    public y5b<A> e;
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

        @Override // com.oplus.aiunit.vision.ib1.d
        public hla<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public float b() {
            return 0.0f;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean c(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean d(float f) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public float e() {
            return 1.0f;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean isEmpty() {
            return true;
        }
    }

    public interface d<T> {
        hla<T> a();

        @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
        float b();

        boolean c(float f);

        boolean d(float f);

        @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    public static final class e<T> implements d<T> {
        public final List<? extends hla<T>> a;
        public hla<T> c = null;
        public float d = -1.0f;

        @NonNull
        public hla<T> b = f(0.0f);

        public e(List<? extends hla<T>> list) {
            this.a = list;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        @NonNull
        public hla<T> a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public float b() {
            return this.a.get(0).f();
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean c(float f) {
            hla<T> hlaVar = this.c;
            hla<T> hlaVar2 = this.b;
            if (hlaVar == hlaVar2 && this.d == f) {
                return true;
            }
            this.c = hlaVar2;
            this.d = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean d(float f) {
            if (this.b.a(f)) {
                return !this.b.i();
            }
            this.b = f(f);
            return true;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public float e() {
            return this.a.get(r1.size() - 1).c();
        }

        public final hla<T> f(float f) {
            List<? extends hla<T>> list = this.a;
            hla<T> hlaVar = list.get(list.size() - 1);
            if (f >= hlaVar.f()) {
                return hlaVar;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                hla<T> hlaVar2 = this.a.get(size);
                if (this.b != hlaVar2 && hlaVar2.a(f)) {
                    return hlaVar2;
                }
            }
            return this.a.get(0);
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean isEmpty() {
            return false;
        }
    }

    public static final class f<T> implements d<T> {

        @NonNull
        public final hla<T> a;
        public float b = -1.0f;

        public f(List<? extends hla<T>> list) {
            this.a = list.get(0);
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public hla<T> a() {
            return this.a;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public float b() {
            return this.a.f();
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean c(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean d(float f) {
            return !this.a.i();
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public float e() {
            return this.a.c();
        }

        @Override // com.oplus.aiunit.vision.ib1.d
        public boolean isEmpty() {
            return false;
        }
    }

    public ib1(List<? extends hla<K>> list) {
        this.c = p(list);
    }

    public static <T> d<T> p(List<? extends hla<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    public hla<K> b() {
        if (vma.g()) {
            vma.b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        hla<K> hlaVarA = this.c.a();
        if (vma.g()) {
            vma.c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return hlaVarA;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    @SuppressLint({"Range"})
    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.e();
        }
        return this.h;
    }

    public float d() {
        Interpolator interpolator;
        hla<K> hlaVarB = b();
        if (hlaVarB == null || hlaVarB.i() || (interpolator = hlaVarB.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    public float e() {
        if (this.b) {
            return 0.0f;
        }
        hla<K> hlaVarB = b();
        if (hlaVarB.i()) {
            return 0.0f;
        }
        return (this.d - hlaVarB.f()) / (hlaVarB.c() - hlaVarB.f());
    }

    public float f() {
        return this.d;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    @SuppressLint({"Range"})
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
        hla<K> hlaVarB = b();
        Interpolator interpolator = hlaVarB.e;
        A aI = (interpolator == null || hlaVarB.f == null) ? i(hlaVarB, d()) : j(hlaVarB, fE, interpolator.getInterpolation(fE), hlaVarB.f.getInterpolation(fE));
        this.f = aI;
        return aI;
    }

    public abstract A i(hla<K> hlaVar, float f2);

    public A j(hla<K> hlaVar, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public boolean k() {
        return this.e != null;
    }

    public void l() {
        if (vma.g()) {
            vma.b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).d();
        }
        if (vma.g()) {
            vma.c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public void m() {
        this.b = true;
    }

    public void n(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f2) {
        if (vma.g()) {
            vma.b("BaseKeyframeAnimation#setProgress");
        }
        if (this.c.isEmpty()) {
            if (vma.g()) {
                vma.c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f2 < g()) {
            f2 = g();
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.d) {
            if (vma.g()) {
                vma.c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.d = f2;
            if (this.c.d(f2)) {
                l();
            }
            if (vma.g()) {
                vma.c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    public void o(@Nullable y5b<A> y5bVar) {
        y5b<A> y5bVar2 = this.e;
        if (y5bVar2 != null) {
            y5bVar2.c(null);
        }
        this.e = y5bVar;
        if (y5bVar != null) {
            y5bVar.c(this);
        }
    }
}
