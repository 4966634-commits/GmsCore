package com.oplus.aiunit.vision;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.oplus.aiunit.vision.qq9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class fid extends tck {
    public boolean e = false;
    public final dhd c = this.b.S0();
    public final gid d = this.b.b1();

    private void i(String str, int i, int i2, boolean z) {
        List<DBOneTimeSportStat> listN = this.d.n(str, i, -2);
        if (!l80.b(listN)) {
            DBOneTimeSportStat dBOneTimeSportStat = listN.get(0);
            dBOneTimeSportStat.setSportMode(-2);
            dBOneTimeSportStat.setSyncStatus(i2);
            wm4.a("OneTimeSportStat", "SportTrackDataStat: " + dBOneTimeSportStat);
            uck.b(1005).a(Collections.singletonList(dBOneTimeSportStat), z);
            return;
        }
        DBOneTimeSportStat dBOneTimeSportStatJ = this.d.j(str, -2, i);
        if (dBOneTimeSportStatJ != null) {
            if (dBOneTimeSportStatJ.getSyncStatus() != 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(dBOneTimeSportStatJ);
                DataSyncOption dataSyncOption = new DataSyncOption();
                dataSyncOption.setSsoid(str);
                dataSyncOption.setEarliestVersion(System.currentTimeMillis());
                try {
                    new q9m(dataSyncOption).m0(arrayList);
                } catch (Exception e) {
                    wm4.b("OneTimeSportStat", "saveTotalStat delete e = " + e.getMessage());
                }
            }
            this.d.k(dBOneTimeSportStatJ);
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        k(list);
    }

    public final DBOneTimeSportStat b(String str, String str2, long j, long j2, int i, int i2, long j3, long j4, long j5, long j6, long j7, long j8, int i3, int i4, short s, int i5, int i6, short s2, int i7, int i8, String str3) {
        DBOneTimeSportStat dBOneTimeSportStat = new DBOneTimeSportStat();
        dBOneTimeSportStat.setSsoid(str);
        dBOneTimeSportStat.setDeviceUniqueId(str2);
        dBOneTimeSportStat.setStartTimestamp(j);
        dBOneTimeSportStat.setEndTimestamp(j2);
        dBOneTimeSportStat.setDate(i);
        dBOneTimeSportStat.setSportMode(i2);
        dBOneTimeSportStat.setTotalSteps(j3);
        dBOneTimeSportStat.setTotalDistance(j4);
        dBOneTimeSportStat.setTotalCalories(j5);
        dBOneTimeSportStat.setTotalDuration(j6);
        dBOneTimeSportStat.setMaxDuration(j7);
        dBOneTimeSportStat.setTotalAltitudeOffset(j8);
        dBOneTimeSportStat.setTotalCounts(i3);
        dBOneTimeSportStat.setTotalAbnormalCounts(i4);
        dBOneTimeSportStat.setFastestPace(s);
        dBOneTimeSportStat.setLongestDistance(i5);
        dBOneTimeSportStat.setOxMax(i6);
        dBOneTimeSportStat.setBritishFastestPace(s2);
        dBOneTimeSportStat.setDisplay(i7);
        dBOneTimeSportStat.setSyncStatus(i8);
        dBOneTimeSportStat.setTimezone(str3);
        return dBOneTimeSportStat;
    }

    public final long c(DBOneTimeSport dBOneTimeSport) {
        long totalCalories = 0;
        if (dBOneTimeSport == null) {
            return 0L;
        }
        if (bfk.o.contains(Integer.valueOf(dBOneTimeSport.getSportMode()))) {
            TrackMetaData trackMetaData = (TrackMetaData) nk8.a(dBOneTimeSport.getMetaData(), TrackMetaData.class);
            if (trackMetaData != null && trackMetaData.getAbnormalTrack() == 0) {
                totalCalories = trackMetaData.getTotalCalories();
            }
        } else {
            SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
            if (sportMetaData != null && sportMetaData.getFitSourceType() != 1) {
                totalCalories = sportMetaData.getTrainedCalorie();
            }
        }
        return dBOneTimeSport.getDel() == 1 ? totalCalories * (-1) : totalCalories;
    }

    public final long d(DBOneTimeSport dBOneTimeSport) {
        long totalTime = 0;
        if (dBOneTimeSport == null) {
            return 0L;
        }
        if (bfk.o.contains(Integer.valueOf(dBOneTimeSport.getSportMode()))) {
            TrackMetaData trackMetaData = (TrackMetaData) nk8.a(dBOneTimeSport.getMetaData(), TrackMetaData.class);
            if (trackMetaData != null && trackMetaData.getAbnormalTrack() == 0) {
                totalTime = trackMetaData.getTotalTime();
            }
        } else {
            SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
            if (sportMetaData != null && sportMetaData.getFitSourceType() != 1) {
                totalTime = sportMetaData.getTrainedDuration();
            }
        }
        return dBOneTimeSport.getDel() == 1 ? totalTime * (-1) : totalTime;
    }

    public final void e(DBOneTimeSport dBOneTimeSport, long j, long j2, int i, String str, DBOneTimeSportStat dBOneTimeSportStat, int i2, long j3, long j4) {
        long totalCalories;
        long totalDuration;
        if (dBOneTimeSportStat != null) {
            totalCalories = dBOneTimeSportStat.getTotalCalories();
            totalDuration = dBOneTimeSportStat.getTotalDuration();
        } else {
            totalCalories = 0;
            totalDuration = 0;
        }
        long j5 = j3 + totalCalories;
        long j6 = j4 + totalDuration;
        wm4.c("OneTimeSportStat", "insertOrUpdateNoStepsOneTimeSportCalories() sportMode: " + i2 + ", calories: " + j5);
        DBOneTimeSportStat dBOneTimeSportStat2 = new DBOneTimeSportStat();
        dBOneTimeSportStat2.setSportMode(i2);
        dBOneTimeSportStat2.setStartTimestamp(j);
        dBOneTimeSportStat2.setEndTimestamp(j2);
        dBOneTimeSportStat2.setSsoid(str);
        if (j5 <= 0) {
            j5 = 0;
        }
        dBOneTimeSportStat2.setTotalCalories(j5);
        dBOneTimeSportStat2.setTotalDuration(j6 > 0 ? j6 : 0L);
        dBOneTimeSportStat2.setDate(i);
        dBOneTimeSportStat2.setSyncStatus(0);
        uck.b(1005).a(Collections.singletonList(dBOneTimeSportStat2), dBOneTimeSport.getDel() == 1);
    }

    public final void f(DBOneTimeSport dBOneTimeSport, int i, String str, DBSportDataStat dBSportDataStat, int i2, long j, long j2) {
        long totalCalories;
        int totalWorkoutMinutes;
        int i3 = (int) (j2 / 60000);
        if (dBSportDataStat != null) {
            totalCalories = dBSportDataStat.getTotalCalories();
            totalWorkoutMinutes = dBSportDataStat.getTotalWorkoutMinutes();
        } else {
            totalCalories = 0;
            totalWorkoutMinutes = 0;
        }
        long j3 = j + totalCalories;
        if (j3 > 0) {
            totalCalories = j3;
        }
        int i4 = i3 + totalWorkoutMinutes;
        if (i4 > 0) {
            totalWorkoutMinutes = i4;
        }
        wm4.c("OneTimeSportStat", "insertOrUpdateSportStatAddOneTimeSportCalories() sportMode: " + i2 + ", calories: " + totalCalories);
        DBSportDataStat dBSportDataStat2 = new DBSportDataStat();
        dBSportDataStat2.setSportMode(i2);
        dBSportDataStat2.setSsoid(str);
        dBSportDataStat2.setTotalCalories(Math.max(totalCalories, 0L));
        dBSportDataStat2.setTotalWorkoutMinutes(Math.max(totalWorkoutMinutes, 0));
        dBSportDataStat2.setDate(i);
        dBSportDataStat2.setUpdateTimestamp(dBOneTimeSport.getTimestamp());
        dBSportDataStat2.setSyncStatus(0);
        ((b8k) uck.b(1002)).j(dBSportDataStat2, dBOneTimeSport.getDel() == 1, true);
    }

    public final void g(DBOneTimeSport dBOneTimeSport, int i, String str, long j, long j2, int i2, int i3) {
        qq9.c cVar = q42.spData;
        if (cVar.getLong(cVar.h(), 0L) == dBOneTimeSport.getTimestamp()) {
            wm4.c("OneTimeSportStat", "processData the record's end time is equal the previous!!!");
            return;
        }
        boolean zU = cgl.u(i2);
        wm4.c("OneTimeSportStat", "statDayTypeTrack() sportTrack sync status is " + i3 + ", hasNoStepSport: " + zU + ", deviceCategory: " + dBOneTimeSport.getDeviceType() + ", sportMode: " + i2);
        if (!zU || i3 == 1) {
            return;
        }
        y6k y6kVarQ0 = AppDatabase.M(this.a).Q0();
        DBOneTimeSportStat dBOneTimeSportStatJ = this.d.j(str, -3, i);
        DBOneTimeSportStat dBOneTimeSportStatJ2 = this.d.j(str, -4, i);
        long jC = "Phone".equals(dBOneTimeSport.getDeviceType()) ? c(dBOneTimeSport) : 0L;
        long jD = o56.e(dBOneTimeSport.getDeviceType()) ? d(dBOneTimeSport) : 0L;
        if (o56.d(dBOneTimeSport.getDeviceType()) && i2 == 9) {
            wm4.c("OneTimeSportStat", "statDayTypeTrack() add to watch or band sport stat!");
            long j3 = jC;
            long j4 = jD;
            e(dBOneTimeSport, j, j2, i, str, dBOneTimeSportStatJ, -3, j3, j4);
            f(dBOneTimeSport, i, str, y6kVarQ0.j(str, -3, i), -3, j3, j4);
            f(dBOneTimeSport, i, str, y6kVarQ0.j(str, -2, i), -2, j3, j4);
            qq9.c cVar2 = q42.spData;
            cVar2.s(cVar2.h(), dBOneTimeSport.getTimestamp());
            return;
        }
        long j5 = jC;
        long j6 = jD;
        if ("Phone".equals(dBOneTimeSport.getDeviceType())) {
            e(dBOneTimeSport, j, j2, i, str, dBOneTimeSportStatJ2, -4, j5, j6);
            f(dBOneTimeSport, i, str, y6kVarQ0.j(str, -4, i), -4, j5, j6);
            f(dBOneTimeSport, i, str, y6kVarQ0.j(str, -2, i), -2, j5, j6);
            qq9.c cVar3 = q42.spData;
            cVar3.s(cVar3.h(), dBOneTimeSport.getTimestamp());
        }
    }

    public final void h(DBOneTimeSport dBOneTimeSport, boolean z) {
        String ssoid = dBOneTimeSport.getSsoid();
        int sportMode = dBOneTimeSport.getSportMode();
        long jR = h55.r(dBOneTimeSport.getStartTimestamp());
        long jL = h55.l(dBOneTimeSport.getStartTimestamp());
        int i = h55.i(dBOneTimeSport.getStartTimestamp());
        j(this.c.t(ssoid, jR, jL, sportMode), dBOneTimeSport, z);
        i(ssoid, i, dBOneTimeSport.getSyncStatus() != 1 ? 0 : 1, z);
        if (i == h55.i(System.currentTimeMillis()) && dBOneTimeSport.getModifiedTime() == 0) {
            this.e = true;
        }
    }

    public final void j(List<DBOneTimeSport> list, DBOneTimeSport dBOneTimeSport, boolean z) {
        List<DBOneTimeSport> arrayList;
        if (l80.b(list)) {
            wm4.d("OneTimeSportStat", "statDayTrack dbSportTracks is null or empty!");
            arrayList = new ArrayList<>();
        } else {
            arrayList = list;
        }
        wm4.a("OneTimeSportStat", "statDayTrack dbSportTracks = " + arrayList.size() + ", type: " + dBOneTimeSport.getSportMode());
        int iMax = 0;
        int i = 0;
        int i2 = 0;
        long totalSteps = 0L;
        long totalDistance = 0;
        long trainedCalorie = 0;
        long trainedDuration = 0;
        long creepingWave = 0;
        short sMax = Short.MAX_VALUE;
        boolean z2 = z;
        long trainedDuration2 = 0;
        for (DBOneTimeSport dBOneTimeSport2 : arrayList) {
            String metaData = dBOneTimeSport2.getMetaData();
            wm4.a("OneTimeSportStat", "statDayTrack metaData:" + metaData);
            if (bfk.e(dBOneTimeSport2.getSportMode())) {
                SportMetaData sportMetaData = (SportMetaData) nk8.a(metaData, SportMetaData.class);
                if (sportMetaData == null) {
                    wm4.d("OneTimeSportStat", "statDayTrack fitnessMetaData is null!");
                } else {
                    trainedCalorie += sportMetaData.getTrainedCalorie();
                    trainedDuration += sportMetaData.getTrainedDuration();
                    if (trainedDuration2 < sportMetaData.getTrainedDuration()) {
                        trainedDuration2 = sportMetaData.getTrainedDuration();
                    }
                }
            } else {
                TrackMetaData trackMetaData = (TrackMetaData) nk8.a(metaData, TrackMetaData.class);
                if (trackMetaData == null) {
                    wm4.d("OneTimeSportStat", "statDayTrack trackMetaData is null!");
                } else if (trackMetaData.getAbnormalTrack() != 0) {
                    wm4.d("OneTimeSportStat", "statDayTrack is abnormalTrack");
                    i2++;
                    z2 = true;
                } else {
                    totalSteps += trackMetaData.getTotalSteps();
                    totalDistance += trackMetaData.getTotalDistance();
                    trainedCalorie += trackMetaData.getTotalCalories();
                    trainedDuration += trackMetaData.getTotalTime();
                    trainedDuration2 = Math.max(trainedDuration2, trackMetaData.getTotalTime());
                    creepingWave += trackMetaData.getCreepingWave();
                    Map<String, Integer> wearSportData = trackMetaData.getWearSportData();
                    if (wearSportData != null && wearSportData.containsKey("max_met")) {
                        int iIntValue = ((int) (wearSportData.get("max_met") == null ? 0.0f : r11.intValue() * 3.5f)) >> 16;
                        if (iIntValue > i) {
                            i = iIntValue;
                        }
                    }
                    sMax = (short) Math.max(0, Math.min(trackMetaData.getAvgPace(), (int) sMax));
                    iMax = Math.max(trackMetaData.getTotalDistance(), iMax);
                }
            }
        }
        int i3 = h55.i(dBOneTimeSport.getStartTimestamp());
        int i4 = dBOneTimeSport.getSyncStatus() != 1 ? 0 : 1;
        String ssoid = dBOneTimeSport.getSsoid();
        short s = sMax;
        String deviceUniqueId = dBOneTimeSport.getDeviceUniqueId();
        long jR = h55.r(dBOneTimeSport.getStartTimestamp());
        long jL = h55.l(dBOneTimeSport.getStartTimestamp());
        int sportMode = dBOneTimeSport.getSportMode();
        wm4.c("OneTimeSportStat", String.format("totalSteps:%s, totalDistance:%s, totalCalories:%s, maxDuration:%s, longestDistance:%s, sportMode:%s, count:%s, date:%s", Long.valueOf(totalSteps), Long.valueOf(totalDistance), Long.valueOf(trainedCalorie), Long.valueOf(trainedDuration2), Integer.valueOf(iMax), Integer.valueOf(sportMode), Integer.valueOf(arrayList.size()), Integer.valueOf(i3)));
        uck.b(1005).a(Collections.singletonList(b(ssoid, deviceUniqueId, jR, jL, i3, sportMode, totalSteps, totalDistance, trainedCalorie, trainedDuration, trainedDuration2, creepingWave, arrayList.size(), i2, s, iMax, i, (short) 0, 1, i4, h55.s(dBOneTimeSport.getTimezone()))), z2);
        g(dBOneTimeSport, i3, ssoid, jR, jL, sportMode, i4);
    }

    public final synchronized void k(List<SportHealthData> list) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.e = false;
            Iterator<SportHealthData> it = list.iterator();
            while (it.hasNext()) {
                DBOneTimeSport dBOneTimeSport = (DBOneTimeSport) it.next();
                if ("THIRD".equals(dBOneTimeSport.getDeviceType())) {
                    wm4.c("OneTimeSportStat", "third record, not stat!");
                } else {
                    boolean z = true;
                    if (dBOneTimeSport.getDel() != 1 && dBOneTimeSport.getDisplay() != 2) {
                        z = false;
                    }
                    h(dBOneTimeSport, z);
                    l(dBOneTimeSport);
                }
            }
            if (this.e) {
                wm4.c("OneTimeSportStat", "statDayTrack today tracks stat changed!");
                z12.e(this.a, 2);
                z12.e(this.a, 22);
            }
            wm4.c("OneTimeSportStat", "saveStat size = " + list.size() + ", totalTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(DBOneTimeSport dBOneTimeSport) {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        if (dBOneTimeSport.getSyncStatus() != 0) {
            return;
        }
        try {
            String metaData = dBOneTimeSport.getMetaData();
            wm4.c("OneTimeSportStat", "metaDataJson:" + metaData);
            if (!l80.a(metaData) && metaData.contains("planId") && metaData.contains("trainingId") && (jsonElement = JsonParser.parseString(metaData).getAsJsonObject().get("runExtra")) != null && !jsonElement.isJsonNull()) {
                if (jsonElement.isJsonObject()) {
                    asJsonObject = jsonElement.getAsJsonObject();
                } else {
                    if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
                        wm4.d("OneTimeSportStat", "trySendStrengthTrainingPlanBroadcast runExtraElement format invalid");
                        return;
                    }
                    String asString = jsonElement.getAsString();
                    if (l80.a(asString)) {
                        return;
                    }
                    JsonElement string = JsonParser.parseString(asString);
                    if (!string.isJsonObject()) {
                        wm4.d("OneTimeSportStat", "trySendStrengthTrainingPlanBroadcast runExtraParsedElement is not json object");
                        return;
                    }
                    asJsonObject = string.getAsJsonObject();
                }
                JsonElement jsonElement2 = asJsonObject.get("planId");
                JsonElement jsonElement3 = asJsonObject.get("trainingId");
                if (jsonElement2 != null && !jsonElement2.isJsonNull() && jsonElement3 != null && !jsonElement3.isJsonNull()) {
                    long asLong = jsonElement2.getAsLong();
                    long asLong2 = jsonElement3.getAsLong();
                    if (asLong <= 0 || asLong2 <= 0) {
                        return;
                    }
                    int sportMode = dBOneTimeSport.getSportMode();
                    String clientDataId = dBOneTimeSport.getClientDataId();
                    long startTimestamp = dBOneTimeSport.getStartTimestamp();
                    long endTimestamp = dBOneTimeSport.getTimestamp();
                    wm4.c("OneTimeSportStat", "trySendStrengthTrainingPlanBroadcast: planId=" + asLong + ", trainingId=" + asLong2 + ", sportMode=" + sportMode + ", clientDataId=" + clientDataId + ", startTimestamp=" + startTimestamp + ", endTimestamp=" + endTimestamp);
                    z12.p(this.a, asLong, asLong2, sportMode, clientDataId, startTimestamp, endTimestamp);
                }
            }
        } catch (Exception e) {
            wm4.b("OneTimeSportStat", "trySendStrengthTrainingPlanBroadcast error: " + e.getMessage());
        }
    }
}
