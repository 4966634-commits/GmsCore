package com.heytap.sports.map.base.utils;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nk8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public final class SportRecordDataFormatUtils {
    public static Map<String, String> a(String str) {
        try {
            return (Map) new Gson().fromJson(str, new TypeToken<Map<String, String>>() { // from class: com.heytap.sports.map.base.utils.SportRecordDataFormatUtils.1
            }.getType());
        } catch (JsonSyntaxException e) {
            f2b.c("SportRecordDataFormatUtils", "dataParseMap Gson fromJson exception ,data:" + str);
            f2b.g("SportRecordDataFormatUtils", "dataParseMap Gson fromJson exception ,message:" + e.getMessage());
            return null;
        }
    }

    public static String b(List<TimeStampedData> list) {
        StringBuilder sb = new StringBuilder("2,time,elevation");
        for (TimeStampedData timeStampedData : list) {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(timeStampedData.getTimestamp());
            sb.append(Consistents.CONTACT_DOS);
            sb.append(timeStampedData.getY());
        }
        return sb.toString();
    }

    @NotNull
    public static Map<Integer, Integer> c(String str, TrackMetaData trackMetaData) {
        f2b.c("SportRecordDataFormatUtils", "getKmPaceData version = " + str);
        f2b.c("SportRecordDataFormatUtils", "getKmPaceData metaData = " + trackMetaData.toString());
        boolean zL = fwk.L();
        if (str == null || str.equals("Phone")) {
            return zL ? new ArrayMap() : trackMetaData.getPaceMap();
        }
        RunExtra runExtraD = d(trackMetaData.getRunExtra());
        if (runExtraD == null) {
            return new ArrayMap();
        }
        List<Integer> milePace = zL ? runExtraD.getMilePace() : runExtraD.getKmPace();
        if (milePace == null) {
            return new ArrayMap();
        }
        ArrayMap arrayMap = new ArrayMap();
        int iIntValue = 0;
        for (int i = 0; i < milePace.size(); i++) {
            arrayMap.put(Integer.valueOf(i), milePace.get(i));
            iIntValue += milePace.get(i).intValue();
        }
        if (trackMetaData.getTotalDistance() % 1000 > 10) {
            arrayMap.put(Integer.valueOf(arrayMap.size()), Integer.valueOf(arrayMap.size() > 0 ? (int) (((trackMetaData.getTotalTime() / 1000) - iIntValue) / ((trackMetaData.getTotalDistance() / 1000.0d) % 1.0d)) : trackMetaData.getAvgPace()));
        }
        f2b.c("SportRecordDataFormatUtils", "getKmPaceData metaData = " + arrayMap.toString());
        return arrayMap;
    }

    public static RunExtra d(String str) {
        return (RunExtra) nk8.a(str, RunExtra.class);
    }

    public static List<TimeStampedData> e(String str, String str2, boolean z) {
        String str3;
        if (str != null) {
            try {
                Map map = (Map) nk8.b(str, new TypeToken<Map<String, String>>() { // from class: com.heytap.sports.map.base.utils.SportRecordDataFormatUtils.2
                }.getType());
                if (map != null && (str3 = (String) map.get(str2)) != null) {
                    ArrayList arrayList = new ArrayList();
                    int i = Integer.parseInt(str3.substring(0, 1));
                    String[] strArrSplit = str3.split(Consistents.CONTACT_DOS);
                    for (int i2 = i + 1; i2 < strArrSplit.length - 1; i2 += i) {
                        long j = Long.parseLong(strArrSplit[i2]);
                        float f = Float.parseFloat(strArrSplit[i2 + 1]);
                        if (arrayList.size() != 0 || f != 0.0f || !z) {
                            arrayList.add(new TimeStampedData(j, f));
                        }
                    }
                    return arrayList;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static List<TrackPoint> f(OneTimeSport oneTimeSport) {
        try {
            return oneTimeSport.getVersion() > 1 ? g(oneTimeSport.getData(), oneTimeSport.getDeviceType()) : l(oneTimeSport.getData());
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static List<TrackPoint> g(String str, String str2) throws NumberFormatException {
        int i;
        int i2;
        Map<String, String> mapA = a(str);
        if (mapA == null) {
            f2b.o("SportRecordDataFormatUtils", "getTrackPointsFromMapData, dataMap is null ");
            return new ArrayList();
        }
        String str3 = mapA.get("gps");
        if (str3 != null && str3.length() > (i2 = (i = Integer.parseInt(str3.substring(0, 1))) + 1)) {
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit = str3.split(Consistents.CONTACT_DOS);
            for (i2 = (i = Integer.parseInt(str3.substring(0, 1))) + 1; i2 < (strArrSplit.length - i) + 1; i2 += i) {
                long j = Long.parseLong(strArrSplit[i2]);
                if (j != 0) {
                    boolean zEquals = "1".equals(strArrSplit[i2 + 3]);
                    float f = Float.parseFloat(strArrSplit[i2 + 4]);
                    if (str2 != null && str2.equals("Watch") && f != 0.0f) {
                        f = 1000.0f / f;
                    }
                    arrayList.add(new TrackPoint(new LatLng(Double.parseDouble(strArrSplit[i2 + 1]), Double.parseDouble(strArrSplit[i2 + 2])), j, f, 0.0f, zEquals));
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static String h(List<TrackPoint> list) {
        StringBuilder sb = new StringBuilder("5,time,Lat,Long,state,speed");
        for (TrackPoint trackPoint : list) {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(trackPoint.getTimeStamp());
            sb.append(Consistents.CONTACT_DOS);
            sb.append(trackPoint.getLatitude());
            sb.append(Consistents.CONTACT_DOS);
            sb.append(trackPoint.getLongitude());
            sb.append(Consistents.CONTACT_DOS);
            sb.append(trackPoint.isPause() ? 1 : 0);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(trackPoint.getSpeed());
        }
        return sb.toString();
    }

    public static String i(List<TimeStampedData> list) {
        StringBuilder sb = new StringBuilder("2,time,frequency");
        for (TimeStampedData timeStampedData : list) {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(timeStampedData.getTimestamp());
            sb.append(Consistents.CONTACT_DOS);
            sb.append(timeStampedData.getY());
        }
        return sb.toString();
    }

    public static TrackPoint j(OneTimeSport oneTimeSport) {
        if (oneTimeSport == null || TextUtils.isEmpty(oneTimeSport.getData())) {
            return null;
        }
        f2b.c("SportRecordDataFormatUtils", "stringToOneTrackPoint version = " + oneTimeSport.getVersion());
        if (oneTimeSport.getVersion() <= 1) {
            return k(oneTimeSport.getData());
        }
        Map<String, String> mapA = a(oneTimeSport.getData());
        if (mapA == null) {
            f2b.o("SportRecordDataFormatUtils", "stringToOneTrackPoint, dataMap is null ");
            return null;
        }
        String str = mapA.get("gps");
        if (str != null && !str.isEmpty()) {
            String[] strArrSplit = str.split(Consistents.CONTACT_DOS);
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = i + 1;
            if (strArrSplit.length > i2) {
                return new TrackPoint(new LatLng(Double.parseDouble(strArrSplit[i + 2]), Double.parseDouble(strArrSplit[i + 3])), Float.parseFloat(strArrSplit[i2]), Boolean.parseBoolean(strArrSplit[i + 4]));
            }
        }
        return null;
    }

    public static TrackPoint k(String str) {
        if (str != null && !str.contains("isPause") && !str.contains("false")) {
            String[] strArrSplit = str.split(":")[0].split(Consistents.CONTACT_DOS);
            if (strArrSplit.length >= 4) {
                try {
                    return new TrackPoint(new LatLng(Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1])), Float.parseFloat(strArrSplit[2]), Integer.parseInt(strArrSplit[3]) == 1);
                } catch (NumberFormatException e) {
                    f2b.g("SportRecordDataFormatUtils", "stringToOneTrackPoint:" + e.getMessage());
                }
            }
        }
        return null;
    }

    public static List<TrackPoint> l(String str) throws NumberFormatException {
        if (str == null) {
            return new ArrayList();
        }
        if (str.contains("isPause") || str.contains("false")) {
            return new ArrayList();
        }
        String[] strArrSplit = str.split(":");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(Consistents.CONTACT_DOS);
            boolean z = true;
            LatLng latLng = new LatLng(Double.parseDouble(strArrSplit2[0]), Double.parseDouble(strArrSplit2[1]));
            float f = Float.parseFloat(strArrSplit2[2]);
            if (Integer.parseInt(strArrSplit2[3]) != 1) {
                z = false;
            }
            arrayList.add(new TrackPoint(latLng, f, z));
        }
        return arrayList;
    }
}
