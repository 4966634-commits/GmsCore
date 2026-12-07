package com.oplus.aiunit.vision;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;

/* loaded from: classes10.dex */
public interface rck {
    static String a(int i) {
        switch (i) {
            case 1:
                return HeytapHealthParams.DAILY_ACTIVITY;
            case 2:
                return HeytapHealthParams.HEART_RATE;
            case 3:
                return HeytapHealthParams.SLEEP;
            case 4:
                return HeytapHealthParams.SPO2;
            case 5:
                return "SPORT_RECORD";
            case 6:
                return "REST_HEART_RATE";
            case 7:
                return "SPORT_STAT";
            case 8:
                return "STRESS";
            case 9:
                return "FITNESS_RECORD";
            case 10:
                return "RELAX";
            case 11:
                return "DAILY_ACTIVITY_STAT";
            case 12:
                return HeytapHealthParams.ECG;
            case 13:
                return "HEART_RATE_NOTICE";
            case 14:
                return "HEART_RATE_STAT";
            case 15:
                return "HRV";
            case 16:
                return "AFib";
            case 17:
                return "TUMBLE";
            case 18:
                return "RECOVERY_HR";
            case 19:
                return "SPO2_NOTICE";
            case 20:
                return "BREATHE_RATE";
            case 21:
                return "SLEEP_STATISTICS";
            case 22:
                return "SENSOR_OSA";
            case 23:
                return "SLEEP_SPO2";
            case 24:
                return "ASSESSMENT_RECORD";
            case 25:
                return "BLOOD_SUGAR";
            case 26:
                return "BLOOD_SUGAR_NOTICE";
            case 27:
                return "BLOOD_SUGAR_DEVICE";
            case 28:
                return "WRIST_TEMPERATURE";
            case 29:
                return "WRIST_TEMPERATURE_INDEX";
            case 30:
                return "MENSTRUAL_CYCLE_SYMPTOMS";
            case 31:
                return "SLEEP_RR_INTERVAL";
            case 32:
                return "PHYSICAL_MENTAL_HEALTH";
            case 33:
                return "PHYSICAL_MENTAL_HEALTH_INDEX";
            case 34:
                return "DAILY_ACTIVITY_STATE";
            case 35:
                return "SUNLIGHT_DETAIL";
            case 36:
                return "SUNLIGHT_STAT";
            default:
                return "UNKNOWN";
        }
    }
}
