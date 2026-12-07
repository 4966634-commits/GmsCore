package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class zid extends e8k<DBOneTimeSport, OneTimeSport> {
    public final dhd d = this.c.S0();

    public zid() {
        this.b = new x1i();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.dx9
    public int a(List<DataSet> list) {
        List<OneTimeSport> listH = h(list);
        if (listH == null) {
            wm4.c("OneTimeSportStore", "convert data to db exception");
            return 101001;
        }
        if (listH.isEmpty()) {
            return 0;
        }
        OneTimeSport oneTimeSport = listH.get(0);
        try {
            if (cgl.t(oneTimeSport.getClientDataId())) {
                oneTimeSport.setClientDataId(cgl.o());
            }
            String strF = q42.syncCloudEncrypt.F(oneTimeSport);
            if (strF != null) {
                oneTimeSport.setData(strF);
            }
        } catch (Exception e) {
            try {
                oneTimeSport.setData(x1q.a(oneTimeSport.getData()));
            } catch (IOException unused) {
                wm4.c("OneTimeSportStore", "compress data e:" + e.getMessage());
            }
            wm4.c("OneTimeSportStore", "insert dataSets e:" + e.getMessage());
        }
        if (((SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class)) == null) {
            wm4.c("OneTimeSportStore", "metadata is null");
            return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE;
        }
        int iM = 290 == oneTimeSport.getSportMode() ? new yk8().m(listH, (x1i) this.b) : 0;
        if (iM == 0) {
            n80.b(3).a(listH.get(0).getDeviceUniqueId(), listH.get(0).getStartTimestamp(), listH.get(0).getEndTimestamp(), false);
        }
        lw4.a(62, 5, "运动记录");
        return iM;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return p(dataDeleteOption.getSsoid(), dataDeleteOption.getClientDataId(), dataDeleteOption.getStartTime(), dataDeleteOption.getEndTime(), dataDeleteOption.getSportMode()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<OneTimeSport> list) {
        wm4.c("OneTimeSportStore", "saveSportHealthData list size is " + list.size());
        ArrayList arrayList = new ArrayList();
        Iterator<OneTimeSport> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OneTimeSport next = it.next();
            if (next.getData() != null && next.getData().startsWith("H4sIAAAAAA")) {
                cpn.e().d(list);
            }
            wm4.c("OneTimeSportStore", "oneTimeSportData is dividing:" + next.getBoolean("is_dividing") + ", startTime:" + next.getStartTimestamp() + ", endTime:" + next.getEndTimestamp() + ", sportMode:" + next.getSportMode());
            n(next);
            if (next.getBoolean("is_dividing")) {
                wm4.b("OneTimeSportStore", "oneTimeSportData part data receive end!");
                cpn.e().a(next);
                break;
            }
            wm4.b("OneTimeSportStore", "oneTimeSportData all data receive end!");
            next.setData(cpn.e().g(next));
            arrayList.add(next);
        }
        int i = this.b.a(arrayList) ? 0 : 101001;
        if (i == 0 && !arrayList.isEmpty()) {
            n80.b(3).a(((OneTimeSport) arrayList.get(0)).getDeviceUniqueId(), ((OneTimeSport) arrayList.get(0)).getStartTimestamp(), ((OneTimeSport) arrayList.get(0)).getEndTimestamp(), false);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBOneTimeSport> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_SPORT_METADATA);
        for (DBOneTimeSport dBOneTimeSport : list) {
            SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
            if (sportMetaData == null) {
                sportMetaData = new SportMetaData();
            }
            bVarBuilder.a(bfk.e(dBOneTimeSport.getSportMode()) ? DataPoint.builder(DataType.TYPE_SPORT_METADATA).e(dBOneTimeSport.getStartTimestamp()).c(Element.ELEMENT_START_TIMESTAMP, (int) (dBOneTimeSport.getStartTimestamp() / 1000)).c(Element.ELEMENT_END_TIMESTAMP, (int) (dBOneTimeSport.getEndTimestamp() / 1000)).c(Element.ELEMENT_SPORT_MODE, dBOneTimeSport.getSportMode()).c(Element.ELEMENT_AVG_HEART_RATE, sportMetaData.getAvgHeartRate()).d(Element.ELEMENT_COURSE_NAME, sportMetaData.getCourseName()).c(Element.ELEMENT_COURSE_COMPLETE_COUNT, sportMetaData.getFinishNumber()).c(Element.ELEMENT_CALORIE, (int) sportMetaData.getTotalCalories()).c(Element.ELEMENT_DURATION, (int) (sportMetaData.getTotalTime() / 1000)).d(Element.ELEMENT_DEVICE_CATEGORY, TextUtils.isEmpty(dBOneTimeSport.getDeviceType()) ? "Phone" : dBOneTimeSport.getDeviceType()).a() : DataPoint.builder(DataType.TYPE_SPORT_METADATA).e(dBOneTimeSport.getStartTimestamp()).c(Element.ELEMENT_START_TIMESTAMP, (int) (dBOneTimeSport.getStartTimestamp() / 1000)).c(Element.ELEMENT_END_TIMESTAMP, (int) (dBOneTimeSport.getEndTimestamp() / 1000)).c(Element.ELEMENT_SPORT_MODE, dBOneTimeSport.getSportMode()).c(Element.ELEMENT_AVG_HEART_RATE, sportMetaData.getAvgHeartRate()).c(Element.ELEMENT_AVG_PACE, sportMetaData.getModifiedTotalDistance() > 0 ? (int) (sportMetaData.getTotalTime() / sportMetaData.getModifiedTotalDistance()) : sportMetaData.getAvgPace()).c(Element.ELEMENT_BEST_PACE, sportMetaData.getBestPace()).c(Element.ELEMENT_AVG_STEP_FREQUENCY, sportMetaData.getAvgStepRate()).c(Element.ELEMENT_BEST_STEP_FREQUENCY, sportMetaData.getBestStepRate()).c(Element.ELEMENT_CALORIE, (int) sportMetaData.getTotalCalories()).c(Element.ELEMENT_DISTANCE, sportMetaData.getTotalDistance()).c(Element.ELEMENT_STEP, sportMetaData.getTotalSteps()).c(Element.ELEMENT_DURATION, (int) (sportMetaData.getTotalTime() / 1000)).d(Element.ELEMENT_DEVICE_CATEGORY, TextUtils.isEmpty(dBOneTimeSport.getDeviceType()) ? "Phone" : dBOneTimeSport.getDeviceType()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<OneTimeSport> g(List<DBOneTimeSport> list, DataReadOption dataReadOption) {
        return i25.a.v(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<OneTimeSport> h(List<DataSet> list) {
        DataSet dataSet = list.get(0);
        return DataType.NAME_DATA_TYPE_GYM_STRENGTH_TRAINING.equals(dataSet.getDataType().getName()) ? new yk8().f(dataSet) : super.h(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        wx4.l(i, list, iDataReadResultListener);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBOneTimeSport> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int count = dataReadOption.getCount();
        wm4.c("OneTimeSportStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + dataReadOption.getStartTime() + Consistents.SPLIT_DOS + dataReadOption.getEndTime() + ", count:" + count);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("OneTimeSportStore", sb.toString());
        if (count > 0 && count <= 20) {
            return this.d.m(startTime, endTime, count, dataReadOption.getSortOrder(), ssoid);
        }
        ArrayList arrayList = new ArrayList();
        if (endTime - startTime > 2678400000L) {
            wm4.c("OneTimeSportStore", "read data time range more than 31 days, return empty!");
            return arrayList;
        }
        if (TextUtils.isEmpty(dataReadOption.getDataId())) {
            wm4.c("OneTimeSportStore", "readSportHealthData time interval: start:" + startTime + ", end:" + endTime);
            return this.d.k(ssoid, startTime, endTime);
        }
        DBOneTimeSport dBOneTimeSportG = this.d.g(ssoid, dataReadOption.getDataId());
        wm4.a("OneTimeSportStore", "oneTimeSportData data: " + dBOneTimeSportG);
        if (dBOneTimeSportG != null) {
            arrayList.add(dBOneTimeSportG);
            return arrayList;
        }
        wm4.c("OneTimeSportStore", "get trackMetadata data startTimestamp");
        DBTrackMetadata dBTrackMetadataG = this.c.a1().g(ssoid, dataReadOption.getDataId());
        return dBTrackMetadataG != null ? this.d.k(ssoid, dBTrackMetadataG.getStartTimestamp(), dBTrackMetadataG.getStartTimestamp()) : arrayList;
    }

    public final void n(OneTimeSport oneTimeSport) {
        RunExtra runExtra;
        int sportMode = oneTimeSport.getSportMode();
        wm4.a("OneTimeSportStore", "no transfer, sport mode: " + sportMode);
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        if (trackMetaData == null) {
            wm4.a("OneTimeSportStore", "merge insert data metadata is null, start timestamp is " + oneTimeSport.getStartTimestamp());
            return;
        }
        if (trackMetaData.getRunExtra() != null && (runExtra = (RunExtra) nk8.a(trackMetaData.getRunExtra(), RunExtra.class)) != null && runExtra.getAutoRecognize() == 1) {
            if (sportMode == 1) {
                sportMode = 41;
            } else if (sportMode == 13) {
                sportMode = 40;
            }
            wm4.a("OneTimeSportStore", "do transferring, sport mode: " + sportMode);
        }
        oneTimeSport.setSportMode(sportMode);
    }

    public final void o(String str, List<Long> list) {
        ArrayList arrayList = new ArrayList();
        chl chlVarT0 = this.c.T0();
        List<DBStrengthTrainingAction> listK = chlVarT0.k(str, list, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE);
        if (!l80.b(listK)) {
            for (DBStrengthTrainingAction dBStrengthTrainingAction : listK) {
                dBStrengthTrainingAction.setDisplay(2);
                dBStrengthTrainingAction.setSyncStatus(0);
            }
            arrayList.addAll(listK);
        }
        if (l80.b(arrayList)) {
            return;
        }
        chlVarT0.a(arrayList);
    }

    public boolean p(String str, String str2, long j, long j2, int i) {
        List<DBOneTimeSport> listL;
        boolean z;
        if (l80.a(str2)) {
            listL = this.d.l(str, j, j2, i);
            wm4.a("OneTimeSportStore", "deleteTrackWithStartTimeAndEndTimeAndType: " + listL + ", ssoid: " + str + ", startTime:" + j + ", endTime: " + j2 + ", sportMode: " + i);
        } else {
            listL = this.d.y(str2);
            wm4.a("OneTimeSportStore", "deleteTrack ClientDataId: " + str2);
        }
        if (l80.b(listL)) {
            wm4.d("OneTimeSportStore", "deleteTrack tracks is null!");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<DBOneTimeSport> it = listL.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            DBOneTimeSport next = it.next();
            if (next.getSyncStatus() == 1) {
                next.setDisplay(2);
                next.setUpdated(1);
                if ("THIRD".equals(next.getDeviceType())) {
                    arrayList.add(next);
                } else {
                    arrayList2.add(next);
                }
            }
            next.setDisplay(2);
            next.setDel(1);
            next.setSyncStatus(2);
            if (next.getSportMode() == 231) {
                arrayList3.add(Long.valueOf(next.getStartTimestamp()));
            }
            DataDeleteOption dataDeleteOption = new DataDeleteOption();
            dataDeleteOption.setSsoid(next.getSsoid());
            dataDeleteOption.setDeviceUniqueId(next.getDeviceUniqueId());
            dataDeleteOption.setStartTime(next.getStartTimestamp());
            f8k.d(1079).b(dataDeleteOption);
        }
        e9m e9mVar = new e9m(new DataSyncOption());
        try {
            if (!l80.b(arrayList2)) {
                e9mVar.o0(arrayList2);
            }
            l80.b(arrayList);
            o(str, arrayList3);
            this.d.b(listL);
            cgl.G(listL);
            cgl.E(listL);
        } catch (Exception e) {
            wm4.b("OneTimeSportStore", "deleteTrack e = " + e.getMessage());
            z = false;
        }
        uck.b(1004).a(new ArrayList(listL), false);
        new q9m(new DataSyncOption()).x();
        return z;
    }
}
