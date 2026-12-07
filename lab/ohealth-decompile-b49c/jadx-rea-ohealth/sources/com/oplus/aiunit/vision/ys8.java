package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.main.HealthCardViewV2;
import com.heytap.health.main.HealthFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class ys8 {
    public static final String e = HealthFragment.class.getSimpleName();
    public List<tx2> a = new ArrayList();
    public BaseFragment b;
    public Context c;
    public HealthCardViewV2 d;

    public final void a(Context context, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            viewGroup.addView(it.next().onCreateView(layoutInflaterFrom, (ViewGroup) viewGroup.getRootView()));
        }
    }

    public void b(BaseFragment baseFragment, ViewGroup viewGroup) {
        this.b = baseFragment;
        this.c = baseFragment.getContext();
        c();
        this.a.clear();
        viewGroup.removeAllViews();
        a(this.c, viewGroup);
        h();
        HealthCardViewV2 healthCardViewV2 = new HealthCardViewV2(this.b);
        this.d = healthCardViewV2;
        viewGroup.addView(healthCardViewV2);
        f2b.o(e, "child count:" + viewGroup.getChildCount());
    }

    public void c() {
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    public void d(boolean z) {
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onHiddenChanged(z);
        }
    }

    public void e() {
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    public void f() {
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    public void g() {
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    public void h() {
        Iterator<tx2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated();
        }
    }

    public void i(int... iArr) {
        this.d.f(iArr);
    }
}
