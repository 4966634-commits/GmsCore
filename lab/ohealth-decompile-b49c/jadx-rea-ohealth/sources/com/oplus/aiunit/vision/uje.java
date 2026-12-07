package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.collection.ArraySet;
import androidx.constraintlayout.motion.widget.Key;
import com.oplus.aiunit.vision.m63;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class uje implements m63.a {
    public final Context a;
    public HashMap<o41, we0> g;
    public HashMap<o41, xe0> h;
    public yvp j;
    public hy1 k;
    public final ArraySet<o41> b = new ArraySet<>(1);
    public final ArraySet<o41> c = new ArraySet<>(1);
    public boolean d = true;
    public boolean e = false;
    public boolean f = false;
    public m63 i = null;

    public uje(Context context) {
        this.a = context;
        o();
    }

    public static uje e(Context context) {
        return new uje(context);
    }

    public static String i(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "custom" : "alpha" : Key.ROTATION : "scale" : "position";
    }

    public final void A() {
        if (l75.a()) {
            l75.d("PhysicsWorld-Frame", "syncMoverChanging start ===========> mCurrentRunningBehaviors =:" + this.b.size());
        }
        Iterator<o41> it = this.b.iterator();
        while (it.hasNext()) {
            o41 next = it.next();
            if (next != null) {
                next.m();
                B(next);
                t(next);
                if (l75.a()) {
                    l75.d("PhysicsWorld-Frame", "updateBehavior : " + next);
                }
                if (next.t()) {
                    if (l75.b()) {
                        l75.c("syncMoverChanging : behavior is steady");
                    }
                    next.C();
                }
            }
        }
        this.d = this.b.isEmpty();
        if (l75.a()) {
            l75.d("PhysicsWorld-Frame", "syncMoverChanging end ===========> mCurrentRunningBehaviors =:" + this.b.size());
        }
        if (this.d) {
            u();
        } else {
            this.i.c();
        }
    }

    public void B(o41 o41Var) {
        o41Var.E();
    }

    public void a(o41 o41Var, we0 we0Var) {
        if (this.g == null) {
            this.g = new HashMap<>(1);
        }
        this.g.put(o41Var, we0Var);
    }

    public void b(o41 o41Var, xe0 xe0Var) {
        if (this.h == null) {
            this.h = new HashMap<>(1);
        }
        this.h.put(o41Var, xe0Var);
    }

    public <T extends o41> T c(T t) {
        Object obj;
        Object obj2;
        t.c(this);
        int i = 0;
        while (i < this.c.size()) {
            o41 o41VarValueAt = this.c.valueAt(i);
            if (o41VarValueAt != null && (obj = o41VarValueAt.n) != null && (obj2 = t.n) != null && obj == obj2 && o41VarValueAt.r() == t.r() && v(o41VarValueAt)) {
                i--;
            }
            i++;
        }
        this.c.add(t);
        if (l75.b()) {
            l75.c("addBehavior behavior =:" + t + ",mAllBehaviors.size =:" + this.c.size());
        }
        return t;
    }

    public final hy1 d(rxn rxnVar, int i) {
        hy1 hy1VarF = f(this.j.f().d(gk3.d(rxnVar.e.a), gk3.d(rxnVar.e.b)), 1, i, gk3.d(rxnVar.a), gk3.d(rxnVar.b), i(i));
        hy1VarF.e.f();
        hy1VarF.l(true);
        return hy1VarF;
    }

    @Override // com.oplus.aiunit.vision.m63.a
    public void doFrame(long j) {
        if (this.f) {
            return;
        }
        y();
    }

    public hy1 f(fbo fboVar, int i, int i2, float f, float f2, String str) {
        return this.j.a(fboVar, i, i2, f, f2, str);
    }

    public q3l g(t3l t3lVar) {
        return this.j.b(t3lVar);
    }

    public final void h() {
        this.j = new yvp();
        this.k = f(new fbo(), 0, 5, 0.0f, 0.0f, "Ground");
        if (l75.b()) {
            l75.c("createWorld : " + this);
        }
    }

    public boolean j(hy1 hy1Var) {
        if (hy1Var == null) {
            return false;
        }
        this.j.c(hy1Var);
        return true;
    }

    public boolean k(q3l q3lVar) {
        this.j.d(q3lVar);
        return true;
    }

    public hy1 l() {
        return this.k;
    }

    public hy1 m(rxn rxnVar, int i) {
        hy1 hy1Var;
        if (l75.b()) {
            l75.c("getOrCreatePropertyBody : uiItem =:" + rxnVar + ",propertyType =:" + i);
        }
        Iterator<o41> it = this.c.iterator();
        while (it.hasNext()) {
            o41 next = it.next();
            rxn rxnVar2 = next.j;
            if (rxnVar2 != null && rxnVar2 == rxnVar && (hy1Var = next.k) != null && hy1Var.g() == i) {
                return next.k;
            }
        }
        return d(rxnVar, i);
    }

    public rxn n(Object obj) {
        Object obj2;
        if (l75.b()) {
            l75.c("getOrCreateUIItem : target =:" + obj);
        }
        Iterator<o41> it = this.c.iterator();
        while (it.hasNext()) {
            rxn rxnVar = it.next().j;
            if (rxnVar != null && (obj2 = rxnVar.c) != null && obj != null && obj2 == obj) {
                return rxnVar;
            }
        }
        if (!(obj instanceof View)) {
            return obj instanceof rxn ? (rxn) obj : new rxn().b(0.0f, 0.0f);
        }
        View view = (View) obj;
        rxn rxnVarB = new rxn(obj).b(view.getMeasuredWidth(), view.getMeasuredHeight());
        rxnVarB.c(view.getX(), view.getY());
        rxnVarB.d(view.getScaleX(), view.getScaleY());
        return rxnVarB;
    }

    public final void o() {
        m63 m63Var = new m63();
        this.i = m63Var;
        m63Var.d(this);
        p();
        h();
    }

    public final void p() {
        gk3.e(this.a.getResources().getDisplayMetrics().density);
        Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            gk3.f(1.0f / defaultDisplay.getRefreshRate());
        }
        if (l75.b()) {
            l75.c("initConfig : sPhysicalSizeToPixelsRatio =:" + gk3.c + ",sSteadyAccuracy =:" + gk3.b + ",sRefreshRate =:" + gk3.a);
        }
    }

    public boolean q() {
        return this.e;
    }

    public final void r(o41 o41Var) {
        we0 we0Var;
        HashMap<o41, we0> map = this.g;
        if (map == null || (we0Var = map.get(o41Var)) == null) {
            return;
        }
        we0Var.onAnimationEnd(o41Var);
    }

    public final void s(o41 o41Var) {
        we0 we0Var;
        HashMap<o41, we0> map = this.g;
        if (map == null || (we0Var = map.get(o41Var)) == null) {
            return;
        }
        we0Var.onAnimationStart(o41Var);
    }

    public final void t(o41 o41Var) {
        xe0 xe0Var;
        HashMap<o41, xe0> map = this.h;
        if (map == null || (xe0Var = map.get(o41Var)) == null) {
            return;
        }
        xe0Var.onAnimationUpdate(o41Var);
    }

    public final void u() {
        if (this.e) {
            this.i.e();
            this.e = false;
        }
    }

    public boolean v(o41 o41Var) {
        if (o41Var == null) {
            return false;
        }
        boolean zRemove = this.c.remove(o41Var);
        if (l75.b()) {
            l75.c("removeBehavior behavior =:" + o41Var + ",removed =:" + zRemove);
        }
        if (zRemove) {
            o41Var.z();
        }
        return zRemove;
    }

    public final void w() {
        if (this.e) {
            return;
        }
        this.i.c();
        this.e = true;
    }

    public void x(o41 o41Var) {
        Object obj;
        Object obj2;
        hy1 hy1Var;
        hy1 hy1Var2;
        if (this.f) {
            return;
        }
        if (this.b.contains(o41Var) && this.e) {
            return;
        }
        if (l75.b()) {
            l75.c("startBehavior behavior =:" + o41Var);
        }
        int i = 0;
        while (i < this.b.size()) {
            o41 o41VarValueAt = this.b.valueAt(i);
            if (o41VarValueAt != null && (obj = o41VarValueAt.n) != null && (obj2 = o41Var.n) != null && obj == obj2 && (hy1Var = o41VarValueAt.k) != null && (hy1Var2 = o41Var.k) != null && hy1Var == hy1Var2 && o41VarValueAt.C()) {
                i--;
            }
            i++;
        }
        this.b.add(o41Var);
        this.d = false;
        w();
        s(o41Var);
    }

    public final void y() {
        this.j.i(gk3.a);
        A();
    }

    public void z(o41 o41Var) {
        this.b.remove(o41Var);
        if (l75.b()) {
            l75.c("stopBehavior behavior =:" + o41Var + ",mCurrentRunningBehaviors.size() =:" + this.b.size());
        }
        r(o41Var);
    }
}
