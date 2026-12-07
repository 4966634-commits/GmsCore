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
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class qne implements ine {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBPhysiqueMeasureAll> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureAll> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureAll> d = new c();

    public class a extends EntityInsertAdapter<DBPhysiqueMeasureAll> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysiqueMeasureAll dBPhysiqueMeasureAll) {
            if (dBPhysiqueMeasureAll.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysiqueMeasureAll.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysiqueMeasureAll.getGender());
            sQLiteStatement.mo4745bindLong(3, dBPhysiqueMeasureAll.getAgeRange());
            sQLiteStatement.mo4745bindLong(4, dBPhysiqueMeasureAll.getTrainTime());
            sQLiteStatement.mo4745bindLong(5, dBPhysiqueMeasureAll.getTrainResult());
            sQLiteStatement.mo4745bindLong(6, dBPhysiqueMeasureAll.getTrainEvaluation());
            sQLiteStatement.mo4744bindDouble(7, dBPhysiqueMeasureAll.getTrainRank());
            sQLiteStatement.mo4745bindLong(8, dBPhysiqueMeasureAll.getTrainScore());
            sQLiteStatement.mo4745bindLong(9, dBPhysiqueMeasureAll.getLastScore());
            sQLiteStatement.mo4745bindLong(10, dBPhysiqueMeasureAll.getCompleteCount());
            if (dBPhysiqueMeasureAll.getTrainConclusion() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBPhysiqueMeasureAll.getTrainConclusion());
            }
            if (dBPhysiqueMeasureAll.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBPhysiqueMeasureAll.getExtension());
            }
            sQLiteStatement.mo4745bindLong(13, dBPhysiqueMeasureAll.getUpdateTime());
            sQLiteStatement.mo4745bindLong(14, dBPhysiqueMeasureAll.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBPhysiqueMeasureAll.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBPhysiqueMeasureAll` (`ssoid`,`gender`,`age_range`,`train_time`,`train_result`,`train_evaluation`,`train_rank`,`train_score`,`last_score`,`complete_count`,`train_conclusion`,`extension`,`update_timestamp`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureAll> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysiqueMeasureAll dBPhysiqueMeasureAll) {
            if (dBPhysiqueMeasureAll.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysiqueMeasureAll.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysiqueMeasureAll.getTrainTime());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBPhysiqueMeasureAll` WHERE `ssoid` = ? AND `train_time` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBPhysiqueMeasureAll> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBPhysiqueMeasureAll dBPhysiqueMeasureAll) {
            if (dBPhysiqueMeasureAll.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysiqueMeasureAll.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysiqueMeasureAll.getGender());
            sQLiteStatement.mo4745bindLong(3, dBPhysiqueMeasureAll.getAgeRange());
            sQLiteStatement.mo4745bindLong(4, dBPhysiqueMeasureAll.getTrainTime());
            sQLiteStatement.mo4745bindLong(5, dBPhysiqueMeasureAll.getTrainResult());
            sQLiteStatement.mo4745bindLong(6, dBPhysiqueMeasureAll.getTrainEvaluation());
            sQLiteStatement.mo4744bindDouble(7, dBPhysiqueMeasureAll.getTrainRank());
            sQLiteStatement.mo4745bindLong(8, dBPhysiqueMeasureAll.getTrainScore());
            sQLiteStatement.mo4745bindLong(9, dBPhysiqueMeasureAll.getLastScore());
            sQLiteStatement.mo4745bindLong(10, dBPhysiqueMeasureAll.getCompleteCount());
            if (dBPhysiqueMeasureAll.getTrainConclusion() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBPhysiqueMeasureAll.getTrainConclusion());
            }
            if (dBPhysiqueMeasureAll.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBPhysiqueMeasureAll.getExtension());
            }
            sQLiteStatement.mo4745bindLong(13, dBPhysiqueMeasureAll.getUpdateTime());
            sQLiteStatement.mo4745bindLong(14, dBPhysiqueMeasureAll.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBPhysiqueMeasureAll.getModifiedTimestamp());
            if (dBPhysiqueMeasureAll.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBPhysiqueMeasureAll.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(17, dBPhysiqueMeasureAll.getTrainTime());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBPhysiqueMeasureAll` SET `ssoid` = ?,`gender` = ?,`age_range` = ?,`train_time` = ?,`train_result` = ?,`train_evaluation` = ?,`train_rank` = ?,`train_score` = ?,`last_score` = ?,`complete_count` = ?,`train_conclusion` = ?,`extension` = ?,`update_timestamp` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `train_time` = ?";
        }
    }

    public qne(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureAll where ssoid = ? and train_time >= ? and train_time <= ? order by train_time desc");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.COMPLETE_COUNT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.TRAIN_CONCLUSION);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureAll dBPhysiqueMeasureAll = new DBPhysiqueMeasureAll();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureAll.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureAll.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureAll.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureAll.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBPhysiqueMeasureAll.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureAll.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureAll.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysiqueMeasureAll.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureAll.setLastScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureAll.setCompleteCount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureAll.setTrainConclusion(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBPhysiqueMeasureAll.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBPhysiqueMeasureAll.setUpdateTime(sQLiteStatementPrepare.getLong(i2));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBPhysiqueMeasureAll.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBPhysiqueMeasureAll.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(dBPhysiqueMeasureAll);
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow15 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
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

    public static /* synthetic */ List i(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureAll where ssoid = ? and sync_status = 0 order by train_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.COMPLETE_COUNT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.TRAIN_CONCLUSION);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureAll dBPhysiqueMeasureAll = new DBPhysiqueMeasureAll();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureAll.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureAll.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureAll.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureAll.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBPhysiqueMeasureAll.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureAll.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureAll.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysiqueMeasureAll.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureAll.setLastScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureAll.setCompleteCount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureAll.setTrainConclusion(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBPhysiqueMeasureAll.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBPhysiqueMeasureAll.setUpdateTime(sQLiteStatementPrepare.getLong(i2));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBPhysiqueMeasureAll.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBPhysiqueMeasureAll.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(dBPhysiqueMeasureAll);
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow15 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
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

    public static /* synthetic */ DBPhysiqueMeasureAll j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureAll where ssoid = ? order by train_time desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.COMPLETE_COUNT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.TRAIN_CONCLUSION);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBPhysiqueMeasureAll dBPhysiqueMeasureAll = null;
            if (sQLiteStatementPrepare.step()) {
                DBPhysiqueMeasureAll dBPhysiqueMeasureAll2 = new DBPhysiqueMeasureAll();
                dBPhysiqueMeasureAll2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBPhysiqueMeasureAll2.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureAll2.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureAll2.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBPhysiqueMeasureAll2.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureAll2.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureAll2.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysiqueMeasureAll2.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureAll2.setLastScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureAll2.setCompleteCount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureAll2.setTrainConclusion(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBPhysiqueMeasureAll2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBPhysiqueMeasureAll2.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBPhysiqueMeasureAll2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBPhysiqueMeasureAll2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBPhysiqueMeasureAll = dBPhysiqueMeasureAll2;
            }
            sQLiteStatementPrepare.close();
            return dBPhysiqueMeasureAll;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysiqueMeasureAll where ssoid = ? order by train_time desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "gender");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age_range");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_result");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_evaluation");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_rank");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_score");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_score");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.COMPLETE_COUNT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBPhysiqueMeasureAllTable.TRAIN_CONCLUSION);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBPhysiqueMeasureAll dBPhysiqueMeasureAll = new DBPhysiqueMeasureAll();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBPhysiqueMeasureAll.setSsoid(text);
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBPhysiqueMeasureAll.setGender((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBPhysiqueMeasureAll.setAgeRange((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBPhysiqueMeasureAll.setTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBPhysiqueMeasureAll.setTrainResult((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBPhysiqueMeasureAll.setTrainEvaluation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBPhysiqueMeasureAll.setTrainRank(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBPhysiqueMeasureAll.setTrainScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBPhysiqueMeasureAll.setLastScore((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBPhysiqueMeasureAll.setCompleteCount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBPhysiqueMeasureAll.setTrainConclusion(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBPhysiqueMeasureAll.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBPhysiqueMeasureAll.setUpdateTime(sQLiteStatementPrepare.getLong(i2));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBPhysiqueMeasureAll.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBPhysiqueMeasureAll.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(dBPhysiqueMeasureAll);
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow15 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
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

    public static /* synthetic */ Integer l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBPhysiqueMeasureAll where ssoid = ?");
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

    @NonNull
    public static List<Class<?>> n() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ine
    public List<Long> a(final List<DBPhysiqueMeasureAll> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.kne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.o(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ine
    public int b(final List<DBPhysiqueMeasureAll> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ine
    public List<DBPhysiqueMeasureAll> c(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qne.k(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ine
    public DBPhysiqueMeasureAll d(final String str) {
        return (DBPhysiqueMeasureAll) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qne.j(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ine
    public int delete(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.pne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qne.l(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ine
    public List<DBPhysiqueMeasureAll> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jne
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qne.g(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ine
    public List<DBPhysiqueMeasureAll> h(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.one
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qne.i(str, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List o(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer p(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
