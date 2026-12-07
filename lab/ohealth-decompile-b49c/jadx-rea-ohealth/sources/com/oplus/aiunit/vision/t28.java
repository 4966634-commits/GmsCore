package com.oplus.aiunit.vision;

import android.R;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.ScalarSubscription;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class t28 {

    public static final class a<T, R> extends f28<R> {
        public final T j;
        public final g98<? super T, ? extends j4f<? extends R>> k;

        public a(T t, g98<? super T, ? extends j4f<? extends R>> g98Var) {
            this.j = t;
            this.k = g98Var;
        }

        @Override // com.oplus.aiunit.vision.f28
        public void x(itl<? super R> itlVar) {
            try {
                j4f<? extends R> j4fVarApply = this.k.apply(this.j);
                Objects.requireNonNull(j4fVarApply, "The mapper returned a null Publisher");
                j4f<? extends R> j4fVar = j4fVarApply;
                if (!(j4fVar instanceof gxl)) {
                    j4fVar.subscribe(itlVar);
                    return;
                }
                try {
                    Object obj = ((gxl) j4fVar).get();
                    if (obj == null) {
                        EmptySubscription.complete(itlVar);
                    } else {
                        itlVar.onSubscribe(new ScalarSubscription(itlVar, obj));
                    }
                } catch (Throwable th) {
                    u17.b(th);
                    EmptySubscription.error(th, itlVar);
                }
            } catch (Throwable th2) {
                u17.b(th2);
                EmptySubscription.error(th2, itlVar);
            }
        }
    }

    public static <T, U> f28<U> a(T t, g98<? super T, ? extends j4f<? extends U>> g98Var) {
        return gfh.o(new a(t, g98Var));
    }

    public static <T, R> boolean b(j4f<T> j4fVar, itl<? super R> itlVar, g98<? super T, ? extends j4f<? extends R>> g98Var) {
        if (!(j4fVar instanceof gxl)) {
            return false;
        }
        try {
            R.attr attrVar = (Object) ((gxl) j4fVar).get();
            if (attrVar == null) {
                EmptySubscription.complete(itlVar);
                return true;
            }
            try {
                j4f<? extends R> j4fVarApply = g98Var.apply(attrVar);
                Objects.requireNonNull(j4fVarApply, "The mapper returned a null Publisher");
                j4f<? extends R> j4fVar2 = j4fVarApply;
                if (j4fVar2 instanceof gxl) {
                    try {
                        Object obj = ((gxl) j4fVar2).get();
                        if (obj == null) {
                            EmptySubscription.complete(itlVar);
                            return true;
                        }
                        itlVar.onSubscribe(new ScalarSubscription(itlVar, obj));
                    } catch (Throwable th) {
                        u17.b(th);
                        EmptySubscription.error(th, itlVar);
                        return true;
                    }
                } else {
                    j4fVar2.subscribe(itlVar);
                }
                return true;
            } catch (Throwable th2) {
                u17.b(th2);
                EmptySubscription.error(th2, itlVar);
                return true;
            }
        } catch (Throwable th3) {
            u17.b(th3);
            EmptySubscription.error(th3, itlVar);
            return true;
        }
    }
}
