package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;

/* loaded from: classes3.dex */
public abstract class okm<A extends a.b, ResultT> {

    @Nullable
    public final Feature[] a;
    public final boolean b;
    public final int c;

    public static class a<A extends a.b, ResultT> {
        public yug a;
        public Feature[] c;
        public boolean b = true;
        public int d = 0;

        public /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public okm<A, ResultT> a() {
            ise.b(this.a != null, "execute parameter required");
            return new aeq(this, this.c, this.b, this.d);
        }

        @NonNull
        public a<A, ResultT> b(@NonNull yug<A, nlm<ResultT>> yugVar) {
            this.a = yugVar;
            return this;
        }

        @NonNull
        public a<A, ResultT> c(boolean z) {
            this.b = z;
            return this;
        }

        @NonNull
        public a<A, ResultT> d(@NonNull Feature... featureArr) {
            this.c = featureArr;
            return this;
        }

        @NonNull
        public a<A, ResultT> e(int i) {
            this.d = i;
            return this;
        }

        public final /* synthetic */ yug f() {
            return this.a;
        }
    }

    public okm(@Nullable Feature[] featureArr, boolean z, int i) {
        this.a = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    @NonNull
    public static <A extends a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    public abstract void b(@NonNull A a2, @NonNull nlm<ResultT> nlmVar) throws RemoteException;

    public boolean c() {
        return this.b;
    }

    @Nullable
    public final Feature[] d() {
        return this.a;
    }

    public final int e() {
        return this.c;
    }
}
