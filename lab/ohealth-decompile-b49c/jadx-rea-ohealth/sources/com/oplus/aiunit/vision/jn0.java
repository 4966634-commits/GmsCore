package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
public final class jn0 {
    public static boolean a(@Nullable int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static <T> boolean b(@NonNull T[] tArr, @Nullable T t) {
        int length = tArr != null ? tArr.length : 0;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (!icd.a(tArr[i], t)) {
                i++;
            } else if (i >= 0) {
                return true;
            }
        }
        return false;
    }

    public static void c(@NonNull StringBuilder sb, @NonNull double[] dArr) {
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(dArr[i]);
        }
    }

    public static void d(@NonNull StringBuilder sb, @NonNull float[] fArr) {
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(fArr[i]);
        }
    }

    public static void e(@NonNull StringBuilder sb, @NonNull int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(iArr[i]);
        }
    }

    public static void f(@NonNull StringBuilder sb, @NonNull long[] jArr) {
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(jArr[i]);
        }
    }

    public static <T> void g(@NonNull StringBuilder sb, @NonNull T[] tArr) {
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(tArr[i]);
        }
    }

    public static void h(@NonNull StringBuilder sb, @NonNull boolean[] zArr) {
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append(zArr[i]);
        }
    }

    public static void i(@NonNull StringBuilder sb, @NonNull String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(Consistents.CONTACT_DOS);
            }
            sb.append("\"");
            sb.append(strArr[i]);
            sb.append("\"");
        }
    }
}
