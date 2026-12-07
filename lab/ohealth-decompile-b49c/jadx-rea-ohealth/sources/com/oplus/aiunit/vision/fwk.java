package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.router.ConsumeUnit;
import com.heytap.health.base.router.IUnitsService;
import com.heytap.health.base.router.UnitSystem;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class fwk {
    public static final Integer a = 0;
    public static final Integer b = 1;

    public static int A(int i) {
        return (int) Math.floor(i * 1.093613d);
    }

    public static int B(int i) {
        return r(i / 10);
    }

    public static double C(double d) {
        return ((int) ((d * 100.0d) / 0.621371192d)) / 100;
    }

    public static long D(long j) {
        return ((long) ((j * 10000) / 0.621371192d)) / 10000;
    }

    public static int E(double d) {
        return (int) Math.round(d * 453.59237d);
    }

    public static double F(double d) {
        return Math.floor((d * 0.621371192d) * 100.0d) / 100.0d;
    }

    public static int G(int i) {
        return (int) (Math.floor((i * 0.621371192d) * 100.0d) / 100.0d);
    }

    public static int H(String str, int i, long j) {
        if (!L()) {
            return i;
        }
        long jM = M(str, "bsTotalDistance");
        if (jM <= 0) {
            return (int) D(i);
        }
        return (int) ((j / 1000.0f) / (jM / 10000.0f));
    }

    public static int I(int i) {
        return L() ? (int) (((i * 100000000) / 10936133) / 10) : i;
    }

    public static int J(String str, int i) {
        if (!L()) {
            return i;
        }
        long jM = M(str, "bsSwimDistance");
        return jM <= 0 ? A(i) : (int) jM;
    }

    public static boolean K() {
        if (i1f.c()) {
            IUnitsService iUnitsService = (IUnitsService) u1.c().a("/settings/UnitsServiceImpl").navigation();
            if (iUnitsService == null) {
                return false;
            }
            ConsumeUnit consumeUnitC3 = iUnitsService.c3();
            f2b.c("SportUtil", "isConsumeUnitIsBritish() curUnit = " + consumeUnitC3);
            return ConsumeUnit.K_JOULES.equals(consumeUnitC3);
        }
        if (ml0.s()) {
            return false;
        }
        boolean zEquals = hnh.m(jf8.a().getPackageName() + "_preferences").u("measure_unit", "0").equals("british_system");
        f2b.c("SportUtil", "isConsumeUnitIsBritish() = " + zEquals);
        return zEquals;
    }

    public static boolean L() {
        if (i1f.c()) {
            IUnitsService iUnitsService = (IUnitsService) u1.c().a("/settings/UnitsServiceImpl").navigation();
            if (iUnitsService == null) {
                return false;
            }
            UnitSystem unitSystemR0 = iUnitsService.r0(jf8.a());
            f2b.c("SportUtil", "isMetricUnitIsBritish() curUnit = " + unitSystemR0.getKey());
            return UnitSystem.BRITISH_SYSTEM.getKey().equals(unitSystemR0.getKey());
        }
        if (ml0.s()) {
            return false;
        }
        boolean zEquals = hnh.m(jf8.a().getPackageName() + "_preferences").u("measure_unit", "0").equals("british_system");
        f2b.c("SportUtil", "isMetricUnitIsBritish() = " + zEquals);
        return zEquals;
    }

    public static long M(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return new JSONObject(str).optLong(str2, 0L);
        } catch (JSONException unused) {
            return 0L;
        }
    }

    public static int a(int i) {
        return L() ? (int) p(i) : i;
    }

    public static long b(long j) {
        return L() ? p(j) : j;
    }

    public static Double c(Double d) {
        return L() ? q(d) : d;
    }

    public static double d(double d) {
        return K() ? u(d) : d;
    }

    public static int e(int i) {
        return K() ? v(i) : i;
    }

    public static String f(String str) {
        return K() ? w(str) : str;
    }

    public static double g(double d) {
        return L() ? x(d) : d;
    }

    public static int h(int i) {
        return L() ? y(i) : i;
    }

    public static double i(double d) {
        return L() ? z(d) : d;
    }

    public static int j(int i) {
        return L() ? A(i) : i;
    }

    public static double k(double d) {
        return L() ? C(d) : d;
    }

    public static long l(long j) {
        return L() ? D(j) : j;
    }

    public static double m(double d) {
        return L() ? F(d) : d;
    }

    public static int n(int i) {
        return L() ? G(i) : i;
    }

    public static String o(String str) throws NumberFormatException {
        if (!L()) {
            return str;
        }
        double d = Double.parseDouble(str);
        if (str.contains(".")) {
            return BigDecimal.valueOf(F(d)).setScale(Math.max((str.length() - str.indexOf(".")) - 1, 0), RoundingMode.DOWN).toString();
        }
        return "" + G((int) d);
    }

    public static long p(long j) {
        return (long) (Math.floor((j * 0.621371192d) * 100.0d) / 100.0d);
    }

    public static Double q(Double d) {
        return Double.valueOf(Math.floor((d.doubleValue() * 0.621371192d) * 100.0d) / 100.0d);
    }

    public static int r(int i) {
        return (int) Math.round(i * 0.39370079d);
    }

    public static double s(int i) {
        return new BigDecimal(i).divide(new BigDecimal(453.59237d), 5, RoundingMode.HALF_UP).doubleValue();
    }

    public static int t(int i) {
        return (int) Math.floor(i * 2.54d);
    }

    public static double u(double d) {
        return d * 4.1858158d;
    }

    public static int v(int i) {
        return (int) Math.floor(i * 4.1858158d);
    }

    public static String w(String str) throws NumberFormatException {
        int i;
        try {
            i = Integer.parseInt(str);
        } catch (Exception unused) {
            i = 0;
        }
        return String.valueOf(v(i));
    }

    public static double x(double d) {
        return Math.floor((d * 3.2808399d) * 100.0d) / 100.0d;
    }

    public static int y(int i) {
        return (int) Math.floor(i * 3.2808399d);
    }

    public static double z(double d) {
        return Math.floor(d * 1.093613d);
    }
}
