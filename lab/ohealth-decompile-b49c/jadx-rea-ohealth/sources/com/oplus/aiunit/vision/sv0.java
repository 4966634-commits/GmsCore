package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class sv0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements xv0<T> {
        public final /* synthetic */ dl3 a;

        /* renamed from: com.oplus.aiunit.vision.sv0$a$a, reason: collision with other inner class name */
        public class C0560a implements wdd<T> {
            public final /* synthetic */ ocd i;

            public C0560a(ocd ocdVar) {
                this.i = ocdVar;
            }

            @Override // com.oplus.aiunit.vision.wdd
            public io.reactivex.rxjava3.disposables.a b(a04<? super T> a04Var, a04<? super Throwable> a04Var2) {
                return new autodispose2.b(this.i, a.this.a).b(a04Var, a04Var2);
            }

            @Override // com.oplus.aiunit.vision.wdd
            public io.reactivex.rxjava3.disposables.a c() {
                return new autodispose2.b(this.i, a.this.a).c();
            }

            @Override // com.oplus.aiunit.vision.wdd
            public io.reactivex.rxjava3.disposables.a d(a04<? super T> a04Var) {
                return new autodispose2.b(this.i, a.this.a).d(a04Var);
            }

            @Override // com.oplus.aiunit.vision.wdd
            public void subscribe(bed<? super T> bedVar) {
                new autodispose2.b(this.i, a.this.a).subscribe(bedVar);
            }
        }

        public class b implements mli<T> {
            public final /* synthetic */ lki i;

            public b(lki lkiVar) {
                this.i = lkiVar;
            }

            @Override // com.oplus.aiunit.vision.mli
            public void a(eli<? super T> eliVar) {
                new aw0(this.i, a.this.a).a(eliVar);
            }

            @Override // com.oplus.aiunit.vision.mli
            public io.reactivex.rxjava3.disposables.a b(a04<? super T> a04Var, a04<? super Throwable> a04Var2) {
                return new aw0(this.i, a.this.a).b(a04Var, a04Var2);
            }
        }

        public a(dl3 dl3Var) {
            this.a = dl3Var;
        }

        @Override // com.oplus.aiunit.vision.rcd
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public wdd<T> b(ocd<T> ocdVar) {
            return !zv0.c ? new autodispose2.b(ocdVar, this.a) : new C0560a(ocdVar);
        }

        @Override // com.oplus.aiunit.vision.nki
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public mli<T> a(lki<T> lkiVar) {
            return !zv0.c ? new aw0(lkiVar, this.a) : new b(lkiVar);
        }
    }

    public static <T> xv0<T> a(dl3 dl3Var) {
        bw0.a(dl3Var, "scope == null");
        return new a(dl3Var);
    }

    public static <T> xv0<T> b(msh mshVar) {
        bw0.a(mshVar, "provider == null");
        return a(qsh.b(mshVar));
    }
}
