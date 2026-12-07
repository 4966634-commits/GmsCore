package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.do2;
import com.oplus.aiunit.vision.lc5;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;
import retrofit2.Utils;

/* loaded from: classes6.dex */
public final class lc5 extends do2.a {
    public final Executor a;

    public class a implements do2<Object, bo2<?>> {
        public final /* synthetic */ Type a;
        public final /* synthetic */ Executor b;

        public a(Type type, Executor executor) {
            this.a = type;
            this.b = executor;
        }

        @Override // com.oplus.aiunit.vision.do2
        public Type a() {
            return this.a;
        }

        @Override // com.oplus.aiunit.vision.do2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public bo2<Object> b(bo2<Object> bo2Var) {
            Executor executor = this.b;
            return executor == null ? bo2Var : new b(executor, bo2Var);
        }
    }

    public static final class b<T> implements bo2<T> {
        public final Executor i;
        public final bo2<T> j;

        public class a implements yo2<T> {
            public final /* synthetic */ yo2 i;

            public a(yo2 yo2Var) {
                this.i = yo2Var;
            }

            public static /* synthetic */ void b(a aVar, yo2 yo2Var, f1h f1hVar) {
                if (b.this.j.isCanceled()) {
                    yo2Var.onFailure(b.this, new IOException("Canceled"));
                } else {
                    yo2Var.onResponse(b.this, f1hVar);
                }
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onFailure(bo2<T> bo2Var, final Throwable th) {
                Executor executor = b.this.i;
                final yo2 yo2Var = this.i;
                executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.nc5
                    @Override // java.lang.Runnable
                    public final void run() {
                        yo2Var.onFailure(lc5.b.this, th);
                    }
                });
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onResponse(bo2<T> bo2Var, final f1h<T> f1hVar) {
                Executor executor = b.this.i;
                final yo2 yo2Var = this.i;
                executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.mc5
                    @Override // java.lang.Runnable
                    public final void run() {
                        lc5.b.a.b(this.i, yo2Var, f1hVar);
                    }
                });
            }
        }

        public b(Executor executor, bo2<T> bo2Var) {
            this.i = executor;
            this.j = bo2Var;
        }

        @Override // com.oplus.aiunit.vision.bo2
        public void cancel() {
            this.j.cancel();
        }

        @Override // com.oplus.aiunit.vision.bo2
        public f1h<T> execute() throws IOException {
            return this.j.execute();
        }

        @Override // com.oplus.aiunit.vision.bo2
        public void h(yo2<T> yo2Var) {
            Objects.requireNonNull(yo2Var, "callback == null");
            this.j.h(new a(yo2Var));
        }

        @Override // com.oplus.aiunit.vision.bo2
        public boolean isCanceled() {
            return this.j.isCanceled();
        }

        @Override // com.oplus.aiunit.vision.bo2
        public Request request() {
            return this.j.request();
        }

        @Override // com.oplus.aiunit.vision.bo2
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public bo2<T> m4853clone() {
            return new b(this.i, this.j.m4853clone());
        }
    }

    public lc5(Executor executor) {
        this.a = executor;
    }

    @Override // com.oplus.aiunit.vision.do2.a
    public do2<?, ?> a(Type type, Annotation[] annotationArr, g3h g3hVar) {
        if (do2.a.c(type) != bo2.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(Utils.g(0, (ParameterizedType) type), Utils.l(annotationArr, zqi.class) ? null : this.a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
