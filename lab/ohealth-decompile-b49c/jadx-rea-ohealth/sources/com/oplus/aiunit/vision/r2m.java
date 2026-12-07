package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.sync.syncdata.SyncSedentary;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugar;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthArchiveRecord;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthDiseaseRisk;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorDetail;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorFocus;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorStat;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthReviewPlan;
import com.heytap.databaseengineservice.sync.syncdata.snore.SyncSnoreOsaSum;
import com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperature;

/* loaded from: classes8.dex */
public class r2m {
    public static b1m a(int i, DataSyncOption dataSyncOption) {
        if (i == 1001) {
            return new jfm(dataSyncOption);
        }
        if (i == 1008) {
            return new m7m(dataSyncOption);
        }
        if (i == 1010) {
            return new ccm(dataSyncOption);
        }
        if (i == 1014) {
            return new jem(dataSyncOption);
        }
        if (i == 1017) {
            return new zfm(dataSyncOption);
        }
        if (i == 1038) {
            return new l6m();
        }
        if (i == 1058) {
            return new SyncBloodSugar(dataSyncOption);
        }
        if (i == 1063) {
            return new SyncWristTemperature(dataSyncOption);
        }
        if (i == 1080) {
            return new jgm(dataSyncOption);
        }
        if (i == 1032) {
            return new g8m();
        }
        if (i == 1033) {
            return new q0m();
        }
        if (i == 1066) {
            return new vdm(dataSyncOption);
        }
        if (i == 1067) {
            return new SyncSnoreOsaSum(dataSyncOption);
        }
        if (i == 1069) {
            return new SyncSedentary(dataSyncOption);
        }
        if (i == 1070) {
            return new bdm(dataSyncOption);
        }
        if (i == 1072) {
            return new sbm(dataSyncOption);
        }
        if (i == 1073) {
            return new bam(dataSyncOption);
        }
        switch (i) {
            case 1045:
                return new nbm();
            case zzfjm.zzC /* 1046 */:
                return new ldm(dataSyncOption);
            case zzfjm.zzD /* 1047 */:
                return new qdm(dataSyncOption);
            case 1048:
                return new j2m(dataSyncOption);
            default:
                switch (i) {
                    case 1172:
                        return new SyncHealthArchiveRecord(dataSyncOption);
                    case 1173:
                        return new SyncHealthIndicatorDetail(dataSyncOption);
                    case 1174:
                        return new SyncHealthIndicatorStat(dataSyncOption);
                    case 1175:
                        return new SyncHealthIndicatorFocus(dataSyncOption);
                    case 1176:
                        return new SyncHealthDiseaseRisk(dataSyncOption);
                    case 1177:
                        return new SyncHealthReviewPlan(dataSyncOption);
                    default:
                        return null;
                }
        }
    }
}
