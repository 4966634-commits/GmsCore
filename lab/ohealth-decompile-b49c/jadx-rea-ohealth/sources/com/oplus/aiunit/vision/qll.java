package com.oplus.aiunit.vision;

import com.heytap.health.stress.R$array;

/* loaded from: classes11.dex */
public class qll {
    public static String a(int i) {
        return jf8.a().getResources().getStringArray(R$array.health_stress_desc_array)[b(i)];
    }

    public static int b(int i) {
        if (i <= 29) {
            return 0;
        }
        if (i <= 59) {
            return 1;
        }
        return i <= 79 ? 2 : 3;
    }
}
