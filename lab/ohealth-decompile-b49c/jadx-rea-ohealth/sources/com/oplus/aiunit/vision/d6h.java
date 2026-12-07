package com.oplus.aiunit.vision;

import android.os.Build;
import android.text.TextUtils;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class d6h {
    public static Integer a;
    public static Integer b;
    public static Float c;
    public static Boolean d;
    public static Integer e;

    public static int a() {
        if (e == null) {
            e = Integer.valueOf(th2.c());
        }
        if (!f() || e.intValue() < 37) {
            return f() ? 0 : -1;
        }
        return 1;
    }

    public static int b(String str, int i) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (!TextUtils.isEmpty(str2)) {
                return Integer.parseInt(str2);
            }
        } catch (ClassNotFoundException e2) {
            sd2.c("RoundCornerUtil", "Class not found:" + e2);
        } catch (IllegalAccessException e3) {
            sd2.c("RoundCornerUtil", "Illegal access:" + e3);
        } catch (NoSuchMethodException e4) {
            sd2.c("RoundCornerUtil", "Method not found:" + e4);
        } catch (InvocationTargetException e5) {
            sd2.c("RoundCornerUtil", "Invocation target exception:" + e5);
        }
        return i;
    }

    public static boolean c() {
        if (Build.VERSION.SDK_INT <= 31) {
            return false;
        }
        if (e == null) {
            e = Integer.valueOf(th2.c());
        }
        if (e.intValue() > 34) {
            return true;
        }
        return e.intValue() == 34 && th2.d() >= 12;
    }

    public static boolean d() {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (f()) {
            if (a == null) {
                a = Integer.valueOf(b("persist.sys.oplus.anim_level", 3));
            }
            if (b == null) {
                b = Integer.valueOf(b("persist.sys.oplus.upgrade_anim_level", 3));
            }
            if (c == null) {
                c = Float.valueOf(b("persist.sys.oplus.default_smooth_weight", FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE) / 100.0f);
            }
            d = Boolean.valueOf((a.intValue() < 3 || b.intValue() < 3) && c.floatValue() != 2.0f);
        } else {
            d = Boolean.FALSE;
        }
        return d.booleanValue();
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT <= 31) {
            return false;
        }
        if (e == null) {
            e = Integer.valueOf(th2.c());
        }
        if (e.intValue() > 34) {
            return true;
        }
        return e.intValue() == 34 && th2.d() >= 10;
    }

    public static boolean f() {
        if (Build.VERSION.SDK_INT <= 31) {
            return false;
        }
        if (e == null) {
            e = Integer.valueOf(th2.c());
        }
        return e.intValue() >= 34;
    }

    public static boolean g(boolean z) {
        if (f()) {
            return !z || e();
        }
        return false;
    }
}
