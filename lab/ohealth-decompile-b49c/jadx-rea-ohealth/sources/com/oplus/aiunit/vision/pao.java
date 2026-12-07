package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.qq9;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class pao {
    public static final int a;
    public static final float b;
    public static final float c;
    public static final int d;
    public static final float e;
    public static final float f;

    static {
        int iG;
        int iA;
        qq9.c cVar = q42.spData;
        if (cVar.W(cVar.g0(), q42.spData.a(), q42.spData.g()) > 0) {
            qq9.c cVar2 = q42.spData;
            iG = cVar2.W(cVar2.g0(), q42.spData.a(), q42.spData.g());
        } else {
            iG = q42.spData.g();
        }
        a = iG;
        float f2 = iG * 3.0f;
        b = f2;
        c = f2 * 1440.0f;
        qq9.c cVar3 = q42.spData;
        if (cVar3.W(cVar3.g0(), q42.spData.w(), q42.spData.A()) > 0) {
            qq9.c cVar4 = q42.spData;
            iA = cVar4.W(cVar4.g0(), q42.spData.w(), q42.spData.A());
        } else {
            iA = q42.spData.A();
        }
        d = iA;
        float f3 = iG * 3.0f;
        e = f3;
        f = f3 * 1440.0f;
    }

    public static boolean a(int i, SportHealthData sportHealthData) {
        if (i != 1001) {
            return true;
        }
        SportDataDetail sportDataDetail = (SportDataDetail) sportHealthData;
        return j(sportDataDetail) && h((long) sportDataDetail.getSteps()) && f((long) sportDataDetail.getDistance()) && e(sportDataDetail.getCalories()) && b((double) sportDataDetail.getAltitudeOffset());
    }

    public static boolean b(double d2) {
        float f2 = e;
        boolean z = d2 - ((double) f2) < 1.0E-6d;
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxAltitude altitude: " + d2 + ", MAX_ALTITUDE: " + f2);
        }
        return z;
    }

    public static boolean c(double d2) {
        float f2 = f;
        boolean z = d2 - ((double) f2) < 1.0E-6d;
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxAltitudeSum altitude: " + d2 + ", MAX_ALTITUDE_SUM: " + f2);
        }
        return z;
    }

    public static boolean d(long j) {
        int i = d;
        boolean z = j <= ((long) i) * h55.v() && j < 9999000;
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxCalorieSum calorieSum: " + j + ", MAX_CALORIE_SUM: " + (i * h55.v()));
        }
        return z;
    }

    public static boolean e(long j) {
        int i = d;
        boolean z = j <= ((long) i);
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxCalories calories: " + j + ", MAX_CALORIE: " + i);
        }
        return z;
    }

    public static boolean f(long j) {
        float f2 = j;
        float f3 = b;
        boolean z = f2 <= f3;
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxDistance distance: " + j + ", MAX_DISTANCE: " + f3);
        }
        return z;
    }

    public static boolean g(long j) {
        float f2 = j;
        float f3 = b;
        boolean z = f2 <= ((float) h55.v()) * f3 && f2 < c;
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxDistanceSum distanceSum: " + j + ", MAX_DISTANCE_SUM: " + (f3 * h55.v()));
        }
        return z;
    }

    public static boolean h(long j) {
        int i = a;
        boolean z = j <= ((long) i);
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxStep step: " + j + ", MAX_STEP: " + i);
        }
        return z;
    }

    public static boolean i(long j) {
        int i = a;
        boolean z = j <= ((long) i) * h55.v() && j < 99999;
        if (!z) {
            wm4.d("ValidatorUtil", "checkMaxStepSum stepSum: " + j + ", MAX_STEP_SUM: " + (i * h55.v()));
        }
        return z;
    }

    public static boolean j(SportDataDetail sportDataDetail) {
        boolean z;
        if (sportDataDetail.getSteps() > a) {
            q42.trackReport.g("PointDataMerge", 1, 1);
            z = true;
        } else {
            z = false;
        }
        if (sportDataDetail.getWorkout() < 0 || sportDataDetail.getWorkout() > 1) {
            q42.trackReport.g("PointDataMerge", 1, 2);
            z = true;
        }
        if (sportDataDetail.getStartTimestamp() <= 1420041600000L || sportDataDetail.getEndTimestamp() >= LocalDateTime.now().plusYears(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) {
            q42.trackReport.g("PointDataMerge", 1, 3);
            z = true;
        }
        if (sportDataDetail.getSportMode() < -10 || sportDataDetail.getSportMode() > 1100) {
            q42.trackReport.g("PointDataMerge", 1, 4);
            z = true;
        }
        return !z;
    }

    public static boolean k(int i) {
        return Arrays.asList(1001, 1004, 1016, 1012, 1008, 1010, 1017, 1014, 1036, 1038, 1024, Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED), 1035, 1048, 1050, 1049, 1051, 1058, 1060, 1061, 1062, 1063, 1068, 1066, 1067, 1069, 1070, 1072, 1073, 1079, Integer.valueOf(zzfjm.zzF), 1081, 1083, 1087).contains(Integer.valueOf(i));
    }

    public static boolean l(UserInfo userInfo) throws NumberFormatException {
        boolean z;
        int i = Integer.parseInt(userInfo.getHeight());
        int i2 = Integer.parseInt(userInfo.getWeight());
        if (i < 0 || i > 2500) {
            q42.trackReport.g("UserInfoMerge", 1, 1);
            z = true;
        } else {
            z = false;
        }
        if (i2 < 0 || i2 > 330000) {
            q42.trackReport.g("UserInfoMerge", 1, 2);
            z = true;
        }
        if (userInfo.getModifiedTime() != 0 && (userInfo.getModifiedTime() <= 1420041600000L || userInfo.getModifiedTime() >= LocalDateTime.now().plusYears(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli())) {
            q42.trackReport.g("UserInfoMerge", 1, 3);
            z = true;
        }
        if (!TextUtils.isEmpty(userInfo.getAccountName())) {
            return z;
        }
        wm4.d("ValidatorUtil", "AN is null or empty");
        q42.trackReport.g("UserInfoMerge", 1, 4);
        return true;
    }
}
