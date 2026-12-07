package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import com.oplus.aiunit.vision.zb5;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class uc0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a(MotionEvent motionEvent, zb5 zb5Var) throws Throwable {
        Throwable th;
        int i;
        zb5 zb5Var2 = zb5Var;
        int action = motionEvent.getAction() & 255;
        int action2 = (motionEvent.getAction() & 65280) >> 8;
        int pointerId = motionEvent.getPointerId(action2);
        long jNanoTime = System.nanoTime();
        synchronized (zb5Var) {
            try {
                try {
                    switch (action) {
                        case 0:
                        case 5:
                            int i2 = zb5Var2.i();
                            if (i2 < 20) {
                                zb5Var2.y[i2] = pointerId;
                                int x = (int) motionEvent.getX(action2);
                                int y = (int) motionEvent.getY(action2);
                                int iD = d(motionEvent.getButtonState());
                                if (iD != -1) {
                                    i = iD;
                                    b(zb5Var2, 0, x, y, i2, i, jNanoTime);
                                } else {
                                    i = iD;
                                }
                                zb5Var2.s[i2] = x;
                                zb5Var2.t[i2] = y;
                                zb5Var2.u[i2] = 0;
                                zb5Var2.v[i2] = 0;
                                zb5Var2.w[i2] = i != -1;
                                zb5Var2.x[i2] = i;
                                zb5Var2.z[i2] = motionEvent.getPressure(action2);
                            }
                            ec8.a.X().b();
                            return;
                        case 1:
                        case 3:
                        case 4:
                        case 6:
                            int iK = zb5Var2.k(pointerId);
                            if (iK != -1 && iK < 20) {
                                zb5Var2.y[iK] = -1;
                                int x2 = (int) motionEvent.getX(action2);
                                int y2 = (int) motionEvent.getY(action2);
                                int i3 = zb5Var2.x[iK];
                                if (i3 != -1) {
                                    if (action != 3) {
                                        try {
                                            b(zb5Var, 1, x2, y2, iK, i3, jNanoTime);
                                            zb5Var2 = zb5Var;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            break;
                                        }
                                    } else {
                                        b(zb5Var, 5, x2, y2, iK, i3, jNanoTime);
                                        zb5Var2 = zb5Var;
                                    }
                                }
                                zb5Var2.s[iK] = x2;
                                zb5Var2.t[iK] = y2;
                                zb5Var2.u[iK] = 0;
                                zb5Var2.v[iK] = 0;
                                zb5Var2.w[iK] = false;
                                zb5Var2.x[iK] = 0;
                                zb5Var2.z[iK] = 0.0f;
                                if (action == 3) {
                                    Arrays.fill(zb5Var2.y, -1);
                                    Arrays.fill(zb5Var2.w, false);
                                }
                            }
                            ec8.a.X().b();
                            return;
                        case 2:
                            int pointerCount = motionEvent.getPointerCount();
                            for (int i4 = 0; i4 < pointerCount; i4++) {
                                int pointerId2 = motionEvent.getPointerId(i4);
                                int x3 = (int) motionEvent.getX(i4);
                                int y3 = (int) motionEvent.getY(i4);
                                int iK2 = zb5Var2.k(pointerId2);
                                if (iK2 != -1) {
                                    if (iK2 >= 20) {
                                        ec8.a.X().b();
                                        return;
                                    }
                                    int i5 = zb5Var2.x[iK2];
                                    if (i5 != -1) {
                                        long j = jNanoTime;
                                        b(zb5Var2, 2, x3, y3, iK2, i5, j);
                                        zb5Var2 = zb5Var;
                                        jNanoTime = j;
                                    } else {
                                        long j2 = jNanoTime;
                                        zb5Var2 = zb5Var;
                                        b(zb5Var2, 4, x3, y3, iK2, 0, j2);
                                        jNanoTime = j2;
                                    }
                                    int[] iArr = zb5Var2.u;
                                    int[] iArr2 = zb5Var2.s;
                                    iArr[iK2] = x3 - iArr2[iK2];
                                    int[] iArr3 = zb5Var2.v;
                                    int[] iArr4 = zb5Var2.t;
                                    iArr3[iK2] = y3 - iArr4[iK2];
                                    iArr2[iK2] = x3;
                                    iArr4[iK2] = y3;
                                    zb5Var2.z[iK2] = motionEvent.getPressure(i4);
                                }
                            }
                            ec8.a.X().b();
                            return;
                        default:
                            ec8.a.X().b();
                            return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            th = th;
            throw th;
        }
    }

    public final void b(zb5 zb5Var, int i, int i2, int i3, int i4, int i5, long j) {
        zb5.g gVarE = zb5Var.o.e();
        gVarE.a = j;
        gVarE.h = i4;
        gVarE.c = i2;
        gVarE.d = i3;
        gVarE.b = i;
        gVarE.g = i5;
        zb5Var.r.add(gVarE);
    }

    public boolean c(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch");
    }

    public final int d(int i) {
        if (i == 0 || i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        return i == 16 ? 4 : -1;
    }
}
