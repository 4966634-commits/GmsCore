package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class qo6 extends e8k<DBECGRecord, ECGRecord> {
    public final yn6 d = this.c.G();

    public class a extends um4<DBECGRecord> {
        public final /* synthetic */ List i;
        public final /* synthetic */ String j;

        public a(List list, String str) {
            this.i = list;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(DBECGRecord dBECGRecord) {
            this.i.add(dBECGRecord);
            dBECGRecord.setModifiedTimestamp(0L);
            dBECGRecord.setSsoid(this.j);
            dBECGRecord.setSyncStatus(1);
            if (!TextUtils.isEmpty(dBECGRecord.getExpertInterpretation())) {
                dBECGRecord.setExpertState(4);
            }
            qo6.this.d.s(dBECGRecord);
        }
    }

    public qo6() {
        this.b = new oo6();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return o(dataDeleteOption.getSsoid(), dataDeleteOption.getClientDataId()) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<ECGRecord> list) {
        wm4.c("ECGRecordStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBECGRecord> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_ECG);
        for (DBECGRecord dBECGRecord : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_ECG).e(dBECGRecord.getStartTimestamp()).f(dBECGRecord.getTimestamp()).c(Element.ELEMENT_HEART_RATE, dBECGRecord.getAvgHeartRate()).d(Element.ELEMENT_ECG_EXPERT_INTERPRETATION, dBECGRecord.getExpertInterpretation()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<ECGRecord> g(List<DBECGRecord> list, DataReadOption dataReadOption) {
        String dataId = dataReadOption.getDataId();
        ArrayList arrayList = new ArrayList();
        if (!l80.b(list)) {
            Iterator<DBECGRecord> it = list.iterator();
            while (it.hasNext()) {
                ECGRecord eCGRecordJ = i25.a.j(it.next());
                if (eCGRecordJ != null) {
                    if (dataId != null) {
                        String data = eCGRecordJ.getData();
                        try {
                            data = x1q.c(eCGRecordJ.getData());
                        } catch (Exception e) {
                            wm4.b("ECGRecordStore", "zip uncompress fail: " + e.getMessage());
                        }
                        eCGRecordJ.setData(data);
                    } else {
                        eCGRecordJ.setData("");
                        eCGRecordJ.setAacData("");
                        eCGRecordJ.setPpgData("");
                    }
                    arrayList.add(eCGRecordJ);
                }
            }
            wm4.a("ECGRecordStore", "sportRecord data: " + arrayList);
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBECGRecord> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        String dataId = dataReadOption.getDataId();
        wm4.c("ECGRecordStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("ECGRecordStore", sb.toString());
        ArrayList arrayList = new ArrayList();
        if (dataId == null) {
            if (dataReadOption.getCount() <= 0) {
                arrayList.addAll(this.d.k(ssoid, startTime, endTime));
                return arrayList;
            }
            arrayList.addAll(this.d.l(startTime, endTime, dataReadOption.getCount(), 1, ssoid));
            return arrayList;
        }
        DBECGRecord dBECGRecordN = this.d.n(ssoid, dataId);
        if (dBECGRecordN == null) {
            wm4.b("DFJ", "-> read ecg record from cloud");
            try {
                HashMap map = new HashMap();
                map.put("clientDataId", dataId);
                if (!Objects.equals(ssoid, qm.a.b())) {
                    map.put("friendSsoid", ssoid);
                }
                ((ep6) q42.syncCloudEncrypt.o(ep6.class)).d(map).subscribe(new a(arrayList, ssoid));
            } catch (Exception e) {
                wm4.b("ECGRecordStore", e.getMessage());
            }
        } else if (dBECGRecordN.getDisplay() != 2) {
            arrayList.add(dBECGRecordN);
        }
        return arrayList;
    }

    public final boolean o(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        DBECGRecord dBECGRecordE = this.d.e(str, str2);
        wm4.a("ECGRecordStore", "queryTrackWithClientDataId: " + str2);
        if (dBECGRecordE == null) {
            wm4.d("ECGRecordStore", "deleteTrackWithStartTimeAndEndTimeAndType tacks is null!");
            return false;
        }
        dBECGRecordE.setDisplay(2);
        dBECGRecordE.setDel(1);
        if (dBECGRecordE.getSyncStatus() == 1) {
            arrayList.add(dBECGRecordE);
            if (new r3m().K(arrayList) != 0) {
                dBECGRecordE.setSyncStatus(0);
            }
        }
        int iQ = this.d.q(dBECGRecordE);
        ECGRecord eCGRecord = new ECGRecord();
        eCGRecord.setClientDataId(dBECGRecordE.getClientDataId());
        z12.q(this.a, 3, eCGRecord, str);
        return iQ > 0;
    }
}
