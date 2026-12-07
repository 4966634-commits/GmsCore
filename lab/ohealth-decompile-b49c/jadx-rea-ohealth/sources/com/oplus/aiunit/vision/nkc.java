package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class nkc<Model, Data> implements rcc<Model, Data> {
    public final List<rcc<Model, Data>> a;
    public final Pools.Pool<List<Throwable>> b;

    public static class a<Data> implements fy4<Data>, fy4.a<Data> {
        public final List<fy4<Data>> i;
        public final Pools.Pool<List<Throwable>> j;
        public int k;
        public Priority l;
        public fy4.a<? super Data> m;

        @Nullable
        public List<Throwable> n;
        public boolean o;

        public a(@NonNull List<fy4<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.j = pool;
            pse.c(list);
            this.i = list;
            this.k = 0;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<Data> a() {
            return this.i.get(0).a();
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public DataSource b() {
            return this.i.get(0).b();
        }

        @Override // com.oplus.aiunit.vision.fy4.a
        public void c(@Nullable Data data) {
            if (data != null) {
                this.m.c(data);
            } else {
                f();
            }
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cancel() {
            this.o = true;
            Iterator<fy4<Data>> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cleanup() {
            List<Throwable> list = this.n;
            if (list != null) {
                this.j.release(list);
            }
            this.n = null;
            Iterator<fy4<Data>> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().cleanup();
            }
        }

        @Override // com.oplus.aiunit.vision.fy4.a
        public void d(@NonNull Exception exc) {
            ((List) pse.d(this.n)).add(exc);
            f();
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super Data> aVar) {
            this.l = priority;
            this.m = aVar;
            this.n = this.j.acquire();
            this.i.get(this.k).e(priority, this);
            if (this.o) {
                cancel();
            }
        }

        public final void f() {
            if (this.o) {
                return;
            }
            if (this.k < this.i.size() - 1) {
                this.k++;
                e(this.l, this.m);
            } else {
                pse.d(this.n);
                this.m.d(new GlideException("Fetch failed", new ArrayList(this.n)));
            }
        }
    }

    public nkc(@NonNull List<rcc<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.a = list;
        this.b = pool;
    }

    @Override // com.oplus.aiunit.vision.rcc
    public rcc.a<Data> a(@NonNull Model model, int i, int i2, @NonNull npd npdVar) {
        rcc.a<Data> aVarA;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        nka nkaVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            rcc<Model, Data> rccVar = this.a.get(i3);
            if (rccVar.b(model) && (aVarA = rccVar.a(model, i, i2, npdVar)) != null) {
                nkaVar = aVarA.a;
                arrayList.add(aVarA.c);
            }
        }
        if (arrayList.isEmpty() || nkaVar == null) {
            return null;
        }
        return new rcc.a<>(nkaVar, new a(arrayList, this.b));
    }

    @Override // com.oplus.aiunit.vision.rcc
    public boolean b(@NonNull Model model) {
        Iterator<rcc<Model, Data>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }
}
