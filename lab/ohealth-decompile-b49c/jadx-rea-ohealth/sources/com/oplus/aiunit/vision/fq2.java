package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* loaded from: classes7.dex */
public class fq2 {
    public static final int[] d = {50, 100, 150, 200, 250, 300, 350, 400, 500, 600, TypedValues.TransitionType.TYPE_DURATION, 800, 900, 1000};
    public Context a;
    public int b;
    public String[] c;

    public fq2(Context context) {
        this.a = context;
        e();
    }

    public static int a(int i) {
        return d[i];
    }

    public String b(int i) {
        return yyk.i(a(i));
    }

    public int c() {
        return this.b;
    }

    public String[] d() {
        return this.c;
    }

    @SuppressLint({"DefaultLocale"})
    public final void e() {
        int[] iArr = d;
        this.b = iArr.length;
        this.c = new String[iArr.length];
        int i = 0;
        String strB = cwk.b(0);
        while (true) {
            String[] strArr = this.c;
            if (i >= strArr.length) {
                return;
            }
            strArr[i] = String.format("%d %s", Integer.valueOf(d[i]), strB);
            i++;
        }
    }
}
