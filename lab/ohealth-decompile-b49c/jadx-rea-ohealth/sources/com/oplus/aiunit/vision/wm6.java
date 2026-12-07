package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.TonePolarity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class wm6 {
    public final String a;
    public final Function<dn6, min> b;
    public final Function<dn6, Double> c;
    public final boolean d;
    public final Function<dn6, wm6> e;
    public final Function<dn6, wm6> f;
    public final h74 g;
    public final Function<dn6, nin> h;
    public final HashMap<dn6, dp8> j = new HashMap<>();
    public final Function<dn6, Double> i = null;

    public wm6(@NonNull String str, @NonNull Function<dn6, min> function, @NonNull Function<dn6, Double> function2, boolean z, @Nullable Function<dn6, wm6> function3, @Nullable Function<dn6, wm6> function4, @Nullable h74 h74Var, @Nullable Function<dn6, nin> function5) {
        this.a = str;
        this.b = function;
        this.c = function2;
        this.d = z;
        this.e = function3;
        this.f = function4;
        this.g = h74Var;
        this.h = function5;
    }

    public static double a(double d) {
        if (!g(d) || f(d)) {
            return d;
        }
        return 49.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double b(double d, double d2) {
        double d3 = g74.d(d, d2);
        double dB = g74.b(d, d2);
        double dE = g74.e(d3, d);
        double dE2 = g74.e(dB, d);
        if (g(d)) {
            return (dE >= d2 || dE >= dE2 || ((Math.abs(dE - dE2) > 0.1d ? 1 : (Math.abs(dE - dE2) == 0.1d ? 0 : -1)) < 0 && (dE > d2 ? 1 : (dE == d2 ? 0 : -1)) < 0 && (dE2 > d2 ? 1 : (dE2 == d2 ? 0 : -1)) < 0)) ? d3 : dB;
        }
        if (dE2 >= d2 || dE2 >= dE) {
        }
    }

    public static boolean f(double d) {
        return Math.round(d) <= 49;
    }

    public static boolean g(double d) {
        return Math.round(d) < 60;
    }

    public int c(@NonNull dn6 dn6Var) {
        int iH = d(dn6Var).h();
        Function<dn6, Double> function = this.i;
        if (function == null) {
            return iH;
        }
        return (pib.b(0, 255, (int) Math.round(function.apply(dn6Var).doubleValue() * 255.0d)) << 24) | (16777215 & iH);
    }

    @NonNull
    public dp8 d(@NonNull dn6 dn6Var) {
        dp8 dp8Var = this.j.get(dn6Var);
        if (dp8Var != null) {
            return dp8Var;
        }
        dp8 dp8VarE = this.b.apply(dn6Var).e(e(dn6Var));
        if (this.j.size() > 4) {
            this.j.clear();
        }
        this.j.put(dn6Var, dp8VarE);
        return dp8VarE;
    }

    public double e(@NonNull dn6 dn6Var) {
        double d;
        double dMax;
        double dMin;
        boolean z = false;
        boolean z2 = dn6Var.e < AudioStats.AUDIO_AMPLITUDE_NONE;
        Function<dn6, nin> function = this.h;
        if (function == null) {
            double dDoubleValue = this.c.apply(dn6Var).doubleValue();
            Function<dn6, wm6> function2 = this.e;
            if (function2 == null) {
                return dDoubleValue;
            }
            double dE = function2.apply(dn6Var).e(dn6Var);
            double dA = this.g.a(dn6Var.e);
            if (g74.e(dE, dDoubleValue) < dA) {
                dDoubleValue = b(dE, dA);
            }
            if (z2) {
                dDoubleValue = b(dE, dA);
            }
            if (!this.d || 50.0d > dDoubleValue || dDoubleValue >= 60.0d) {
                d = dDoubleValue;
            } else {
                d = 49.0d;
                if (g74.e(49.0d, dE) < dA) {
                    d = 60.0d;
                }
            }
            if (this.f != null) {
                double dE2 = this.e.apply(dn6Var).e(dn6Var);
                double dE3 = this.f.apply(dn6Var).e(dn6Var);
                double dMax2 = Math.max(dE2, dE3);
                double dMin2 = Math.min(dE2, dE3);
                if (g74.e(dMax2, d) < dA || g74.e(dMin2, d) < dA) {
                    double dC = g74.c(dMax2, dA);
                    double dA2 = g74.a(dMin2, dA);
                    ArrayList arrayList = new ArrayList();
                    if (dC != -1.0d) {
                        arrayList.add(Double.valueOf(dC));
                    }
                    if (dA2 != -1.0d) {
                        arrayList.add(Double.valueOf(dA2));
                    }
                    if (!g(dE2) && !g(dE3)) {
                        return arrayList.size() == 1 ? ((Double) arrayList.get(0)).doubleValue() : dA2 == -1.0d ? AudioStats.AUDIO_AMPLITUDE_NONE : dA2;
                    }
                    if (dC == -1.0d) {
                        return 100.0d;
                    }
                    return dC;
                }
            }
            return d;
        }
        nin ninVarApply = function.apply(dn6Var);
        wm6 wm6VarC = ninVarApply.c();
        wm6 wm6VarD = ninVarApply.d();
        double dA3 = ninVarApply.a();
        TonePolarity tonePolarityB = ninVarApply.b();
        boolean zE = ninVarApply.e();
        double dE4 = this.e.apply(dn6Var).e(dn6Var);
        if (tonePolarityB == TonePolarity.NEARER || ((tonePolarityB == TonePolarity.LIGHTER && !dn6Var.d) || (tonePolarityB == TonePolarity.DARKER && dn6Var.d))) {
            z = true;
        }
        wm6 wm6Var = z ? wm6VarC : wm6VarD;
        wm6 wm6Var2 = z ? wm6VarD : wm6VarC;
        boolean zEquals = this.a.equals(wm6Var.a);
        double d2 = dn6Var.d ? 1.0d : -1.0d;
        double dA4 = wm6Var.g.a(dn6Var.e);
        double dA5 = wm6Var2.g.a(dn6Var.e);
        double dDoubleValue2 = wm6Var.c.apply(dn6Var).doubleValue();
        if (g74.e(dE4, dDoubleValue2) < dA4) {
            dDoubleValue2 = b(dE4, dA4);
        }
        double dDoubleValue3 = wm6Var2.c.apply(dn6Var).doubleValue();
        if (g74.e(dE4, dDoubleValue3) < dA5) {
            dDoubleValue3 = b(dE4, dA5);
        }
        if (z2) {
            dDoubleValue2 = b(dE4, dA4);
            dDoubleValue3 = b(dE4, dA5);
        }
        if ((dDoubleValue3 - dDoubleValue2) * d2 < dA3) {
            double d3 = dA3 * d2;
            dDoubleValue3 = pib.a(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, dDoubleValue2 + d3);
            if ((dDoubleValue3 - dDoubleValue2) * d2 < dA3) {
                dDoubleValue2 = pib.a(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, dDoubleValue3 - d3);
            }
        }
        if (50.0d > dDoubleValue2 || dDoubleValue2 >= 60.0d) {
            if (50.0d > dDoubleValue3 || dDoubleValue3 >= 60.0d) {
                dMax = dDoubleValue3;
            } else if (!zE) {
                dMax = d2 > AudioStats.AUDIO_AMPLITUDE_NONE ? 60.0d : 49.0d;
            } else if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE) {
                dMax = Math.max(dDoubleValue3, (dA3 * d2) + 60.0d);
                dDoubleValue2 = 60.0d;
            } else {
                dMin = Math.min(dDoubleValue3, (dA3 * d2) + 49.0d);
                dMax = dMin;
                dDoubleValue2 = 49.0d;
            }
        } else if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            dMax = Math.max(dDoubleValue3, (dA3 * d2) + 60.0d);
            dDoubleValue2 = 60.0d;
        } else {
            dMin = Math.min(dDoubleValue3, (dA3 * d2) + 49.0d);
            dMax = dMin;
            dDoubleValue2 = 49.0d;
        }
        return zEquals ? dDoubleValue2 : dMax;
    }
}
