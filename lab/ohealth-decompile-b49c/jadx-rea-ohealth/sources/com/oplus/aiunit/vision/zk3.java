package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.do2;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.HttpException;

/* loaded from: classes6.dex */
public final class zk3 extends do2.a {
    public static final do2.a a = new zk3();

    public static final class a<R> implements do2<R, CompletableFuture<R>> {
        public final Type a;

        /* renamed from: com.oplus.aiunit.vision.zk3$a$a, reason: collision with other inner class name */
        public class C0589a implements yo2<R> {
            public final CompletableFuture<R> i;

            public C0589a(CompletableFuture<R> completableFuture) {
                this.i = completableFuture;
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onFailure(bo2<R> bo2Var, Throwable th) {
                this.i.completeExceptionally(th);
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onResponse(bo2<R> bo2Var, f1h<R> f1hVar) {
                if (f1hVar.f()) {
                    this.i.complete(f1hVar.a());
                } else {
                    this.i.completeExceptionally(new HttpException(f1hVar));
                }
            }
        }

        public a(Type type) {
            this.a = type;
        }

        @Override // com.oplus.aiunit.vision.do2
        public Type a() {
            return this.a;
        }

        @Override // com.oplus.aiunit.vision.do2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> b(bo2<R> bo2Var) {
            b bVar = new b(bo2Var);
            bo2Var.h(new C0589a(bVar));
            return bVar;
        }
    }

    public static final class b<T> extends CompletableFuture<T> {
        public final bo2<?> i;

        public b(bo2<?> bo2Var) {
            this.i = bo2Var;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.i.cancel();
            }
            return super.cancel(z);
        }
    }

    public static final class c<R> implements do2<R, CompletableFuture<f1h<R>>> {
        public final Type a;

        public class a implements yo2<R> {
            public final CompletableFuture<f1h<R>> i;

            public a(CompletableFuture<f1h<R>> completableFuture) {
                this.i = completableFuture;
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onFailure(bo2<R> bo2Var, Throwable th) {
                this.i.completeExceptionally(th);
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onResponse(bo2<R> bo2Var, f1h<R> f1hVar) {
                this.i.complete(f1hVar);
            }
        }

        public c(Type type) {
            this.a = type;
        }

        @Override // com.oplus.aiunit.vision.do2
        public Type a() {
            return this.a;
        }

        @Override // com.oplus.aiunit.vision.do2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<f1h<R>> b(bo2<R> bo2Var) {
            b bVar = new b(bo2Var);
            bo2Var.h(new a(bVar));
            return bVar;
        }
    }

    @Override // com.oplus.aiunit.vision.do2.a
    public do2<?, ?> a(Type type, Annotation[] annotationArr, g3h g3hVar) {
        if (do2.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeB = do2.a.b(0, (ParameterizedType) type);
        if (do2.a.c(typeB) != f1h.class) {
            return new a(typeB);
        }
        if (typeB instanceof ParameterizedType) {
            return new c(do2.a.b(0, (ParameterizedType) typeB));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
