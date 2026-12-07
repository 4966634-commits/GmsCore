package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.vision.w3l;

/* loaded from: classes9.dex */
public class zc2 extends w3l {
    public static final boolean u;
    public final int s;
    public yc2 t;

    public static class a extends w3l.c {
        public double S = 5.0d;
        public double T = 0.05d;
        public yc2 U;

        public a(yc2 yc2Var) {
            this.U = yc2Var;
        }

        public final void Q(int i) {
            int iY = y();
            if (iY == 0) {
                return;
            }
            float fD = this.U.d(i);
            boolean z = zc2.u;
            if (z) {
                Log.d("GradualStopOverScroller", this + "[ simulateSplineDistance = " + iY + " edgeDistance = " + fD + " ]");
            }
            if (fD != 0.0f && Math.abs(iY) <= Math.abs(fD)) {
                j(0.0f);
                R();
                return;
            }
            float fJ = this.U.j(i, iY);
            if (z) {
                Log.d("GradualStopOverScroller", this + "[ adaptDistance = " + fJ + " ]");
            }
            if (fJ != 0.0f) {
                j(fJ);
            }
        }

        public boolean R() {
            int iE = (int) this.U.e();
            if (zc2.u) {
                Log.d("GradualStopOverScroller", this + " childCenterDiff " + iE + " ]");
            }
            return L(0, iE, iE, true);
        }

        @Override // com.oplus.aiunit.vision.w3l.c
        public void p(int i, int i2, int i3, int i4, int i5) {
            super.p(i, i2, i3, i4, i5);
            Q(i4);
        }

        @Override // com.oplus.aiunit.vision.w3l.c
        public double s() {
            return this.T;
        }

        @Override // com.oplus.aiunit.vision.w3l.c
        public double x() {
            return this.S;
        }

        @Override // com.oplus.aiunit.vision.w3l.c
        public double z(float f) {
            return 1.0d;
        }
    }

    static {
        u = sd2.b || sd2.e("GradualStopOverScroller", 3);
    }

    public zc2(Context context, yc2 yc2Var) {
        super(context, null);
        this.s = 10000;
        this.t = yc2Var;
        this.a = new a(yc2Var);
        this.b = new a(yc2Var);
    }

    public boolean K(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int iE = (int) this.t.e();
        if (iE == 0) {
            return false;
        }
        if (u) {
            Log.d("GradualStopOverScroller", this + " childCenterDiff " + iE + " ]");
        }
        if (i == 0) {
            i3 = iE;
            i2 = 0;
            i5 = i3;
            i4 = 0;
        } else {
            i2 = iE;
            i3 = 0;
            i4 = i2;
            i5 = 0;
        }
        springBack(0, 0, i3, i5, i2, i4);
        return true;
    }
}
