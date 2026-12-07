package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.gy4;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f2i extends gy4 implements gy4.a {
    public final LinkedList<gy4> l = new LinkedList<>();
    public int m = 0;
    public boolean n = false;
    public int o = 0;
    public Handler p;

    public final Handler A() {
        if (this.p == null) {
            this.p = new Handler(Looper.getMainLooper());
        }
        return this.p;
    }

    public void B(boolean z) {
        this.n = z;
    }

    @Override // com.oplus.aiunit.vision.gy4.a
    public void a(gy4 gy4Var, int i) {
        if (i != 1) {
            this.m++;
            if (this.n) {
                super.q(i);
                return;
            }
        } else if (gy4Var.p()) {
            t(true);
        }
        gy4Var.l();
        if (this.l.isEmpty()) {
            this.d = false;
            if (this.m != 0) {
                i = 3;
            }
            super.q(i);
            return;
        }
        if (this.o == 0) {
            z();
        } else {
            A().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.e2i
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.z();
                }
            }, this.o);
        }
    }

    @Override // com.oplus.aiunit.vision.gy4
    public synchronized void w() {
        if (this.d) {
            return;
        }
        this.d = true;
        if (!this.l.isEmpty()) {
            z();
        } else {
            this.d = false;
            super.q(1);
        }
    }

    public f2i y(gy4 gy4Var) {
        this.l.add(gy4Var);
        return this;
    }

    public final synchronized void z() {
        if (this.l.size() > 0) {
            gy4 gy4VarRemoveFirst = this.l.removeFirst();
            gy4VarRemoveFirst.s(this);
            gy4VarRemoveFirst.w();
        }
    }
}
