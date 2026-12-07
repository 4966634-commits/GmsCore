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
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class a47 implements p37 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBExerciseIntensity> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBExerciseIntensity> c = new b();

    public class a extends EntityInsertAdapter<DBExerciseIntensity> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBExerciseIntensity dBExerciseIntensity) {
            if (dBExerciseIntensity.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBExerciseIntensity.getSsoid());
            }
            if (dBExerciseIntensity.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBExerciseIntensity.getDataClient());
            }
            if (dBExerciseIntensity.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBExerciseIntensity.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBExerciseIntensity.getStartTimestamp());
            if (dBExerciseIntensity.getSportMode() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBExerciseIntensity.getSportMode().intValue());
            }
            sQLiteStatement.mo4745bindLong(6, dBExerciseIntensity.getDuration());
            if (dBExerciseIntensity.getValue() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4744bindDouble(7, dBExerciseIntensity.getValue().doubleValue());
            }
            if (dBExerciseIntensity.getRawExerciseIntensity() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4745bindLong(8, dBExerciseIntensity.getRawExerciseIntensity().intValue());
            }
            if (dBExerciseIntensity.getAlgoExerciseLoad() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBExerciseIntensity.getAlgoExerciseLoad().intValue());
            }
            if (dBExerciseIntensity.getAlgoResult() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBExerciseIntensity.getAlgoResult().intValue());
            }
            if (dBExerciseIntensity.getFlashId() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4745bindLong(11, dBExerciseIntensity.getFlashId().intValue());
            }
            if (dBExerciseIntensity.getModifySource() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4745bindLong(12, dBExerciseIntensity.getModifySource().intValue());
            }
            sQLiteStatement.mo4745bindLong(13, dBExerciseIntensity.getUpdateTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBExerciseIntensity.getSyncToDevice());
            sQLiteStatement.mo4745bindLong(15, dBExerciseIntensity.getDisplay());
            sQLiteStatement.mo4745bindLong(16, dBExerciseIntensity.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBExerciseIntensity.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBExerciseIntensity` (`ssoid`,`data_client`,`client_model`,`start_timestamp`,`sport_mode`,`duration`,`value`,`raw_exercise_intensity`,`algo_exercise_load`,`algo_result`,`flash_id`,`modify_source`,`update_timestamp`,`sync_to_device`,`display`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBExerciseIntensity> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBExerciseIntensity dBExerciseIntensity) {
            if (dBExerciseIntensity.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBExerciseIntensity.getSsoid());
            }
            if (dBExerciseIntensity.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBExerciseIntensity.getDataClient());
            }
            if (dBExerciseIntensity.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBExerciseIntensity.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBExerciseIntensity.getStartTimestamp());
            if (dBExerciseIntensity.getSportMode() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBExerciseIntensity.getSportMode().intValue());
            }
            sQLiteStatement.mo4745bindLong(6, dBExerciseIntensity.getDuration());
            if (dBExerciseIntensity.getValue() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4744bindDouble(7, dBExerciseIntensity.getValue().doubleValue());
            }
            if (dBExerciseIntensity.getRawExerciseIntensity() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4745bindLong(8, dBExerciseIntensity.getRawExerciseIntensity().intValue());
            }
            if (dBExerciseIntensity.getAlgoExerciseLoad() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBExerciseIntensity.getAlgoExerciseLoad().intValue());
            }
            if (dBExerciseIntensity.getAlgoResult() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBExerciseIntensity.getAlgoResult().intValue());
            }
            if (dBExerciseIntensity.getFlashId() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4745bindLong(11, dBExerciseIntensity.getFlashId().intValue());
            }
            if (dBExerciseIntensity.getModifySource() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4745bindLong(12, dBExerciseIntensity.getModifySource().intValue());
            }
            sQLiteStatement.mo4745bindLong(13, dBExerciseIntensity.getUpdateTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBExerciseIntensity.getSyncToDevice());
            sQLiteStatement.mo4745bindLong(15, dBExerciseIntensity.getDisplay());
            sQLiteStatement.mo4745bindLong(16, dBExerciseIntensity.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBExerciseIntensity.getModifiedTimestamp());
            if (dBExerciseIntensity.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBExerciseIntensity.getSsoid());
            }
            if (dBExerciseIntensity.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBExerciseIntensity.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(20, dBExerciseIntensity.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBExerciseIntensity` SET `ssoid` = ?,`data_client` = ?,`client_model` = ?,`start_timestamp` = ?,`sport_mode` = ?,`duration` = ?,`value` = ?,`raw_exercise_intensity` = ?,`algo_exercise_load` = ?,`algo_result` = ?,`flash_id` = ?,`modify_source` = ?,`update_timestamp` = ?,`sync_to_device` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `start_timestamp` = ?";
        }
    }

    public a47(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBExerciseIntensity k(String str, long j, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseIntensity where ssoid = ? and start_timestamp = ? and data_client = ? order by start_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.RAW_EXERCISE_INTENSITY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_EXERCISE_LOAD);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_RESULT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.FLASH_ID);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.MODIFY_SOURCE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.SYNC_TO_DEVICE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBExerciseIntensity dBExerciseIntensity = null;
            if (sQLiteStatementPrepare.step()) {
                dBExerciseIntensity = new DBExerciseIntensity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7)), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16), sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
            }
            sQLiteStatementPrepare.close();
            return dBExerciseIntensity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, String str2, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        int i3;
        Integer numValueOf;
        int i4;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseIntensity where ssoid = ? and data_client = ? and display != 2 and start_timestamp between ? and ? order by case when ? = 1 then update_timestamp end desc, case when ? = 0 then update_timestamp end asc");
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
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.RAW_EXERCISE_INTENSITY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_EXERCISE_LOAD);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_RESULT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.FLASH_ID);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.MODIFY_SOURCE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.SYNC_TO_DEVICE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                long j4 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    i2 = columnIndexOrThrow;
                    i3 = columnIndexOrThrow2;
                    numValueOf = null;
                } else {
                    i2 = columnIndexOrThrow;
                    i3 = columnIndexOrThrow2;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                }
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                Double dValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    i4 = i5;
                    numValueOf2 = null;
                } else {
                    i4 = i5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                }
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow3;
                int i8 = columnIndexOrThrow4;
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow17;
                arrayList.add(new DBExerciseIntensity(text, text2, text3, j4, numValueOf, i4, dValueOf, numValueOf2, sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i9), sQLiteStatementPrepare.getLong(i10)));
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow = i2;
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow4 = i8;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List o(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, start_timestamp, sport_mode, duration, value, raw_exercise_intensity, algo_exercise_load, algo_result, flash_id, modify_source, update_timestamp, sync_to_device, display, sync_status, modified_timestamp from DBExerciseIntensity where ssoid = ? and sync_status = 0 and start_timestamp between ? and ? order by case when ? = 1 then update_timestamp end desc, case when ? = 0 then update_timestamp end asc limit ?");
        int i3 = 1;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            int i4 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            int i5 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            int i6 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBExerciseIntensity(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), sQLiteStatementPrepare.getLong(i4), sQLiteStatementPrepare.isNull(i5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i5)), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.isNull(6) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(6)), sQLiteStatementPrepare.isNull(7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(7)), sQLiteStatementPrepare.isNull(8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(8)), sQLiteStatementPrepare.isNull(9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(9)), sQLiteStatementPrepare.isNull(10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(10)), sQLiteStatementPrepare.isNull(11) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(11)), sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(13), (int) sQLiteStatementPrepare.getLong(14), (int) sQLiteStatementPrepare.getLong(15), sQLiteStatementPrepare.getLong(16)));
                i3 = 1;
                i4 = 3;
                i5 = 4;
                i6 = 5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer p(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("update DBExerciseIntensity set ssoid = ? where ssoid = ?");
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
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, String str2, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        int i4;
        Integer numValueOf;
        int i5;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseIntensity where ssoid = ? and data_client = ? and display != 2 and start_timestamp between ? and ? order by  case when ? = 1 then update_timestamp end desc, case when ? = 0 then update_timestamp end asc limit ?");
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
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.RAW_EXERCISE_INTENSITY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_EXERCISE_LOAD);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_RESULT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.FLASH_ID);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.MODIFY_SOURCE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.SYNC_TO_DEVICE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                long j4 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    i3 = columnIndexOrThrow;
                    i4 = columnIndexOrThrow2;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow;
                    i4 = columnIndexOrThrow2;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                }
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                Double dValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    i5 = i6;
                    numValueOf2 = null;
                } else {
                    i5 = i6;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                }
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow3;
                int i9 = columnIndexOrThrow4;
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow17;
                arrayList.add(new DBExerciseIntensity(text, text2, text3, j4, numValueOf, i5, dValueOf, numValueOf2, sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i10), sQLiteStatementPrepare.getLong(i11)));
                columnIndexOrThrow3 = i8;
                columnIndexOrThrow = i3;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow4 = i9;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBExerciseIntensity r(String str, long j, String str2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseIntensity where ssoid = ? and start_timestamp = ? and data_client = ? and display = ? order by start_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.RAW_EXERCISE_INTENSITY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_EXERCISE_LOAD);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_RESULT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.FLASH_ID);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.MODIFY_SOURCE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.SYNC_TO_DEVICE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBExerciseIntensity dBExerciseIntensity = null;
            if (sQLiteStatementPrepare.step()) {
                dBExerciseIntensity = new DBExerciseIntensity(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7)), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16), sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
            }
            sQLiteStatementPrepare.close();
            return dBExerciseIntensity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long s(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBExerciseIntensity where ssoid = ?");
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

    public static /* synthetic */ List t(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        int i4;
        Integer numValueOf;
        int i5;
        Integer numValueOf2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseIntensity where ssoid = ? and start_timestamp between ? and ? and display != 2 order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.RAW_EXERCISE_INTENSITY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_EXERCISE_LOAD);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.ALGO_RESULT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.FLASH_ID);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.MODIFY_SOURCE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseIntensity.SYNC_TO_DEVICE);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                long j4 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    i3 = columnIndexOrThrow2;
                    i4 = columnIndexOrThrow3;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow2;
                    i4 = columnIndexOrThrow3;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                }
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                Double dValueOf = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    i5 = i6;
                    numValueOf2 = null;
                } else {
                    i5 = i6;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                }
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                int i9 = columnIndexOrThrow5;
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow17;
                arrayList.add(new DBExerciseIntensity(text, text2, text3, j4, numValueOf, i5, dValueOf, numValueOf2, sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i10), sQLiteStatementPrepare.getLong(i11)));
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow5 = i9;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> u() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.p37
    public List<Long> a(final List<DBExerciseIntensity> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.q37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p37
    public int b(final List<DBExerciseIntensity> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.z37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.p37
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.v37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.s(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.p37
    public int d(final String str, final String str2) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.w37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.p(str2, str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.p37
    public List<DBExerciseIntensity> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.y37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.o(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p37
    public List<DBExerciseIntensity> f(final String str, final long j, final long j2, final int i, final int i2, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.t37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.q(str, str2, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p37
    public List<DBExerciseIntensity> g(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.t(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p37
    public List<DBExerciseIntensity> h(final String str, final long j, final long j2, final int i, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.r37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.m(str, str2, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p37
    public DBExerciseIntensity i(final String str, final long j, final String str2) {
        return (DBExerciseIntensity) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.s37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.k(str, j, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p37
    public DBExerciseIntensity l(final String str, final long j, final String str2, final int i) {
        return (DBExerciseIntensity) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.x37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a47.r(str, j, str2, i, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List v(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer w(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
