package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RecoveryHeartRate;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class png extends e8k<DBRecoveryHeartRate, RecoveryHeartRate> {
    public final jng d = this.c.r0();
    public final dhd e = this.c.S0();

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !str.contains(".pbce");
    }

    public static void r(AppDatabase appDatabase, DBOneTimeSport dBOneTimeSport, DBRecoveryHeartRate dBRecoveryHeartRate) throws JSONException, IOException {
        String strN = cgl.N(dBOneTimeSport.getData());
        if (TextUtils.isEmpty(strN)) {
            dBOneTimeSport.setData(cgl.h("{\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}"));
            dBOneTimeSport.setIncludedRHR(1);
            if (dBOneTimeSport.getModifiedTime() > 0) {
                dBOneTimeSport.setUpdated(2);
            }
            appDatabase.r0().b(dBRecoveryHeartRate);
            return;
        }
        if (new JSONObject(strN).has("recoveryHeartRate")) {
            return;
        }
        dBOneTimeSport.setData(cgl.h(strN.substring(0, strN.length() - 1) + ",\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}"));
        dBOneTimeSport.setIncludedRHR(1);
        if (dBOneTimeSport.getModifiedTime() > 0) {
            dBOneTimeSport.setUpdated(2);
        }
        appDatabase.r0().b(dBRecoveryHeartRate);
    }

    public static void s(AppDatabase appDatabase, DBOneTimeSport dBOneTimeSport, DBRecoveryHeartRate dBRecoveryHeartRate) throws JSONException {
        OneTimeSport oneTimeSportU = i25.a.u(dBOneTimeSport);
        OneTimeSport oneTimeSportN = q42.syncCloudEncrypt.N(oneTimeSportU.getData());
        if (oneTimeSportN == null) {
            if (TextUtils.isEmpty(oneTimeSportU.getData())) {
                wm4.c("RecoveryHeartRateStore", "update, parseFromPB null");
                oneTimeSportU.setData("{\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}");
                String strF = q42.syncCloudEncrypt.F(oneTimeSportU);
                if (strF != null) {
                    dBOneTimeSport.setData(strF);
                    dBOneTimeSport.setIncludedRHR(1);
                }
                if (dBOneTimeSport.getModifiedTime() > 0) {
                    dBOneTimeSport.setUpdated(2);
                }
                appDatabase.r0().b(dBRecoveryHeartRate);
                return;
            }
            return;
        }
        String data = oneTimeSportN.getData();
        if (new JSONObject(data).has("recoveryHeartRate")) {
            return;
        }
        oneTimeSportU.setData(data.substring(0, data.length() - 1) + ",\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}");
        dBOneTimeSport.setIncludedRHR(1);
        String strF2 = q42.syncCloudEncrypt.F(oneTimeSportU);
        if (strF2 != null) {
            dBOneTimeSport.setData(strF2);
        }
        if (dBOneTimeSport.getModifiedTime() > 0) {
            dBOneTimeSport.setUpdated(2);
        }
        appDatabase.r0().b(dBRecoveryHeartRate);
    }

    public static void t(AppDatabase appDatabase, DBOneTimeSport dBOneTimeSport) {
        if (dBOneTimeSport != null) {
            if (dBOneTimeSport.getIncludedRHR() > 0) {
                wm4.b("RecoveryHeartRateStore", "updateSportData OneTimeSport data has included recovery heart rate!");
                return;
            }
            DBRecoveryHeartRate dBRecoveryHeartRateC = appDatabase.r0().c(dBOneTimeSport.getSsoid(), dBOneTimeSport.getDeviceUniqueId(), dBOneTimeSport.getStartTimestamp(), dBOneTimeSport.getSportMode());
            if (dBRecoveryHeartRateC == null) {
                wm4.d("RecoveryHeartRateStore", "updateSportData dbRecoveryHeartRate is null!");
                return;
            }
            try {
                if (TextUtils.isEmpty(dBRecoveryHeartRateC.getRecoveryHeartRate())) {
                    return;
                }
                if (n(dBOneTimeSport.getData())) {
                    r(appDatabase, dBOneTimeSport, dBRecoveryHeartRateC);
                } else {
                    s(appDatabase, dBOneTimeSport, dBRecoveryHeartRateC);
                }
            } catch (IOException | JSONException e) {
                wm4.b("RecoveryHeartRateStore", "updateSportData Exception e = " + e.getMessage());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<RecoveryHeartRate> list) {
        wm4.c("RecoveryHeartRateStore", "saveSportHealthData list size is " + list.size());
        if (l80.b(list)) {
            wm4.d("RecoveryHeartRateStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("RecoveryHeartRateStore", "saveSportHealthData size is " + list.size());
        List<DBRecoveryHeartRate> listD = nk8.d(nk8.g(list), DBRecoveryHeartRate.class);
        if (l80.b(listD)) {
            wm4.d("RecoveryHeartRateStore", "save data change to db data list is null or empty!");
            return 0;
        }
        long startTimestamp = ((DBRecoveryHeartRate) listD.get(0)).getStartTimestamp();
        long endTimestamp = ((DBRecoveryHeartRate) listD.get(0)).getTimestamp();
        String ssoid = ((DBRecoveryHeartRate) listD.get(0)).getSsoid();
        long jMin = startTimestamp;
        long jMax = endTimestamp;
        for (DBRecoveryHeartRate dBRecoveryHeartRate : listD) {
            jMin = Math.min(dBRecoveryHeartRate.getStartTimestamp(), jMin);
            jMax = Math.max(dBRecoveryHeartRate.getTimestamp(), jMax);
        }
        ArrayMap<String, DBOneTimeSport> arrayMapO = o(ssoid, jMin, jMax);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DBRecoveryHeartRate dBRecoveryHeartRate2 : listD) {
            DBOneTimeSport dBOneTimeSport = arrayMapO.get(dBRecoveryHeartRate2.getSsoid() + "_" + dBRecoveryHeartRate2.getStartTimestamp() + "_" + dBRecoveryHeartRate2.getSportMode());
            if (dBOneTimeSport == null) {
                arrayList.add(dBRecoveryHeartRate2);
            } else if (dBOneTimeSport.getIncludedRHR() > 0) {
                wm4.b("RecoveryHeartRateStore", "OneTimeSport data has included recovery heart rate!");
            } else {
                try {
                    if (!TextUtils.isEmpty(dBRecoveryHeartRate2.getRecoveryHeartRate())) {
                        if (n(dBOneTimeSport.getData())) {
                            p(dBRecoveryHeartRate2, dBOneTimeSport, arrayList2);
                        } else {
                            q(dBRecoveryHeartRate2, dBOneTimeSport, arrayList2);
                        }
                    }
                } catch (IOException | JSONException e) {
                    wm4.b("RecoveryHeartRateStore", "save Exception e = " + e.getMessage());
                }
            }
        }
        boolean z = true;
        boolean z2 = !l80.b(arrayList) ? !l80.b(this.d.a(arrayList)) : true;
        if (!l80.b(arrayList2) && this.e.b(arrayList2) <= 0) {
            z = false;
        }
        wm4.c("RecoveryHeartRateStore", "isSave:" + z2 + ", update:" + z);
        return (z2 && z) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<RecoveryHeartRate> g(List<DBRecoveryHeartRate> list, DataReadOption dataReadOption) {
        return i25.a.A(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBRecoveryHeartRate> k(DataReadOption dataReadOption) {
        return new ArrayList();
    }

    public final ArrayMap<String, DBOneTimeSport> o(String str, long j, long j2) {
        List<DBOneTimeSport> listS = this.e.s(str, j, j2);
        ArrayMap<String, DBOneTimeSport> arrayMap = new ArrayMap<>();
        if (!l80.b(listS)) {
            for (DBOneTimeSport dBOneTimeSport : listS) {
                arrayMap.put(str + "_" + dBOneTimeSport.getStartTimestamp() + "_" + dBOneTimeSport.getSportMode(), dBOneTimeSport);
            }
        }
        return arrayMap;
    }

    public final void p(DBRecoveryHeartRate dBRecoveryHeartRate, DBOneTimeSport dBOneTimeSport, List<DBOneTimeSport> list) throws JSONException, IOException {
        String strN = cgl.N(dBOneTimeSport.getData());
        if (TextUtils.isEmpty(strN)) {
            dBOneTimeSport.setData(cgl.h("{\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}"));
            dBOneTimeSport.setIncludedRHR(1);
            if (dBOneTimeSport.getModifiedTime() > 0) {
                dBOneTimeSport.setUpdated(2);
            }
            list.add(dBOneTimeSport);
            this.c.r0().b(dBRecoveryHeartRate);
            return;
        }
        if (new JSONObject(strN).has("recoveryHeartRate")) {
            return;
        }
        dBOneTimeSport.setData(cgl.h(strN.substring(0, strN.length() - 1) + ",\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}"));
        dBOneTimeSport.setIncludedRHR(1);
        if (dBOneTimeSport.getModifiedTime() > 0) {
            dBOneTimeSport.setUpdated(2);
        }
        list.add(dBOneTimeSport);
    }

    public final void q(DBRecoveryHeartRate dBRecoveryHeartRate, DBOneTimeSport dBOneTimeSport, List<DBOneTimeSport> list) throws JSONException {
        OneTimeSport oneTimeSportU = i25.a.u(dBOneTimeSport);
        OneTimeSport oneTimeSportN = q42.syncCloudEncrypt.N(oneTimeSportU.getData());
        if (oneTimeSportN == null) {
            if (TextUtils.isEmpty(oneTimeSportU.getData())) {
                wm4.c("RecoveryHeartRateStore", "parseFromPB data null");
                oneTimeSportU.setData("{\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}");
                String strF = q42.syncCloudEncrypt.F(oneTimeSportU);
                if (strF != null) {
                    dBOneTimeSport.setData(strF);
                    dBOneTimeSport.setIncludedRHR(1);
                }
                if (dBOneTimeSport.getModifiedTime() > 0) {
                    dBOneTimeSport.setUpdated(2);
                }
                list.add(dBOneTimeSport);
                this.c.r0().b(dBRecoveryHeartRate);
                return;
            }
            return;
        }
        String data = oneTimeSportN.getData();
        if (TextUtils.isEmpty(data)) {
            wm4.c("RecoveryHeartRateStore", "data is empty");
        }
        if (new JSONObject(data).has("recoveryHeartRate")) {
            return;
        }
        oneTimeSportU.setData(data.substring(0, data.length() - 1) + ",\"recoveryHeartRate\":\"" + dBRecoveryHeartRate.getRecoveryHeartRate() + "\"}");
        String strF2 = q42.syncCloudEncrypt.F(oneTimeSportU);
        if (strF2 != null) {
            dBOneTimeSport.setData(strF2);
            dBOneTimeSport.setIncludedRHR(1);
        }
        if (dBOneTimeSport.getModifiedTime() > 0) {
            dBOneTimeSport.setUpdated(2);
        }
        list.add(dBOneTimeSport);
        this.c.r0().b(dBRecoveryHeartRate);
    }
}
