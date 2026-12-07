package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.databaseengine.model.stress.StressDataStat;
import java.time.LocalDate;
import java.time.ZoneId;

/* loaded from: classes11.dex */
public class bpl {
    public static String a(Context context, float f) {
        return (f <= 0.0f || f > 4.0f) ? (f <= 4.0f || f > 6.0f) ? f > 6.0f ? context.getString(com.heytap.health.stress.R$string.health_stress_unbalance) : "- -" : context.getString(com.heytap.health.stress.R$string.health_stress_balance) : context.getString(com.heytap.health.stress.R$string.health_stress_relax);
    }

    public static float b(float f) {
        float f2 = f * 10.0f;
        if (f2 > 0.0f && f2 <= 40.0f) {
            return 16.5f;
        }
        if (f2 < 40.0f || f2 > 60.0f) {
            return f2 > 60.0f ? 82.5f : 0.0f;
        }
        return 50.0f;
    }

    public static long c() {
        return LocalDate.now().plusDays(1L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    public static long d() {
        return LocalDate.now().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static boolean e(StressDataStat stressDataStat) {
        if (stressDataStat == null) {
            return true;
        }
        return stressDataStat.getRelaxStressTotalTime() == 0 && stressDataStat.getNormalStressTotalTime() == 0 && stressDataStat.getMiddleStressTotalTime() == 0 && stressDataStat.getHighStressTotalTime() == 0;
    }

    public static int f(float f) {
        return (f < 0.0f || f > 29.0f) ? (f < 30.0f || f > 59.0f) ? (f < 60.0f || f > 79.0f) ? com.heytap.health.stress.R$string.health_stress_high : com.heytap.health.stress.R$string.health_stress_medium : com.heytap.health.stress.R$string.health_stress_normal_tv : com.heytap.health.stress.R$string.health_stress_relax;
    }
}
