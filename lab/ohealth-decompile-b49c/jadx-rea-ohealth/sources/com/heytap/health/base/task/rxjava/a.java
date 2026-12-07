package com.heytap.health.base.task.rxjava;

import android.text.TextUtils;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fr3;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j7e;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.sk3;
import com.oplus.aiunit.vision.yib;
import java.util.Objects;

/* loaded from: classes8.dex */
public class a {
    public static /* synthetic */ eli a(lki lkiVar, eli eliVar) {
        return new C0324a(eliVar);
    }

    public static /* synthetic */ bl3 b(sk3 sk3Var, bl3 bl3Var) {
        return new C0324a(bl3Var);
    }

    public static /* synthetic */ void d(boolean z, Throwable th) throws Throwable {
        if (!TextUtils.isEmpty(th.getMessage())) {
            f2b.h("RxJava3Config", "RxJavaPlugins error:" + th.getMessage(), th);
        }
        if (z) {
            throw th;
        }
    }

    public static /* synthetic */ ijb h(yib yibVar, ijb ijbVar) {
        return new C0324a(ijbVar);
    }

    public static /* synthetic */ itl[] i(j7e j7eVar, itl[] itlVarArr) {
        itl[] itlVarArr2 = new itl[itlVarArr.length];
        for (int i = 0; i < itlVarArr.length; i++) {
            itlVarArr2[i] = new C0324a(itlVarArr[i]);
        }
        return itlVarArr2;
    }

    public static /* synthetic */ bed j(ocd ocdVar, bed bedVar) {
        return new C0324a(bedVar);
    }

    public static /* synthetic */ itl k(f28 f28Var, itl itlVar) {
        return new C0324a(itlVar);
    }

    public static void l() {
        final boolean z = fr3.a;
        gfh.F(new a04() { // from class: com.oplus.aiunit.vision.afh
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                com.heytap.health.base.task.rxjava.a.d(z, (Throwable) obj);
            }
        });
        if (z) {
            gfh.L(new mk1() { // from class: com.oplus.aiunit.vision.bfh
                @Override // com.oplus.aiunit.vision.mk1
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.base.task.rxjava.a.j((ocd) obj, (bed) obj2);
                }
            });
            gfh.J(new mk1() { // from class: com.oplus.aiunit.vision.cfh
                @Override // com.oplus.aiunit.vision.mk1
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.base.task.rxjava.a.k((f28) obj, (itl) obj2);
                }
            });
            gfh.I(new mk1() { // from class: com.oplus.aiunit.vision.dfh
                @Override // com.oplus.aiunit.vision.mk1
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.base.task.rxjava.a.b((sk3) obj, (bl3) obj2);
                }
            });
            gfh.K(new mk1() { // from class: com.oplus.aiunit.vision.efh
                @Override // com.oplus.aiunit.vision.mk1
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.base.task.rxjava.a.h((yib) obj, (ijb) obj2);
                }
            });
            gfh.N(new mk1() { // from class: com.oplus.aiunit.vision.ffh
                @Override // com.oplus.aiunit.vision.mk1
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.base.task.rxjava.a.a((lki) obj, (eli) obj2);
                }
            });
            gfh.M(new mk1() { // from class: com.oplus.aiunit.vision.weh
                @Override // com.oplus.aiunit.vision.mk1
                public final Object apply(Object obj, Object obj2) {
                    return com.heytap.health.base.task.rxjava.a.i((j7e) obj, (itl[]) obj2);
                }
            });
        }
    }

    public static void m() {
        n();
        l();
        gfh.l();
    }

    public static void n() {
        gfh.G(new g98() { // from class: com.oplus.aiunit.vision.veh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return oz8.a((fqh) obj, "RI");
            }
        });
        gfh.E(new g98() { // from class: com.oplus.aiunit.vision.xeh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return oz8.a((fqh) obj, "RC");
            }
        });
        gfh.O(new g98() { // from class: com.oplus.aiunit.vision.yeh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return oz8.a((fqh) obj, "RS");
            }
        });
        gfh.H(new g98() { // from class: com.oplus.aiunit.vision.zeh
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return oz8.a((fqh) obj, "RN");
            }
        });
    }

    /* renamed from: com.heytap.health.base.task.rxjava.a$a, reason: collision with other inner class name */
    public static final class C0324a implements bed, itl, bl3, ijb, eli {
        public final Object i;
        public final RxJavaRootCause j;

        public C0324a(Object obj) {
            Objects.requireNonNull(obj, "wrapper is null");
            this.i = obj;
            this.j = new RxJavaRootCause("The Root Cause is here，Look at below caller Stack Trace !!");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            Object obj = this.i;
            if (obj instanceof bed) {
                ((bed) obj).onComplete();
                return;
            }
            if (obj instanceof itl) {
                ((itl) obj).onComplete();
                return;
            }
            if (obj instanceof bl3) {
                ((bl3) obj).onComplete();
            } else {
                if (obj instanceof ijb) {
                    ((ijb) obj).onComplete();
                    return;
                }
                throw new RuntimeException("Not Handle onComplete for " + this.i.getClass());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            th.setStackTrace(this.j.getStackTrace());
            Object obj = this.i;
            if (obj instanceof bed) {
                ((bed) obj).onError(th);
                return;
            }
            if (obj instanceof itl) {
                ((itl) obj).onError(th);
                return;
            }
            if (obj instanceof bl3) {
                ((bl3) obj).onError(th);
                return;
            }
            if (obj instanceof ijb) {
                ((ijb) obj).onError(th);
            } else {
                if (obj instanceof eli) {
                    ((eli) obj).onError(th);
                    return;
                }
                throw new RuntimeException("Not Handle onError for " + this.i.getClass());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(Object obj) {
            Object obj2 = this.i;
            if (obj2 instanceof bed) {
                ((bed) obj2).onNext(obj);
            } else {
                if (obj2 instanceof itl) {
                    ((itl) obj2).onNext(obj);
                    return;
                }
                throw new RuntimeException("Not Handle onNext for " + this.i.getClass());
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            Object obj = this.i;
            if (obj instanceof bed) {
                ((bed) obj).onSubscribe(aVar);
                return;
            }
            if (obj instanceof bl3) {
                ((bl3) obj).onSubscribe(aVar);
                return;
            }
            if (obj instanceof ijb) {
                ((ijb) obj).onSubscribe(aVar);
            } else {
                if (obj instanceof eli) {
                    ((eli) obj).onSubscribe(aVar);
                    return;
                }
                throw new RuntimeException("Not Handle onSubscribe for " + this.i.getClass());
            }
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(Object obj) {
            Object obj2 = this.i;
            if (obj2 instanceof ijb) {
                ((ijb) obj2).onSuccess(obj);
            } else {
                if (obj2 instanceof eli) {
                    ((eli) obj2).onSuccess(obj);
                    return;
                }
                throw new RuntimeException("Not Handle onSuccess for " + this.i.getClass());
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            Object obj = this.i;
            if (obj instanceof itl) {
                ((itl) obj).onSubscribe(ktlVar);
                return;
            }
            throw new RuntimeException("Not Handle onSubscribe for " + this.i.getClass());
        }
    }
}
