package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.android.material.timepicker.TimeModel;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class yyk {
    public static final Pattern a = Pattern.compile("[0-9]*\\.?[0-9]+");

    public static int a(int i) {
        if (fwk.L()) {
            if (i > 30000) {
                return 30000;
            }
            if (i < -1400) {
                return -1400;
            }
        } else {
            if (i > 8848) {
                return 8848;
            }
            if (i < -422) {
                return -422;
            }
        }
        return i;
    }

    public static Double b(float f) {
        return Double.valueOf(Double.parseDouble(String.valueOf(f)));
    }

    public static String c(String str) throws NumberFormatException {
        try {
            double d = Double.parseDouble(str);
            if (fwk.L()) {
                if (d > 62.5d) {
                    return d3d.a(2, 62.5d);
                }
            } else if (d > 99.99d) {
                return d3d.a(2, 99.99d);
            }
            return d3d.a(2, d);
        } catch (Exception e) {
            f2b.c("", "数字转换异常：" + e.getMessage());
            return str;
        }
    }

    public static String d(double d) {
        return d < 100.0d ? d3d.a(2, d) : d >= 100.0d ? d3d.a(1, d) : d >= 999.9d ? d3d.a(0, 999.9000244140625d) : d3d.a(2, d);
    }

    public static String e(double d) {
        return d3d.a(1, d);
    }

    public static String f(double d) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setRoundingMode(RoundingMode.DOWN);
        if (d >= 21.0975d) {
            numberFormat.setMinimumFractionDigits(4);
            numberFormat.setMaximumFractionDigits(4);
        } else {
            numberFormat.setMinimumFractionDigits(2);
            numberFormat.setMaximumFractionDigits(2);
        }
        return numberFormat.format(d);
    }

    public static String g(int i) {
        int i2 = i / 10;
        if (fwk.L()) {
            if (i2 < 35) {
                return "35\"";
            }
            if (i2 > 540) {
                return "9'00\"";
            }
        } else {
            if (i2 < 40) {
                return "40\"";
            }
            if (i2 > 600) {
                return "10'00\"";
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2 / 60);
        sb.append("'");
        int i3 = i2 % 60;
        if (i3 >= 10) {
            sb.append(i3);
            sb.append("\"");
        } else {
            sb.append("0");
            sb.append(i3);
            sb.append("\"");
        }
        return sb.toString();
    }

    public static String h(Double d) {
        return String.format(Locale.getDefault(), "%#.2f", d);
    }

    public static String i(int i) {
        return String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Integer.valueOf(i));
    }

    public static String j(int i, int i2) {
        return String.format("%0" + i2 + "d", Integer.valueOf(i));
    }

    public static double k(double d) {
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        if (fwk.L()) {
            if (d > 160.0d) {
                return 160.0d;
            }
        } else if (d > 255.0d) {
            return 255.0d;
        }
        return d;
    }

    public static double l(double d) {
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        if (fwk.L()) {
            if (d > 62.5d) {
                return 62.5d;
            }
        } else if (d > 99.9d) {
            return 99.9d;
        }
        return d;
    }

    public static String m(double d) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setRoundingMode(RoundingMode.DOWN);
        numberFormat.setMaximumFractionDigits(1);
        numberFormat.setMinimumFractionDigits(1);
        return numberFormat.format(d);
    }

    public static String n(float f) {
        return m(Double.parseDouble(String.valueOf(f)));
    }

    public static String o(int i) {
        String strJ = j(i % 60, 2);
        int i2 = i / 60;
        String strJ2 = j(i2 % 60, 2);
        return j(i2 / 60, 2) + ":" + strJ2 + ":" + strJ;
    }

    public static String p(long j) {
        long jL = fwk.l(j);
        if (jL <= 0) {
            return jf8.a().getString(com.heytap.sports.R$string.sports_pace_none);
        }
        long jA = nv8.a(jL);
        return String.format(Locale.getDefault(), "%1$d'%2$02d\"", Long.valueOf(jA / 60), Long.valueOf(jA % 60));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[PHI: r0
  0x0022: PHI (r0v10 int) = (r0v3 int), (r0v11 int) binds: [B:15:0x0039, B:6:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String q(int i) {
        int i2;
        f2b.c("Realtime PACE", "seconds:" + i);
        if (fwk.L()) {
            i2 = 180;
            if (i < 180 && i > 0) {
                i = i2;
            } else if (i > 3600 || i <= 0) {
                return jf8.a().getString(com.heytap.sports.R$string.sports_pace_none);
            }
        } else {
            i2 = 120;
            if (i >= 120 || i <= 0) {
                if (i > 3000 || i <= 0) {
                    return jf8.a().getString(com.heytap.sports.R$string.sports_pace_none);
                }
            }
        }
        return jf8.a().getString(com.heytap.sports.R$string.sports_speed_format, Long.valueOf(i / 60), Long.valueOf(i % 60));
    }

    public static String r(int i) {
        String strJ = j(i % 60, 2);
        int i2 = i / 60;
        String strJ2 = j(i2 % 60, 2);
        int i3 = (i2 / 60) % 60;
        if (i3 == 0) {
            return strJ2 + ":" + strJ;
        }
        if (i3 >= 10) {
            return j(i3, 2) + ":" + strJ2;
        }
        return String.valueOf(i3) + ":" + strJ2 + ":" + strJ;
    }

    public static String s(long j) {
        double d = j;
        double dDoubleValue = fwk.c(Double.valueOf(d / 1000.0d)).doubleValue();
        f2b.c("RunningFragment", "distance:" + dDoubleValue);
        return d < 0.005d ? "0.00" : t(dDoubleValue);
    }

    public static String t(double d) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setRoundingMode(RoundingMode.DOWN);
        numberFormat.setGroupingUsed(false);
        if (d < 100.0d) {
            numberFormat.setMinimumFractionDigits(2);
            numberFormat.setMaximumFractionDigits(2);
            return numberFormat.format(d);
        }
        if (d < 100.0d || d >= 1000.0d) {
            numberFormat.setMinimumFractionDigits(0);
            numberFormat.setMaximumFractionDigits(0);
            return numberFormat.format(d);
        }
        numberFormat.setMinimumFractionDigits(1);
        numberFormat.setMaximumFractionDigits(1);
        return numberFormat.format(d);
    }
}
