package com.heytap.health.base.view.recyclercard;

import android.content.Context;
import android.database.Observable;
import android.util.SparseArray;
import android.view.View;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes8.dex */
public abstract class a {
    public C0326a i = new C0326a();
    public final String j = "Card";
    public SparseArray<View> k = new SparseArray<>();
    public boolean l = false;
    public boolean m = true;
    public View n;

    /* renamed from: com.heytap.health.base.view.recyclercard.a$a, reason: collision with other inner class name */
    public static class C0326a extends Observable<RecyclerCardController.d> {
        public boolean a(RecyclerCardController.d dVar) {
            synchronized (((Observable) this).mObservers) {
                try {
                    return ((Observable) this).mObservers.contains(dVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(a aVar, C0326a c0326a) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((RecyclerCardController.d) ((Observable) this).mObservers.get(size)).a(aVar, c0326a);
            }
        }
    }

    public final View a(View view, int i) {
        if (this.n != view) {
            this.n = view;
            this.k.clear();
            View viewFindViewById = this.n.findViewById(i);
            this.k.put(i, viewFindViewById);
            return viewFindViewById;
        }
        View view2 = this.k.get(i);
        if (view2 != null) {
            return view2;
        }
        View viewFindViewById2 = view.findViewById(i);
        this.k.put(i, viewFindViewById2);
        return viewFindViewById2;
    }

    public int b() {
        return 0;
    }

    public boolean c() {
        return this.m;
    }

    public boolean d() {
        return this.l;
    }

    public abstract int e();

    public void f(Context context, View view, View view2) {
    }

    public void g() {
        f2b.c("Card", "onDestory: " + getClass().getSimpleName());
    }

    public void h() {
        f2b.c("Card", "onHidden: " + getClass().getSimpleName());
        this.l = false;
    }

    public void i() {
        f2b.c("Card", "onShow: " + getClass().getSimpleName());
        this.l = true;
    }

    public void j(RecyclerCardController.d dVar) {
        if (this.i.a(dVar)) {
            return;
        }
        this.i.registerObserver(dVar);
    }

    public void k(Context context, View view) {
        f2b.c("Card", "renderView: " + getClass().getSimpleName());
    }

    public void l(boolean z) {
        if (this.m != z) {
            this.m = z;
            C0326a c0326a = this.i;
            c0326a.b(this, c0326a);
        }
    }

    public void m(RecyclerCardController.d dVar) {
        if (this.i.a(dVar)) {
            this.i.unregisterObserver(dVar);
        }
    }
}
