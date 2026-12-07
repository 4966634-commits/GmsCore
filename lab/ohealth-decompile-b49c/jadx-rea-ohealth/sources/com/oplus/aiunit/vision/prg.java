package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public class prg<A extends a.b, L> {

    @NonNull
    public final lrg<A, L> a;

    @NonNull
    public final x1o b;

    @NonNull
    public final Runnable c;

    public static class a<A extends a.b, L> {
        public yug a;
        public yug b;
        public twa d;
        public Feature[] e;
        public int g;
        public Runnable c = new Runnable() { // from class: com.oplus.aiunit.vision.udq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        };
        public boolean f = true;

        public /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public prg<A, L> a() {
            ise.b(this.a != null, "Must set register function");
            ise.b(this.b != null, "Must set unregister function");
            ise.b(this.d != null, "Must set holder");
            return new prg<>(new sdq(this, this.d, this.e, this.f, this.g), new tdq(this, (twa.a) ise.m(this.d.b(), "Key must not be null")), this.c, null);
        }

        @NonNull
        public a<A, L> b(@NonNull yug<A, nlm<Void>> yugVar) {
            this.a = yugVar;
            return this;
        }

        @NonNull
        public a<A, L> c(boolean z) {
            this.f = z;
            return this;
        }

        @NonNull
        public a<A, L> d(@NonNull Feature... featureArr) {
            this.e = featureArr;
            return this;
        }

        @NonNull
        public a<A, L> e(int i) {
            this.g = i;
            return this;
        }

        @NonNull
        public a<A, L> f(@NonNull yug<A, nlm<Boolean>> yugVar) {
            this.b = yugVar;
            return this;
        }

        @NonNull
        public a<A, L> g(@NonNull twa<L> twaVar) {
            this.d = twaVar;
            return this;
        }

        public final /* synthetic */ yug h() {
            return this.a;
        }

        public final /* synthetic */ yug i() {
            return this.b;
        }
    }

    public /* synthetic */ prg(lrg lrgVar, x1o x1oVar, Runnable runnable, byte[] bArr) {
        this.a = lrgVar;
        this.b = x1oVar;
        this.c = runnable;
    }

    @NonNull
    public static <A extends a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
