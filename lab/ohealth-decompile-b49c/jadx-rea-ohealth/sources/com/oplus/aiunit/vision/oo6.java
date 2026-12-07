package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class oo6 extends j8<DBECGRecord> {
    public final yn6 e;

    public oo6() {
        super(DBECGRecord.class);
        this.e = this.c.G();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBECGRecord> list) {
        ECGRecord eCGRecord;
        for (DBECGRecord dBECGRecord : list) {
            wm4.a("ECGRecordMerge", "ecgRecord: " + dBECGRecord);
            this.a = dBECGRecord.getSsoid();
            DBECGRecord dBECGRecordO = this.e.o(this.a, dBECGRecord.getDeviceUniqueId(), dBECGRecord.getStartTimestamp(), dBECGRecord.getEndTimestamp());
            wm4.a("ECGRecordMerge", "localECGRecord: " + dBECGRecordO);
            String strA = "";
            if (dBECGRecordO != null) {
                wm4.c("ECGRecordMerge", "del:" + dBECGRecordO.getDel() + ", client:" + dBECGRecord.getClientDataId());
                if (dBECGRecordO.getDel() == 1 || e(dBECGRecord)) {
                    wm4.c("ECGRecordMerge", ".merge local have the same data but is delete so igonre this insert > data from device > ");
                    if (dBECGRecord.getModifiedTimestamp() == 0 && !Objects.equals(dBECGRecordO.getSymptoms(), dBECGRecord.getSymptoms())) {
                        dBECGRecordO.setSymptoms(dBECGRecord.getSymptoms());
                        dBECGRecordO.setEndTimestamp(dBECGRecord.getEndTimestamp());
                        dBECGRecordO.setSyncStatus(dBECGRecord.getSyncStatus());
                        ECGRecord eCGRecord2 = new ECGRecord();
                        eCGRecord2.setClientDataId(dBECGRecordO.getClientDataId());
                        eCGRecord2.setEcgId(dBECGRecordO.getEcgId());
                        eCGRecord2.setReportId(dBECGRecordO.getReportId());
                        eCGRecord2.setExpertState(dBECGRecordO.getExpertState());
                        eCGRecord2.setStartTimestamp(dBECGRecordO.getStartTimestamp());
                        eCGRecord2.setEndTimestamp(dBECGRecordO.getEndTimestamp());
                        eCGRecord2.setExpertInterpretation(dBECGRecordO.getExpertInterpretation());
                        eCGRecord2.setAlgorithmsAnalyzeResult(dBECGRecordO.getAlgorithmsAnalyzeResult());
                        eCGRecord2.setServiceApplyId(dBECGRecordO.getServiceApplyId());
                        eCGRecord2.setPersonState(dBECGRecordO.getPersonState());
                        eCGRecord2.setSource(dBECGRecordO.getSource());
                        z12.q(this.b, 2, eCGRecord2, this.a);
                    } else if (!cgl.t(dBECGRecord.getClientDataId())) {
                        dBECGRecordO.setClientDataId(dBECGRecord.getClientDataId());
                    }
                } else {
                    wm4.c("ECGRecordMerge", ".merge local have the same data >> merge hlw data > " + dBECGRecord.getClientDataId());
                    boolean z = dBECGRecordO.getExpertState() != dBECGRecord.getExpertState();
                    String reportId = dBECGRecord.getReportId();
                    if (!TextUtils.isEmpty(reportId)) {
                        dBECGRecordO.setReportId(reportId);
                    }
                    String serviceApplyId = dBECGRecord.getServiceApplyId();
                    if (!TextUtils.isEmpty(serviceApplyId)) {
                        dBECGRecordO.setServiceApplyId(serviceApplyId);
                    }
                    String expertInterpretation = dBECGRecord.getExpertInterpretation();
                    if (!TextUtils.isEmpty(expertInterpretation)) {
                        dBECGRecordO.setExpertInterpretation(expertInterpretation);
                        dBECGRecord.setExpertState(4);
                        dBECGRecordO.setExpertState(dBECGRecord.getExpertState());
                    }
                    String algorithmsAnalyzeResult = dBECGRecord.getAlgorithmsAnalyzeResult();
                    if (!Objects.equals(algorithmsAnalyzeResult, dBECGRecordO.getAlgorithmsAnalyzeResult())) {
                        dBECGRecordO.setAlgorithmsAnalyzeResult(algorithmsAnalyzeResult);
                        z = true;
                    }
                    if (dBECGRecord.getExpertState() == 4) {
                        dBECGRecordO.setExpertState(dBECGRecord.getExpertState());
                    } else if (dBECGRecordO.getExpertState() != 4 && dBECGRecord.getExpertState() > dBECGRecordO.getExpertState()) {
                        dBECGRecordO.setExpertState(dBECGRecord.getExpertState());
                    }
                    if (dBECGRecord.getModifiedTimestamp() == 0 || dBECGRecordO.getModifiedTimestamp() <= dBECGRecord.getModifiedTimestamp()) {
                        dBECGRecordO.setPersonState(Objects.toString(dBECGRecord.getPersonState(), ""));
                    }
                    if (dBECGRecordO.getAppVersion() == null || dBECGRecordO.getAppVersion().isEmpty()) {
                        dBECGRecordO.setAppVersion(dBECGRecord.getAppVersion());
                    }
                    if (dBECGRecord.getModifiedTimestamp() == 0) {
                        dBECGRecordO.setSyncStatus(0);
                        if (z) {
                            ECGRecord eCGRecord3 = new ECGRecord();
                            eCGRecord3.setClientDataId(dBECGRecordO.getClientDataId());
                            eCGRecord3.setEcgId(dBECGRecordO.getEcgId());
                            eCGRecord3.setReportId(dBECGRecordO.getReportId());
                            eCGRecord3.setExpertState(dBECGRecordO.getExpertState());
                            eCGRecord3.setStartTimestamp(dBECGRecordO.getStartTimestamp());
                            eCGRecord3.setEndTimestamp(dBECGRecordO.getEndTimestamp());
                            eCGRecord3.setExpertInterpretation(dBECGRecordO.getExpertInterpretation());
                            eCGRecord3.setAlgorithmsAnalyzeResult(dBECGRecordO.getAlgorithmsAnalyzeResult());
                            eCGRecord3.setServiceApplyId(dBECGRecordO.getServiceApplyId());
                            eCGRecord3.setPersonState(dBECGRecordO.getPersonState());
                            eCGRecord3.setSource(dBECGRecordO.getSource());
                            z12.q(this.b, 2, eCGRecord3, this.a);
                        }
                    } else {
                        dBECGRecordO.setClientDataId(dBECGRecord.getClientDataId());
                        dBECGRecordO.setDel(dBECGRecord.getDel());
                        dBECGRecordO.setSyncStatus(1);
                        dBECGRecordO.setModifiedTimestamp(dBECGRecord.getModifiedTimestamp());
                        dBECGRecordO.setDisplay(dBECGRecord.getDisplay());
                    }
                }
                this.e.q(dBECGRecordO);
            } else {
                if (e(dBECGRecord)) {
                    if (cgl.t(dBECGRecord.getClientDataId())) {
                        dBECGRecord.setClientDataId(cgl.o());
                    }
                    eCGRecord = new ECGRecord();
                    eCGRecord.setClientDataId(dBECGRecord.getClientDataId());
                    eCGRecord.setEcgId(dBECGRecord.getEcgId());
                    eCGRecord.setData(dBECGRecord.getData());
                    eCGRecord.setAvgHeartRate(dBECGRecord.getAvgHeartRate());
                    eCGRecord.setMaxHeartRate(dBECGRecord.getMaxHeartRate());
                    eCGRecord.setDeviceUniqueId(dBECGRecord.getDeviceUniqueId());
                    eCGRecord.setEndTimestamp(dBECGRecord.getEndTimestamp());
                    eCGRecord.setStartTimestamp(dBECGRecord.getStartTimestamp());
                    eCGRecord.setHand(dBECGRecord.getHand());
                    eCGRecord.setSsoid(dBECGRecord.getSsoid());
                    eCGRecord.setSource(dBECGRecord.getSource());
                    try {
                        strA = x1q.a(dBECGRecord.getData());
                    } catch (IOException e) {
                        wm4.b("ECGRecordMerge", "zip compress fail: " + e.getMessage());
                    }
                    dBECGRecord.setData(strA);
                    wm4.c("ECGRecordMerge", "zipData: " + strA);
                    wm4.c("ECGRecordMerge", "merge this record must be new for local only insert >> clientId: " + dBECGRecord.getClientDataId());
                } else {
                    dBECGRecord.setSyncStatus(1);
                    wm4.c("ECGRecordMerge", "merge this record must be new for local only insert data from cloud>> clientId: " + dBECGRecord.getClientDataId());
                    eCGRecord = null;
                }
                wm4.c("ECGRecordMerge", "flag: " + dBECGRecord.getEcgId());
                this.e.s(dBECGRecord);
                if (eCGRecord != null) {
                    z12.q(this.b, 1, eCGRecord, this.a);
                }
            }
        }
        return true;
    }

    public final boolean e(DBECGRecord dBECGRecord) {
        return TextUtils.isEmpty(dBECGRecord.getClientDataId());
    }
}
