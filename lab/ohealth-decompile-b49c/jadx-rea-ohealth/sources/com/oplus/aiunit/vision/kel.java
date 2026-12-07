package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.UserInfo;

/* loaded from: classes11.dex */
public class kel {
    public static double a(int i) {
        double d;
        double d2;
        if (i < 150) {
            d = i;
            d2 = 0.48d;
        } else {
            if (i >= 150 && i < 166) {
                double d3 = i;
                return ((0.0025d * d3) + 0.145d) * d3;
            }
            if (i < 166 || i >= 185) {
                return 110.0d;
            }
            d = i;
            d2 = 0.56d;
        }
        return d * d2;
    }

    public static double b(int i, int i2, int i3, long j, int i4, double d) {
        double dE = e(i, i2, j, i4);
        if (i4 != -1 && i4 != 0 && i4 != 1) {
            return i4 != 2 ? i4 != 3 ? i4 != 5 ? i4 != 7 ? (dE * i3) / 2.0d : dE * i3 * 2.6d : (d / 10.0d) * i3 * 0.04d : i3 * 0.1d : dE * i3;
        }
        return (dE * i3) / 2.0d;
    }

    public static double c(long j, int i, double d) {
        return b(2, Integer.parseInt(hnh.l().u("user_metric_height", UserInfo.HEIGHT_DEFAULT)) / 10, Integer.parseInt(hnh.l().u("user_metric_weight", "60000")) / 1000, j, i, d);
    }

    public static double d(double d, int i, double d2) {
        double d3 = Double.parseDouble(hnh.l().u("user_metric_weight", "60000")) / 1000.0d;
        if (i != -1 && i != 0 && i != 1) {
            return i != 2 ? i != 3 ? i != 5 ? i != 7 ? i != 10 ? (d * d3) / 2.0d : d * d3 : d * d3 * 2.6d : (d2 / 10.0d) * d3 * 0.04d : d3 * 0.1d : d * d3;
        }
        return (d * d3) / 2.0d;
    }

    public static double e(int i, int i2, long j, int i3) {
        return (((i3 == 10 || i3 == 2) ? a(i2) : i2 * 0.42d) * j) / 100000.0d;
    }

    public static double f(long j, int i) {
        return e(2, Integer.parseInt(hnh.l().u("user_metric_height", UserInfo.HEIGHT_DEFAULT)) / 10, j, i);
    }

    public static int g(int i) {
        if (i == 1) {
            return 6;
        }
        if (i != 6) {
            return i != 7 ? 0 : 2;
        }
        return 1;
    }
}
