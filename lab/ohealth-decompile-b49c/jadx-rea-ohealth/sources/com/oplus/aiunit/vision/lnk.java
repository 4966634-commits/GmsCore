package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.google.gson.Gson;
import com.heytap.device.protocol.bean.SportRecordData;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import com.heytap.health.device.sportrecord.parse.SportRecordParseNative;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.fitness.FitnessProto$GpsDataItem;
import com.heytap.health.protocol.fitness.FitnessProto$RealtimeDataItem;
import com.heytap.health.protocol.fitness.FitnessProto$SportRecordReport;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordDetailData;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordForIWatch;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportRecordGpsData;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* loaded from: classes8.dex */
public class lnk {
    public static /* synthetic */ double a(Integer num) {
        return num.intValue() / 1000000.0d;
    }

    public static /* synthetic */ double b(Integer num) {
        return num.intValue() / 1000000.0d;
    }

    public static String c(String str) {
        String str2 = "\"awName\":\"" + h() + "\"}";
        if (TextUtils.isEmpty(str) || !str.startsWith("{") || !str.endsWith("}")) {
            return "{" + str2;
        }
        String strTrim = str.substring(0, str.length() - 1).trim();
        if (strTrim.endsWith(Consistents.CONTACT_DOS)) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        return strTrim + Consistents.SPLIT_DOS + str2;
    }

    public static double d(byte[] bArr) {
        long j = 0;
        for (int i = 0; i < 8; i++) {
            j |= (bArr[i] & 255) << (i * 8);
        }
        return Double.longBitsToDouble(j);
    }

    public static float e(byte[] bArr) {
        return Float.intBitsToFloat((int) ((((int) ((((int) ((bArr[0] & 255) | (bArr[1] << 8))) & 65535) | (bArr[2] << 16))) & ViewCompat.MEASURED_SIZE_MASK) | (bArr[3] << 24)));
    }

    public static int f(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            i |= (bArr[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public static SportRecordData g(FitnessProto$SportRecordReport fitnessProto$SportRecordReport, String str, List<SportRecordData.DetailData> list, List<SportRecordData.GpsData> list2) {
        SportRecordData sportRecordData = new SportRecordData();
        sportRecordData.sportId = fitnessProto$SportRecordReport.getSportId();
        sportRecordData.sportType = fitnessProto$SportRecordReport.getSportType();
        sportRecordData.sportName = fitnessProto$SportRecordReport.getSportName();
        sportRecordData.startTime = fitnessProto$SportRecordReport.getStartTime();
        sportRecordData.endTime = fitnessProto$SportRecordReport.getEndTime();
        sportRecordData.totalSteps = fitnessProto$SportRecordReport.getTotalSteps();
        sportRecordData.totalDistance = fitnessProto$SportRecordReport.getTotalDistance();
        sportRecordData.totalTime = fitnessProto$SportRecordReport.getTotalTime();
        sportRecordData.totalCalories = fitnessProto$SportRecordReport.getTotalCalories();
        sportRecordData.totalHeight = fitnessProto$SportRecordReport.getTotalHeight();
        sportRecordData.avgHeartRate = fitnessProto$SportRecordReport.getAvgHeartRate();
        sportRecordData.avgSpeed = fitnessProto$SportRecordReport.getAvgSpeed();
        sportRecordData.maxSpeed = fitnessProto$SportRecordReport.getMaxSpeed();
        sportRecordData.avgFrequency = fitnessProto$SportRecordReport.getAvgFrequency();
        sportRecordData.achievePercent = fitnessProto$SportRecordReport.getAchievePercent();
        sportRecordData.timeZone = fitnessProto$SportRecordReport.getTimeZone();
        sportRecordData.extra = str;
        sportRecordData.detailData = list;
        sportRecordData.gpsData = list2;
        return sportRecordData;
    }

    public static String h() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        return (userDeviceInfoH == null || TextUtils.isEmpty(userDeviceInfoH.getName())) ? "Apple Watch" : userDeviceInfoH.getName();
    }

    public static boolean i(List list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    public static List<SportRecordData.DetailData> j(File file) {
        y22 y22VarD;
        try {
            y22VarD = xed.d(xed.k(file));
        } catch (Throwable th) {
            th = th;
            y22VarD = null;
        }
        try {
            long jN = y22VarD.n();
            if (jN <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            y22VarD.V(6L);
            int iH0 = y22VarD.h0();
            int i = y22VarD.readByte() & 255;
            if ((file.length() - 30) % 8 == 0) {
                y22VarD.V(11L);
            } else {
                y22VarD.V(13L);
            }
            long j = jN / 8;
            for (int i2 = 0; i2 < j; i2++) {
                iH0 += i;
                SportRecordData.DetailData detailData = new SportRecordData.DetailData();
                detailData.timeStamp = iH0;
                detailData.pace = Integer.valueOf(y22VarD.m());
                detailData.heartRate = Integer.valueOf(y22VarD.readByte() & 255);
                detailData.frequency = Integer.valueOf(y22VarD.m());
                detailData.distance = Integer.valueOf(y22VarD.readByte() & 255);
                detailData.stamina = Integer.valueOf(y22VarD.readByte() & 255);
                detailData.state = Integer.valueOf(y22VarD.readByte() & 255);
                arrayList.add(detailData);
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            try {
                f2b.g("Data-Sync", "Parse detail fail:" + th.getMessage());
                return null;
            } finally {
                q(y22VarD);
            }
        }
    }

    public static List<SportRecordData.GpsData> k(File file) {
        List<SportRecordData.GpsData> list;
        y22 y22VarD;
        List<SportRecordData.GpsData> list2 = null;
        try {
            y22VarD = xed.d(xed.k(file));
            try {
                long jN = y22VarD.n();
                y22VarD.V(28L);
                int iH0 = y22VarD.h0();
                double d = d(y22VarD.V(8L));
                double d2 = d(y22VarD.V(8L));
                long j = (jN - 24) / 12;
                if (j <= 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < j) {
                    iH0 += y22VarD.m();
                    float fE = e(y22VarD.V(4L));
                    float fE2 = e(y22VarD.V(4L));
                    int i2 = y22VarD.readByte() & 255;
                    int i3 = y22VarD.readByte() & 255;
                    SportRecordData.GpsData gpsData = new SportRecordData.GpsData();
                    list = list2;
                    y22 y22Var = y22VarD;
                    try {
                        gpsData.timeStamp = iH0;
                        d2 += fE2;
                        gpsData.latitude = d2;
                        d += fE;
                        gpsData.longitude = d;
                        gpsData.speed = i2;
                        gpsData.state = i3;
                        arrayList.add(gpsData);
                        i++;
                        y22VarD = y22Var;
                        list2 = list;
                    } catch (Throwable th) {
                        th = th;
                        y22VarD = y22Var;
                        try {
                            f2b.g("Data-Sync", "Parse gps fail:" + th.getMessage());
                            return list;
                        } finally {
                            q(y22VarD);
                        }
                    }
                }
                q(y22VarD);
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                list = list2;
            }
        } catch (Throwable th3) {
            th = th3;
            list = null;
            y22VarD = null;
        }
    }

    public static SportRecordV2 l(String str) {
        f2b.o("Data-Sync", "Sport record parse from customize TLV start");
        return SportRecordParseNative.INSTANCE.parseSportRecord(str);
    }

    public static SportRecordV2 m(String str) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                SportRecordV2 sportRecordV2T = t(FitnessProtoV2$SportRecordForIWatch.parseFrom(fileInputStream));
                fileInputStream.close();
                return sportRecordV2T;
            } finally {
            }
        } catch (IOException e) {
            f2b.o("Data-Sync", "Parse sport record fail:" + e);
            return null;
        }
    }

    public static SportRecordData n(File file) throws IOException {
        FileReader fileReader;
        f2b.o("Data-Sync", "Sport record parse from JSON start");
        try {
            fileReader = new FileReader(file);
            try {
                SportRecordData sportRecordData = (SportRecordData) new Gson().fromJson((Reader) fileReader, SportRecordData.class);
                try {
                    fileReader.close();
                    return sportRecordData;
                } catch (IOException e) {
                    f2b.g("Data-Sync", "parseSportRecord: close ex " + e);
                    return sportRecordData;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    f2b.g("Data-Sync", "Parse record from json fail:" + th.getMessage());
                    return null;
                } finally {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException e2) {
                            f2b.g("Data-Sync", "parseSportRecord: close ex " + e2);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileReader = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static SportRecordData o(File file) {
        y22 y22VarD;
        String str;
        f2b.o("Data-Sync", "Sport record parse from TLV start");
        try {
            y22VarD = xed.d(xed.k(file));
            str = "read report length";
        } catch (Throwable th) {
            th = th;
            y22VarD = null;
            str = null;
        }
        try {
            int iF = f(y22VarD.V(2L));
            if (iF == 0) {
                f2b.o("Data-Sync", "Sport record parse error, report size is 0");
                return null;
            }
            FitnessProto$SportRecordReport from = FitnessProto$SportRecordReport.parseFrom(y22VarD.V(iF));
            int iF2 = f(y22VarD.V(2L));
            f2b.o("Data-Sync", "Sport record extra size=" + iF2);
            String str2 = iF2 > 0 ? new String(y22VarD.V(iF2)) : null;
            byte[] bArrV = y22VarD.V(2L);
            ArrayList arrayList = new ArrayList();
            if ((bArrV[1] & 1) == 1) {
                long jP = p(y22VarD);
                boolean z = true;
                while (z) {
                    long jP2 = p(y22VarD);
                    long j = jP2 >> 1;
                    z = (jP2 & 1) == 1;
                    arrayList.add(r(FitnessProto$RealtimeDataItem.parseFrom(y22VarD.V(j)), jP));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (((bArrV[1] >> 1) & 1) == 1) {
                long jP3 = p(y22VarD);
                boolean z2 = true;
                while (z2) {
                    long jP4 = p(y22VarD);
                    long j2 = jP4 >> 1;
                    z2 = (jP4 & 1) == 1;
                    arrayList2.add(s(FitnessProto$GpsDataItem.parseFrom(y22VarD.V(j2)), jP3));
                }
            }
            return g(from, str2, arrayList, arrayList2);
        } catch (Throwable th2) {
            th = th2;
            try {
                f2b.g("Data-Sync", "Parse detail fail:" + th.getMessage() + " when=" + str);
                return null;
            } finally {
                q(y22VarD);
            }
        }
    }

    public static long p(y22 y22Var) throws IOException {
        byte b = y22Var.readByte();
        int i = b & 127;
        int i2 = 0;
        while (((b >> 7) & 1) == 1) {
            i2++;
            b = y22Var.readByte();
            i |= (b & 127) << (i2 * 7);
        }
        return i & 4294967295L;
    }

    public static void q(ztj ztjVar) {
        if (ztjVar != null) {
            try {
                ztjVar.close();
            } catch (IOException e) {
                f2b.g("Data-Sync", "safeClose: ex " + e);
            }
        }
    }

    public static SportRecordData.DetailData r(FitnessProto$RealtimeDataItem fitnessProto$RealtimeDataItem, long j) {
        SportRecordData.DetailData detailData = new SportRecordData.DetailData();
        if ((j & 1) == 1) {
            detailData.timeStamp = fitnessProto$RealtimeDataItem.getTimeStamp();
        }
        if (((j >> 1) & 1) == 1) {
            detailData.pace = Integer.valueOf(fitnessProto$RealtimeDataItem.getPace());
        }
        if (((j >> 2) & 1) == 1) {
            detailData.heartRate = Integer.valueOf(fitnessProto$RealtimeDataItem.getHeartRate());
        }
        if (((j >> 3) & 1) == 1) {
            detailData.frequency = Integer.valueOf(fitnessProto$RealtimeDataItem.getFrequency());
        }
        if (((j >> 4) & 1) == 1) {
            detailData.elevation = Integer.valueOf(fitnessProto$RealtimeDataItem.getElevation());
        }
        if (((j >> 5) & 1) == 1) {
            detailData.state = Integer.valueOf(fitnessProto$RealtimeDataItem.getState());
        }
        if (((j >> 6) & 1) == 1) {
            detailData.distance = Integer.valueOf(fitnessProto$RealtimeDataItem.getDistance());
        }
        if (((j >> 7) & 1) == 1) {
            detailData.stamina = Integer.valueOf(fitnessProto$RealtimeDataItem.getStamina());
        }
        if (((j >> 8) & 1) == 1) {
            detailData.stride = Integer.valueOf(fitnessProto$RealtimeDataItem.getStride());
        }
        return detailData;
    }

    public static SportRecordData.GpsData s(FitnessProto$GpsDataItem fitnessProto$GpsDataItem, long j) {
        SportRecordData.GpsData gpsData = new SportRecordData.GpsData();
        if ((j & 1) == 1) {
            gpsData.timeStamp = fitnessProto$GpsDataItem.getTimeStamp();
        }
        if (((j >> 1) & 1) == 1) {
            gpsData.latitude = fitnessProto$GpsDataItem.getLatitude();
        }
        if (((j >> 2) & 1) == 1) {
            gpsData.longitude = fitnessProto$GpsDataItem.getLongitude();
        }
        if (((j >> 3) & 1) == 1) {
            gpsData.speed = fitnessProto$GpsDataItem.getSpeed();
        }
        if (((j >> 4) & 1) == 1) {
            gpsData.state = fitnessProto$GpsDataItem.getState();
        }
        return gpsData;
    }

    public static SportRecordV2 t(FitnessProtoV2$SportRecordForIWatch fitnessProtoV2$SportRecordForIWatch) {
        SportRecordV2 sportRecordV2 = new SportRecordV2();
        sportRecordV2.setIWatchRecord(true);
        if (fitnessProtoV2$SportRecordForIWatch.hasReport()) {
            FitnessProto$SportRecordReport report = fitnessProtoV2$SportRecordForIWatch.getReport();
            sportRecordV2.setSportId(report.getSportId());
            sportRecordV2.setSportName(report.getSportName());
            sportRecordV2.setSportType(report.getSportType());
            sportRecordV2.setStartTime(report.getStartTime());
            sportRecordV2.setEndTime(report.getEndTime());
            sportRecordV2.setTotalDistance(report.getTotalDistance());
            sportRecordV2.setTotalTime(report.getTotalTime());
            sportRecordV2.setTotalCalories(report.getTotalCalories());
            sportRecordV2.setTotalHeight(report.getTotalHeight());
            sportRecordV2.setTotalSteps(report.getTotalSteps());
            sportRecordV2.setAvgFrequency(report.getAvgFrequency());
            sportRecordV2.setAvgHeartRate(report.getAvgHeartRate());
            sportRecordV2.setAvgSpeed(report.getAvgSpeed());
            sportRecordV2.setMaxSpeed(report.getMaxSpeed());
            sportRecordV2.setExtra(c(report.getExtra()));
        }
        if (fitnessProtoV2$SportRecordForIWatch.hasDetailData()) {
            FitnessProtoV2$SportRecordDetailData detailData = fitnessProtoV2$SportRecordForIWatch.getDetailData();
            SportRecordV2.DetailData detailData2 = new SportRecordV2.DetailData();
            if (i(detailData.getTimestampList())) {
                detailData2.setTimestamp(detailData.getTimestampList().stream().mapToLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.gnk
                    @Override // java.util.function.ToLongFunction
                    public final long applyAsLong(Object obj) {
                        return ((Long) obj).longValue();
                    }
                }).toArray());
            }
            if (i(detailData.getStateList())) {
                detailData2.setState(detailData.getStateList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getPaceList())) {
                detailData2.setPace(detailData.getPaceList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getHeartRateList())) {
                detailData2.setHeartRate(detailData.getHeartRateList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getFrequencyList())) {
                detailData2.setFrequency(detailData.getFrequencyList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getElevationList())) {
                detailData2.setElevation(detailData.getElevationList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getDistanceList())) {
                detailData2.setDistance(detailData.getDistanceList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getStrideList())) {
                detailData2.setStride(detailData.getStrideList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            if (i(detailData.getTreadmillSlopeList())) {
                detailData2.setTreadmillSlope(detailData.getTreadmillSlopeList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) obj).intValue();
                    }
                }).toArray());
            }
            sportRecordV2.setDetailData(detailData2);
        }
        if (fitnessProtoV2$SportRecordForIWatch.hasGpsData()) {
            FitnessProtoV2$SportRecordGpsData gpsData = fitnessProtoV2$SportRecordForIWatch.getGpsData();
            SportRecordV2.GpsData gpsData2 = new SportRecordV2.GpsData();
            gpsData2.setTimestamp(gpsData.getTimestampList().stream().mapToLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.gnk
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((Long) obj).longValue();
                }
            }).toArray());
            gpsData2.setLatitude(gpsData.getLatitudeList().stream().mapToDouble(new ToDoubleFunction() { // from class: com.oplus.aiunit.vision.hnk
                @Override // java.util.function.ToDoubleFunction
                public final double applyAsDouble(Object obj) {
                    return lnk.b((Integer) obj);
                }
            }).toArray());
            gpsData2.setLongitude(gpsData.getLongitudeList().stream().mapToDouble(new ToDoubleFunction() { // from class: com.oplus.aiunit.vision.ink
                @Override // java.util.function.ToDoubleFunction
                public final double applyAsDouble(Object obj) {
                    return lnk.a((Integer) obj);
                }
            }).toArray());
            gpsData2.setSpeed(gpsData.getSpeedList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.jnk
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((Float) obj).intValue();
                }
            }).toArray());
            gpsData2.setState(gpsData.getStateList().stream().mapToInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.knk
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((Integer) obj).intValue();
                }
            }).toArray());
            sportRecordV2.setGpsData(gpsData2);
        }
        return sportRecordV2;
    }
}
