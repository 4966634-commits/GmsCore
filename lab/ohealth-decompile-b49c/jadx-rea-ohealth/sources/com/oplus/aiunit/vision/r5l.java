package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import com.heytap.databaseengineservice.store.stat.UserParaForStaticCal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class r5l {
    public static final float[] a = {66.47f, 13.75f, 5.0f, 6.76f};
    public static final float[] b = {655.1f, 9.56f, 1.85f, 4.68f};

    public static int b(int i, int i2) {
        return ((i2 / 10000) - (i / 10000)) - (((i - 1) % 10000) / (i2 % 10000));
    }

    public static long c(long j, long j2) {
        return (j2 - j) / 86400000;
    }

    public static void d(List<DBWeightBodyFat> list, ConcurrentHashMap<Integer, Long> concurrentHashMap, String str, int i, int i2, int i3) {
        if (l80.b(list)) {
            return;
        }
        for (DBWeightBodyFat dBWeightBodyFat : list) {
            int iY = cgl.y(LocalDateTime.ofInstant(Instant.ofEpochMilli(dBWeightBodyFat.getMeasurementTime()), ZoneId.systemDefault()).toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
            int iB = b(i, i3);
            int iY2 = cgl.y(dBWeightBodyFat.getWeight()) / 1000;
            if (UserInfo.SEX_FEMALE.equals(str)) {
                Integer numValueOf = Integer.valueOf(iY);
                float[] fArr = b;
                concurrentHashMap.put(numValueOf, Long.valueOf(((long) (((fArr[0] + (fArr[1] * iY2)) + (fArr[2] * i2)) - (fArr[3] * iB))) * 1000));
            } else {
                Integer numValueOf2 = Integer.valueOf(iY);
                float[] fArr2 = a;
                concurrentHashMap.put(numValueOf2, Long.valueOf(((long) (((fArr2[0] + (fArr2[1] * iY2)) + (fArr2[2] * i2)) - (fArr2[3] * iB))) * 1000));
            }
        }
    }

    public static long e(UserParaForStaticCal userParaForStaticCal, int i) {
        float weight;
        float f;
        int iB = b(userParaForStaticCal.getBirthday(), i);
        if (UserInfo.SEX_FEMALE.equals(userParaForStaticCal.getGender())) {
            float[] fArr = b;
            weight = fArr[0] + (fArr[1] * userParaForStaticCal.getWeight()) + (fArr[2] * userParaForStaticCal.getHeight());
            f = fArr[3];
        } else {
            float[] fArr2 = a;
            weight = fArr2[0] + (fArr2[1] * userParaForStaticCal.getWeight()) + (fArr2[2] * userParaForStaticCal.getHeight());
            f = fArr2[3];
        }
        return ((long) (weight - (f * iB))) * 1000;
    }

    public static UserParaForStaticCal f(DBUserInfo dBUserInfo) {
        int iY;
        int iY2;
        int iY3;
        String sex;
        wm4.c("StatStaticCalories", "userParaForStaticCal initUserInfo!");
        zx4.g(dBUserInfo, 2);
        String strReplace = UserInfo.BIRTHDAY_DEFAULT.replace("-", "");
        if (dBUserInfo != null) {
            if (TextUtils.isEmpty(dBUserInfo.getHeight())) {
                dBUserInfo = AppDatabase.M(q42.common.c()).h1().query(dBUserInfo.getSsoid());
                zx4.e(dBUserInfo, 2, q42.dbDataEncrypt.x());
            }
            int iY4 = cgl.y(dBUserInfo.getHeight());
            int iY5 = cgl.y(dBUserInfo.getWeight());
            sex = dBUserInfo.getSex();
            iY3 = dBUserInfo.getBirthday() != null ? cgl.y(dBUserInfo.getBirthday().replace("-", "")) : 0;
            if (iY4 <= 0) {
                iY4 = cgl.y(UserInfo.HEIGHT_DEFAULT);
            }
            iY = iY4 / 10;
            if (iY5 <= 0) {
                iY5 = cgl.y("60000");
            }
            iY2 = iY5 / 1000;
            if (iY3 <= 0) {
                iY3 = cgl.y(strReplace);
            }
            zx4.g(dBUserInfo, 1);
            AppDatabase.M(q42.common.c()).h1().b(dBUserInfo);
        } else {
            iY = cgl.y(UserInfo.HEIGHT_DEFAULT) / 10;
            iY2 = cgl.y("60000") / 1000;
            iY3 = cgl.y(strReplace);
            sex = "M";
        }
        UserParaForStaticCal userParaForStaticCal = new UserParaForStaticCal();
        userParaForStaticCal.setHeight(iY);
        userParaForStaticCal.setWeight(iY2);
        userParaForStaticCal.setGender(sex);
        userParaForStaticCal.setBirthday(iY3);
        wm4.a("StatStaticCalories", "userParaForStaticCal: " + userParaForStaticCal);
        return userParaForStaticCal;
    }

    public static void g(Context context, int i, String str, int i2, int i3, List<DBSportDataStat> list) {
        wm4.c("StatStaticCalories", "setMjkStaticCal enter!");
        AppDatabase appDatabaseM = AppDatabase.M(context.getApplicationContext());
        List<DBSportDataStat> listU = appDatabaseM.Q0().u(str, i2, i3, i);
        DBUserInfo dBUserInfoQuery = appDatabaseM.h1().query(str);
        List<DBWeightBodyFat> listK = appDatabaseM.k1().k(str, 0L, System.currentTimeMillis());
        UserParaForStaticCal userParaForStaticCalF = f(dBUserInfoQuery);
        int iM = i2;
        while (iM <= i3) {
            wm4.a("StatStaticCalories", "setMjkStaticCal, startDate start " + iM);
            DBSportDataStat dBSportDataStat = new DBSportDataStat();
            dBSportDataStat.setSportMode(i);
            dBSportDataStat.setDate(iM);
            i(str, userParaForStaticCalF, listK, dBSportDataStat);
            list.add(dBSportDataStat);
            iM = h55.m(h55.a(iM));
            wm4.a("StatStaticCalories", "setMjkStaticCal, startDate after " + iM);
        }
        if (l80.b(listU)) {
            return;
        }
        for (DBSportDataStat dBSportDataStat2 : listU) {
            list.set((int) c(h55.a(i2), h55.a(dBSportDataStat2.getDate())), dBSportDataStat2);
        }
    }

    public static void h(DBSportDataStat dBSportDataStat, ConcurrentHashMap<Integer, Long> concurrentHashMap, long j) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Integer, Long>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.q5l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                return Long.compare(num2.intValue(), num.intValue());
            }
        });
        int date = dBSportDataStat.getDate();
        Long l = concurrentHashMap.get(Integer.valueOf(dBSportDataStat.getDate()));
        long jZ = l != null ? cgl.z(String.valueOf(l)) : 0L;
        if (arrayList.size() == 1) {
            dBSportDataStat.setTotalStaticCal(jZ);
            return;
        }
        if (arrayList.size() <= 1) {
            dBSportDataStat.setTotalStaticCal(j);
            return;
        }
        for (int i = 0; i < arrayList.size() - 1; i++) {
            if (((Integer) arrayList.get(i)).intValue() > date) {
                int i2 = i + 1;
                if (((Integer) arrayList.get(i2)).intValue() < date) {
                    dBSportDataStat.setTotalStaticCal(cgl.z(String.valueOf(concurrentHashMap.get(arrayList.get(i2)))));
                    return;
                }
            }
        }
        dBSportDataStat.setTotalStaticCal(j);
    }

    public static void i(String str, UserParaForStaticCal userParaForStaticCal, List<DBWeightBodyFat> list, DBSportDataStat dBSportDataStat) {
        if (TextUtils.isEmpty(str)) {
            wm4.d("StatStaticCalories", "setTotalStaticCal ssoid is not valid!");
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        int date = dBSportDataStat.getDate();
        long j = j(list, concurrentHashMap, userParaForStaticCal, date);
        wm4.c("StatStaticCalories", "today is: " + date + ", user info static cal: " + j + ", weight static cal map: " + concurrentHashMap);
        h(dBSportDataStat, concurrentHashMap, j);
    }

    public static long j(List<DBWeightBodyFat> list, ConcurrentHashMap<Integer, Long> concurrentHashMap, UserParaForStaticCal userParaForStaticCal, int i) {
        long jE = e(userParaForStaticCal, i);
        d(list, concurrentHashMap, userParaForStaticCal.getGender(), userParaForStaticCal.getBirthday(), userParaForStaticCal.getHeight(), i);
        return jE;
    }

    public static void k(Context context, DBUserInfo dBUserInfo, DBWeightBodyFat dBWeightBodyFat, List<Integer> list) {
        wm4.c("StatStaticCalories", "updateSportDataWhenUpdateUserInfoOrWeight enter!");
        AppDatabase appDatabaseM = AppDatabase.M(context.getApplicationContext());
        int iY = cgl.y(LocalDateTime.now().toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
        List<DBSportDataStat> listS = appDatabaseM.Q0().s(dBUserInfo.getSsoid(), list, iY);
        if (l80.b(listS)) {
            return;
        }
        UserParaForStaticCal userParaForStaticCalF = f(dBUserInfo);
        if (dBWeightBodyFat != null) {
            userParaForStaticCalF.setWeight(cgl.y(dBWeightBodyFat.getWeight()) / 1000);
        }
        long jE = e(userParaForStaticCalF, iY);
        for (DBSportDataStat dBSportDataStat : listS) {
            dBSportDataStat.setTotalStaticCal(jE);
            dBSportDataStat.setStaticCalSource(300);
            dBSportDataStat.setSyncStatus(0);
            dBSportDataStat.setUpdated(1);
        }
        wm4.c("StatStaticCalories", "updateSportDataWhenUpdateUserInfoOrWeight date: " + iY + ", static cal: " + jE);
        appDatabaseM.Q0().b(listS);
    }
}
