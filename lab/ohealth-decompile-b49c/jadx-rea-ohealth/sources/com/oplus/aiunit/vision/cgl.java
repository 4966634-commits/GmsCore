package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.sporthealth.blib.Consistents;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class cgl {
    public static final Integer[] a = {9, 12, 31, 32, 33, 34, 35, 38};
    public static final Integer[] b = {9, 12, 3};
    public static final Integer[] c = {-2, -4, -3};

    public static boolean A(Integer num) {
        return num == null || num.intValue() < 0 || num.intValue() > 255;
    }

    public static void B(@NonNull JSONObject jSONObject, String str, int i) throws JSONException {
        if (p(Integer.valueOf(i))) {
            return;
        }
        jSONObject.put(str, i);
    }

    public static void C(@NonNull JSONObject jSONObject, String str, String str2) throws JSONException, NumberFormatException {
        try {
            int i = Integer.parseInt(str2);
            if (p(Integer.valueOf(i))) {
                return;
            }
            jSONObject.put(str, i);
        } catch (NumberFormatException unused) {
        }
    }

    public static boolean D(Float f) {
        return f == null || f.floatValue() < 0.0f || f.floatValue() > 26.0f;
    }

    public static void E(List<DBOneTimeSport> list) {
        wm4.c("StoreUtil", "saveSportMetadata start...");
        if (l80.b(list)) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        zek zekVar = new zek();
        for (DBOneTimeSport dBOneTimeSport : list) {
            if (!t(dBOneTimeSport.getClientDataId())) {
                if (2 == dBOneTimeSport.getDisplay()) {
                    zekVar.c.R0().c(dBOneTimeSport.getSsoid(), dBOneTimeSport.getStartTimestamp(), dBOneTimeSport.getEndTimestamp(), dBOneTimeSport.getSportMode());
                } else {
                    f(copyOnWriteArrayList, dBOneTimeSport);
                }
            }
        }
        wm4.c("StoreUtil", "saveSportMetadata data list size:" + copyOnWriteArrayList.size());
        zekVar.c(copyOnWriteArrayList);
    }

    public static void F(List<DBTrackMetadata> list, DBOneTimeSport dBOneTimeSport) {
        SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            DBTrackMetadata dBTrackMetadata = new DBTrackMetadata();
            dBTrackMetadata.setAvgPace(sportMetaData.getModifiedTotalDistance() > 0 ? (int) (sportMetaData.getTotalTime() / sportMetaData.getModifiedTotalDistance()) : sportMetaData.getAvgPace());
            dBTrackMetadata.setBestPace(sportMetaData.getBestPace());
            dBTrackMetadata.setAvgHR(sportMetaData.getAvgHeartRate());
            dBTrackMetadata.setMaxHR(sportMetaData.getMaxHeartRate());
            dBTrackMetadata.setMinHR(sportMetaData.getMinHeartRate());
            dBTrackMetadata.setAvgStepRate(sportMetaData.getAvgStepRate());
            dBTrackMetadata.setBestStepRate(sportMetaData.getBestStepRate());
            dBTrackMetadata.setTotalDistance(sportMetaData.getModifiedTotalDistance() > 0 ? sportMetaData.getModifiedTotalDistance() : sportMetaData.getTotalDistance());
            dBTrackMetadata.setTotalCalories(sportMetaData.getModifiedTotalDistance() > 0 ? (long) (q42.dataProcess.u(sportMetaData.getModifiedTotalDistance() / 1000.0d, dBOneTimeSport.getSportMode(), AudioStats.AUDIO_AMPLITUDE_NONE) * 1000.0d) : sportMetaData.getTotalCalories());
            dBTrackMetadata.setTotalSteps(sportMetaData.getTotalSteps());
            dBTrackMetadata.setTotalTime(sportMetaData.getTotalTime());
            dBTrackMetadata.setTotalClimb(sportMetaData.getTotalClimb());
            dBTrackMetadata.setSportName(sportMetaData.getSportName());
            dBTrackMetadata.setAbnormalTrack(sportMetaData.getAbnormalTrack());
            dBTrackMetadata.setSsoid(dBOneTimeSport.getSsoid());
            dBTrackMetadata.setSportMode(dBOneTimeSport.getSportMode());
            dBTrackMetadata.setDeviceUniqueId(dBOneTimeSport.getDeviceUniqueId());
            dBTrackMetadata.setDeviceCategory(TextUtils.isEmpty(dBOneTimeSport.getDeviceType()) ? "Phone" : dBOneTimeSport.getDeviceType());
            dBTrackMetadata.setStartTimestamp(dBOneTimeSport.getStartTimestamp());
            dBTrackMetadata.setEndTimestamp(dBOneTimeSport.getEndTimestamp());
            dBTrackMetadata.setClientDataId(dBOneTimeSport.getClientDataId());
            dBTrackMetadata.setDate(h55.i(dBOneTimeSport.getStartTimestamp()));
            dBTrackMetadata.setTimezone(dBOneTimeSport.getTimezone());
            if (sportMetaData.getRunExtra() != null) {
                dBTrackMetadata.setRunExtra(sportMetaData.getRunExtra());
            }
            if (sportMetaData.getStrengthTrainingExtra() != null) {
                dBTrackMetadata.setStrengthTrainingExtra(sportMetaData.getStrengthTrainingExtra());
            }
            dBTrackMetadata.setExtension(String.valueOf(dBOneTimeSport.getSource()));
            list.add(dBTrackMetadata);
        }
    }

    public static void G(List<DBOneTimeSport> list) {
        wm4.c("StoreUtil", "saveTrackMetadata start...");
        if (l80.b(list)) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        pqn pqnVar = new pqn();
        for (DBOneTimeSport dBOneTimeSport : list) {
            if (!t(dBOneTimeSport.getClientDataId())) {
                if (2 == dBOneTimeSport.getDisplay()) {
                    pqnVar.c.a1().c(dBOneTimeSport.getSsoid(), dBOneTimeSport.getStartTimestamp(), dBOneTimeSport.getEndTimestamp(), dBOneTimeSport.getSportMode());
                } else {
                    F(copyOnWriteArrayList, dBOneTimeSport);
                }
            }
        }
        wm4.c("StoreUtil", "saveTrackMetadata data list size:" + copyOnWriteArrayList.size());
        pqnVar.c(copyOnWriteArrayList);
    }

    public static void H(Context context, String str) {
        DBUserInfo dBUserInfoQuery = AppDatabase.M(context.getApplicationContext()).h1().query(str);
        if (dBUserInfoQuery == null) {
            wm4.c("StoreUtil", "sendBodyProperties2Device dbUserInfo is null!");
            return;
        }
        zx4.g(dBUserInfoQuery, 2);
        String birthday = dBUserInfoQuery.getBirthday();
        String height = dBUserInfoQuery.getHeight();
        String weight = dBUserInfoQuery.getWeight();
        if (TextUtils.isEmpty(birthday)) {
            birthday = UserInfo.BIRTHDAY_DEFAULT;
        }
        if (TextUtils.isEmpty(height)) {
            height = UserInfo.HEIGHT_DEFAULT;
        }
        if (TextUtils.isEmpty(weight)) {
            weight = "60000";
        }
        z12.x(context, birthday.replace("-", "") + Consistents.CONTACT_DOS + (y(height) / 10) + Consistents.CONTACT_DOS + (y(weight) / 1000) + Consistents.CONTACT_DOS + ("M".equals(dBUserInfoQuery.getSex()) ? 1 : 0) + Consistents.CONTACT_DOS + weight + Consistents.CONTACT_DOS + dBUserInfoQuery.getModifiedTime() + Consistents.CONTACT_DOS + dBUserInfoQuery.getBloodPressureType());
    }

    public static boolean I(Integer num) {
        return num == null || num.intValue() < 1073741824;
    }

    public static void J(List<DBSportMetadata> list, DBSportMetadata dBSportMetadata, int i, double d, double d2) {
        DBSportMetadata dBSportMetadataCopyData = dBSportMetadata.copyData();
        if (d > d2) {
            dBSportMetadataCopyData.setType(i);
            dBSportMetadataCopyData.setValue(d);
            list.add(dBSportMetadataCopyData);
        }
    }

    public static boolean K(Integer num) {
        return num == null || num.intValue() < 0 || num.intValue() > 255;
    }

    public static boolean L(Integer num) {
        return num == null || num.intValue() < 60 || num.intValue() > 100;
    }

    public static boolean M(Integer num) {
        return num == null || num.intValue() <= 0 || num.intValue() > 100;
    }

    public static String N(String str) {
        try {
            return x1q.c(str);
        } catch (Exception e) {
            wm4.b("StoreUtil", "uncompressData Exception e = " + e.getMessage());
            return null;
        }
    }

    public static String O(String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                JSONObject jSONObject2 = !TextUtils.isEmpty(str) ? new JSONObject(str) : new JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.getString(next));
                }
                return jSONObject2.toString();
            } catch (JSONException e) {
                wm4.b("StoreUtil", "update metadata JSONException e = " + e.getMessage());
            } catch (Exception e2) {
                wm4.b("StoreUtil", "update metadata e = " + e2.getMessage());
            }
        }
        return str;
    }

    public static boolean P(Integer num) {
        return num == null || num.intValue() <= 0 || num.intValue() > 10000;
    }

    public static boolean a(Integer num) {
        return num == null || num.intValue() < 0 || num.intValue() > 100;
    }

    public static boolean b(Integer num) {
        return num == null || num.intValue() <= 0 || num.intValue() > 140;
    }

    public static boolean c(Integer num) {
        return num == null || num.intValue() < 60 || num.intValue() > 300;
    }

    public static boolean d(Double d) {
        return d == null || d.doubleValue() <= AudioStats.AUDIO_AMPLITUDE_NONE || d.doubleValue() > 120.0d;
    }

    public static boolean e(Integer num) {
        return num == null || num.intValue() < 60 || num.intValue() > 500;
    }

    public static void f(List<DBSportMetadata> list, DBOneTimeSport dBOneTimeSport) {
        SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            DBSportMetadata dBSportMetadata = new DBSportMetadata();
            dBSportMetadata.setSsoid(dBOneTimeSport.getSsoid());
            dBSportMetadata.setDataClient(dBOneTimeSport.getDeviceUniqueId());
            dBSportMetadata.setClientModel(TextUtils.isEmpty(dBOneTimeSport.getDeviceType()) ? "Phone" : dBOneTimeSport.getDeviceType());
            dBSportMetadata.setStartTimestamp(dBOneTimeSport.getStartTimestamp());
            dBSportMetadata.setEndTimestamp(dBOneTimeSport.getEndTimestamp());
            dBSportMetadata.setClientDataId(dBOneTimeSport.getClientDataId());
            dBSportMetadata.setSportMode(dBOneTimeSport.getSportMode());
            dBSportMetadata.setSportName(sportMetaData.getSportName());
            dBSportMetadata.setAbnormalTrack(sportMetaData.getAbnormalTrack());
            m(sportMetaData, list, dBSportMetadata);
            n(sportMetaData, list, dBSportMetadata);
            l(dBOneTimeSport, sportMetaData, list, dBSportMetadata);
        }
    }

    public static long g(long j, boolean z) {
        String str = new SimpleDateFormat("HH:mm", Locale.ENGLISH).format(new Date(j));
        if (l80.a(str)) {
            return z ? 1200L : 1920L;
        }
        long j2 = Long.parseLong(str.split(":")[0]);
        if (j2 < 20) {
            j2 += 24;
        }
        return (j2 * 60) + Long.parseLong(str.split(":")[1]);
    }

    public static String h(String str) {
        try {
            return x1q.a(str);
        } catch (Exception e) {
            wm4.b("StoreUtil", "compressData Exception e = " + e.getMessage());
            return null;
        }
    }

    public static boolean i(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return true;
        }
        return !str.equals(str2);
    }

    public static boolean j(Integer num) {
        return num == null || num.intValue() < 0 || num.intValue() > 3;
    }

    public static boolean k(Integer num) {
        return num == null || num.intValue() < 0 || num.intValue() > 10;
    }

    public static void l(DBOneTimeSport dBOneTimeSport, SportMetaData sportMetaData, List<DBSportMetadata> list, DBSportMetadata dBSportMetadata) {
        J(list, dBSportMetadata, 600020, sportMetaData.getModifiedTotalDistance() > 0 ? (int) (sportMetaData.getTotalTime() / sportMetaData.getModifiedTotalDistance()) : sportMetaData.getAvgPace(), -1.0d);
        J(list, dBSportMetadata, 600021, sportMetaData.getBestPace(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600022, sportMetaData.getAvgHeartRate(), -1.0d);
        J(list, dBSportMetadata, 600023, sportMetaData.getMaxHeartRate(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600024, sportMetaData.getMinHeartRate(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600025, sportMetaData.getAvgStepRate(), -1.0d);
        J(list, dBSportMetadata, 600026, sportMetaData.getBestStepRate(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600027, sportMetaData.getModifiedTotalDistance() > 0 ? sportMetaData.getModifiedTotalDistance() : sportMetaData.getTotalDistance(), -1.0d);
        J(list, dBSportMetadata, 600028, sportMetaData.getModifiedTotalDistance() > 0 ? (long) (q42.dataProcess.u(sportMetaData.getModifiedTotalDistance() / 1000.0d, dBOneTimeSport.getSportMode(), AudioStats.AUDIO_AMPLITUDE_NONE) * 1000.0d) : sportMetaData.getTotalCalories(), -1.0d);
        J(list, dBSportMetadata, 600029, sportMetaData.getTotalSteps(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600030, sportMetaData.getTotalTime(), -1.0d);
        J(list, dBSportMetadata, 600031, sportMetaData.getTotalClimb(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600032, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600045, sportMetaData.getFatigue(), -1.0d);
        J(list, dBSportMetadata, 600046, sportMetaData.getPhysicalFitness(), -1.0d);
        J(list, dBSportMetadata, 600047, sportMetaData.getExerciseLoad(), -1.0d);
    }

    public static void m(SportMetaData sportMetaData, List<DBSportMetadata> list, DBSportMetadata dBSportMetadata) {
        RunExtra runExtra = sportMetaData.getRunExtra() != null ? (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class) : null;
        if (runExtra == null) {
            return;
        }
        J(list, dBSportMetadata, 600001, runExtra.getActiveDuration(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600002, runExtra.getMaxSwingSpeed(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600003, runExtra.getAvgSwingFreq(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600004, runExtra.getMaxSwingFreq(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600005, runExtra.getMaxTribble(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600006, runExtra.getOverHandNum(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600007, runExtra.getUnderHandNum(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600008, runExtra.getForeHandNum(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600009, runExtra.getBackHandNum(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600012, runExtra.getAvgPower(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600013, runExtra.getAvgStance(), -1.0d);
        J(list, dBSportMetadata, 600014, runExtra.getAvgVertical(), -1.0d);
        J(list, dBSportMetadata, 600015, runExtra.getAvgVerticalRatio(), -1.0d);
        J(list, dBSportMetadata, 600016, runExtra.getAvgBalance(), -2.0d);
        J(list, dBSportMetadata, 600017, runExtra.getStanceTimeEvaluate(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600018, runExtra.getStanceBalanceEvaluate(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600019, runExtra.getVerticalEvaluate(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600033, runExtra.getFatTime(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600039, runExtra.getWarnUpHrmLower(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600040, runExtra.getWarnUpHrmUpper(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600041, runExtra.getReducingFatHrmUpper(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600042, runExtra.getStaminaHrmUpper(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600043, runExtra.getAerobicHrmUpper(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600044, runExtra.getLimitHrmUpper(), AudioStats.AUDIO_AMPLITUDE_NONE);
        if (!l80.b(runExtra.getHrZone()) && runExtra.getHrZone().size() >= 5) {
            J(list, dBSportMetadata, 600034, runExtra.getHrZone().get(0).intValue(), AudioStats.AUDIO_AMPLITUDE_NONE);
            J(list, dBSportMetadata, 600035, runExtra.getHrZone().get(1).intValue(), AudioStats.AUDIO_AMPLITUDE_NONE);
            J(list, dBSportMetadata, 600036, runExtra.getHrZone().get(2).intValue(), AudioStats.AUDIO_AMPLITUDE_NONE);
            J(list, dBSportMetadata, 600037, runExtra.getHrZone().get(3).intValue(), AudioStats.AUDIO_AMPLITUDE_NONE);
            J(list, dBSportMetadata, 600038, runExtra.getHrZone().get(4).intValue(), AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        J(list, dBSportMetadata, 600048, runExtra.getBestFatBurningDuration(), -1.0d);
        J(list, dBSportMetadata, 600049, runExtra.getFatBurning(), -1.0d);
        J(list, dBSportMetadata, 600050, runExtra.getTotalCal(), -1.0d);
        J(list, dBSportMetadata, 600051, runExtra.getFatBurningHrmMin(), -1.0d);
        J(list, dBSportMetadata, 600052, runExtra.getFatBurningHrmMax(), -1.0d);
        J(list, dBSportMetadata, 600053, runExtra.getLactateHrm(), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600054, w(runExtra.getFatMax()), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600055, w(runExtra.getFatMode()), AudioStats.AUDIO_AMPLITUDE_NONE);
        J(list, dBSportMetadata, 600056, w(runExtra.getFatBurningEfficiency()), AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public static void n(SportMetaData sportMetaData, List<DBSportMetadata> list, DBSportMetadata dBSportMetadata) {
        if (sportMetaData.getVo2MaxExtra() == null) {
            return;
        }
        J(list, dBSportMetadata, 600010, r0.getAerobicTE(), -2.0d);
        J(list, dBSportMetadata, 600011, r0.getVo2max(), -2.0d);
    }

    public static String o() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static boolean p(Integer num) {
        return num == null || num.intValue() < 40 || num.intValue() > 220;
    }

    public static boolean q(Integer num) {
        return num == null || num.intValue() < 16448 || num.intValue() > 65535;
    }

    public static boolean r(long j, long j2, long j3, long j4, long j5) {
        return j == 0 && j2 == 0 && j3 == 0 && j4 == 0 && j5 == 0;
    }

    public static boolean s(long j, long j2, long j3, long j4, long j5, long j6) {
        return j == 0 && j2 == 0 && j3 == 0 && j4 == 0 && j5 == 0 && j6 == 0;
    }

    public static boolean t(String str) {
        return l80.a(str) || str.trim().length() != 32;
    }

    public static boolean u(int i) {
        return Arrays.asList(b).contains(Integer.valueOf(i));
    }

    public static boolean v(String str) {
        if (str == null) {
            return false;
        }
        try {
            return Pattern.compile("\\d*").matcher(str).matches();
        } catch (Exception e) {
            wm4.d("StoreUtil", "isNumeric e:" + e.getMessage());
            return false;
        }
    }

    public static int w(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static long x(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static int y(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            wm4.b("StoreUtil", "parseString2Int e = " + e.getMessage());
            return 0;
        }
    }

    public static long z(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            wm4.b("StoreUtil", "parseString2Long e = " + e.getMessage());
            return 0L;
        }
    }
}
