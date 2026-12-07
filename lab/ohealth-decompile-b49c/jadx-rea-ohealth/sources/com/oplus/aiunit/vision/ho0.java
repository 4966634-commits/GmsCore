package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ho0 implements yn0 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBAssessmentRecord> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBAssessmentRecord> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBAssessmentRecord> d = new c();

    public class a extends EntityInsertAdapter<DBAssessmentRecord> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBAssessmentRecord dBAssessmentRecord) {
            if (dBAssessmentRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAssessmentRecord.getSsoid());
            }
            if (dBAssessmentRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAssessmentRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBAssessmentRecord.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBAssessmentRecord.getEndTimestamp());
            if (dBAssessmentRecord.getHeartRate() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBAssessmentRecord.getHeartRate().intValue());
            }
            if (dBAssessmentRecord.getStress() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4745bindLong(6, dBAssessmentRecord.getStress().intValue());
            }
            if (dBAssessmentRecord.getSpo2() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4745bindLong(7, dBAssessmentRecord.getSpo2().intValue());
            }
            if (dBAssessmentRecord.getEcgId() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBAssessmentRecord.getEcgId());
            }
            if (dBAssessmentRecord.getEcgDiagnosisResults() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBAssessmentRecord.getEcgDiagnosisResults().intValue());
            }
            if (dBAssessmentRecord.getDegreeVascularElasticity() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBAssessmentRecord.getDegreeVascularElasticity().intValue());
            }
            if (dBAssessmentRecord.getPwv() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4744bindDouble(11, dBAssessmentRecord.getPwv().floatValue());
            }
            if (dBAssessmentRecord.getPwvId() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBAssessmentRecord.getPwvId());
            }
            if (dBAssessmentRecord.getValidMeasurementItems() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBAssessmentRecord.getValidMeasurementItems());
            }
            if (dBAssessmentRecord.getTotalMeasurementItems() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBAssessmentRecord.getTotalMeasurementItems().intValue());
            }
            if (dBAssessmentRecord.getFocusMeasurementItems() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBAssessmentRecord.getFocusMeasurementItems());
            }
            if (dBAssessmentRecord.getVersion() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4745bindLong(16, dBAssessmentRecord.getVersion().intValue());
            }
            if (dBAssessmentRecord.getExtra() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBAssessmentRecord.getExtra());
            }
            if (dBAssessmentRecord.getDel() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4745bindLong(18, dBAssessmentRecord.getDel().intValue());
            }
            if (dBAssessmentRecord.getUserBodyInfo() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBAssessmentRecord.getUserBodyInfo());
            }
            if (dBAssessmentRecord.getWristTemperatureInfo() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBAssessmentRecord.getWristTemperatureInfo());
            }
            if (dBAssessmentRecord.getSingleSleepInfo() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBAssessmentRecord.getSingleSleepInfo());
            }
            if (dBAssessmentRecord.getSingleOsaInfo() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBAssessmentRecord.getSingleOsaInfo());
            }
            if (dBAssessmentRecord.getSleepCrossAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBAssessmentRecord.getSleepCrossAnalysis());
            }
            if (dBAssessmentRecord.getTempCrossAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBAssessmentRecord.getTempCrossAnalysis());
            }
            if (dBAssessmentRecord.getSnoreAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBAssessmentRecord.getSnoreAnalysis());
            }
            if (dBAssessmentRecord.getScoreAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBAssessmentRecord.getScoreAnalysis());
            }
            if (dBAssessmentRecord.getCardioHistoryInfo() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBAssessmentRecord.getCardioHistoryInfo());
            }
            if (dBAssessmentRecord.getVascularAgeInfo() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBAssessmentRecord.getVascularAgeInfo());
            }
            if (dBAssessmentRecord.getBloodPressureInfo() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBAssessmentRecord.getBloodPressureInfo());
            }
            if (dBAssessmentRecord.getBodyRecoveryInfo() == null) {
                sQLiteStatement.mo4746bindNull(30);
            } else {
                sQLiteStatement.mo4747bindText(30, dBAssessmentRecord.getBodyRecoveryInfo());
            }
            if (dBAssessmentRecord.getHrvInfo() == null) {
                sQLiteStatement.mo4746bindNull(31);
            } else {
                sQLiteStatement.mo4747bindText(31, dBAssessmentRecord.getHrvInfo());
            }
            sQLiteStatement.mo4745bindLong(32, dBAssessmentRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(33, dBAssessmentRecord.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBAssessmentRecord` (`ssoid`,`device_unique_id`,`start_timestamp`,`end_timestamp`,`heart_rate`,`stress`,`spo2`,`ecg_id`,`ecg_diagnosis_results`,`degree_vascular_elasticity`,`pwv`,`pwv_id`,`valid_measurement_items`,`total_measurement_items`,`focus_measurement_items`,`version`,`extra`,`del`,`user_body_info`,`wrist_temperature_info`,`single_sleep_info`,`single_osa_info`,`sleep_cross_analysis`,`temp_cross_analysis`,`snore_analysis`,`score_analysis`,`cardio_history_info`,`vascular_age_info`,`blood_pressure_info`,`body_recovery_info`,`hrv_info`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBAssessmentRecord> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBAssessmentRecord dBAssessmentRecord) {
            if (dBAssessmentRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAssessmentRecord.getSsoid());
            }
            if (dBAssessmentRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAssessmentRecord.getDeviceUniqueId());
            }
            if (dBAssessmentRecord.getEcgId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAssessmentRecord.getEcgId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBAssessmentRecord` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `ecg_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBAssessmentRecord> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBAssessmentRecord dBAssessmentRecord) {
            if (dBAssessmentRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAssessmentRecord.getSsoid());
            }
            if (dBAssessmentRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAssessmentRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBAssessmentRecord.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBAssessmentRecord.getEndTimestamp());
            if (dBAssessmentRecord.getHeartRate() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBAssessmentRecord.getHeartRate().intValue());
            }
            if (dBAssessmentRecord.getStress() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4745bindLong(6, dBAssessmentRecord.getStress().intValue());
            }
            if (dBAssessmentRecord.getSpo2() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4745bindLong(7, dBAssessmentRecord.getSpo2().intValue());
            }
            if (dBAssessmentRecord.getEcgId() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBAssessmentRecord.getEcgId());
            }
            if (dBAssessmentRecord.getEcgDiagnosisResults() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBAssessmentRecord.getEcgDiagnosisResults().intValue());
            }
            if (dBAssessmentRecord.getDegreeVascularElasticity() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBAssessmentRecord.getDegreeVascularElasticity().intValue());
            }
            if (dBAssessmentRecord.getPwv() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4744bindDouble(11, dBAssessmentRecord.getPwv().floatValue());
            }
            if (dBAssessmentRecord.getPwvId() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBAssessmentRecord.getPwvId());
            }
            if (dBAssessmentRecord.getValidMeasurementItems() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBAssessmentRecord.getValidMeasurementItems());
            }
            if (dBAssessmentRecord.getTotalMeasurementItems() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBAssessmentRecord.getTotalMeasurementItems().intValue());
            }
            if (dBAssessmentRecord.getFocusMeasurementItems() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBAssessmentRecord.getFocusMeasurementItems());
            }
            if (dBAssessmentRecord.getVersion() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4745bindLong(16, dBAssessmentRecord.getVersion().intValue());
            }
            if (dBAssessmentRecord.getExtra() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBAssessmentRecord.getExtra());
            }
            if (dBAssessmentRecord.getDel() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4745bindLong(18, dBAssessmentRecord.getDel().intValue());
            }
            if (dBAssessmentRecord.getUserBodyInfo() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBAssessmentRecord.getUserBodyInfo());
            }
            if (dBAssessmentRecord.getWristTemperatureInfo() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBAssessmentRecord.getWristTemperatureInfo());
            }
            if (dBAssessmentRecord.getSingleSleepInfo() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBAssessmentRecord.getSingleSleepInfo());
            }
            if (dBAssessmentRecord.getSingleOsaInfo() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBAssessmentRecord.getSingleOsaInfo());
            }
            if (dBAssessmentRecord.getSleepCrossAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBAssessmentRecord.getSleepCrossAnalysis());
            }
            if (dBAssessmentRecord.getTempCrossAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBAssessmentRecord.getTempCrossAnalysis());
            }
            if (dBAssessmentRecord.getSnoreAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBAssessmentRecord.getSnoreAnalysis());
            }
            if (dBAssessmentRecord.getScoreAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBAssessmentRecord.getScoreAnalysis());
            }
            if (dBAssessmentRecord.getCardioHistoryInfo() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBAssessmentRecord.getCardioHistoryInfo());
            }
            if (dBAssessmentRecord.getVascularAgeInfo() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBAssessmentRecord.getVascularAgeInfo());
            }
            if (dBAssessmentRecord.getBloodPressureInfo() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBAssessmentRecord.getBloodPressureInfo());
            }
            if (dBAssessmentRecord.getBodyRecoveryInfo() == null) {
                sQLiteStatement.mo4746bindNull(30);
            } else {
                sQLiteStatement.mo4747bindText(30, dBAssessmentRecord.getBodyRecoveryInfo());
            }
            if (dBAssessmentRecord.getHrvInfo() == null) {
                sQLiteStatement.mo4746bindNull(31);
            } else {
                sQLiteStatement.mo4747bindText(31, dBAssessmentRecord.getHrvInfo());
            }
            sQLiteStatement.mo4745bindLong(32, dBAssessmentRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(33, dBAssessmentRecord.getModifiedTimestamp());
            if (dBAssessmentRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(34);
            } else {
                sQLiteStatement.mo4747bindText(34, dBAssessmentRecord.getSsoid());
            }
            if (dBAssessmentRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(35);
            } else {
                sQLiteStatement.mo4747bindText(35, dBAssessmentRecord.getDeviceUniqueId());
            }
            if (dBAssessmentRecord.getEcgId() == null) {
                sQLiteStatement.mo4746bindNull(36);
            } else {
                sQLiteStatement.mo4747bindText(36, dBAssessmentRecord.getEcgId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBAssessmentRecord` SET `ssoid` = ?,`device_unique_id` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`heart_rate` = ?,`stress` = ?,`spo2` = ?,`ecg_id` = ?,`ecg_diagnosis_results` = ?,`degree_vascular_elasticity` = ?,`pwv` = ?,`pwv_id` = ?,`valid_measurement_items` = ?,`total_measurement_items` = ?,`focus_measurement_items` = ?,`version` = ?,`extra` = ?,`del` = ?,`user_body_info` = ?,`wrist_temperature_info` = ?,`single_sleep_info` = ?,`single_osa_info` = ?,`sleep_cross_analysis` = ?,`temp_cross_analysis` = ?,`snore_analysis` = ?,`score_analysis` = ?,`cardio_history_info` = ?,`vascular_age_info` = ?,`blood_pressure_info` = ?,`body_recovery_info` = ?,`hrv_info` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `ecg_id` = ?";
        }
    }

    public ho0(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List f(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        int i4;
        int i5;
        Integer numValueOf;
        int i6;
        int i7;
        Integer numValueOf2;
        int i8;
        int i9;
        Integer numValueOf3;
        int i10;
        String text2;
        String text3;
        String text4;
        int i11;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        String text10;
        String text11;
        String text12;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAssessmentRecord where ssoid = ? and start_timestamp between ? and ? and (del is null or del = 0) order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "heart_rate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SPO2);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.ECG_DIAGNOSIS_RESULTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.DEGREE_VASCULAR_ELASTICITY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV_ID);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VALID_MEASUREMENT_ITEMS);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TOTAL_MEASUREMENT_ITEMS);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.FOCUS_MEASUREMENT_ITEMS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.EXTRA);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.USER_BODY_INFO);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.WRIST_TEMPERATURE_INFO);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_SLEEP_INFO);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_OSA_INFO);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SLEEP_CROSS_ANALYSIS);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TEMP_CROSS_ANALYSIS);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SNORE_ANALYSIS);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SCORE_ANALYSIS);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.CARDIO_HISTORY_INFO);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VASCULAR_AGE_INFO);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BLOOD_PRESSURE_INFO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BODY_RECOVERY_INFO);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.HRV_INFO);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBAssessmentRecord dBAssessmentRecord = new DBAssessmentRecord();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBAssessmentRecord.setSsoid(text);
                dBAssessmentRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i12 = columnIndexOrThrow13;
                int i13 = columnIndexOrThrow14;
                dBAssessmentRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBAssessmentRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAssessmentRecord.setHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBAssessmentRecord.setStress(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBAssessmentRecord.setSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBAssessmentRecord.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAssessmentRecord.setEcgDiagnosisResults(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBAssessmentRecord.setDegreeVascularElasticity(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBAssessmentRecord.setPwv(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11)));
                dBAssessmentRecord.setPwvId(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBAssessmentRecord.setValidMeasurementItems(sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12));
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i4 = columnIndexOrThrow2;
                    i5 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i4 = columnIndexOrThrow2;
                    i5 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                dBAssessmentRecord.setTotalMeasurementItems(numValueOf);
                int i14 = columnIndexOrThrow15;
                dBAssessmentRecord.setFocusMeasurementItems(sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14));
                int i15 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i15)) {
                    i6 = columnIndexOrThrow4;
                    i7 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i6 = columnIndexOrThrow4;
                    i7 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i15));
                }
                dBAssessmentRecord.setVersion(numValueOf2);
                int i16 = columnIndexOrThrow17;
                dBAssessmentRecord.setExtra(sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16));
                int i17 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i17)) {
                    i8 = i14;
                    i9 = i15;
                    numValueOf3 = null;
                } else {
                    i8 = i14;
                    i9 = i15;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i17));
                }
                dBAssessmentRecord.setDel(numValueOf3);
                int i18 = columnIndexOrThrow19;
                dBAssessmentRecord.setUserBodyInfo(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                int i19 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    i10 = i12;
                    text2 = null;
                } else {
                    i10 = i12;
                    text2 = sQLiteStatementPrepare.getText(i19);
                }
                dBAssessmentRecord.setWristTemperatureInfo(text2);
                int i20 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    columnIndexOrThrow21 = i20;
                    text3 = null;
                } else {
                    columnIndexOrThrow21 = i20;
                    text3 = sQLiteStatementPrepare.getText(i20);
                }
                dBAssessmentRecord.setSingleSleepInfo(text3);
                int i21 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    columnIndexOrThrow22 = i21;
                    text4 = null;
                } else {
                    columnIndexOrThrow22 = i21;
                    text4 = sQLiteStatementPrepare.getText(i21);
                }
                dBAssessmentRecord.setSingleOsaInfo(text4);
                int i22 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i11 = i22;
                    text5 = null;
                } else {
                    i11 = i22;
                    text5 = sQLiteStatementPrepare.getText(i22);
                }
                dBAssessmentRecord.setSleepCrossAnalysis(text5);
                int i23 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    columnIndexOrThrow24 = i23;
                    text6 = null;
                } else {
                    columnIndexOrThrow24 = i23;
                    text6 = sQLiteStatementPrepare.getText(i23);
                }
                dBAssessmentRecord.setTempCrossAnalysis(text6);
                int i24 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    columnIndexOrThrow25 = i24;
                    text7 = null;
                } else {
                    columnIndexOrThrow25 = i24;
                    text7 = sQLiteStatementPrepare.getText(i24);
                }
                dBAssessmentRecord.setSnoreAnalysis(text7);
                int i25 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    columnIndexOrThrow26 = i25;
                    text8 = null;
                } else {
                    columnIndexOrThrow26 = i25;
                    text8 = sQLiteStatementPrepare.getText(i25);
                }
                dBAssessmentRecord.setScoreAnalysis(text8);
                int i26 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    columnIndexOrThrow27 = i26;
                    text9 = null;
                } else {
                    columnIndexOrThrow27 = i26;
                    text9 = sQLiteStatementPrepare.getText(i26);
                }
                dBAssessmentRecord.setCardioHistoryInfo(text9);
                int i27 = columnIndexOrThrow28;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    columnIndexOrThrow28 = i27;
                    text10 = null;
                } else {
                    columnIndexOrThrow28 = i27;
                    text10 = sQLiteStatementPrepare.getText(i27);
                }
                dBAssessmentRecord.setVascularAgeInfo(text10);
                int i28 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    columnIndexOrThrow29 = i28;
                    text11 = null;
                } else {
                    columnIndexOrThrow29 = i28;
                    text11 = sQLiteStatementPrepare.getText(i28);
                }
                dBAssessmentRecord.setBloodPressureInfo(text11);
                int i29 = columnIndexOrThrow30;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    columnIndexOrThrow30 = i29;
                    text12 = null;
                } else {
                    columnIndexOrThrow30 = i29;
                    text12 = sQLiteStatementPrepare.getText(i29);
                }
                dBAssessmentRecord.setBodyRecoveryInfo(text12);
                int i30 = columnIndexOrThrow31;
                columnIndexOrThrow31 = i30;
                dBAssessmentRecord.setHrvInfo(sQLiteStatementPrepare.isNull(i30) ? null : sQLiteStatementPrepare.getText(i30));
                columnIndexOrThrow19 = i18;
                columnIndexOrThrow20 = i19;
                int i31 = columnIndexOrThrow32;
                dBAssessmentRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow33;
                dBAssessmentRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i32));
                arrayList2.add(dBAssessmentRecord);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow32 = i31;
                columnIndexOrThrow33 = i32;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow = i3;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow14 = i13;
                columnIndexOrThrow13 = i10;
                columnIndexOrThrow18 = i17;
                columnIndexOrThrow5 = i7;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow17 = i16;
                columnIndexOrThrow23 = i11;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List g(String str, String str2, long j, long j2, int[] iArr, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        int i4;
        String text;
        int i5;
        int i6;
        Integer numValueOf;
        int i7;
        int i8;
        Integer numValueOf2;
        String text2;
        String text3;
        String text4;
        String text5;
        String text6;
        String text7;
        int i9;
        String text8;
        String text9;
        String text10;
        String text11;
        String text12;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int i10 = 4;
            if (iArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                for (int i11 : iArr) {
                    sQLiteStatementPrepare.mo4745bindLong(i10, i11);
                    i10++;
                }
            }
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(i + 4, j3);
            sQLiteStatementPrepare.mo4745bindLong(i + 5, j3);
            sQLiteStatementPrepare.mo4745bindLong(i + 6, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "heart_rate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SPO2);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.ECG_DIAGNOSIS_RESULTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.DEGREE_VASCULAR_ELASTICITY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV_ID);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VALID_MEASUREMENT_ITEMS);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TOTAL_MEASUREMENT_ITEMS);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.FOCUS_MEASUREMENT_ITEMS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.EXTRA);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.USER_BODY_INFO);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.WRIST_TEMPERATURE_INFO);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_SLEEP_INFO);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_OSA_INFO);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SLEEP_CROSS_ANALYSIS);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TEMP_CROSS_ANALYSIS);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SNORE_ANALYSIS);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SCORE_ANALYSIS);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.CARDIO_HISTORY_INFO);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VASCULAR_AGE_INFO);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BLOOD_PRESSURE_INFO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BODY_RECOVERY_INFO);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.HRV_INFO);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBAssessmentRecord dBAssessmentRecord = new DBAssessmentRecord();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i4 = columnIndexOrThrow;
                    text = null;
                } else {
                    i4 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBAssessmentRecord.setSsoid(text);
                dBAssessmentRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i12 = columnIndexOrThrow2;
                dBAssessmentRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBAssessmentRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAssessmentRecord.setHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBAssessmentRecord.setStress(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBAssessmentRecord.setSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBAssessmentRecord.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAssessmentRecord.setEcgDiagnosisResults(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBAssessmentRecord.setDegreeVascularElasticity(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBAssessmentRecord.setPwv(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11)));
                dBAssessmentRecord.setPwvId(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBAssessmentRecord.setValidMeasurementItems(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBAssessmentRecord.setTotalMeasurementItems(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i13 = columnIndexOrThrow15;
                dBAssessmentRecord.setFocusMeasurementItems(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                int i14 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    i5 = columnIndexOrThrow3;
                    i6 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i5 = columnIndexOrThrow3;
                    i6 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i14));
                }
                dBAssessmentRecord.setVersion(numValueOf);
                int i15 = columnIndexOrThrow17;
                dBAssessmentRecord.setExtra(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    i7 = i13;
                    i8 = i14;
                    numValueOf2 = null;
                } else {
                    i7 = i13;
                    i8 = i14;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16));
                }
                dBAssessmentRecord.setDel(numValueOf2);
                int i17 = columnIndexOrThrow19;
                dBAssessmentRecord.setUserBodyInfo(sQLiteStatementPrepare.isNull(i17) ? null : sQLiteStatementPrepare.getText(i17));
                int i18 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i18)) {
                    columnIndexOrThrow19 = i17;
                    text2 = null;
                } else {
                    columnIndexOrThrow19 = i17;
                    text2 = sQLiteStatementPrepare.getText(i18);
                }
                dBAssessmentRecord.setWristTemperatureInfo(text2);
                int i19 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    columnIndexOrThrow21 = i19;
                    text3 = null;
                } else {
                    columnIndexOrThrow21 = i19;
                    text3 = sQLiteStatementPrepare.getText(i19);
                }
                dBAssessmentRecord.setSingleSleepInfo(text3);
                int i20 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    columnIndexOrThrow22 = i20;
                    text4 = null;
                } else {
                    columnIndexOrThrow22 = i20;
                    text4 = sQLiteStatementPrepare.getText(i20);
                }
                dBAssessmentRecord.setSingleOsaInfo(text4);
                int i21 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    columnIndexOrThrow23 = i21;
                    text5 = null;
                } else {
                    columnIndexOrThrow23 = i21;
                    text5 = sQLiteStatementPrepare.getText(i21);
                }
                dBAssessmentRecord.setSleepCrossAnalysis(text5);
                int i22 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    columnIndexOrThrow24 = i22;
                    text6 = null;
                } else {
                    columnIndexOrThrow24 = i22;
                    text6 = sQLiteStatementPrepare.getText(i22);
                }
                dBAssessmentRecord.setTempCrossAnalysis(text6);
                int i23 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    columnIndexOrThrow25 = i23;
                    text7 = null;
                } else {
                    columnIndexOrThrow25 = i23;
                    text7 = sQLiteStatementPrepare.getText(i23);
                }
                dBAssessmentRecord.setSnoreAnalysis(text7);
                int i24 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i9 = i24;
                    text8 = null;
                } else {
                    i9 = i24;
                    text8 = sQLiteStatementPrepare.getText(i24);
                }
                dBAssessmentRecord.setScoreAnalysis(text8);
                int i25 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    columnIndexOrThrow27 = i25;
                    text9 = null;
                } else {
                    columnIndexOrThrow27 = i25;
                    text9 = sQLiteStatementPrepare.getText(i25);
                }
                dBAssessmentRecord.setCardioHistoryInfo(text9);
                int i26 = columnIndexOrThrow28;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    columnIndexOrThrow28 = i26;
                    text10 = null;
                } else {
                    columnIndexOrThrow28 = i26;
                    text10 = sQLiteStatementPrepare.getText(i26);
                }
                dBAssessmentRecord.setVascularAgeInfo(text10);
                int i27 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    columnIndexOrThrow29 = i27;
                    text11 = null;
                } else {
                    columnIndexOrThrow29 = i27;
                    text11 = sQLiteStatementPrepare.getText(i27);
                }
                dBAssessmentRecord.setBloodPressureInfo(text11);
                int i28 = columnIndexOrThrow30;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    columnIndexOrThrow30 = i28;
                    text12 = null;
                } else {
                    columnIndexOrThrow30 = i28;
                    text12 = sQLiteStatementPrepare.getText(i28);
                }
                dBAssessmentRecord.setBodyRecoveryInfo(text12);
                int i29 = columnIndexOrThrow31;
                columnIndexOrThrow31 = i29;
                dBAssessmentRecord.setHrvInfo(sQLiteStatementPrepare.isNull(i29) ? null : sQLiteStatementPrepare.getText(i29));
                columnIndexOrThrow18 = i16;
                int i30 = columnIndexOrThrow32;
                dBAssessmentRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(i30));
                columnIndexOrThrow32 = i30;
                columnIndexOrThrow20 = i18;
                int i31 = columnIndexOrThrow33;
                dBAssessmentRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i31));
                arrayList2.add(dBAssessmentRecord);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow16 = i8;
                arrayList = arrayList2;
                columnIndexOrThrow33 = i31;
                columnIndexOrThrow17 = i15;
                columnIndexOrThrow2 = i12;
                columnIndexOrThrow = i4;
                columnIndexOrThrow26 = i9;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow15 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBAssessmentRecord where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        int i4;
        int i5;
        Integer numValueOf;
        int i6;
        int i7;
        Integer numValueOf2;
        int i8;
        int i9;
        Integer numValueOf3;
        int i10;
        String text2;
        String text3;
        String text4;
        int i11;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        String text10;
        String text11;
        String text12;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAssessmentRecord where ssoid = ? and sync_status = 0 and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "heart_rate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SPO2);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.ECG_DIAGNOSIS_RESULTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.DEGREE_VASCULAR_ELASTICITY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV_ID);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VALID_MEASUREMENT_ITEMS);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TOTAL_MEASUREMENT_ITEMS);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.FOCUS_MEASUREMENT_ITEMS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.EXTRA);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.USER_BODY_INFO);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.WRIST_TEMPERATURE_INFO);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_SLEEP_INFO);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_OSA_INFO);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SLEEP_CROSS_ANALYSIS);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TEMP_CROSS_ANALYSIS);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SNORE_ANALYSIS);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SCORE_ANALYSIS);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.CARDIO_HISTORY_INFO);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VASCULAR_AGE_INFO);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BLOOD_PRESSURE_INFO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BODY_RECOVERY_INFO);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.HRV_INFO);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBAssessmentRecord dBAssessmentRecord = new DBAssessmentRecord();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBAssessmentRecord.setSsoid(text);
                dBAssessmentRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i12 = columnIndexOrThrow13;
                int i13 = columnIndexOrThrow14;
                dBAssessmentRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBAssessmentRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAssessmentRecord.setHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBAssessmentRecord.setStress(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBAssessmentRecord.setSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBAssessmentRecord.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAssessmentRecord.setEcgDiagnosisResults(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBAssessmentRecord.setDegreeVascularElasticity(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBAssessmentRecord.setPwv(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11)));
                dBAssessmentRecord.setPwvId(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBAssessmentRecord.setValidMeasurementItems(sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12));
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i4 = columnIndexOrThrow2;
                    i5 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i4 = columnIndexOrThrow2;
                    i5 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i13));
                }
                dBAssessmentRecord.setTotalMeasurementItems(numValueOf);
                int i14 = columnIndexOrThrow15;
                dBAssessmentRecord.setFocusMeasurementItems(sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14));
                int i15 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i15)) {
                    i6 = columnIndexOrThrow4;
                    i7 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i6 = columnIndexOrThrow4;
                    i7 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i15));
                }
                dBAssessmentRecord.setVersion(numValueOf2);
                int i16 = columnIndexOrThrow17;
                dBAssessmentRecord.setExtra(sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16));
                int i17 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i17)) {
                    i8 = i14;
                    i9 = i15;
                    numValueOf3 = null;
                } else {
                    i8 = i14;
                    i9 = i15;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i17));
                }
                dBAssessmentRecord.setDel(numValueOf3);
                int i18 = columnIndexOrThrow19;
                dBAssessmentRecord.setUserBodyInfo(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                int i19 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    i10 = i12;
                    text2 = null;
                } else {
                    i10 = i12;
                    text2 = sQLiteStatementPrepare.getText(i19);
                }
                dBAssessmentRecord.setWristTemperatureInfo(text2);
                int i20 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    columnIndexOrThrow21 = i20;
                    text3 = null;
                } else {
                    columnIndexOrThrow21 = i20;
                    text3 = sQLiteStatementPrepare.getText(i20);
                }
                dBAssessmentRecord.setSingleSleepInfo(text3);
                int i21 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    columnIndexOrThrow22 = i21;
                    text4 = null;
                } else {
                    columnIndexOrThrow22 = i21;
                    text4 = sQLiteStatementPrepare.getText(i21);
                }
                dBAssessmentRecord.setSingleOsaInfo(text4);
                int i22 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i11 = i22;
                    text5 = null;
                } else {
                    i11 = i22;
                    text5 = sQLiteStatementPrepare.getText(i22);
                }
                dBAssessmentRecord.setSleepCrossAnalysis(text5);
                int i23 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    columnIndexOrThrow24 = i23;
                    text6 = null;
                } else {
                    columnIndexOrThrow24 = i23;
                    text6 = sQLiteStatementPrepare.getText(i23);
                }
                dBAssessmentRecord.setTempCrossAnalysis(text6);
                int i24 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    columnIndexOrThrow25 = i24;
                    text7 = null;
                } else {
                    columnIndexOrThrow25 = i24;
                    text7 = sQLiteStatementPrepare.getText(i24);
                }
                dBAssessmentRecord.setSnoreAnalysis(text7);
                int i25 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    columnIndexOrThrow26 = i25;
                    text8 = null;
                } else {
                    columnIndexOrThrow26 = i25;
                    text8 = sQLiteStatementPrepare.getText(i25);
                }
                dBAssessmentRecord.setScoreAnalysis(text8);
                int i26 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    columnIndexOrThrow27 = i26;
                    text9 = null;
                } else {
                    columnIndexOrThrow27 = i26;
                    text9 = sQLiteStatementPrepare.getText(i26);
                }
                dBAssessmentRecord.setCardioHistoryInfo(text9);
                int i27 = columnIndexOrThrow28;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    columnIndexOrThrow28 = i27;
                    text10 = null;
                } else {
                    columnIndexOrThrow28 = i27;
                    text10 = sQLiteStatementPrepare.getText(i27);
                }
                dBAssessmentRecord.setVascularAgeInfo(text10);
                int i28 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    columnIndexOrThrow29 = i28;
                    text11 = null;
                } else {
                    columnIndexOrThrow29 = i28;
                    text11 = sQLiteStatementPrepare.getText(i28);
                }
                dBAssessmentRecord.setBloodPressureInfo(text11);
                int i29 = columnIndexOrThrow30;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    columnIndexOrThrow30 = i29;
                    text12 = null;
                } else {
                    columnIndexOrThrow30 = i29;
                    text12 = sQLiteStatementPrepare.getText(i29);
                }
                dBAssessmentRecord.setBodyRecoveryInfo(text12);
                int i30 = columnIndexOrThrow31;
                columnIndexOrThrow31 = i30;
                dBAssessmentRecord.setHrvInfo(sQLiteStatementPrepare.isNull(i30) ? null : sQLiteStatementPrepare.getText(i30));
                columnIndexOrThrow19 = i18;
                columnIndexOrThrow20 = i19;
                int i31 = columnIndexOrThrow32;
                dBAssessmentRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow33;
                dBAssessmentRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i32));
                arrayList2.add(dBAssessmentRecord);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow32 = i31;
                columnIndexOrThrow33 = i32;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow = i3;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow14 = i13;
                columnIndexOrThrow13 = i10;
                columnIndexOrThrow18 = i17;
                columnIndexOrThrow5 = i7;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow17 = i16;
                columnIndexOrThrow23 = i11;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        int i4;
        Integer numValueOf;
        int i5;
        int i6;
        Integer numValueOf2;
        int i7;
        int i8;
        Integer numValueOf3;
        int i9;
        String text2;
        String text3;
        int i10;
        String text4;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        String text10;
        String text11;
        String text12;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAssessmentRecord where ssoid = ? and start_timestamp between ? and ? and (del is null or del = 0) group by start_timestamp order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "heart_rate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SPO2);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.ECG_DIAGNOSIS_RESULTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.DEGREE_VASCULAR_ELASTICITY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.PWV_ID);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VALID_MEASUREMENT_ITEMS);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TOTAL_MEASUREMENT_ITEMS);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.FOCUS_MEASUREMENT_ITEMS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.EXTRA);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.USER_BODY_INFO);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.WRIST_TEMPERATURE_INFO);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_SLEEP_INFO);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SINGLE_OSA_INFO);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SLEEP_CROSS_ANALYSIS);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.TEMP_CROSS_ANALYSIS);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SNORE_ANALYSIS);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.SCORE_ANALYSIS);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.CARDIO_HISTORY_INFO);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.VASCULAR_AGE_INFO);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BLOOD_PRESSURE_INFO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.BODY_RECOVERY_INFO);
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBAssessmentRecord.HRV_INFO);
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBAssessmentRecord dBAssessmentRecord = new DBAssessmentRecord();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBAssessmentRecord.setSsoid(text);
                dBAssessmentRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i11 = columnIndexOrThrow13;
                int i12 = columnIndexOrThrow14;
                dBAssessmentRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBAssessmentRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAssessmentRecord.setHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBAssessmentRecord.setStress(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBAssessmentRecord.setSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBAssessmentRecord.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAssessmentRecord.setEcgDiagnosisResults(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBAssessmentRecord.setDegreeVascularElasticity(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBAssessmentRecord.setPwv(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11)));
                dBAssessmentRecord.setPwvId(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBAssessmentRecord.setValidMeasurementItems(sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11));
                if (sQLiteStatementPrepare.isNull(i12)) {
                    i3 = columnIndexOrThrow2;
                    i4 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow2;
                    i4 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i12));
                }
                dBAssessmentRecord.setTotalMeasurementItems(numValueOf);
                int i13 = columnIndexOrThrow15;
                dBAssessmentRecord.setFocusMeasurementItems(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                int i14 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    i5 = columnIndexOrThrow4;
                    i6 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i5 = columnIndexOrThrow4;
                    i6 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i14));
                }
                dBAssessmentRecord.setVersion(numValueOf2);
                int i15 = columnIndexOrThrow17;
                dBAssessmentRecord.setExtra(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    i7 = i13;
                    i8 = i14;
                    numValueOf3 = null;
                } else {
                    i7 = i13;
                    i8 = i14;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i16));
                }
                dBAssessmentRecord.setDel(numValueOf3);
                int i17 = columnIndexOrThrow19;
                dBAssessmentRecord.setUserBodyInfo(sQLiteStatementPrepare.isNull(i17) ? null : sQLiteStatementPrepare.getText(i17));
                int i18 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i18)) {
                    i9 = i11;
                    text2 = null;
                } else {
                    i9 = i11;
                    text2 = sQLiteStatementPrepare.getText(i18);
                }
                dBAssessmentRecord.setWristTemperatureInfo(text2);
                int i19 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    columnIndexOrThrow21 = i19;
                    text3 = null;
                } else {
                    columnIndexOrThrow21 = i19;
                    text3 = sQLiteStatementPrepare.getText(i19);
                }
                dBAssessmentRecord.setSingleSleepInfo(text3);
                int i20 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i10 = i20;
                    text4 = null;
                } else {
                    i10 = i20;
                    text4 = sQLiteStatementPrepare.getText(i20);
                }
                dBAssessmentRecord.setSingleOsaInfo(text4);
                int i21 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    columnIndexOrThrow23 = i21;
                    text5 = null;
                } else {
                    columnIndexOrThrow23 = i21;
                    text5 = sQLiteStatementPrepare.getText(i21);
                }
                dBAssessmentRecord.setSleepCrossAnalysis(text5);
                int i22 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    columnIndexOrThrow24 = i22;
                    text6 = null;
                } else {
                    columnIndexOrThrow24 = i22;
                    text6 = sQLiteStatementPrepare.getText(i22);
                }
                dBAssessmentRecord.setTempCrossAnalysis(text6);
                int i23 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    columnIndexOrThrow25 = i23;
                    text7 = null;
                } else {
                    columnIndexOrThrow25 = i23;
                    text7 = sQLiteStatementPrepare.getText(i23);
                }
                dBAssessmentRecord.setSnoreAnalysis(text7);
                int i24 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    columnIndexOrThrow26 = i24;
                    text8 = null;
                } else {
                    columnIndexOrThrow26 = i24;
                    text8 = sQLiteStatementPrepare.getText(i24);
                }
                dBAssessmentRecord.setScoreAnalysis(text8);
                int i25 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    columnIndexOrThrow27 = i25;
                    text9 = null;
                } else {
                    columnIndexOrThrow27 = i25;
                    text9 = sQLiteStatementPrepare.getText(i25);
                }
                dBAssessmentRecord.setCardioHistoryInfo(text9);
                int i26 = columnIndexOrThrow28;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    columnIndexOrThrow28 = i26;
                    text10 = null;
                } else {
                    columnIndexOrThrow28 = i26;
                    text10 = sQLiteStatementPrepare.getText(i26);
                }
                dBAssessmentRecord.setVascularAgeInfo(text10);
                int i27 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    columnIndexOrThrow29 = i27;
                    text11 = null;
                } else {
                    columnIndexOrThrow29 = i27;
                    text11 = sQLiteStatementPrepare.getText(i27);
                }
                dBAssessmentRecord.setBloodPressureInfo(text11);
                int i28 = columnIndexOrThrow30;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    columnIndexOrThrow30 = i28;
                    text12 = null;
                } else {
                    columnIndexOrThrow30 = i28;
                    text12 = sQLiteStatementPrepare.getText(i28);
                }
                dBAssessmentRecord.setBodyRecoveryInfo(text12);
                int i29 = columnIndexOrThrow31;
                columnIndexOrThrow31 = i29;
                dBAssessmentRecord.setHrvInfo(sQLiteStatementPrepare.isNull(i29) ? null : sQLiteStatementPrepare.getText(i29));
                columnIndexOrThrow19 = i17;
                columnIndexOrThrow20 = i18;
                int i30 = columnIndexOrThrow32;
                dBAssessmentRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow33;
                dBAssessmentRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i31));
                arrayList2.add(dBAssessmentRecord);
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow32 = i30;
                columnIndexOrThrow33 = i31;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow14 = i12;
                columnIndexOrThrow13 = i9;
                columnIndexOrThrow18 = i16;
                columnIndexOrThrow5 = i6;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow17 = i15;
                columnIndexOrThrow22 = i10;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long p(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(modified_timestamp) from DBAssessmentRecord where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> q() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.yn0
    public List<Long> a(final List<DBAssessmentRecord> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ao0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn0
    public int b(final List<DBAssessmentRecord> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.go0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.s(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yn0
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.eo0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ho0.p(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.yn0
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.do0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ho0.l(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yn0
    public List<DBAssessmentRecord> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fo0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ho0.m(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn0
    public List<DBAssessmentRecord> h(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bo0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ho0.f(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn0
    public List<DBAssessmentRecord> i(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.co0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ho0.n(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn0
    public List<DBAssessmentRecord> j(final String str, final long j, final long j2, final int i, final int i2, final int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBAssessmentRecord where ssoid = ");
        sb.append("?");
        sb.append(" and start_timestamp between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and (del is null or del = 0) and version in (");
        final int length = iArr == null ? 1 : iArr.length;
        StringUtil.appendPlaceholders(sb, length);
        sb.append(") order by case when ");
        sb.append("?");
        sb.append(" = 1 then start_timestamp end desc, case when ");
        sb.append("?");
        sb.append(" = 0 then start_timestamp end asc limit ");
        sb.append("?");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zn0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ho0.g(string, str, j, j2, iArr, length, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List r(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer s(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
