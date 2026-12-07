package com.oplus.aiunit.vision;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.oplus.aiunit.vision.yy3;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class tyg implements ComponentCallbacks2, xta {
    public static final xyg u = xyg.x0(Bitmap.class).R();
    public static final xyg v = xyg.x0(GifDrawable.class).R();
    public static final xyg w = xyg.y0(ta6.c).f0(Priority.LOW).o0(true);
    public final com.bumptech.glide.a i;
    public final Context j;
    public final qta k;

    @GuardedBy("this")
    public final yyg l;

    @GuardedBy("this")
    public final vyg m;

    @GuardedBy("this")
    public final lkm n;
    public final Runnable o;
    public final yy3 p;
    public final CopyOnWriteArrayList<syg<Object>> q;

    @GuardedBy("this")
    public xyg r;
    public boolean s;
    public boolean t;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tyg tygVar = tyg.this;
            tygVar.k.a(tygVar);
        }
    }

    public static class b extends uf4<View, Object> {
        public b(@NonNull View view) {
            super(view);
        }

        @Override // com.oplus.aiunit.vision.ikm
        public void f(@NonNull Object obj, @Nullable utn<? super Object> utnVar) {
        }

        @Override // com.oplus.aiunit.vision.ikm
        public void h(@Nullable Drawable drawable) {
        }

        @Override // com.oplus.aiunit.vision.uf4
        public void k(@Nullable Drawable drawable) {
        }
    }

    public class c implements yy3.a {

        @GuardedBy("RequestManager.this")
        public final yyg a;

        public c(@NonNull yyg yygVar) {
            this.a = yygVar;
        }

        @Override // com.oplus.aiunit.vision.yy3.a
        public void a(boolean z) {
            if (z) {
                synchronized (tyg.this) {
                    this.a.e();
                }
            }
        }
    }

    public tyg(@NonNull com.bumptech.glide.a aVar, @NonNull qta qtaVar, @NonNull vyg vygVar, @NonNull Context context) {
        this(aVar, qtaVar, vygVar, new yyg(), aVar.g(), context);
    }

    public synchronized void A() {
        this.l.d();
    }

    public synchronized void B() {
        this.l.f();
    }

    public synchronized void C(@NonNull xyg xygVar) {
        this.r = xygVar.clone().b();
    }

    public synchronized void D(@NonNull ikm<?> ikmVar, @NonNull gxg gxgVar) {
        this.n.j(ikmVar);
        this.l.g(gxgVar);
    }

    public synchronized boolean E(@NonNull ikm<?> ikmVar) {
        gxg request = ikmVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.l.a(request)) {
            return false;
        }
        this.n.k(ikmVar);
        ikmVar.a(null);
        return true;
    }

    public final void F(@NonNull ikm<?> ikmVar) {
        boolean zE = E(ikmVar);
        gxg request = ikmVar.getRequest();
        if (zE || this.i.p(ikmVar) || request == null) {
            return;
        }
        ikmVar.a(null);
        request.clear();
    }

    @NonNull
    @CheckResult
    public <ResourceType> hxg<ResourceType> b(@NonNull Class<ResourceType> cls) {
        return new hxg<>(this.i, this, cls, this.j);
    }

    @NonNull
    @CheckResult
    public hxg<Bitmap> e() {
        return b(Bitmap.class).a(u);
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> j() {
        return b(Drawable.class);
    }

    @NonNull
    @CheckResult
    public hxg<GifDrawable> k() {
        return b(GifDrawable.class).a(v);
    }

    public void l(@NonNull View view) {
        m(new b(view));
    }

    public void m(@Nullable ikm<?> ikmVar) {
        if (ikmVar == null) {
            return;
        }
        F(ikmVar);
    }

    public final synchronized void n() {
        try {
            Iterator<ikm<?>> it = this.n.e().iterator();
            while (it.hasNext()) {
                m(it.next());
            }
            this.n.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    @CheckResult
    public hxg<File> o() {
        return b(File.class).a(w);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.oplus.aiunit.vision.xta
    public synchronized void onDestroy() {
        this.n.onDestroy();
        n();
        this.l.b();
        this.k.b(this);
        this.k.b(this.p);
        e9o.x(this.o);
        this.i.s(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public synchronized void onStart() {
        B();
        this.n.onStart();
    }

    @Override // com.oplus.aiunit.vision.xta
    public synchronized void onStop() {
        try {
            this.n.onStop();
            if (this.t) {
                n();
            } else {
                A();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.s) {
            z();
        }
    }

    public List<syg<Object>> p() {
        return this.q;
    }

    public synchronized xyg q() {
        return this.r;
    }

    @NonNull
    public <T> wtn<?, T> r(Class<T> cls) {
        return this.i.i().e(cls);
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> s(@Nullable Drawable drawable) {
        return j().L0(drawable);
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> t(@Nullable Uri uri) {
        return j().M0(uri);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.l + ", treeNode=" + this.m + "}";
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> u(@Nullable File file) {
        return j().N0(file);
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> v(@Nullable @DrawableRes @RawRes Integer num) {
        return j().O0(num);
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> w(@Nullable Object obj) {
        return j().P0(obj);
    }

    @NonNull
    @CheckResult
    public hxg<Drawable> x(@Nullable String str) {
        return j().Q0(str);
    }

    public synchronized void y() {
        this.l.c();
    }

    public synchronized void z() {
        y();
        Iterator<tyg> it = this.m.a().iterator();
        while (it.hasNext()) {
            it.next().y();
        }
    }

    public tyg(com.bumptech.glide.a aVar, qta qtaVar, vyg vygVar, yyg yygVar, zy3 zy3Var, Context context) {
        this.n = new lkm();
        a aVar2 = new a();
        this.o = aVar2;
        this.i = aVar;
        this.k = qtaVar;
        this.m = vygVar;
        this.l = yygVar;
        this.j = context;
        yy3 yy3VarA = zy3Var.a(context.getApplicationContext(), new c(yygVar));
        this.p = yy3VarA;
        aVar.o(this);
        if (e9o.s()) {
            e9o.w(aVar2);
        } else {
            qtaVar.a(this);
        }
        qtaVar.a(yy3VarA);
        this.q = new CopyOnWriteArrayList<>(aVar.i().c());
        C(aVar.i().d());
    }
}
