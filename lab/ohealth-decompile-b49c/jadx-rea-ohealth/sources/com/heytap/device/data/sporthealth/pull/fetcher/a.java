package com.heytap.device.data.sporthealth.pull.fetcher;

import com.heytap.databaseengine.model.EcgDetail;
import com.heytap.device.data.sporthealth.pull.fetcher.c;
import com.heytap.health.protocol.fitness.FitnessProto$EcgFileIdList;
import com.heytap.health.protocol.fitness.FitnessProtoV2$ECG_PB;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.q25;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.stream.Collectors;

/* loaded from: classes8.dex */
public class a extends c {
    public a(int i, int i2, int i3, int i4, String str, String str2) {
        super(i, i2, i3, i4, str, str2);
    }

    public static a K() {
        return new a(12, 5, 15, 16, "health_sport_record", q25.a);
    }

    public static a L() {
        return new a(12, 5, 166, 167, "health_sport_record", q25.a);
    }

    public static a M() {
        return new a(12, 5, 166, 167, "health_ecg_record", q25.a);
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.c
    public boolean F(String str, String str2) throws Throwable {
        EcgDetail ecgDetailJ = null;
        if ("health_ecg_record".equals(this.r)) {
            try {
                FileInputStream fileInputStream = new FileInputStream(str2);
                try {
                    FitnessProtoV2$ECG_PB from = FitnessProtoV2$ECG_PB.parseFrom(fileInputStream);
                    ecgDetailJ = J(from);
                    N(from);
                    fileInputStream.close();
                } finally {
                }
            } catch (Exception e) {
                f2b.g("Data-Sync", "Parse pb ecg file fail, error=" + e);
            }
        } else {
            try {
                String strQ = hp7.q(new File(str2));
                if (strQ.startsWith("EcgData:")) {
                    ecgDetailJ = (EcgDetail) nk8.a(strQ.substring(8), EcgDetail.class);
                }
            } catch (Exception e2) {
                f2b.g("Data-Sync", "Parse json ecg file fail, error=" + e2);
            }
        }
        if (!ml0.n()) {
            hp7.h(str2);
        }
        if (ecgDetailJ == null) {
            return false;
        }
        boolean zL = mz4.l(ecgDetailJ, str);
        if (zL) {
            r(this.n, ecgDetailJ.getTimeEnd() + 1);
            v(ecgDetailJ.getTimeBegin());
            u(ecgDetailJ.getTimeEnd());
            t(true);
        }
        return zL;
    }

    @Override // com.heytap.device.data.sporthealth.pull.fetcher.c
    public c.b G(byte[] bArr) throws Exception {
        FitnessProto$EcgFileIdList from = FitnessProto$EcgFileIdList.parseFrom(bArr);
        if (from.getEcgIdsCount() == 0) {
            f2b.o("Data-Sync", "Ecg data file list is empty");
        }
        c.b bVar = new c.b();
        bVar.c(new ArrayList(from.getEcgIdsList()));
        bVar.d(from.getHasMoreData() == 1);
        f2b.o("Data-Sync", "ECG file ids=" + bVar.a());
        return bVar;
    }

    public final EcgDetail J(FitnessProtoV2$ECG_PB fitnessProtoV2$ECG_PB) {
        EcgDetail ecgDetail = new EcgDetail();
        ecgDetail.setEcgId(fitnessProtoV2$ECG_PB.getEcgId());
        ecgDetail.setAppVersion(fitnessProtoV2$ECG_PB.getAppVersion());
        ecgDetail.setHand(fitnessProtoV2$ECG_PB.getHand());
        ecgDetail.setFrequency(fitnessProtoV2$ECG_PB.getFrequency());
        ecgDetail.setSource(Integer.valueOf(fitnessProtoV2$ECG_PB.getSource()));
        ecgDetail.setDuration(fitnessProtoV2$ECG_PB.getDuration());
        ecgDetail.setTimeBegin(fitnessProtoV2$ECG_PB.getTimeBegin());
        ecgDetail.setTimeEnd(fitnessProtoV2$ECG_PB.getTimeEnd());
        ecgDetail.setEcgHeartRate(fitnessProtoV2$ECG_PB.getEcgHeartRate());
        ecgDetail.setEcgResultId(String.valueOf(fitnessProtoV2$ECG_PB.getEcgResultId()));
        ecgDetail.setEcgResultName(fitnessProtoV2$ECG_PB.getEcgResultName());
        ecgDetail.setSymptoms(fitnessProtoV2$ECG_PB.getSymptoms());
        ecgDetail.setLstHeartrate((String) fitnessProtoV2$ECG_PB.getHeartRateList().stream().map(new Function() { // from class: com.oplus.aiunit.vision.kq6
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return String.valueOf((Integer) obj);
            }
        }).collect(Collectors.joining(Consistents.CONTACT_DOS)));
        ecgDetail.setData((String) fitnessProtoV2$ECG_PB.getDataList().stream().map(new Function() { // from class: com.oplus.aiunit.vision.kq6
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return String.valueOf((Integer) obj);
            }
        }).collect(Collectors.joining(Consistents.CONTACT_DOS)));
        return ecgDetail;
    }

    public final void N(FitnessProtoV2$ECG_PB fitnessProtoV2$ECG_PB) {
        if (fitnessProtoV2$ECG_PB.getDataList() != null) {
            int size = fitnessProtoV2$ECG_PB.getDataList().size();
            f2b.c("Data-Sync", " ecgPBData original data size = " + size);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < size; i++) {
                sb.append(fitnessProtoV2$ECG_PB.getDataList().get(i));
                sb.append(Consistents.CONTACT_DOS);
                if (i % 500 == 0) {
                    f2b.c("Data-Sync", " ecgPBData original data " + ((Object) sb));
                    sb.delete(0, sb.length());
                }
            }
        }
    }
}
