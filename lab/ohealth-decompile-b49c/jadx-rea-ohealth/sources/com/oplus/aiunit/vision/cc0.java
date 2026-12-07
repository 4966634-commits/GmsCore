package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.zb5;

/* loaded from: classes9.dex */
public class cc0 {
    public int a = 0;
    public int b = 0;

    public boolean a(MotionEvent motionEvent, zb5 zb5Var) throws Throwable {
        zb5 zb5Var2;
        if ((motionEvent.getSource() & 2) == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        long jNanoTime = System.nanoTime();
        synchronized (zb5Var) {
            try {
                if (action == 7) {
                    zb5Var2 = zb5Var;
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (x != this.a || y != this.b) {
                        b(zb5Var2, 4, x, y, 0, 0, jNanoTime);
                        this.a = x;
                        this.b = y;
                    }
                } else if (action != 8) {
                    zb5Var2 = zb5Var;
                } else {
                    try {
                        zb5Var2 = zb5Var;
                        b(zb5Var2, 3, 0, 0, (int) (-Math.signum(motionEvent.getAxisValue(10))), (int) (-Math.signum(motionEvent.getAxisValue(9))), jNanoTime);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                ec8.a.X().b();
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw th;
    }

    public final void b(zb5 zb5Var, int i, int i2, int i3, int i4, int i5, long j) {
        zb5.g gVarE = zb5Var.o.e();
        gVarE.a = j;
        gVarE.c = i2;
        gVarE.d = i3;
        gVarE.b = i;
        gVarE.e = i4;
        gVarE.f = i5;
        zb5Var.r.add(gVarE);
    }
}
