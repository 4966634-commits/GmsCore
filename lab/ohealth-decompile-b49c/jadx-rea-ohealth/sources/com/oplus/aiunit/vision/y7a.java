package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengineservice.paramscheck.ParamsCheckException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class y7a {
    public final void a(int i, SportHealthData sportHealthData) throws ParamsCheckException {
        if (pao.a(i, sportHealthData)) {
            if (!c(sportHealthData.getStartTimestamp(), sportHealthData.getEndTimestamp())) {
                throw new ParamsCheckException("checkDailyEventData time is not in whole minute");
            }
            return;
        }
        wm4.a("checkDailyEventData", "data: " + sportHealthData.toString());
        throw new ParamsCheckException("checkDailyEventData value is out of range table = " + i);
    }

    public List<SportHealthData> b(DataInsertOption dataInsertOption) throws ParamsCheckException {
        if (dataInsertOption != null) {
            return g(dataInsertOption.getDataTable(), dataInsertOption.getDatas());
        }
        throw new ParamsCheckException("checkInsertOption DataInsertOption is null");
    }

    public final boolean c(long j, long j2) {
        return j % 60000 == 0 && j2 % 60000 == 0 && j2 - j == 60000;
    }

    public final void d(SportHealthData sportHealthData) throws ParamsCheckException {
        if (((OneTimeSport) sportHealthData).getMetaData() == null) {
            throw new ParamsCheckException("checkOneTimeSportData metaData is null");
        }
    }

    public final void e(SportHealthData sportHealthData) throws ParamsCheckException {
        HealthOriginData healthOriginData = (HealthOriginData) sportHealthData;
        if (l80.a(healthOriginData.getData())) {
            throw new ParamsCheckException("checkOriginData data is null or empty");
        }
        if (l80.a(healthOriginData.getDeviceType())) {
            throw new ParamsCheckException("checkOriginData device category is null or empty");
        }
    }

    public final void f(int i, SportHealthData sportHealthData) throws ParamsCheckException {
        if (sportHealthData == null) {
            throw new ParamsCheckException("checkSportHealthData data is null");
        }
        long startTimestamp = sportHealthData.getStartTimestamp();
        if (startTimestamp > sportHealthData.getEndTimestamp() || startTimestamp < 0) {
            throw new ParamsCheckException("startTime > endTime or startTime < 0");
        }
        i(i, sportHealthData);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0068 A[Catch: ParamsCheckException -> 0x0056, TryCatch #0 {ParamsCheckException -> 0x0056, blocks: (B:15:0x003d, B:18:0x004e, B:19:0x0055, B:22:0x0058, B:24:0x0068, B:25:0x007b, B:26:0x0082), top: B:32:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<SportHealthData> g(int i, List<SportHealthData> list) throws ParamsCheckException {
        if (l80.b(list)) {
            throw new ParamsCheckException("checkSportHealthDataList data is null");
        }
        String deviceUniqueId = list.get(0).getDeviceUniqueId();
        boolean zK = pao.k(i);
        if (zK && l80.a(deviceUniqueId)) {
            throw new ParamsCheckException("deviceUniqueId is null or empty");
        }
        String ssoid = list.get(0).getSsoid();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (zK) {
                try {
                    if (!deviceUniqueId.equals(list.get(i2).getDeviceUniqueId())) {
                        throw new ParamsCheckException("deviceUniqueId is not the same in list");
                    }
                    if (ssoid.equals(list.get(i2).getSsoid())) {
                        throw new ParamsCheckException("data not belongs to the same user");
                    }
                    f(i, list.get(i2));
                    arrayList.add(list.get(i2));
                } catch (ParamsCheckException e) {
                    wm4.d("checkSportHealthDataList", "e = : " + e.getMessage() + ", data size: " + list.size() + ", data index: " + i2);
                }
            } else if (ssoid.equals(list.get(i2).getSsoid())) {
            }
        }
        return arrayList;
    }

    public final void h(SportHealthData sportHealthData) {
        SportDataStat sportDataStat = (SportDataStat) sportHealthData;
        if (sportDataStat.getDate() != h55.i(System.currentTimeMillis())) {
            return;
        }
        if (pao.i(sportDataStat.getTotalSteps()) && pao.g(sportDataStat.getTotalDistance()) && pao.d(sportDataStat.getTotalCalories()) && pao.c(sportDataStat.getTotalAltitudeOffset())) {
            return;
        }
        wm4.a("checkStat", "bigger then max");
        throw new ParamsCheckException("checkStat data is bigger then max");
    }

    public final void i(int i, SportHealthData sportHealthData) throws ParamsCheckException {
        if (i == 1001) {
            a(i, sportHealthData);
            return;
        }
        if (i == 1002) {
            h(sportHealthData);
            return;
        }
        if (i == 1004) {
            d(sportHealthData);
            return;
        }
        if (i == 1005 || i == 1027) {
            return;
        }
        switch (i) {
            case 1008:
            case 1009:
            case 1010:
            case 1011:
            case 1012:
                return;
            default:
                switch (i) {
                    case 1014:
                    case 1015:
                    case 1017:
                    case 1018:
                    case 1019:
                    case 1020:
                    case 1021:
                    case AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED /* 1022 */:
                    case AnalyticsListener.EVENT_DRM_KEYS_LOADED /* 1023 */:
                    case 1024:
                    case 1025:
                        return;
                    case 1016:
                        e(sportHealthData);
                        return;
                    default:
                        switch (i) {
                            case AnalyticsListener.EVENT_VIDEO_CODEC_ERROR /* 1030 */:
                            case AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED /* 1031 */:
                            case AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED /* 1032 */:
                            case AnalyticsListener.EVENT_RENDERER_READY_CHANGED /* 1033 */:
                            case 1034:
                            case 1035:
                            case 1036:
                            case 1037:
                            case 1038:
                            case 1039:
                                return;
                            default:
                                switch (i) {
                                    case 1042:
                                    case 1043:
                                    case 1044:
                                    case 1045:
                                    case zzfjm.zzC /* 1046 */:
                                    case zzfjm.zzD /* 1047 */:
                                    case 1048:
                                    case 1049:
                                    case 1050:
                                    case 1051:
                                    case 1052:
                                    case 1053:
                                    case 1054:
                                    case zzfjm.zzE /* 1055 */:
                                    case 1056:
                                    case 1057:
                                    case 1058:
                                    case 1059:
                                    case 1060:
                                    case 1061:
                                    case 1062:
                                    case 1063:
                                    case 1064:
                                        return;
                                    default:
                                        switch (i) {
                                            case 1066:
                                            case 1067:
                                            case 1068:
                                            case 1069:
                                            case 1070:
                                            case 1071:
                                            case 1072:
                                            case 1073:
                                            case 1074:
                                            case 1075:
                                                return;
                                            default:
                                                switch (i) {
                                                    case 1078:
                                                    case 1079:
                                                    case zzfjm.zzF /* 1080 */:
                                                    case 1081:
                                                    case 1082:
                                                    case 1083:
                                                    case 1084:
                                                    case 1085:
                                                    case 1086:
                                                    case 1087:
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 1171:
                                                            case 1172:
                                                            case 1173:
                                                            case 1174:
                                                            case 1175:
                                                            case 1176:
                                                            case 1177:
                                                                return;
                                                            default:
                                                                throw new ParamsCheckException("Unknown data table: " + i);
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }
}
