package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.heytap.health.base.base.BaseFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class lf9 {
    public Context a;
    public BaseFragment b;
    public ViewGroup c;
    public List<nf9> d = new ArrayList();

    public lf9(@NonNull BaseFragment baseFragment, @NonNull ViewGroup viewGroup) {
        this.b = baseFragment;
        this.a = baseFragment.getContext();
        this.c = viewGroup;
        a();
    }

    public final void a() {
        this.d.add(new xv4(this.a));
        this.d.add(new ho(this.a));
    }

    public List<nf9> b() {
        return this.d;
    }

    public void c() {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void d(boolean z) {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c(z);
        }
    }

    public void e() {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public void f() {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public void g() {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    public void h() {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().h();
        }
    }

    public void i() {
        Iterator<nf9> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
    }
}
