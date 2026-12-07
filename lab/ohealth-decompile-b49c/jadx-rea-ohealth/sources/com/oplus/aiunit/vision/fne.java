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
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class fne implements wme {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBPhysiqueMeasureDetail> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureDetail> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureDetail> d = new c();

    public class a extends EntityInsertAdapter<DBPhysiqueMeasureDetail> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail) {
            if (dBPhysiqueMeasureDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysiqueMeasureDetail.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysiqueMeasureDetail.getGender());
            sQLiteStatement.mo4745bindLong(3, dBPhysiqueMeasureDetail.getAgeRange());
            if (dBPhysiqueMeasureDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysiqueMeasureDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBPhysiqueMeasureDetail.getTrainTime());
            sQLiteStatement.mo4745bindLong(6, dBPhysiqueMeasureDetail.getTrainId());
            if (dBPhysiqueMeasureDetail.getEvaluationName() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBPhysiqueMeasureDetail.getEvaluationName());
            }
            sQLiteStatement.mo4745bindLong(8, dBPhysiqueMeasureDetail.getTrainParentId());
            sQLiteStatement.mo4745bindLong(9, dBPhysiqueMeasureDetail.getTrainResult());
            sQLiteStatement.mo4745bindLong(10, dBPhysiqueMeasureDetail.getTrainEvaluation());
            sQLiteStatement.mo4744bindDouble(11, dBPhysiqueMeasureDetail.getTrainRank());
            sQLiteStatement.mo4745bindLong(12, dBPhysiqueMeasureDetail.getTrainScore());
            sQLiteStatement.mo4745bindLong(13, dBPhysiqueMeasureDetail.getLastScore());
            if (dBPhysiqueMeasureDetail.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBPhysiqueMeasureDetail.getExtension());
            }
            sQLiteStatement.mo4745bindLong(15, dBPhysiqueMeasureDetail.getUpdateTime());
            sQLiteStatement.mo4745bindLong(16, dBPhysiqueMeasureDetail.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBPhysiqueMeasureDetail.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBPhysiqueMeasureDetail` (`ssoid`,`gender`,`age_range`,`device_unique_id`,`train_time`,`train_id`,`evaluation_name`,`train_parent_id`,`train_result`,`train_evaluation`,`train_rank`,`train_score`,`last_score`,`extension`,`update_timestamp`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureDetail> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail) {
            if (dBPhysiqueMeasureDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysiqueMeasureDetail.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysiqueMeasureDetail.getTrainParentId());
            sQLiteStatement.mo4745bindLong(3, dBPhysiqueMeasureDetail.getTrainTime());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBPhysiqueMeasureDetail` WHERE `ssoid` = ? AND `train_parent_id` = ? AND `train_time` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureDetail> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail) {
            if (dBPhysiqueMeasureDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysiqueMeasureDetail.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysiqueMeasureDetail.getGender());
            sQLiteStatement.mo4745bindLong(3, dBPhysiqueMeasureDetail.getAgeRange());
            if (dBPhysiqueMeasureDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysiqueMeasureDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBPhysiqueMeasureDetail.getTrainTime());
            sQLiteStatement.mo4745bindLong(6, dBPhysiqueMeasureDetail.getTrainId());
            if (dBPhysiqueMeasureDetail.getEvaluationName() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBPhysiqueMeasureDetail.getEvaluationName());
            }
            sQLiteStatement.mo4745bindLong(8, dBPhysiqueMeasureDetail.getTrainParentId());
            sQLiteStatement.mo4745bindLong(9, dBPhysiqueMeasureDetail.getTrainResult());
            sQLiteStatement.mo4745bindLong(10, dBPhysiqueMeasureDetail.getTrainEvaluation());
            sQLiteStatement.mo4744bindDouble(11, dBPhysiqueMeasureDetail.getTrainRank());
            sQLiteStatement.mo4745bindLong(12, dBPhysiqueMeasureDetail.getTrainScore());
            sQLiteStatement.mo4745bindLong(13, dBPhysiqueMeasureDetail.getLastScore());
            if (dBPhysiqueMeasureDetail.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBPhysiqueMeasureDetail.getExtension());
            }
            sQLiteStatement.mo4745bindLong(15, dBPhysiqueMeasureDetail.getUpdateTime());
            sQLiteStatement.mo4745bindLong(16, dBPhysiqueMeasureDetail.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBPhysiqueMeasureDetail.getModifiedTimestamp());
            if (dBPhysiqueMeasureDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBPhysiqueMeasureDetail.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(19, dBPhysiqueMeasureDetail.getTrainParentId());
            sQLiteStatement.mo4745bindLong(20, dBPhysiqueMeasureDetail.getTrainTime());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBPhysiqueMeasureDetail` SET `ssoid` = ?,`gender` = ?,`age_range` = ?,`device_unique_id` = ?,`train_time` = ?,`train_id` = ?,`evaluation_name` = ?,`train_parent_id` = ?,`train_result` = ?,`train_evaluation` = ?,`train_rank` = ?,`train_score` = ?,`last_score` = ?,`extension` = ?,`update_timestamp` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `train_parent_id` = ? AND `train_time` = ?";
        }
    }

    public fne(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureDetail where ssoid = ? and sync_status = 0 order by train_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail = new DBPhysiqueMeasureDetail();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureDetail.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureDetail.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureDetail.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysiqueMeasureDetail.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureDetail.setTrainId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureDetail.setEvaluationName(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBPhysiqueMeasureDetail.setTrainParentId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureDetail.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureDetail.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureDetail.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                dBPhysiqueMeasureDetail.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysiqueMeasureDetail.setLastScore((int) sQLiteStatementPrepare.getLong(i2));
                dBPhysiqueMeasureDetail.setExtension(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBPhysiqueMeasureDetail.setUpdateTime(sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow16;
                int i8 = columnIndexOrThrow4;
                dBPhysiqueMeasureDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow17;
                int i10 = columnIndexOrThrow5;
                dBPhysiqueMeasureDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBPhysiqueMeasureDetail);
                arrayList = arrayList2;
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i4;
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

    public static /* synthetic */ List i(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureDetail where ssoid = ? and train_time >= ? and train_time <= ? order by train_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail = new DBPhysiqueMeasureDetail();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureDetail.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureDetail.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureDetail.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysiqueMeasureDetail.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureDetail.setTrainId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureDetail.setEvaluationName(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBPhysiqueMeasureDetail.setTrainParentId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureDetail.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureDetail.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureDetail.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                dBPhysiqueMeasureDetail.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i2;
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBPhysiqueMeasureDetail.setLastScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBPhysiqueMeasureDetail.setExtension(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBPhysiqueMeasureDetail.setUpdateTime(sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow5;
                dBPhysiqueMeasureDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(i8));
                int i10 = columnIndexOrThrow17;
                dBPhysiqueMeasureDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBPhysiqueMeasureDetail);
                arrayList = arrayList2;
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow = i;
                columnIndexOrThrow16 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List j(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureDetail where ssoid = ? and train_parent_id = ? order by train_time desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail = new DBPhysiqueMeasureDetail();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureDetail.setSsoid(text);
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBPhysiqueMeasureDetail.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureDetail.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysiqueMeasureDetail.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureDetail.setTrainId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureDetail.setEvaluationName(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBPhysiqueMeasureDetail.setTrainParentId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureDetail.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureDetail.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureDetail.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                dBPhysiqueMeasureDetail.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysiqueMeasureDetail.setLastScore((int) sQLiteStatementPrepare.getLong(i3));
                dBPhysiqueMeasureDetail.setExtension(sQLiteStatementPrepare.isNull(i4) ? null : sQLiteStatementPrepare.getText(i4));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBPhysiqueMeasureDetail.setUpdateTime(sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow4;
                dBPhysiqueMeasureDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(i8));
                int i10 = columnIndexOrThrow17;
                int i11 = columnIndexOrThrow5;
                dBPhysiqueMeasureDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBPhysiqueMeasureDetail);
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow17 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow4 = i9;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow15 = i5;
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

    public static /* synthetic */ Integer l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBPhysiqueMeasureDetail where ssoid = ?");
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

    public static /* synthetic */ List n(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureDetail where ssoid = ? order by train_time desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail = new DBPhysiqueMeasureDetail();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureDetail.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureDetail.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureDetail.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysiqueMeasureDetail.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureDetail.setTrainId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureDetail.setEvaluationName(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBPhysiqueMeasureDetail.setTrainParentId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureDetail.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureDetail.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureDetail.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                dBPhysiqueMeasureDetail.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysiqueMeasureDetail.setLastScore((int) sQLiteStatementPrepare.getLong(i2));
                dBPhysiqueMeasureDetail.setExtension(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBPhysiqueMeasureDetail.setUpdateTime(sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow16;
                int i8 = columnIndexOrThrow4;
                dBPhysiqueMeasureDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow17;
                int i10 = columnIndexOrThrow5;
                dBPhysiqueMeasureDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBPhysiqueMeasureDetail);
                arrayList = arrayList2;
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i4;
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

    public static /* synthetic */ List o(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureDetail where ssoid = ? and train_time in (select max(train_time) as train_time from DBPhysiqueMeasureDetail where ssoid =? group by train_parent_id order by train_time desc) group by train_parent_id, train_time order by train_time asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.EVALUATION_NAME);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureDetailTable.TRAIN_PARENT_ID);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail = new DBPhysiqueMeasureDetail();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureDetail.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureDetail.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureDetail.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBPhysiqueMeasureDetail.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureDetail.setTrainId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureDetail.setEvaluationName(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBPhysiqueMeasureDetail.setTrainParentId((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureDetail.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureDetail.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureDetail.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow11));
                dBPhysiqueMeasureDetail.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBPhysiqueMeasureDetail.setLastScore((int) sQLiteStatementPrepare.getLong(i2));
                dBPhysiqueMeasureDetail.setExtension(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBPhysiqueMeasureDetail.setUpdateTime(sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow16;
                int i8 = columnIndexOrThrow4;
                dBPhysiqueMeasureDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow17;
                int i10 = columnIndexOrThrow5;
                dBPhysiqueMeasureDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBPhysiqueMeasureDetail);
                arrayList = arrayList2;
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i4;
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

    @NonNull
    public static List<Class<?>> p() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.wme
    public List<Long> a(final List<DBPhysiqueMeasureDetail> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wme
    public int b(final List<DBPhysiqueMeasureDetail> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.zme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wme
    public List<DBPhysiqueMeasureDetail> c(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fne.o(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wme
    public List<DBPhysiqueMeasureDetail> d(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fne.j(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wme
    public int delete(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ene
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fne.l(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wme
    public List<DBPhysiqueMeasureDetail> e(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fne.n(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wme
    public List<DBPhysiqueMeasureDetail> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ane
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fne.i(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wme
    public List<DBPhysiqueMeasureDetail> h(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fne.g(str, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List q(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer r(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
