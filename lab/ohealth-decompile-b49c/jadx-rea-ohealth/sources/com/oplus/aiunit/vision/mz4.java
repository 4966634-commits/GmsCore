package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.protobuf.ByteString;
import com.heytap.databaseengine.api.ISportHealthDataAPI;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.model.EcgDetail;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RecoveryHeartRate;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.model.snore.HrvData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.device.protocol.bean.SportRecordData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.protocol.fitness.FitnessProto$HrvData;
import com.heytap.health.protocol.workout.WorkoutProto$RecoveryHeartRate;
import com.heytap.health.protocol.workout.WorkoutProto$SportsRecoveryHeartRateData;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.health.gpshandler.GpsPoint;
import com.heytap.wsport.data.FitRecordDataRead;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class mz4 {
    public static final ISportHealthDataAPI a = SportHealthDataAPI.getInstance();

    public static class a {
        public String a;
        public int b;
        public int c;
        public int d;

        public a() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ udd c(EcgDetail ecgDetail, String str, CommonBackBean commonBackBean) {
        UserInfo userInfo;
        if (commonBackBean.getObj() != null) {
            List list = (List) commonBackBean.getObj();
            userInfo = list.size() > 0 ? (UserInfo) list.get(0) : null;
        }
        f2b.c("Data-Sync", "getuserinfo succeed > " + commonBackBean);
        return m(ecgDetail, str, userInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(FitRecordDataRead.VoocFitDetail voocFitDetail, List<SportHealthData> list, String str) {
        int iG;
        int iG2;
        int iG3;
        int iG4;
        int iG5 = 0;
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(voocFitDetail.getExtra()).getString("sportLoadDataBean"));
            iG = g(jSONObject, "intensityFlashIdx");
            try {
                iG2 = g(jSONObject, "intensityResInfo");
            } catch (Exception e) {
                e = e;
                iG2 = 0;
                iG3 = iG2;
                iG4 = iG3;
                f2b.v("Data-Sync", "buildExerciseIntensityData e:" + e.getMessage());
                if (iG3 != 0) {
                    ExerciseIntensity exerciseIntensity = new ExerciseIntensity();
                    exerciseIntensity.setSsoid(h());
                    exerciseIntensity.setDataClient(str);
                    exerciseIntensity.setClientModel(oz4.a(str));
                    exerciseIntensity.setStartTimestamp(voocFitDetail.getTimeBegin() * 1000);
                    exerciseIntensity.setUpdateTimestamp(voocFitDetail.getTimeBegin() * 1000);
                    exerciseIntensity.setSportMode(9);
                    exerciseIntensity.setDuration(voocFitDetail.getDuration() * 1000);
                    exerciseIntensity.setValue(Double.valueOf(iG5));
                    exerciseIntensity.setRawExerciseIntensity(Integer.valueOf(iG3));
                    exerciseIntensity.setAlgoResult(Integer.valueOf(iG2));
                    exerciseIntensity.setFlashId(Integer.valueOf(iG));
                    exerciseIntensity.setAlgoExerciseLoad(Integer.valueOf(iG4));
                    list.add(exerciseIntensity);
                }
                ExerciseIntensity exerciseIntensity2 = new ExerciseIntensity();
                exerciseIntensity2.setSsoid(h());
                exerciseIntensity2.setDataClient(str);
                exerciseIntensity2.setClientModel(oz4.a(str));
                exerciseIntensity2.setStartTimestamp(voocFitDetail.getTimeBegin() * 1000);
                exerciseIntensity2.setUpdateTimestamp(voocFitDetail.getTimeBegin() * 1000);
                exerciseIntensity2.setSportMode(9);
                exerciseIntensity2.setDuration(voocFitDetail.getDuration() * 1000);
                exerciseIntensity2.setValue(Double.valueOf(iG5));
                exerciseIntensity2.setRawExerciseIntensity(Integer.valueOf(iG3));
                exerciseIntensity2.setAlgoResult(Integer.valueOf(iG2));
                exerciseIntensity2.setFlashId(Integer.valueOf(iG));
                exerciseIntensity2.setAlgoExerciseLoad(Integer.valueOf(iG4));
                list.add(exerciseIntensity2);
                f2b.o("Data-Sync", "intensity and algo result both 0 or duration is 0");
                return;
            }
            try {
                iG3 = g(jSONObject, "originalIntensity");
                try {
                    iG4 = g(jSONObject, "trainload");
                } catch (Exception e2) {
                    e = e2;
                    iG4 = 0;
                }
            } catch (Exception e3) {
                e = e3;
                iG3 = 0;
                iG4 = iG3;
                f2b.v("Data-Sync", "buildExerciseIntensityData e:" + e.getMessage());
                if (iG3 != 0) {
                }
                f2b.o("Data-Sync", "intensity and algo result both 0 or duration is 0");
                return;
            }
            try {
                iG5 = g(jSONObject, "userIntensity");
            } catch (Exception e4) {
                e = e4;
                f2b.v("Data-Sync", "buildExerciseIntensityData e:" + e.getMessage());
                if (iG3 != 0) {
                }
                f2b.o("Data-Sync", "intensity and algo result both 0 or duration is 0");
                return;
            }
        } catch (Exception e5) {
            e = e5;
            iG = 0;
            iG2 = 0;
        }
        if ((iG3 != 0 && iG2 == 0) || voocFitDetail.getDuration() <= 0) {
            f2b.o("Data-Sync", "intensity and algo result both 0 or duration is 0");
            return;
        }
        ExerciseIntensity exerciseIntensity22 = new ExerciseIntensity();
        exerciseIntensity22.setSsoid(h());
        exerciseIntensity22.setDataClient(str);
        exerciseIntensity22.setClientModel(oz4.a(str));
        exerciseIntensity22.setStartTimestamp(voocFitDetail.getTimeBegin() * 1000);
        exerciseIntensity22.setUpdateTimestamp(voocFitDetail.getTimeBegin() * 1000);
        exerciseIntensity22.setSportMode(9);
        exerciseIntensity22.setDuration(voocFitDetail.getDuration() * 1000);
        exerciseIntensity22.setValue(Double.valueOf(iG5));
        exerciseIntensity22.setRawExerciseIntensity(Integer.valueOf(iG3));
        exerciseIntensity22.setAlgoResult(Integer.valueOf(iG2));
        exerciseIntensity22.setFlashId(Integer.valueOf(iG));
        exerciseIntensity22.setAlgoExerciseLoad(Integer.valueOf(iG4));
        list.add(exerciseIntensity22);
    }

    public static a e(SportRecordData sportRecordData, String str) {
        a aVar;
        HashMap map;
        a aVar2 = new a();
        HashMap map2 = new HashMap();
        StringBuilder sb = new StringBuilder("5,time,Lat,Long,state,speed");
        List<SportRecordData.GpsData> list = sportRecordData.gpsData;
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("Data-Sync", "Start smooth path, before size=" + sportRecordData.gpsData.size());
            List<GpsPoint> listF = mi8.INSTANCE.f(sportRecordData.gpsData, a45.a(sportRecordData.sportType));
            f2b.o("Data-Sync", "End smooth path, after size=" + listF.size() + ", costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            for (GpsPoint gpsPoint : listF) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append(gpsPoint.getTimestamp() * 1000);
                sb.append(Consistents.CONTACT_DOS);
                sb.append(gpsPoint.getLatitude());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(gpsPoint.getLongitude());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(gpsPoint.getState());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(gpsPoint.getSpeed());
            }
        }
        map2.put("gps", sb.toString());
        List<SportRecordData.DetailData> list2 = sportRecordData.detailData;
        if (list2 == null || list2.isEmpty()) {
            aVar = aVar2;
            map = map2;
        } else {
            StringBuilder sb2 = new StringBuilder("2,time,heartRate");
            StringBuilder sb3 = new StringBuilder("2,time,frequency");
            StringBuilder sb4 = new StringBuilder("2,time,pace");
            StringBuilder sb5 = new StringBuilder("2,time,elevation");
            StringBuilder sb6 = new StringBuilder("2,time,state");
            StringBuilder sb7 = new StringBuilder("2,time,distance");
            StringBuilder sb8 = new StringBuilder("2,time,stamina");
            StringBuilder sb9 = new StringBuilder("2,time,stride");
            Iterator<SportRecordData.DetailData> it = sportRecordData.detailData.iterator();
            int iMax = 0;
            int iMin = Integer.MAX_VALUE;
            int iMax2 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            while (it.hasNext()) {
                SportRecordData.DetailData next = it.next();
                Iterator<SportRecordData.DetailData> it2 = it;
                a aVar3 = aVar2;
                long j = next.timeStamp * 1000;
                HashMap map3 = map2;
                Integer num = next.heartRate;
                if (num != null) {
                    iMax = Math.max(iMax, num.intValue());
                    sb2.append(Consistents.CONTACT_DOS);
                    sb2.append(j);
                    sb2.append(Consistents.CONTACT_DOS);
                    sb2.append(next.heartRate);
                    z = true;
                }
                Integer num2 = next.frequency;
                if (num2 != null) {
                    iMax2 = Math.max(iMax2, num2.intValue());
                    sb3.append(Consistents.CONTACT_DOS);
                    sb3.append(j);
                    sb3.append(Consistents.CONTACT_DOS);
                    sb3.append(next.frequency);
                    z2 = true;
                }
                Integer num3 = next.pace;
                if (num3 != null) {
                    if (num3.intValue() > 0) {
                        iMin = Math.min(iMin, next.pace.intValue());
                    }
                    sb4.append(Consistents.CONTACT_DOS);
                    sb4.append(j);
                    sb4.append(Consistents.CONTACT_DOS);
                    sb4.append(next.pace);
                    z3 = true;
                }
                if (next.elevation != null) {
                    sb5.append(Consistents.CONTACT_DOS);
                    sb5.append(j);
                    sb5.append(Consistents.CONTACT_DOS);
                    sb5.append(next.elevation);
                    z4 = true;
                }
                if (next.state != null) {
                    sb6.append(Consistents.CONTACT_DOS);
                    sb6.append(j);
                    sb6.append(Consistents.CONTACT_DOS);
                    sb6.append(next.state);
                    z5 = true;
                }
                if (next.distance != null) {
                    sb7.append(Consistents.CONTACT_DOS);
                    sb7.append(j);
                    sb7.append(Consistents.CONTACT_DOS);
                    sb7.append(next.distance);
                    z6 = true;
                }
                if (next.stamina != null) {
                    sb8.append(Consistents.CONTACT_DOS);
                    sb8.append(j);
                    sb8.append(Consistents.CONTACT_DOS);
                    sb8.append(next.stamina);
                    z7 = true;
                }
                if (next.stride != null) {
                    sb9.append(Consistents.CONTACT_DOS);
                    sb9.append(j);
                    sb9.append(Consistents.CONTACT_DOS);
                    sb9.append(next.stride);
                    z8 = true;
                }
                aVar2 = aVar3;
                it = it2;
                map2 = map3;
            }
            aVar = aVar2;
            HashMap map4 = map2;
            aVar.b = iMax;
            if (iMin == Integer.MAX_VALUE) {
                iMin = 0;
            }
            aVar.c = iMin;
            aVar.d = iMax2;
            if (z) {
                String string = sb2.toString();
                map = map4;
                map.put(RecordCombinedLineChart.KEY_HEART_RATE, string);
            } else {
                map = map4;
            }
            if (z2) {
                map.put(RecordCombinedLineChart.KEY_STEP_CADENCE, sb3.toString());
            }
            if (z3) {
                map.put(RecordCombinedLineChart.KEY_PACE, sb4.toString());
            }
            if (z4) {
                map.put("elevation", sb5.toString());
            }
            if (z5) {
                map.put("state", sb6.toString());
            }
            if (z6) {
                map.put("distance", sb7.toString());
            }
            if (z7) {
                map.put("stamina", sb8.toString());
            }
            if (z8) {
                map.put(RecordCombinedLineChart.KEY_STRIDE, sb9.toString());
            }
        }
        if (!map.isEmpty()) {
            aVar.a = nk8.g(map);
        }
        return aVar;
    }

    public static String f(long j) {
        return yfn.a(j);
    }

    public static int g(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getInt(str);
        } catch (Exception e) {
            f2b.g("Data-Sync", "getJsonInt:" + e.getMessage());
            return 0;
        }
    }

    public static String h() {
        return hnh.l().t("user_ssoid");
    }

    public static void i(List<SportHealthData> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1079);
        dataInsertOption.setDatas(list);
        u8m u8mVar = new u8m();
        a.insertSportHealthData(dataInsertOption).subscribe(u8mVar);
        if (u8mVar.a()) {
            return;
        }
        f2b.g("Data-Sync", "save fitRecord exerciseIntensity fail");
    }

    public static int j(uv5 uv5Var) {
        if (uv5Var.R7()) {
            return 0;
        }
        return (uv5Var.T7() || uv5Var.getWatch3() || uv5Var.getWatch4()) ? 1 : 64;
    }

    public static OneTimeSport k(SportRecordData sportRecordData, String str) {
        int i = sportRecordData.sportType;
        OneTimeSport oneTimeSport = new OneTimeSport();
        f2b.o("Data-Sync", "Sport record id=" + sportRecordData.sportId);
        if (!TextUtils.isEmpty(sportRecordData.sportId) && ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.jz4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                uv5 uv5Var = (uv5) obj;
                return Boolean.valueOf(uv5Var.T7() || uv5Var.getWatch3());
            }
        })).booleanValue()) {
            f2b.o("Data-Sync", "Set sport record id, sportId=" + sportRecordData.sportId);
            oneTimeSport.setClientDataId(sportRecordData.sportId);
        }
        oneTimeSport.setDeviceUniqueId(str);
        oneTimeSport.setStartTimestamp(sportRecordData.startTime * 1000);
        oneTimeSport.setEndTimestamp(sportRecordData.endTime * 1000);
        oneTimeSport.setSportMode(i);
        oneTimeSport.setDeviceType(oz4.a(str));
        oneTimeSport.setTimezone(sportRecordData.timeZone);
        oneTimeSport.setSsoid(h());
        oneTimeSport.setVersion(100);
        a aVarE = e(sportRecordData, str);
        oneTimeSport.setData(aVarE.a);
        SportMetaData sportMetaData = new SportMetaData();
        sportMetaData.setTotalCalories(sportRecordData.totalCalories * 1000);
        sportMetaData.setTrainedCalorie(sportRecordData.totalCalories * 1000);
        sportMetaData.setTotalDistance(sportRecordData.totalDistance);
        sportMetaData.setTotalTime(sportRecordData.totalTime * 1000);
        sportMetaData.setTrainedDuration(sportRecordData.totalTime * 1000);
        sportMetaData.setRunExtra(sportRecordData.extra);
        sportMetaData.setTotalSteps(sportRecordData.totalSteps);
        sportMetaData.setTotalClimb(sportRecordData.totalHeight);
        sportMetaData.setAvgHeartRate(sportRecordData.avgHeartRate);
        sportMetaData.setAvgPace(sportRecordData.avgSpeed);
        sportMetaData.setAvgStepRate(sportRecordData.avgFrequency);
        sportMetaData.setSportType(i);
        if (!TextUtils.isEmpty(sportRecordData.sportName)) {
            sportMetaData.setSportName(sportRecordData.sportName);
        }
        sportMetaData.setMaxHeartRate(aVarE.b);
        if (y9k.a(str).p4()) {
            sportMetaData.setBestPace(sportRecordData.maxSpeed);
        } else {
            sportMetaData.setBestPace(aVarE.c);
        }
        sportMetaData.setBestStepRate(aVarE.d);
        oneTimeSport.setMetaData(nk8.g(sportMetaData));
        f2b.c("Data-Sync", "recordToOneTimeSport record: " + oneTimeSport.toString());
        return oneTimeSport;
    }

    public static boolean l(final EcgDetail ecgDetail, final String str) {
        u8m u8mVar = new u8m();
        SportHealthDataAPI.getInstance().getUserInfo(h()).N(new g98() { // from class: com.oplus.aiunit.vision.kz4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return mz4.c(ecgDetail, str, (CommonBackBean) obj);
            }
        }).subscribe(u8mVar);
        return u8mVar.a();
    }

    public static udd<CommonBackBean> m(EcgDetail ecgDetail, String str, UserInfo userInfo) throws JSONException {
        ArrayList arrayList = new ArrayList();
        ECGRecord eCGRecord = new ECGRecord();
        eCGRecord.setAvgHeartRate(ecgDetail.getAvgHeartrate());
        eCGRecord.setDeviceUniqueId(str);
        eCGRecord.setSsoid(h());
        eCGRecord.setEcgId(ecgDetail.getEcgId());
        eCGRecord.setHand(ecgDetail.getHand());
        eCGRecord.setEcgId(ecgDetail.getEcgId());
        eCGRecord.setSource(ecgDetail.getSource());
        eCGRecord.setEndTimestamp(ecgDetail.getTimeEnd() * 1000);
        eCGRecord.setStartTimestamp(ecgDetail.getTimeBegin() * 1000);
        eCGRecord.setDeviceVersion(((Integer) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.lz4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(mz4.j((uv5) obj));
            }
        })).intValue());
        try {
            eCGRecord.setEcgResultId(ecgDetail.getEcgResultId());
            eCGRecord.setEcgResultName(ecgDetail.getEcgResultName());
            eCGRecord.setEcgAppVersion(ecgDetail.getAppVersion());
            eCGRecord.setSymptoms(ecgDetail.getSymptoms());
            eCGRecord.setAvgHeartRate(ecgDetail.getEcgHeartRate());
            if (userInfo != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userName", userInfo.getUserName());
                jSONObject.put("gender", userInfo.getSex());
                jSONObject.put(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, userInfo.getBirthday());
                jSONObject.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, userInfo.getHeight());
                jSONObject.put("weight", userInfo.getWeight());
                eCGRecord.setUserInfo(jSONObject.toString());
            }
            f2b.c("Data-Sync", "save ecg detail " + ecgDetail);
        } catch (JSONException e) {
            f2b.f(e.getMessage());
        }
        StringBuilder sb = new StringBuilder("1,ecg");
        String data = ecgDetail.getData();
        if (!TextUtils.isEmpty(data)) {
            for (String str2 : data.split(Consistents.CONTACT_DOS)) {
                sb.append(Consistents.CONTACT_DOS);
                sb.append(str2);
            }
        }
        String lstHeartrate = ecgDetail.getLstHeartrate();
        StringBuilder sb2 = new StringBuilder("1,heartRate");
        if (!TextUtils.isEmpty(lstHeartrate)) {
            for (String str3 : lstHeartrate.split(Consistents.CONTACT_DOS)) {
                sb2.append(Consistents.CONTACT_DOS);
                sb2.append(str3);
            }
        }
        HashMap map = new HashMap();
        map.put(RecordCombinedLineChart.KEY_HEART_RATE, sb2.toString());
        map.put("ecg", sb.toString());
        eCGRecord.setData(nk8.g(map));
        eCGRecord.setVersion(0);
        arrayList.add(eCGRecord);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1012);
        dataInsertOption.setDatas(arrayList);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
    }

    public static boolean n(List<FitRecordDataRead.VoocFitDetail> list, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (FitRecordDataRead.VoocFitDetail voocFitDetail : list) {
            d(voocFitDetail, arrayList2, str);
            StringBuilder sb = new StringBuilder("2,time,heartRate");
            OneTimeSport oneTimeSport = new OneTimeSport();
            oneTimeSport.setStartTimestamp(voocFitDetail.getTimeBegin() * 1000);
            oneTimeSport.setEndTimestamp(voocFitDetail.getTimeEnd() * 1000);
            oneTimeSport.setSportMode(9);
            oneTimeSport.setSsoid(h());
            oneTimeSport.setDeviceUniqueId(str);
            String heartRateDetail = voocFitDetail.getHeartRateDetail();
            if (TextUtils.isEmpty(heartRateDetail)) {
                s(sb, oneTimeSport);
            } else {
                List listAsList = Arrays.asList(heartRateDetail.split(Consistents.CONTACT_DOS));
                if (listAsList.isEmpty()) {
                    s(sb, oneTimeSport);
                } else {
                    fjm.a("saveFitnessRecord2DB--> 健身记录存在心率数据 ");
                    fjm.b("saveFitnessRecord2DB 心率数据-->", heartRateDetail);
                    long duration = (voocFitDetail.getDuration() * 1000) / listAsList.size();
                    for (int i = 0; i < listAsList.size(); i++) {
                        sb.append(Consistents.CONTACT_DOS);
                        sb.append(i * duration);
                        sb.append(Consistents.CONTACT_DOS);
                        sb.append((String) listAsList.get(i));
                    }
                    HashMap map = new HashMap();
                    map.put(RecordCombinedLineChart.KEY_HEART_RATE, sb.toString());
                    oneTimeSport.setData(nk8.g(map));
                }
            }
            SportMetaData sportMetaDataA = FitRecordDataRead.a(voocFitDetail);
            sportMetaDataA.setAvgHeartRate(voocFitDetail.getAvgHeartRate());
            sportMetaDataA.setFinishNumber(Math.max(voocFitDetail.getTrainTimes(), 1));
            sportMetaDataA.setFitSourceType(2);
            oneTimeSport.setDeviceType(oz4.a(str));
            oneTimeSport.setMetaData(nk8.g(sportMetaDataA));
            arrayList.add(oneTimeSport);
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(arrayList);
        u8m u8mVar = new u8m();
        a.insertFitData(dataInsertOption).subscribe(u8mVar);
        i(arrayList2);
        return u8mVar.a();
    }

    public static boolean o(FitnessProto$HrvData fitnessProto$HrvData, String str) throws InterruptedException {
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED);
        List<Integer> stateList = fitnessProto$HrvData.getStateList();
        long jR = r(fitnessProto$HrvData.getStartTime());
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < stateList.size()) {
            HrvData hrvData = new HrvData();
            hrvData.setSsoid(h());
            hrvData.setHrvValue(stateList.get(i).intValue());
            hrvData.setDeviceUniqueId(str);
            hrvData.setStartTimestamp((i * 60 * 1000) + jR);
            i++;
            hrvData.setEndTimestamp((i * 60 * 1000) + jR);
            arrayList.add(hrvData);
        }
        dataInsertOption.setDatas(arrayList);
        u8m u8mVar = new u8m();
        a.insertSportHealthData(dataInsertOption).subscribe(u8mVar);
        boolean zA = u8mVar.a();
        if (!zA) {
            f2b.g("Data-Sync", "Save HRV data fail, data startTime=" + f(fitnessProto$HrvData.getStartTime() * 1000) + ", size=" + fitnessProto$HrvData.getStateCount());
        }
        return zA;
    }

    public static boolean p(SportRecordData sportRecordData, String str) throws InterruptedException {
        OneTimeSport oneTimeSportK = k(sportRecordData, str);
        oneTimeSportK.setClientDataId(UUID.randomUUID().toString().replace("-", ""));
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(Collections.singletonList(oneTimeSportK));
        u8m u8mVar = new u8m();
        if (bfk.e(sportRecordData.sportType)) {
            a.insertFitData(dataInsertOption).subscribe(u8mVar);
        } else {
            a.insertSportHealthData(dataInsertOption).subscribe(u8mVar);
        }
        boolean zA = u8mVar.a();
        if (!zA) {
            f2b.o("Data-Sync", "Sport record, save fail, startTime=" + f(oneTimeSportK.getStartTimestamp()) + " endTime=" + f(oneTimeSportK.getEndTimestamp()) + " sportMode=" + oneTimeSportK.getSportMode());
        }
        return zA;
    }

    public static boolean q(WorkoutProto$SportsRecoveryHeartRateData workoutProto$SportsRecoveryHeartRateData, String str) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        for (WorkoutProto$RecoveryHeartRate workoutProto$RecoveryHeartRate : workoutProto$SportsRecoveryHeartRateData.getDataList()) {
            RecoveryHeartRate recoveryHeartRate = new RecoveryHeartRate();
            recoveryHeartRate.setDeviceUniqueId(str);
            recoveryHeartRate.setSsoid(h());
            recoveryHeartRate.setSportMode(workoutProto$RecoveryHeartRate.getSportType());
            recoveryHeartRate.setDeviceCategory(oz4.a(str));
            recoveryHeartRate.setStartTimestamp(workoutProto$RecoveryHeartRate.getSportsStartTime() * 1000);
            recoveryHeartRate.setEndTimestamp(workoutProto$RecoveryHeartRate.getSportsEndTime() * 1000);
            StringBuilder sb = new StringBuilder("2,time,value,");
            ByteString heartRate = workoutProto$RecoveryHeartRate.getHeartRate();
            List<Integer> offsetList = workoutProto$RecoveryHeartRate.getOffsetList();
            if (heartRate.size() != offsetList.size()) {
                f2b.g("Data-Sync", "Recovery heart rate time offset and data size not equal, oSize=" + offsetList.size() + " dSize=" + heartRate.size());
            }
            int iMin = Math.min(offsetList.size(), heartRate.size());
            for (int i = 0; i < iMin; i++) {
                sb.append((workoutProto$RecoveryHeartRate.getStartTime() + offsetList.get(i).intValue()) * 1000);
                sb.append(Consistents.CONTACT_DOS);
                sb.append(heartRate.byteAt(i) & 255);
                sb.append(Consistents.CONTACT_DOS);
            }
            recoveryHeartRate.setRecoveryHeartRate(sb.toString());
            arrayList.add(recoveryHeartRate);
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1044);
        dataInsertOption.setDatas(arrayList);
        u8m u8mVar = new u8m();
        a.insertSportHealthData(dataInsertOption).subscribe(u8mVar);
        boolean zA = u8mVar.a();
        f2b.o("Data-Sync", "Save sports recovery heart rate result=" + zA);
        return zA;
    }

    public static long r(long j) {
        Date date = new Date(j * 1000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return LocalDateTime.parse(simpleDateFormat.format(date), DateTimeFormatter.ofPattern("yyyyMMdd HH:mm")).toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    public static void s(StringBuilder sb, OneTimeSport oneTimeSport) {
        sb.append(Consistents.CONTACT_DOS);
        sb.append(0);
        sb.append(Consistents.CONTACT_DOS);
        sb.append("0");
        HashMap map = new HashMap();
        map.put(RecordCombinedLineChart.KEY_HEART_RATE, sb.toString());
        oneTimeSport.setData(nk8.g(map));
    }
}
