package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.sports.R$array;
import java.util.Locale;

/* loaded from: classes7.dex */
public class bac {
    public static final double[] d = {1.0d, 2.0d, 3.0d, 4.0d, 5.0d, 6.0d, 7.0d, 8.0d, 9.0d, 10.0d, 11.0d, 12.0d, 13.0d, 14.0d, 15.0d, 16.0d, 17.0d, 18.0d, 19.0d, 20.0d, 21.0975d, 42.195d};
    public Context a;
    public int b;
    public String[] c;

    public bac(Context context) {
        this.a = context;
        e();
    }

    public static double c(int i) {
        return d[i];
    }

    public static boolean f() {
        return bra.k("bo") || bra.k("ru") || bra.k("fil") || bra.k("km") || bra.k("ms");
    }

    public String a(int i) {
        Double dC = fwk.c(Double.valueOf(c(i)));
        if (!fwk.L() && i >= 20) {
            return String.format(Locale.getDefault(), "%#.4f", Double.valueOf(c(i)));
        }
        return yyk.h(dC);
    }

    public int b() {
        return this.b;
    }

    public String[] d() {
        return this.c;
    }

    public final void e() {
        this.b = d.length;
        String str = " " + cwk.c();
        this.c = this.a.getResources().getStringArray(fwk.L() ? R$array.sports_goal_mileage_mile_content_for_selector : R$array.sports_goal_mileage_content_for_selector);
        if (bra.l() || f()) {
            int length = this.c.length;
            if (fwk.L()) {
                this.c[length - 2] = "13.11 " + str;
                this.c[length - 1] = "26.22 " + str;
            } else {
                this.c[length - 2] = "21.0975 " + str;
                this.c[length - 1] = "42.195 " + str;
            }
        }
        int length2 = this.c.length - 2;
        for (int i = 0; i < length2; i++) {
            if (fwk.L()) {
                this.c[i] = yyk.h(Double.valueOf(Double.parseDouble(this.c[i]))) + str;
            } else {
                this.c[i] = yyk.i(Integer.parseInt(this.c[i])) + str;
            }
        }
    }
}
