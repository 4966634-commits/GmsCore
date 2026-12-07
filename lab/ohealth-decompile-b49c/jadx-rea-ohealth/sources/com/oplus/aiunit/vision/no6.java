package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class no6 implements yn6 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBECGRecord> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBECGRecord> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBECGRecord> d = new c();

    public class a extends EntityInsertAdapter<DBECGRecord> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBECGRecord dBECGRecord) {
            sQLiteStatement.mo4745bindLong(1, dBECGRecord.getId());
            if (dBECGRecord.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBECGRecord.getClientDataId());
            }
            if (dBECGRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBECGRecord.getSsoid());
            }
            if (dBECGRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBECGRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBECGRecord.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBECGRecord.getEndTimestamp());
            if (dBECGRecord.getEcgId() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBECGRecord.getEcgId());
            }
            sQLiteStatement.mo4745bindLong(8, dBECGRecord.getHand());
            if (dBECGRecord.getData() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBECGRecord.getData());
            }
            if (dBECGRecord.getPpgData() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBECGRecord.getPpgData());
            }
            if (dBECGRecord.getAacData() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBECGRecord.getAacData());
            }
            sQLiteStatement.mo4745bindLong(12, dBECGRecord.getEcgStartTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBECGRecord.getAacStartTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBECGRecord.getVersion());
            sQLiteStatement.mo4745bindLong(15, dBECGRecord.getAvgHeartRate());
            sQLiteStatement.mo4745bindLong(16, dBECGRecord.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(17, dBECGRecord.getDeviceVersion());
            if (dBECGRecord.getExpertInterpretation() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBECGRecord.getExpertInterpretation());
            }
            if (dBECGRecord.getAlgorithmsAnalyzeResult() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBECGRecord.getAlgorithmsAnalyzeResult());
            }
            sQLiteStatement.mo4745bindLong(20, dBECGRecord.getExpertState());
            if (dBECGRecord.getReportId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBECGRecord.getReportId());
            }
            if (dBECGRecord.getServiceApplyId() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBECGRecord.getServiceApplyId());
            }
            if (dBECGRecord.getPersonState() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBECGRecord.getPersonState());
            }
            if (dBECGRecord.getEcgAppVersion() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBECGRecord.getEcgAppVersion());
            }
            if (dBECGRecord.getAppVersion() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBECGRecord.getAppVersion());
            }
            if (dBECGRecord.getUserInfo() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBECGRecord.getUserInfo());
            }
            if (dBECGRecord.getEcgResultId() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBECGRecord.getEcgResultId());
            }
            if (dBECGRecord.getEcgResultName() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBECGRecord.getEcgResultName());
            }
            if (dBECGRecord.getSymptoms() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBECGRecord.getSymptoms());
            }
            if (dBECGRecord.getSource() == null) {
                sQLiteStatement.mo4746bindNull(30);
            } else {
                sQLiteStatement.mo4745bindLong(30, dBECGRecord.getSource().intValue());
            }
            sQLiteStatement.mo4745bindLong(31, dBECGRecord.getDisplay());
            sQLiteStatement.mo4745bindLong(32, dBECGRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(33, dBECGRecord.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBECGRecord` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`start_time_stamp`,`end_time_stamp`,`ecg_id`,`hand`,`data`,`ppg_data`,`aac_data`,`ecg_start_timestamp`,`aac_start_timestamp`,`version`,`avg_heart_rate`,`max_heart_rate`,`device_version`,`expert_interpretation`,`algorithmsAnalyzeResult`,`expertState`,`reportId`,`serviceApplyId`,`personState`,`ecg_app_version`,`app_version`,`user_info`,`ecg_result_id`,`ecg_result_name`,`symptoms`,`source`,`display`,`sync_status`,`modified_time_stamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBECGRecord> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBECGRecord dBECGRecord) {
            sQLiteStatement.mo4745bindLong(1, dBECGRecord.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBECGRecord` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBECGRecord> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBECGRecord dBECGRecord) {
            sQLiteStatement.mo4745bindLong(1, dBECGRecord.getId());
            if (dBECGRecord.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBECGRecord.getClientDataId());
            }
            if (dBECGRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBECGRecord.getSsoid());
            }
            if (dBECGRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBECGRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBECGRecord.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBECGRecord.getEndTimestamp());
            if (dBECGRecord.getEcgId() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBECGRecord.getEcgId());
            }
            sQLiteStatement.mo4745bindLong(8, dBECGRecord.getHand());
            if (dBECGRecord.getData() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBECGRecord.getData());
            }
            if (dBECGRecord.getPpgData() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBECGRecord.getPpgData());
            }
            if (dBECGRecord.getAacData() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBECGRecord.getAacData());
            }
            sQLiteStatement.mo4745bindLong(12, dBECGRecord.getEcgStartTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBECGRecord.getAacStartTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBECGRecord.getVersion());
            sQLiteStatement.mo4745bindLong(15, dBECGRecord.getAvgHeartRate());
            sQLiteStatement.mo4745bindLong(16, dBECGRecord.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(17, dBECGRecord.getDeviceVersion());
            if (dBECGRecord.getExpertInterpretation() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBECGRecord.getExpertInterpretation());
            }
            if (dBECGRecord.getAlgorithmsAnalyzeResult() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBECGRecord.getAlgorithmsAnalyzeResult());
            }
            sQLiteStatement.mo4745bindLong(20, dBECGRecord.getExpertState());
            if (dBECGRecord.getReportId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBECGRecord.getReportId());
            }
            if (dBECGRecord.getServiceApplyId() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBECGRecord.getServiceApplyId());
            }
            if (dBECGRecord.getPersonState() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBECGRecord.getPersonState());
            }
            if (dBECGRecord.getEcgAppVersion() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBECGRecord.getEcgAppVersion());
            }
            if (dBECGRecord.getAppVersion() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBECGRecord.getAppVersion());
            }
            if (dBECGRecord.getUserInfo() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBECGRecord.getUserInfo());
            }
            if (dBECGRecord.getEcgResultId() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4747bindText(27, dBECGRecord.getEcgResultId());
            }
            if (dBECGRecord.getEcgResultName() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBECGRecord.getEcgResultName());
            }
            if (dBECGRecord.getSymptoms() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBECGRecord.getSymptoms());
            }
            if (dBECGRecord.getSource() == null) {
                sQLiteStatement.mo4746bindNull(30);
            } else {
                sQLiteStatement.mo4745bindLong(30, dBECGRecord.getSource().intValue());
            }
            sQLiteStatement.mo4745bindLong(31, dBECGRecord.getDisplay());
            sQLiteStatement.mo4745bindLong(32, dBECGRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(33, dBECGRecord.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(34, dBECGRecord.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBECGRecord` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`start_time_stamp` = ?,`end_time_stamp` = ?,`ecg_id` = ?,`hand` = ?,`data` = ?,`ppg_data` = ?,`aac_data` = ?,`ecg_start_timestamp` = ?,`aac_start_timestamp` = ?,`version` = ?,`avg_heart_rate` = ?,`max_heart_rate` = ?,`device_version` = ?,`expert_interpretation` = ?,`algorithmsAnalyzeResult` = ?,`expertState` = ?,`reportId` = ?,`serviceApplyId` = ?,`personState` = ?,`ecg_app_version` = ?,`app_version` = ?,`user_info` = ?,`ecg_result_id` = ?,`ecg_result_name` = ?,`symptoms` = ?,`source` = ?,`display` = ?,`sync_status` = ?,`modified_time_stamp` = ? WHERE `_id` = ?";
        }
    }

    public no6(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer A(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBECGRecord where ssoid = ?");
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

    public static /* synthetic */ DBECGRecord B(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, ssoid, device_unique_id, start_time_stamp, end_time_stamp, ecg_id, hand, data, version, avg_heart_rate, max_heart_rate, expert_interpretation, algorithmsAnalyzeResult, ecg_start_timestamp, aac_start_timestamp, ecg_app_version,app_version,user_info,ecg_result_id,ecg_result_name,symptoms, source, expertState, reportId, serviceApplyId, personState, display, device_version, sync_status, modified_time_stamp from DBECGRecord where ssoid = ? and (client_data_id = ? or ecg_id = ?) order by start_time_stamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            DBECGRecord dBECGRecord = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBECGRecord dBECGRecord2 = new DBECGRecord();
                dBECGRecord2.setId(sQLiteStatementPrepare.getLong(0));
                dBECGRecord2.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBECGRecord2.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBECGRecord2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBECGRecord2.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBECGRecord2.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBECGRecord2.setEcgId(sQLiteStatementPrepare.isNull(6) ? null : sQLiteStatementPrepare.getText(6));
                dBECGRecord2.setHand((int) sQLiteStatementPrepare.getLong(7));
                dBECGRecord2.setData(sQLiteStatementPrepare.isNull(8) ? null : sQLiteStatementPrepare.getText(8));
                dBECGRecord2.setVersion((int) sQLiteStatementPrepare.getLong(9));
                dBECGRecord2.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(10));
                dBECGRecord2.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(11));
                dBECGRecord2.setExpertInterpretation(sQLiteStatementPrepare.isNull(12) ? null : sQLiteStatementPrepare.getText(12));
                dBECGRecord2.setAlgorithmsAnalyzeResult(sQLiteStatementPrepare.isNull(13) ? null : sQLiteStatementPrepare.getText(13));
                dBECGRecord2.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(14));
                dBECGRecord2.setAacStartTimestamp(sQLiteStatementPrepare.getLong(15));
                dBECGRecord2.setEcgAppVersion(sQLiteStatementPrepare.isNull(16) ? null : sQLiteStatementPrepare.getText(16));
                dBECGRecord2.setAppVersion(sQLiteStatementPrepare.isNull(17) ? null : sQLiteStatementPrepare.getText(17));
                dBECGRecord2.setUserInfo(sQLiteStatementPrepare.isNull(18) ? null : sQLiteStatementPrepare.getText(18));
                dBECGRecord2.setEcgResultId(sQLiteStatementPrepare.isNull(19) ? null : sQLiteStatementPrepare.getText(19));
                dBECGRecord2.setEcgResultName(sQLiteStatementPrepare.isNull(20) ? null : sQLiteStatementPrepare.getText(20));
                dBECGRecord2.setSymptoms(sQLiteStatementPrepare.isNull(21) ? null : sQLiteStatementPrepare.getText(21));
                dBECGRecord2.setSource(sQLiteStatementPrepare.isNull(22) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(22)));
                dBECGRecord2.setExpertState((int) sQLiteStatementPrepare.getLong(23));
                dBECGRecord2.setReportId(sQLiteStatementPrepare.isNull(24) ? null : sQLiteStatementPrepare.getText(24));
                dBECGRecord2.setServiceApplyId(sQLiteStatementPrepare.isNull(25) ? null : sQLiteStatementPrepare.getText(25));
                if (!sQLiteStatementPrepare.isNull(26)) {
                    text = sQLiteStatementPrepare.getText(26);
                }
                dBECGRecord2.setPersonState(text);
                dBECGRecord2.setDisplay((int) sQLiteStatementPrepare.getLong(27));
                dBECGRecord2.setDeviceVersion((int) sQLiteStatementPrepare.getLong(28));
                dBECGRecord2.setSyncStatus((int) sQLiteStatementPrepare.getLong(29));
                dBECGRecord2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(30));
                dBECGRecord = dBECGRecord2;
            }
            sQLiteStatementPrepare.close();
            return dBECGRecord;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> C() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Long a(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time_stamp) from DBECGRecord where ssoid = ? and start_time_stamp between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List f(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        String text2;
        int i4;
        String text3;
        String text4;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBECGRecord where ssoid = ? and start_time_stamp between ? and ? order by case when ? = 1 then start_time_stamp end desc, case when ? = 0 then start_time_stamp end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.START_TIME_STAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.END_TIME_STAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.HAND);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.PPG_DATA);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.AAC_DATA);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECG_START_TIMESTAMP);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.AAC_START_TIMESTAMP);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_heart_rate");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.DEVICE_VERSION);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.EXPERT_INTERPRETATION);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "algorithmsAnalyzeResult");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "expertState");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reportId");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "serviceApplyId");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "personState");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGAPPVERSION);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.APPVERSION);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.USERINFO);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGRESULTID);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGRESULTNAME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.MODIFIED_TIME_STAMP);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBECGRecord dBECGRecord = new DBECGRecord();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBECGRecord.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBECGRecord.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBECGRecord.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBECGRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                dBECGRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBECGRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBECGRecord.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBECGRecord.setHand((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBECGRecord.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBECGRecord.setPpgData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBECGRecord.setAacData(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBECGRecord.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i9 = columnIndexOrThrow4;
                dBECGRecord.setAacStartTimestamp(sQLiteStatementPrepare.getLong(i5));
                dBECGRecord.setVersion((int) sQLiteStatementPrepare.getLong(i6));
                int i10 = columnIndexOrThrow15;
                dBECGRecord.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow16;
                int i12 = columnIndexOrThrow5;
                int i13 = columnIndexOrThrow6;
                dBECGRecord.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(i11));
                int i14 = columnIndexOrThrow17;
                dBECGRecord.setDeviceVersion((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow18;
                dBECGRecord.setExpertInterpretation(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i16);
                }
                dBECGRecord.setAlgorithmsAnalyzeResult(text);
                int i17 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i16;
                dBECGRecord.setExpertState((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow21;
                dBECGRecord.setReportId(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                int i19 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    columnIndexOrThrow20 = i17;
                    text2 = null;
                } else {
                    columnIndexOrThrow20 = i17;
                    text2 = sQLiteStatementPrepare.getText(i19);
                }
                dBECGRecord.setServiceApplyId(text2);
                int i20 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i4 = i20;
                    text3 = null;
                } else {
                    i4 = i20;
                    text3 = sQLiteStatementPrepare.getText(i20);
                }
                dBECGRecord.setPersonState(text3);
                int i21 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    columnIndexOrThrow24 = i21;
                    text4 = null;
                } else {
                    columnIndexOrThrow24 = i21;
                    text4 = sQLiteStatementPrepare.getText(i21);
                }
                dBECGRecord.setEcgAppVersion(text4);
                int i22 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    columnIndexOrThrow25 = i22;
                    text5 = null;
                } else {
                    columnIndexOrThrow25 = i22;
                    text5 = sQLiteStatementPrepare.getText(i22);
                }
                dBECGRecord.setAppVersion(text5);
                int i23 = columnIndexOrThrow26;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    columnIndexOrThrow26 = i23;
                    text6 = null;
                } else {
                    columnIndexOrThrow26 = i23;
                    text6 = sQLiteStatementPrepare.getText(i23);
                }
                dBECGRecord.setUserInfo(text6);
                int i24 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    columnIndexOrThrow27 = i24;
                    text7 = null;
                } else {
                    columnIndexOrThrow27 = i24;
                    text7 = sQLiteStatementPrepare.getText(i24);
                }
                dBECGRecord.setEcgResultId(text7);
                int i25 = columnIndexOrThrow28;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    columnIndexOrThrow28 = i25;
                    text8 = null;
                } else {
                    columnIndexOrThrow28 = i25;
                    text8 = sQLiteStatementPrepare.getText(i25);
                }
                dBECGRecord.setEcgResultName(text8);
                int i26 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    columnIndexOrThrow29 = i26;
                    text9 = null;
                } else {
                    columnIndexOrThrow29 = i26;
                    text9 = sQLiteStatementPrepare.getText(i26);
                }
                dBECGRecord.setSymptoms(text9);
                int i27 = columnIndexOrThrow30;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    columnIndexOrThrow21 = i18;
                    columnIndexOrThrow22 = i19;
                    numValueOf = null;
                } else {
                    columnIndexOrThrow21 = i18;
                    columnIndexOrThrow22 = i19;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBECGRecord.setSource(numValueOf);
                int i28 = columnIndexOrThrow31;
                dBECGRecord.setDisplay((int) sQLiteStatementPrepare.getLong(i28));
                columnIndexOrThrow31 = i28;
                int i29 = columnIndexOrThrow32;
                dBECGRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(i29));
                columnIndexOrThrow32 = i29;
                int i30 = columnIndexOrThrow33;
                dBECGRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i30));
                arrayList2.add(dBECGRecord);
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow6 = i13;
                columnIndexOrThrow30 = i27;
                columnIndexOrThrow33 = i30;
                columnIndexOrThrow17 = i14;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow4 = i9;
                columnIndexOrThrow3 = i8;
                columnIndexOrThrow = i3;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i15;
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow23 = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBECGRecord i(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBECGRecord where ssoid = ? and display != 2 and start_time_stamp between ? and ? order by start_time_stamp desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.START_TIME_STAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.END_TIME_STAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.HAND);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.PPG_DATA);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.AAC_DATA);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECG_START_TIMESTAMP);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.AAC_START_TIMESTAMP);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_heart_rate");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.DEVICE_VERSION);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.EXPERT_INTERPRETATION);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "algorithmsAnalyzeResult");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "expertState");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reportId");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "serviceApplyId");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "personState");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGAPPVERSION);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.APPVERSION);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.USERINFO);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGRESULTID);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGRESULTNAME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.MODIFIED_TIME_STAMP);
            DBECGRecord dBECGRecord = null;
            if (sQLiteStatementPrepare.step()) {
                DBECGRecord dBECGRecord2 = new DBECGRecord();
                dBECGRecord2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBECGRecord2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBECGRecord2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBECGRecord2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBECGRecord2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBECGRecord2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBECGRecord2.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBECGRecord2.setHand((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBECGRecord2.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBECGRecord2.setPpgData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBECGRecord2.setAacData(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBECGRecord2.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBECGRecord2.setAacStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBECGRecord2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBECGRecord2.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBECGRecord2.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBECGRecord2.setDeviceVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBECGRecord2.setExpertInterpretation(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18));
                dBECGRecord2.setAlgorithmsAnalyzeResult(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19));
                dBECGRecord2.setExpertState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBECGRecord2.setReportId(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21));
                dBECGRecord2.setServiceApplyId(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22));
                dBECGRecord2.setPersonState(sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23));
                dBECGRecord2.setEcgAppVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24));
                dBECGRecord2.setAppVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow25));
                dBECGRecord2.setUserInfo(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26));
                dBECGRecord2.setEcgResultId(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow27));
                dBECGRecord2.setEcgResultName(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow28));
                dBECGRecord2.setSymptoms(sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow29));
                dBECGRecord2.setSource(sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow30)));
                dBECGRecord2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow31));
                dBECGRecord2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                dBECGRecord2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow33));
                dBECGRecord = dBECGRecord2;
            }
            sQLiteStatementPrepare.close();
            return dBECGRecord;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBECGRecord j(String str, String str2, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBECGRecord where ssoid = ? and device_unique_id = ? and start_time_stamp = ? and end_time_stamp <= ? order by end_time_stamp asc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.START_TIME_STAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.END_TIME_STAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ecg_id");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.HAND);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.PPG_DATA);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.AAC_DATA);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECG_START_TIMESTAMP);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.AAC_START_TIMESTAMP);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_heart_rate");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.DEVICE_VERSION);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.EXPERT_INTERPRETATION);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "algorithmsAnalyzeResult");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "expertState");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reportId");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "serviceApplyId");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "personState");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGAPPVERSION);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.APPVERSION);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.USERINFO);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGRESULTID);
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.ECGRESULTNAME);
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.ECGRecordTable.MODIFIED_TIME_STAMP);
            DBECGRecord dBECGRecord = null;
            if (sQLiteStatementPrepare.step()) {
                DBECGRecord dBECGRecord2 = new DBECGRecord();
                dBECGRecord2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBECGRecord2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBECGRecord2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBECGRecord2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBECGRecord2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBECGRecord2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBECGRecord2.setEcgId(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBECGRecord2.setHand((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBECGRecord2.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBECGRecord2.setPpgData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBECGRecord2.setAacData(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBECGRecord2.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBECGRecord2.setAacStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBECGRecord2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBECGRecord2.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBECGRecord2.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBECGRecord2.setDeviceVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBECGRecord2.setExpertInterpretation(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18));
                dBECGRecord2.setAlgorithmsAnalyzeResult(sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19));
                dBECGRecord2.setExpertState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBECGRecord2.setReportId(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21));
                dBECGRecord2.setServiceApplyId(sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22));
                dBECGRecord2.setPersonState(sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23));
                dBECGRecord2.setEcgAppVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24));
                dBECGRecord2.setAppVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow25) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow25));
                dBECGRecord2.setUserInfo(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26));
                dBECGRecord2.setEcgResultId(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow27));
                dBECGRecord2.setEcgResultName(sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow28));
                dBECGRecord2.setSymptoms(sQLiteStatementPrepare.isNull(columnIndexOrThrow29) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow29));
                dBECGRecord2.setSource(sQLiteStatementPrepare.isNull(columnIndexOrThrow30) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow30)));
                dBECGRecord2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow31));
                dBECGRecord2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow32));
                dBECGRecord2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow33));
                dBECGRecord = dBECGRecord2;
            }
            sQLiteStatementPrepare.close();
            return dBECGRecord;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long t(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time_stamp) from DBECGRecord where ssoid = ?");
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

    public static /* synthetic */ List u(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, ssoid, device_unique_id, start_time_stamp, end_time_stamp, ecg_id, hand, data, version, avg_heart_rate, max_heart_rate, expert_interpretation, algorithmsAnalyzeResult, ecg_start_timestamp, aac_start_timestamp, ecg_app_version,app_version,user_info,ecg_result_id,ecg_result_name,symptoms, source, expertState, reportId, serviceApplyId, personState, display, device_version, sync_status, modified_time_stamp from DBECGRecord where ssoid = ? and start_time_stamp between ? and ? and display != 2 order by start_time_stamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBECGRecord dBECGRecord = new DBECGRecord();
                dBECGRecord.setId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBECGRecord.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBECGRecord.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBECGRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBECGRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBECGRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBECGRecord.setEcgId(sQLiteStatementPrepare.isNull(6) ? null : sQLiteStatementPrepare.getText(6));
                dBECGRecord.setHand((int) sQLiteStatementPrepare.getLong(7));
                dBECGRecord.setData(sQLiteStatementPrepare.isNull(8) ? null : sQLiteStatementPrepare.getText(8));
                dBECGRecord.setVersion((int) sQLiteStatementPrepare.getLong(9));
                dBECGRecord.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(10));
                dBECGRecord.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(11));
                dBECGRecord.setExpertInterpretation(sQLiteStatementPrepare.isNull(12) ? null : sQLiteStatementPrepare.getText(12));
                dBECGRecord.setAlgorithmsAnalyzeResult(sQLiteStatementPrepare.isNull(13) ? null : sQLiteStatementPrepare.getText(13));
                dBECGRecord.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(14));
                dBECGRecord.setAacStartTimestamp(sQLiteStatementPrepare.getLong(15));
                dBECGRecord.setEcgAppVersion(sQLiteStatementPrepare.isNull(16) ? null : sQLiteStatementPrepare.getText(16));
                dBECGRecord.setAppVersion(sQLiteStatementPrepare.isNull(17) ? null : sQLiteStatementPrepare.getText(17));
                dBECGRecord.setUserInfo(sQLiteStatementPrepare.isNull(18) ? null : sQLiteStatementPrepare.getText(18));
                dBECGRecord.setEcgResultId(sQLiteStatementPrepare.isNull(19) ? null : sQLiteStatementPrepare.getText(19));
                dBECGRecord.setEcgResultName(sQLiteStatementPrepare.isNull(20) ? null : sQLiteStatementPrepare.getText(20));
                dBECGRecord.setSymptoms(sQLiteStatementPrepare.isNull(21) ? null : sQLiteStatementPrepare.getText(21));
                dBECGRecord.setSource(sQLiteStatementPrepare.isNull(22) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(22)));
                dBECGRecord.setExpertState((int) sQLiteStatementPrepare.getLong(23));
                dBECGRecord.setReportId(sQLiteStatementPrepare.isNull(24) ? null : sQLiteStatementPrepare.getText(24));
                dBECGRecord.setServiceApplyId(sQLiteStatementPrepare.isNull(25) ? null : sQLiteStatementPrepare.getText(25));
                if (!sQLiteStatementPrepare.isNull(26)) {
                    text = sQLiteStatementPrepare.getText(26);
                }
                dBECGRecord.setPersonState(text);
                dBECGRecord.setDisplay((int) sQLiteStatementPrepare.getLong(27));
                dBECGRecord.setDeviceVersion((int) sQLiteStatementPrepare.getLong(28));
                dBECGRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(29));
                dBECGRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(30));
                arrayList.add(dBECGRecord);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, int i, long j, long j2, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, device_unique_id, start_time_stamp, end_time_stamp, ecg_id, hand, data, ppg_data, aac_data, ecg_start_timestamp, aac_start_timestamp, version, avg_heart_rate, expert_interpretation, display, device_version, ecg_app_version,app_version,user_info,ecg_result_id,ecg_result_name,symptoms, max_heart_rate, source, sync_status, modified_time_stamp ,algorithmsAnalyzeResult, expertState, reportId, serviceApplyId, personState from DBECGRecord where ssoid = ? and sync_status = ? and start_time_stamp between ? and ? order by case when ? = 1 then start_time_stamp end desc, case when ? = 0 then start_time_stamp end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, i3);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBECGRecord dBECGRecord = new DBECGRecord();
                dBECGRecord.setId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBECGRecord.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBECGRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBECGRecord.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBECGRecord.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBECGRecord.setEcgId(sQLiteStatementPrepare.isNull(5) ? null : sQLiteStatementPrepare.getText(5));
                dBECGRecord.setHand((int) sQLiteStatementPrepare.getLong(6));
                dBECGRecord.setData(sQLiteStatementPrepare.isNull(7) ? null : sQLiteStatementPrepare.getText(7));
                dBECGRecord.setPpgData(sQLiteStatementPrepare.isNull(8) ? null : sQLiteStatementPrepare.getText(8));
                dBECGRecord.setAacData(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBECGRecord.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(10));
                dBECGRecord.setAacStartTimestamp(sQLiteStatementPrepare.getLong(11));
                dBECGRecord.setVersion((int) sQLiteStatementPrepare.getLong(12));
                dBECGRecord.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(13));
                dBECGRecord.setExpertInterpretation(sQLiteStatementPrepare.isNull(14) ? null : sQLiteStatementPrepare.getText(14));
                dBECGRecord.setDisplay((int) sQLiteStatementPrepare.getLong(15));
                dBECGRecord.setDeviceVersion((int) sQLiteStatementPrepare.getLong(16));
                dBECGRecord.setEcgAppVersion(sQLiteStatementPrepare.isNull(17) ? null : sQLiteStatementPrepare.getText(17));
                dBECGRecord.setAppVersion(sQLiteStatementPrepare.isNull(18) ? null : sQLiteStatementPrepare.getText(18));
                dBECGRecord.setUserInfo(sQLiteStatementPrepare.isNull(19) ? null : sQLiteStatementPrepare.getText(19));
                dBECGRecord.setEcgResultId(sQLiteStatementPrepare.isNull(20) ? null : sQLiteStatementPrepare.getText(20));
                dBECGRecord.setEcgResultName(sQLiteStatementPrepare.isNull(21) ? null : sQLiteStatementPrepare.getText(21));
                dBECGRecord.setSymptoms(sQLiteStatementPrepare.isNull(22) ? null : sQLiteStatementPrepare.getText(22));
                dBECGRecord.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(23));
                dBECGRecord.setSource(sQLiteStatementPrepare.isNull(24) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(24)));
                dBECGRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(25));
                dBECGRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(26));
                dBECGRecord.setAlgorithmsAnalyzeResult(sQLiteStatementPrepare.isNull(27) ? null : sQLiteStatementPrepare.getText(27));
                dBECGRecord.setExpertState((int) sQLiteStatementPrepare.getLong(28));
                dBECGRecord.setReportId(sQLiteStatementPrepare.isNull(29) ? null : sQLiteStatementPrepare.getText(29));
                dBECGRecord.setServiceApplyId(sQLiteStatementPrepare.isNull(30) ? null : sQLiteStatementPrepare.getText(30));
                if (!sQLiteStatementPrepare.isNull(31)) {
                    text = sQLiteStatementPrepare.getText(31);
                }
                dBECGRecord.setPersonState(text);
                arrayList.add(dBECGRecord);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer x(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBECGRecord where ssoid = ?");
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

    public static /* synthetic */ DBECGRecord y(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, ssoid, device_unique_id, start_time_stamp, end_time_stamp, ecg_id, hand, data, version, avg_heart_rate, max_heart_rate, expert_interpretation, algorithmsAnalyzeResult, ecg_start_timestamp, aac_start_timestamp, ecg_app_version,app_version,user_info,ecg_result_id,ecg_result_name,symptoms, source, expertState, reportId, serviceApplyId, personState, display, device_version, sync_status, modified_time_stamp from DBECGRecord where ssoid = ? and (client_data_id = ? or ecg_id = ?) and display != 2 order by start_time_stamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            DBECGRecord dBECGRecord = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBECGRecord dBECGRecord2 = new DBECGRecord();
                dBECGRecord2.setId(sQLiteStatementPrepare.getLong(0));
                dBECGRecord2.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBECGRecord2.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBECGRecord2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBECGRecord2.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBECGRecord2.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBECGRecord2.setEcgId(sQLiteStatementPrepare.isNull(6) ? null : sQLiteStatementPrepare.getText(6));
                dBECGRecord2.setHand((int) sQLiteStatementPrepare.getLong(7));
                dBECGRecord2.setData(sQLiteStatementPrepare.isNull(8) ? null : sQLiteStatementPrepare.getText(8));
                dBECGRecord2.setVersion((int) sQLiteStatementPrepare.getLong(9));
                dBECGRecord2.setAvgHeartRate((int) sQLiteStatementPrepare.getLong(10));
                dBECGRecord2.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(11));
                dBECGRecord2.setExpertInterpretation(sQLiteStatementPrepare.isNull(12) ? null : sQLiteStatementPrepare.getText(12));
                dBECGRecord2.setAlgorithmsAnalyzeResult(sQLiteStatementPrepare.isNull(13) ? null : sQLiteStatementPrepare.getText(13));
                dBECGRecord2.setEcgStartTimestamp(sQLiteStatementPrepare.getLong(14));
                dBECGRecord2.setAacStartTimestamp(sQLiteStatementPrepare.getLong(15));
                dBECGRecord2.setEcgAppVersion(sQLiteStatementPrepare.isNull(16) ? null : sQLiteStatementPrepare.getText(16));
                dBECGRecord2.setAppVersion(sQLiteStatementPrepare.isNull(17) ? null : sQLiteStatementPrepare.getText(17));
                dBECGRecord2.setUserInfo(sQLiteStatementPrepare.isNull(18) ? null : sQLiteStatementPrepare.getText(18));
                dBECGRecord2.setEcgResultId(sQLiteStatementPrepare.isNull(19) ? null : sQLiteStatementPrepare.getText(19));
                dBECGRecord2.setEcgResultName(sQLiteStatementPrepare.isNull(20) ? null : sQLiteStatementPrepare.getText(20));
                dBECGRecord2.setSymptoms(sQLiteStatementPrepare.isNull(21) ? null : sQLiteStatementPrepare.getText(21));
                dBECGRecord2.setSource(sQLiteStatementPrepare.isNull(22) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(22)));
                dBECGRecord2.setExpertState((int) sQLiteStatementPrepare.getLong(23));
                dBECGRecord2.setReportId(sQLiteStatementPrepare.isNull(24) ? null : sQLiteStatementPrepare.getText(24));
                dBECGRecord2.setServiceApplyId(sQLiteStatementPrepare.isNull(25) ? null : sQLiteStatementPrepare.getText(25));
                if (!sQLiteStatementPrepare.isNull(26)) {
                    text = sQLiteStatementPrepare.getText(26);
                }
                dBECGRecord2.setPersonState(text);
                dBECGRecord2.setDisplay((int) sQLiteStatementPrepare.getLong(27));
                dBECGRecord2.setDeviceVersion((int) sQLiteStatementPrepare.getLong(28));
                dBECGRecord2.setSyncStatus((int) sQLiteStatementPrepare.getLong(29));
                dBECGRecord2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(30));
                dBECGRecord = dBECGRecord2;
            }
            sQLiteStatementPrepare.close();
            return dBECGRecord;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final /* synthetic */ Long D(DBECGRecord dBECGRecord, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBECGRecord));
    }

    public final /* synthetic */ Integer E(DBECGRecord dBECGRecord, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBECGRecord));
    }

    public final /* synthetic */ Integer F(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.yn6
    public int b(final List<DBECGRecord> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ao6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.F(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yn6
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.co6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.t(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.yn6
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.bo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.x(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yn6
    public DBECGRecord e(final String str, final String str2) {
        return (DBECGRecord) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.y(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ko6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.a(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.yn6
    public List<DBECGRecord> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ho6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.u(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public List<DBECGRecord> l(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.go6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.f(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public List<DBECGRecord> m(final long j, final long j2, final int i, final int i2, final String str, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.w(str, i3, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public DBECGRecord n(final String str, final String str2) {
        return (DBECGRecord) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.B(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public DBECGRecord o(final String str, final String str2, final long j, final long j2) {
        return (DBECGRecord) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.io6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.j(str, str2, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public int p(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.zn6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.A(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yn6
    public int q(final DBECGRecord dBECGRecord) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.eo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(dBECGRecord, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yn6
    public DBECGRecord r(final String str, final long j, final long j2) {
        return (DBECGRecord) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.do6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return no6.i(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yn6
    public Long s(final DBECGRecord dBECGRecord) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fo6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.D(dBECGRecord, (SQLiteConnection) obj);
            }
        });
    }
}
