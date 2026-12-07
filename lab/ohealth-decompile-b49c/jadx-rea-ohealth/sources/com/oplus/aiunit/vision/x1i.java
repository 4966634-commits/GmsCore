package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x1i extends j8<DBOneTimeSport> {
    public final z4d e;
    public final fid f;

    public x1i() {
        super(DBOneTimeSport.class);
        this.e = z4d.h();
        this.f = (fid) uck.b(1004);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBOneTimeSport> list) throws JSONException {
        JSONObject jSONObject;
        Iterator<DBOneTimeSport> it;
        JSONObject jSONObject2;
        int iE;
        String strengthTrainingExtra;
        JSONObject jSONObject3;
        DBOneTimeSport dBOneTimeSport;
        int i;
        int i2;
        Iterator it2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (DBOneTimeSport dBOneTimeSport2 : list) {
            if (dBOneTimeSport2.getStartTimestamp() < jCurrentTimeMillis) {
                jCurrentTimeMillis = dBOneTimeSport2.getStartTimestamp();
            }
        }
        w7a.INSTANCE.a().b(this.a, 1004, jCurrentTimeMillis);
        Iterator<DBOneTimeSport> it3 = list.iterator();
        boolean z = false;
        while (it3.hasNext()) {
            DBOneTimeSport next = it3.next();
            wm4.a("SequenceDataMerge", "merge insert data is: " + next);
            if (cgl.t(next.getClientDataId())) {
                next.setClientDataId(cgl.o());
            }
            try {
                jSONObject = new JSONObject(next.getMetaData());
            } catch (Exception e) {
                wm4.a("SequenceDataMerge", "Exception:" + e.getMessage());
                jSONObject = null;
            }
            if (jSONObject == null) {
                wm4.a("SequenceDataMerge", "merge insert data metadata is null, start timestamp is " + next.getStartTimestamp());
            } else {
                String deviceUniqueId = next.getDeviceUniqueId();
                this.a = next.getSsoid();
                wm4.a("SequenceDataMerge", "merge, ssoid: " + this.a);
                long startTimestamp = next.getStartTimestamp();
                long endTimestamp = next.getEndTimestamp();
                int sportMode = next.getSportMode();
                String deviceType = next.getDeviceType();
                int i3 = 2;
                List<Integer> listF = this.e.f(2);
                List<DBOneTimeSport> listI = this.e.i(this.a, deviceUniqueId, startTimestamp, endTimestamp, sportMode);
                wm4.a("SequenceDataMerge", "merge, sameTrackList: " + listI);
                if (l80.b(listI)) {
                    Iterator<DBOneTimeSport> it4 = it3;
                    int iE2 = e(jSONObject, "abnormalTrack", 0);
                    int i4 = 1000;
                    if (iE2 == 0 || iE2 == 1000) {
                        ArrayList arrayList = new ArrayList();
                        List<DBOneTimeSport> listD = this.e.d(this.a, startTimestamp, endTimestamp, sportMode);
                        if (!l80.b(listD)) {
                            wm4.a("SequenceDataMerge", "insert data is included!");
                            arrayList.addAll(listD);
                        }
                        List<DBOneTimeSport> listG = this.e.g(this.a, startTimestamp, endTimestamp, sportMode);
                        if (!l80.b(listG)) {
                            wm4.a("SequenceDataMerge", "local data is included!");
                            arrayList.addAll(listG);
                        }
                        List<DBOneTimeSport> listJ = this.e.j(this.a, startTimestamp - 300000, startTimestamp + 300000, sportMode);
                        if (!l80.b(listJ)) {
                            for (DBOneTimeSport dBOneTimeSport3 : listJ) {
                                long startTimestamp2 = dBOneTimeSport3.getStartTimestamp();
                                long endTimestamp2 = dBOneTimeSport3.getEndTimestamp();
                                if ((startTimestamp2 <= startTimestamp && startTimestamp < endTimestamp2) || ((startTimestamp2 < endTimestamp && endTimestamp <= endTimestamp2) || (startTimestamp <= startTimestamp2 && endTimestamp2 <= endTimestamp))) {
                                    wm4.a("SequenceDataMerge", " local data is included with 5 minutes");
                                    arrayList.add(dBOneTimeSport3);
                                }
                            }
                        }
                        wm4.a("SequenceDataMerge", "superpositionList: " + arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            DBOneTimeSport dBOneTimeSport4 = (DBOneTimeSport) it5.next();
                            TrackMetaData trackMetaData = (TrackMetaData) nk8.a(dBOneTimeSport4.getMetaData(), TrackMetaData.class);
                            if (trackMetaData == null || e(jSONObject, "totalDistance", 0) > trackMetaData.getTotalDistance() || k(jSONObject, trackMetaData)) {
                                i2 = i4;
                                it2 = it5;
                                if (trackMetaData != null) {
                                    trackMetaData.setAbnormalTrack(i2);
                                    dBOneTimeSport4.setMetaData(nk8.g(trackMetaData));
                                    if (dBOneTimeSport4.getModifiedTime() > 0 && next.getModifiedTime() == 0) {
                                        dBOneTimeSport4.setUpdated(1);
                                    }
                                    this.e.r(dBOneTimeSport4);
                                    arrayList2.add(dBOneTimeSport4);
                                }
                            } else if (dBOneTimeSport4.getStartTimestamp() == next.getStartTimestamp()) {
                                next.setOneTimeSportId(dBOneTimeSport4.getOneTimeSportId());
                                next.setDisplay(dBOneTimeSport4.getDisplay());
                                next.setClientDataId(dBOneTimeSport4.getClientDataId());
                                next.setDeviceUniqueId(dBOneTimeSport4.getDeviceUniqueId());
                                it2 = it5;
                                next.setModifiedTime(Math.max(next.getModifiedTime(), dBOneTimeSport4.getModifiedTime()));
                                if (dBOneTimeSport4.getModifiedTime() <= 0) {
                                    next.setSyncStatus(dBOneTimeSport4.getSyncStatus());
                                    next.setUpdated(dBOneTimeSport4.getUpdated());
                                }
                                i2 = 1000;
                            } else {
                                it2 = it5;
                                i2 = 1000;
                                if (trackMetaData.getAbnormalTrack() != 1000 && e(jSONObject, "abnormalTrack", 0) == 0) {
                                    j(jSONObject, "abnormalTrack", 1000);
                                    next.setUpdated(1);
                                }
                            }
                            i4 = i2;
                            it5 = it2;
                        }
                        this.f.a(new ArrayList(arrayList2), false);
                        if (next.getDisplay() != 2) {
                            next.setDisplay(1);
                        }
                        next.setMetaData(jSONObject.toString());
                        this.e.l(next);
                        if (listF.contains(Integer.valueOf(sportMode)) && o56.d(deviceType)) {
                            h(this.a, deviceUniqueId, startTimestamp, endTimestamp, sportMode);
                        }
                        it3 = it4;
                        z = true;
                    } else {
                        wm4.c("SequenceDataMerge", "It is not valid track,insert");
                        if (next.getDisplay() != 2) {
                            next.setDisplay(1);
                        }
                        long jL = this.e.l(next);
                        if (listF.contains(Integer.valueOf(sportMode)) && !"Phone".equals(deviceType)) {
                            h(this.a, deviceUniqueId, startTimestamp, endTimestamp, sportMode);
                        }
                        z = jL > 0;
                        it3 = it4;
                    }
                } else {
                    wm4.c("SequenceDataMerge", "same track, don't insert!");
                    for (DBOneTimeSport dBOneTimeSport5 : listI) {
                        if (next.getModifiedTime() <= dBOneTimeSport5.getModifiedTime() || dBOneTimeSport5.getModifiedTime() <= 0) {
                            it = it3;
                            if (next.getModifiedTime() <= 0 && i3 != dBOneTimeSport5.getDisplay()) {
                                SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport5.getMetaData(), SportMetaData.class);
                                try {
                                    jSONObject2 = new JSONObject(dBOneTimeSport5.getMetaData()).getJSONObject("vo2MaxExtra");
                                } catch (JSONException unused) {
                                    jSONObject2 = null;
                                }
                                if (sportMetaData != null) {
                                    j(jSONObject, "abnormalTrack", sportMetaData.getAbnormalTrack());
                                    iE = e(jSONObject, "modifiedTotalDistance", 0);
                                    strengthTrainingExtra = sportMetaData.getStrengthTrainingExtra();
                                    if (jSONObject2 == null) {
                                        wm4.c("SequenceDataMerge", "old Vo2max is null");
                                        try {
                                            jSONObject3 = jSONObject.getJSONObject("vo2MaxExtra");
                                        } catch (JSONException unused2) {
                                            wm4.c("SequenceDataMerge", "no vo2MaxExtra");
                                        }
                                    } else {
                                        try {
                                            jSONObject.put("vo2MaxExtra", jSONObject2);
                                        } catch (JSONException unused3) {
                                            wm4.c("SequenceDataMerge", "old Vo2max is empty");
                                        }
                                    }
                                    jSONObject3 = null;
                                } else {
                                    iE = 0;
                                    strengthTrainingExtra = null;
                                    jSONObject3 = null;
                                }
                                dBOneTimeSport5.setMetaData(jSONObject.toString());
                                JSONObject jSONObject4 = jSONObject3;
                                dBOneTimeSport = dBOneTimeSport5;
                                int i5 = iE;
                                i = 2;
                                if (i(i5, jSONObject2, jSONObject4, strengthTrainingExtra, jSONObject) && dBOneTimeSport.getModifiedTime() > 0) {
                                    dBOneTimeSport.setUpdated(1);
                                }
                                wm4.c("SequenceDataMerge", "set track, setMetaData");
                            }
                            this.e.r(dBOneTimeSport);
                            it3 = it;
                            i3 = i;
                        } else {
                            dBOneTimeSport5.setMetaData(next.getMetaData());
                            dBOneTimeSport5.setClientDataId(next.getClientDataId());
                            it = it3;
                            dBOneTimeSport5.setModifiedTime(next.getModifiedTime());
                            dBOneTimeSport5.setDisplay(next.getDisplay());
                            if (dBOneTimeSport5.getSyncStatus() == 0 || dBOneTimeSport5.getUpdated() == 1) {
                                dBOneTimeSport5.setSyncStatus(1);
                                dBOneTimeSport5.setUpdated(0);
                                wm4.c("SequenceDataMerge", "set track, setUpdated");
                            }
                        }
                        dBOneTimeSport = dBOneTimeSport5;
                        i = i3;
                        this.e.r(dBOneTimeSport);
                        it3 = it;
                        i3 = i;
                    }
                    z = true;
                }
            }
        }
        w7a.INSTANCE.a().b(this.a, 1004, System.currentTimeMillis());
        return z;
    }

    public final int e(JSONObject jSONObject, String str, int i) {
        try {
            return jSONObject.getInt(str);
        } catch (Exception e) {
            wm4.b("SequenceDataMerge", "getJsonInt:" + e.getMessage());
            return i;
        }
    }

    public final long f(JSONObject jSONObject, String str, long j) {
        try {
            return jSONObject.getLong(str);
        } catch (Exception e) {
            wm4.b("SequenceDataMerge", "getJsonLong:" + e.getMessage());
            return j;
        }
    }

    public final String g(JSONObject jSONObject) {
        try {
            return jSONObject.getString("strengthTrainingExtra");
        } catch (Exception e) {
            wm4.b("SequenceDataMerge", "getStrengthString:" + e.getMessage());
            return null;
        }
    }

    public final void h(String str, String str2, long j, long j2, int i) {
        List<DBOneTimeSport> listI = this.e.i(str, str2, j, j2, i);
        if (l80.b(listI)) {
            return;
        }
        String clientDataId = listI.get(0).getClientDataId();
        long endTimestamp = listI.get(0).getEndTimestamp();
        yje yjeVarK0 = this.c.k0();
        DBPhysicalFitness dBPhysicalFitnessE = yjeVarK0.e(str, clientDataId);
        DBPhysicalFitness dBPhysicalFitnessC = yjeVarK0.c(str);
        if (dBPhysicalFitnessE == null) {
            SportMetaData sportMetaData = (SportMetaData) nk8.a(listI.get(0).getMetaData(), SportMetaData.class);
            RunExtra runExtra = sportMetaData != null ? (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class) : null;
            if (runExtra == null || runExtra.getStaminaLevel() <= 0.0f) {
                return;
            }
            DBPhysicalFitness dBPhysicalFitness = new DBPhysicalFitness();
            dBPhysicalFitness.setClientDataId(clientDataId);
            dBPhysicalFitness.setUserWorkoutId((int) (listI.get(0).getStartTimestamp() / 1000));
            dBPhysicalFitness.setSsoid(str);
            dBPhysicalFitness.setModifiedTimestamp(endTimestamp);
            dBPhysicalFitness.setStaminaLevel(zg8.b(runExtra.getStaminaLevel()));
            dBPhysicalFitness.setHeytapLevel(runExtra.getStaminaLevel());
            dBPhysicalFitness.setTrainingEffectAerobic(runExtra.getTrainingEffect());
            dBPhysicalFitness.setDistanceKmMax(zg8.c(dBPhysicalFitness.getStaminaLevel()));
            if (dBPhysicalFitnessC != null) {
                float fFloatValue = new BigDecimal(String.valueOf(dBPhysicalFitness.getHeytapLevel())).subtract(new BigDecimal(String.valueOf(dBPhysicalFitnessC.getHeytapLevel()))).floatValue();
                wm4.a("SequenceDataMerge", "staminaChange = " + fFloatValue);
                dBPhysicalFitness.setStaminaChange(fFloatValue);
            }
            yjeVarK0.h(dBPhysicalFitness);
        }
    }

    public final boolean i(int i, JSONObject jSONObject, JSONObject jSONObject2, String str, JSONObject jSONObject3) {
        if (i <= 0) {
            return (jSONObject == null && jSONObject2 != null) || !Objects.equals(str, g(jSONObject3));
        }
        return true;
    }

    public final void j(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (Exception e) {
            wm4.b("SequenceDataMerge", "putJsonInt:" + e.getMessage());
        }
    }

    public final boolean k(JSONObject jSONObject, TrackMetaData trackMetaData) {
        return e(jSONObject, "totalDistance", 0) == trackMetaData.getTotalDistance() && f(jSONObject, "totalTime", 0L) < trackMetaData.getTotalTime();
    }
}
