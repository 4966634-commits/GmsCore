package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class fu1 implements st1 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBBloodPressure> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBBloodPressure> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBBloodPressure> d = new c();

    public class a extends EntityInsertAdapter<DBBloodPressure> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodPressure dBBloodPressure) {
            if (dBBloodPressure.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodPressure.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBBloodPressure.getManufacturer());
            if (dBBloodPressure.getModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodPressure.getModel());
            }
            if (dBBloodPressure.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBBloodPressure.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBBloodPressure.getMeasureTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBBloodPressure.getBpType());
            sQLiteStatement.mo4745bindLong(7, dBBloodPressure.getSystolic());
            sQLiteStatement.mo4745bindLong(8, dBBloodPressure.getDiastolic());
            sQLiteStatement.mo4745bindLong(9, dBBloodPressure.getPulse());
            sQLiteStatement.mo4745bindLong(10, dBBloodPressure.getArrhythmiaFlg());
            sQLiteStatement.mo4745bindLong(11, dBBloodPressure.getBmFlg());
            sQLiteStatement.mo4745bindLong(12, dBBloodPressure.getCwsFlg());
            sQLiteStatement.mo4745bindLong(13, dBBloodPressure.getEvaluation());
            sQLiteStatement.mo4745bindLong(14, dBBloodPressure.getDisplay());
            sQLiteStatement.mo4745bindLong(15, dBBloodPressure.getSyncStatus());
            sQLiteStatement.mo4745bindLong(16, dBBloodPressure.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(17, dBBloodPressure.getUpdated());
            sQLiteStatement.mo4745bindLong(18, dBBloodPressure.getDeleted());
            sQLiteStatement.mo4745bindLong(19, dBBloodPressure.getCollectExceptionType());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBBloodPressure` (`ssoid`,`manufacturer`,`model`,`device_unique_id`,`measure_timestamp`,`bp_type`,`systolic`,`diastolic`,`pulse`,`arrhythmia_flg`,`bm_flg`,`cws_flg`,`evaluation`,`display`,`sync_status`,`modified_timestamp`,`updated`,`deleted`,`collect_exception_type`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBBloodPressure> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodPressure dBBloodPressure) {
            if (dBBloodPressure.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodPressure.getSsoid());
            }
            if (dBBloodPressure.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodPressure.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBBloodPressure.getMeasureTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBBloodPressure` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `measure_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBBloodPressure> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodPressure dBBloodPressure) {
            if (dBBloodPressure.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodPressure.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBBloodPressure.getManufacturer());
            if (dBBloodPressure.getModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodPressure.getModel());
            }
            if (dBBloodPressure.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBBloodPressure.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBBloodPressure.getMeasureTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBBloodPressure.getBpType());
            sQLiteStatement.mo4745bindLong(7, dBBloodPressure.getSystolic());
            sQLiteStatement.mo4745bindLong(8, dBBloodPressure.getDiastolic());
            sQLiteStatement.mo4745bindLong(9, dBBloodPressure.getPulse());
            sQLiteStatement.mo4745bindLong(10, dBBloodPressure.getArrhythmiaFlg());
            sQLiteStatement.mo4745bindLong(11, dBBloodPressure.getBmFlg());
            sQLiteStatement.mo4745bindLong(12, dBBloodPressure.getCwsFlg());
            sQLiteStatement.mo4745bindLong(13, dBBloodPressure.getEvaluation());
            sQLiteStatement.mo4745bindLong(14, dBBloodPressure.getDisplay());
            sQLiteStatement.mo4745bindLong(15, dBBloodPressure.getSyncStatus());
            sQLiteStatement.mo4745bindLong(16, dBBloodPressure.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(17, dBBloodPressure.getUpdated());
            sQLiteStatement.mo4745bindLong(18, dBBloodPressure.getDeleted());
            sQLiteStatement.mo4745bindLong(19, dBBloodPressure.getCollectExceptionType());
            if (dBBloodPressure.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBBloodPressure.getSsoid());
            }
            if (dBBloodPressure.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBBloodPressure.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(22, dBBloodPressure.getMeasureTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBBloodPressure` SET `ssoid` = ?,`manufacturer` = ?,`model` = ?,`device_unique_id` = ?,`measure_timestamp` = ?,`bp_type` = ?,`systolic` = ?,`diastolic` = ?,`pulse` = ?,`arrhythmia_flg` = ?,`bm_flg` = ?,`cws_flg` = ?,`evaluation` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ?,`deleted` = ?,`collect_exception_type` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `measure_timestamp` = ?";
        }
    }

    public fu1(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @NonNull
    public static List<Class<?>> A() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List g(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, manufacturer, model, device_unique_id, measure_timestamp, bp_type, systolic, diastolic, pulse, arrhythmia_flg, bm_flg, cws_flg, evaluation, display, sync_status, modified_timestamp, updated, deleted, collect_exception_type from DBBloodPressure where ssoid = ? and (sync_status = 0 or updated = 1) and measure_timestamp between ? and ? order by case when ? = 1 then measure_timestamp end desc, case when ? = 0 then measure_timestamp end asc limit ?");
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
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBBloodPressure dBBloodPressure = new DBBloodPressure();
                String text = null;
                dBBloodPressure.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBBloodPressure.setManufacturer((int) sQLiteStatementPrepare.getLong(1));
                dBBloodPressure.setModel(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                if (!sQLiteStatementPrepare.isNull(3)) {
                    text = sQLiteStatementPrepare.getText(3);
                }
                dBBloodPressure.setDeviceUniqueId(text);
                dBBloodPressure.setMeasureTimestamp(sQLiteStatementPrepare.getLong(4));
                dBBloodPressure.setBpType((int) sQLiteStatementPrepare.getLong(5));
                dBBloodPressure.setSystolic((int) sQLiteStatementPrepare.getLong(6));
                dBBloodPressure.setDiastolic((int) sQLiteStatementPrepare.getLong(7));
                dBBloodPressure.setPulse((int) sQLiteStatementPrepare.getLong(8));
                dBBloodPressure.setArrhythmiaFlg((int) sQLiteStatementPrepare.getLong(9));
                dBBloodPressure.setBmFlg((int) sQLiteStatementPrepare.getLong(10));
                dBBloodPressure.setCwsFlg((int) sQLiteStatementPrepare.getLong(11));
                dBBloodPressure.setEvaluation((int) sQLiteStatementPrepare.getLong(12));
                dBBloodPressure.setDisplay((int) sQLiteStatementPrepare.getLong(13));
                dBBloodPressure.setSyncStatus((int) sQLiteStatementPrepare.getLong(14));
                dBBloodPressure.setModifiedTimestamp(sQLiteStatementPrepare.getLong(15));
                dBBloodPressure.setUpdated((int) sQLiteStatementPrepare.getLong(16));
                dBBloodPressure.setDeleted((int) sQLiteStatementPrepare.getLong(17));
                dBBloodPressure.setCollectExceptionType((int) sQLiteStatementPrepare.getLong(18));
                arrayList.add(dBBloodPressure);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List t(String str, String str2, long j, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodPressure where ssoid = ? and device_unique_id = ? and measure_timestamp = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MANUFACTURER);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MEASURE_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BP_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.SYSTOLIC);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.DIASTOLIC);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.PULSE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.ARRHYTHMIA_FLG);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BM_FLG);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.CWS_FLG);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.EVALUATION);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.COLLECT_EXCEPTION_TYPE);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodPressure dBBloodPressure = new DBBloodPressure();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBBloodPressure.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBBloodPressure.setManufacturer((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBBloodPressure.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBBloodPressure.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBBloodPressure.setMeasureTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodPressure.setBpType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodPressure.setSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodPressure.setDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodPressure.setPulse((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodPressure.setArrhythmiaFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodPressure.setBmFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodPressure.setCwsFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodPressure.setEvaluation((int) sQLiteStatementPrepare.getLong(i2));
                int i4 = columnIndexOrThrow2;
                dBBloodPressure.setDisplay((int) sQLiteStatementPrepare.getLong(i3));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow3;
                int i7 = columnIndexOrThrow4;
                dBBloodPressure.setSyncStatus((int) sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow16;
                dBBloodPressure.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                dBBloodPressure.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                dBBloodPressure.setDeleted((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow19;
                dBBloodPressure.setCollectExceptionType((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBBloodPressure);
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow19 = i11;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long u(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBBloodPressure where ssoid = ?");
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

    public static /* synthetic */ List w(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodPressure where ssoid = ? and measure_timestamp >= ? and measure_timestamp <= ? and deleted != 1 order by case when ? = 1 then measure_timestamp end desc, case when ? = 0 then measure_timestamp end asc");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MANUFACTURER);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MEASURE_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BP_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.SYSTOLIC);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.DIASTOLIC);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.PULSE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.ARRHYTHMIA_FLG);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BM_FLG);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.CWS_FLG);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.EVALUATION);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.COLLECT_EXCEPTION_TYPE);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodPressure dBBloodPressure = new DBBloodPressure();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBBloodPressure.setSsoid(text);
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBBloodPressure.setManufacturer((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBBloodPressure.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBBloodPressure.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBBloodPressure.setMeasureTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodPressure.setBpType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodPressure.setSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodPressure.setDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodPressure.setPulse((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodPressure.setArrhythmiaFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodPressure.setBmFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodPressure.setCwsFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodPressure.setEvaluation((int) sQLiteStatementPrepare.getLong(i3));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBBloodPressure.setDisplay((int) sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                dBBloodPressure.setSyncStatus((int) sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow5;
                dBBloodPressure.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow17;
                dBBloodPressure.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i11;
                dBBloodPressure.setDeleted((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBBloodPressure.setCollectExceptionType((int) sQLiteStatementPrepare.getLong(i13));
                arrayList2.add(dBBloodPressure);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow19 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List x(String str, String str2, List list, int i, List list2, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                int i3 = 2;
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i3, str3);
                    }
                    i3++;
                }
            }
            int i4 = i + 2;
            if (list2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(i4);
            } else {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    Long l = (Long) it2.next();
                    if (l == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i4);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i4, l.longValue());
                    }
                    i4++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MANUFACTURER);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MEASURE_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BP_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.SYSTOLIC);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.DIASTOLIC);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.PULSE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.ARRHYTHMIA_FLG);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BM_FLG);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.CWS_FLG);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.EVALUATION);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.COLLECT_EXCEPTION_TYPE);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodPressure dBBloodPressure = new DBBloodPressure();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBBloodPressure.setSsoid(text);
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBBloodPressure.setManufacturer((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBBloodPressure.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBBloodPressure.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBBloodPressure.setMeasureTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodPressure.setBpType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodPressure.setSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodPressure.setDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodPressure.setPulse((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodPressure.setArrhythmiaFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodPressure.setBmFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodPressure.setCwsFlg((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodPressure.setEvaluation((int) sQLiteStatementPrepare.getLong(i5));
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                dBBloodPressure.setDisplay((int) sQLiteStatementPrepare.getLong(i6));
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow4;
                dBBloodPressure.setSyncStatus((int) sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow16;
                int i12 = columnIndexOrThrow5;
                dBBloodPressure.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i11));
                int i13 = columnIndexOrThrow17;
                dBBloodPressure.setUpdated((int) sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i13;
                dBBloodPressure.setDeleted((int) sQLiteStatementPrepare.getLong(i14));
                int i15 = columnIndexOrThrow19;
                dBBloodPressure.setCollectExceptionType((int) sQLiteStatementPrepare.getLong(i15));
                arrayList2.add(dBBloodPressure);
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow19 = i15;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i8;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow4 = i10;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow18 = i14;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final /* synthetic */ List B(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(y(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long C(DBBloodPressure dBBloodPressure, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBBloodPressure));
    }

    public final /* synthetic */ List D(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ DBBloodPressureStat E(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            return sQLiteStatementPrepare.step() ? z(sQLiteStatementPrepare) : null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List F(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(z(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer G(DBBloodPressure dBBloodPressure, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBBloodPressure));
    }

    public final /* synthetic */ Integer H(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<Long> a(final List<DBBloodPressure> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.wt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.D(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public int b(final List<DBBloodPressure> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.st1
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fu1.u(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<DBBloodPressure> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.au1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fu1.g(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<DBBloodPressure> f(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fu1.w(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<DBBloodPressure> i(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.B(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<DBBloodPressureStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.F(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<DBBloodPressure> k(final String str, final String str2, final long j) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.du1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fu1.t(str, str2, j, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public Long l(final DBBloodPressure dBBloodPressure) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ut1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.C(dBBloodPressure, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public List<DBBloodPressure> m(final String str, final List<String> list, final List<Long> list2) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBBloodPressure where ssoid = ");
        sb.append("?");
        sb.append(" and device_unique_id in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") and measure_timestamp in (");
        StringUtil.appendPlaceholders(sb, list2 == null ? 1 : list2.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fu1.x(string, str, list, size, list2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.st1
    public int n(final DBBloodPressure dBBloodPressure) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.eu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.G(dBBloodPressure, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.st1
    public DBBloodPressureStat o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (DBBloodPressureStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    public final DBBloodPressure y(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MANUFACTURER);
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "model");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MEASURE_TIMESTAMP);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.BP_TYPE);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.SYSTOLIC);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.DIASTOLIC);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.PULSE);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.ARRHYTHMIA_FLG);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.BM_FLG);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.CWS_FLG);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.EVALUATION);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "deleted");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.COLLECT_EXCEPTION_TYPE);
        DBBloodPressure dBBloodPressure = new DBBloodPressure();
        if (columnIndex != -1) {
            dBBloodPressure.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBBloodPressure.setManufacturer((int) sQLiteStatement.getLong(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBBloodPressure.setModel(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBBloodPressure.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBBloodPressure.setMeasureTimestamp(sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBBloodPressure.setBpType((int) sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBBloodPressure.setSystolic((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBBloodPressure.setDiastolic((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBBloodPressure.setPulse((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBBloodPressure.setArrhythmiaFlg((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBBloodPressure.setBmFlg((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBBloodPressure.setCwsFlg((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBBloodPressure.setEvaluation((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBBloodPressure.setDisplay((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBBloodPressure.setSyncStatus((int) sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBBloodPressure.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBBloodPressure.setUpdated((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBBloodPressure.setDeleted((int) sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBBloodPressure.setCollectExceptionType((int) sQLiteStatement.getLong(columnIndex19));
        }
        return dBBloodPressure;
    }

    public final DBBloodPressureStat z(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.BP_TYPE);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MAX_SYSTOLIC);
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MIN_SYSTOLIC);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.AVG_SYSTOLIC);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MAX_DIASTOLIC);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MIN_DIASTOLIC);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.AVG_DIASTOLIC);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.NORMAL_TIMES);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.HIGH_TIMES);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.LOW_TIMES);
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBBloodPressureStat dBBloodPressureStat = new DBBloodPressureStat();
        if (columnIndex != -1) {
            dBBloodPressureStat.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBBloodPressureStat.setDate((int) sQLiteStatement.getLong(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBBloodPressureStat.setBpType((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBBloodPressureStat.setMaxSystolic((int) sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBBloodPressureStat.setMinSystolic((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBBloodPressureStat.setAvgSystolic((int) sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBBloodPressureStat.setMaxDiastolic((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBBloodPressureStat.setMinDiastolic((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBBloodPressureStat.setAvgDiastolic((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBBloodPressureStat.setNormalTimes((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBBloodPressureStat.setHighNormalTimes((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBBloodPressureStat.setMildHypertensionTimes((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBBloodPressureStat.setModerateHypertensionTimes((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBBloodPressureStat.setSevereHypertensionTimes((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBBloodPressureStat.setHighTimes((int) sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBBloodPressureStat.setLowTimes((int) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBBloodPressureStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBBloodPressureStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBBloodPressureStat.setUpdated((int) sQLiteStatement.getLong(columnIndex19));
        }
        return dBBloodPressureStat;
    }
}
