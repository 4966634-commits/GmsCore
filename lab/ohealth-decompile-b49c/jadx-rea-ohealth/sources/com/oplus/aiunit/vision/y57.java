package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseLoad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class y57 implements n57 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBExerciseLoad> b = new a();
    public final EntityInsertAdapter<DBExerciseLoad> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBExerciseLoad> d = new c();

    public class a extends EntityInsertAdapter<DBExerciseLoad> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBExerciseLoad dBExerciseLoad) {
            if (dBExerciseLoad.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBExerciseLoad.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBExerciseLoad.getDate());
            sQLiteStatement.mo4745bindLong(3, dBExerciseLoad.getTotalExerciseLoad());
            sQLiteStatement.mo4744bindDouble(4, dBExerciseLoad.getAcuteFatigueLoad());
            sQLiteStatement.mo4744bindDouble(5, dBExerciseLoad.getChronicTrainingLoad());
            sQLiteStatement.mo4744bindDouble(6, dBExerciseLoad.getReasonableRangeLow());
            sQLiteStatement.mo4744bindDouble(7, dBExerciseLoad.getReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(8, dBExerciseLoad.getSyncStatus());
            sQLiteStatement.mo4745bindLong(9, dBExerciseLoad.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBExerciseLoad` (`ssoid`,`date`,`total_exercise_load`,`acute_fatigue_load`,`chronic_training_load`,`reasonable_range_low`,`reasonable_range_high`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityInsertAdapter<DBExerciseLoad> {
        public b() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBExerciseLoad dBExerciseLoad) {
            if (dBExerciseLoad.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBExerciseLoad.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBExerciseLoad.getDate());
            sQLiteStatement.mo4745bindLong(3, dBExerciseLoad.getTotalExerciseLoad());
            sQLiteStatement.mo4744bindDouble(4, dBExerciseLoad.getAcuteFatigueLoad());
            sQLiteStatement.mo4744bindDouble(5, dBExerciseLoad.getChronicTrainingLoad());
            sQLiteStatement.mo4744bindDouble(6, dBExerciseLoad.getReasonableRangeLow());
            sQLiteStatement.mo4744bindDouble(7, dBExerciseLoad.getReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(8, dBExerciseLoad.getSyncStatus());
            sQLiteStatement.mo4745bindLong(9, dBExerciseLoad.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR IGNORE INTO `DBExerciseLoad` (`ssoid`,`date`,`total_exercise_load`,`acute_fatigue_load`,`chronic_training_load`,`reasonable_range_low`,`reasonable_range_high`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBExerciseLoad> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBExerciseLoad dBExerciseLoad) {
            if (dBExerciseLoad.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBExerciseLoad.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBExerciseLoad.getDate());
            sQLiteStatement.mo4745bindLong(3, dBExerciseLoad.getTotalExerciseLoad());
            sQLiteStatement.mo4744bindDouble(4, dBExerciseLoad.getAcuteFatigueLoad());
            sQLiteStatement.mo4744bindDouble(5, dBExerciseLoad.getChronicTrainingLoad());
            sQLiteStatement.mo4744bindDouble(6, dBExerciseLoad.getReasonableRangeLow());
            sQLiteStatement.mo4744bindDouble(7, dBExerciseLoad.getReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(8, dBExerciseLoad.getSyncStatus());
            sQLiteStatement.mo4745bindLong(9, dBExerciseLoad.getModifiedTimestamp());
            if (dBExerciseLoad.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBExerciseLoad.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(11, dBExerciseLoad.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBExerciseLoad` SET `ssoid` = ?,`date` = ?,`total_exercise_load` = ?,`acute_fatigue_load` = ?,`chronic_training_load` = ?,`reasonable_range_low` = ?,`reasonable_range_high` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public y57(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer k(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("update DBExerciseLoad set ssoid = ? where ssoid = ?");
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

    public static /* synthetic */ List o(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseLoad where ssoid = ? and date between ? and ? order by date desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.TOTAL_EXERCISE_LOAD);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.ACUTE_FATIGUE_LOAD);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.CHRONIC_TRAINING_LOAD);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBExerciseLoad(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getDouble(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long p(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBExerciseLoad where ssoid = ?");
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

    public static /* synthetic */ List r(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseLoad where ssoid = ? and date between ? and ? order by  case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.TOTAL_EXERCISE_LOAD);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.ACUTE_FATIGUE_LOAD);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.CHRONIC_TRAINING_LOAD);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBExerciseLoad(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getDouble(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBExerciseLoad s(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseLoad where ssoid = ? order by date desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.TOTAL_EXERCISE_LOAD);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.ACUTE_FATIGUE_LOAD);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.CHRONIC_TRAINING_LOAD);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBExerciseLoad dBExerciseLoad = null;
            if (sQLiteStatementPrepare.step()) {
                dBExerciseLoad = new DBExerciseLoad(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getDouble(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
            }
            sQLiteStatementPrepare.close();
            return dBExerciseLoad;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List t(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBExerciseLoad where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.TOTAL_EXERCISE_LOAD);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.ACUTE_FATIGUE_LOAD);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBExerciseLoad.CHRONIC_TRAINING_LOAD);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBExerciseLoad(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getDouble(columnIndexOrThrow4), sQLiteStatementPrepare.getDouble(columnIndexOrThrow5), sQLiteStatementPrepare.getDouble(columnIndexOrThrow6), sQLiteStatementPrepare.getDouble(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> v() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<Long> a(final List<DBExerciseLoad> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.r57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<DBExerciseLoad> b(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.p57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y57.o(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y57.p(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.n57
    public int d(final String str, final String str2) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y57.k(str2, str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<DBExerciseLoad> e(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.q57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y57.t(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public DBExerciseLoad f(final String str) {
        return (DBExerciseLoad) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.o57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y57.s(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<DBExerciseLoad> g(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y57.r(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<DBExerciseLoad> h(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.v57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.z(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<Long> i(final List<DBExerciseLoad> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.t57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.n57
    public List<DBExerciseLoad> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.s57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    public final DBExerciseLoad u(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBExerciseLoad.TOTAL_EXERCISE_LOAD);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBExerciseLoad.ACUTE_FATIGUE_LOAD);
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBExerciseLoad.CHRONIC_TRAINING_LOAD);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "reasonable_range_low");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "reasonable_range_high");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        if (columnIndex != -1 && !sQLiteStatement.isNull(columnIndex)) {
            text = sQLiteStatement.getText(columnIndex);
        }
        String str = text;
        int i = columnIndex2 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex2);
        int i2 = columnIndex3 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex3);
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        double d2 = columnIndex4 == -1 ? 0.0d : sQLiteStatement.getDouble(columnIndex4);
        double d3 = columnIndex5 == -1 ? 0.0d : sQLiteStatement.getDouble(columnIndex5);
        double d4 = columnIndex6 == -1 ? 0.0d : sQLiteStatement.getDouble(columnIndex6);
        if (columnIndex7 != -1) {
            d = sQLiteStatement.getDouble(columnIndex7);
        }
        return new DBExerciseLoad(str, i, i2, d2, d3, d4, d, columnIndex8 != -1 ? (int) sQLiteStatement.getLong(columnIndex8) : 0, columnIndex9 == -1 ? 0L : sQLiteStatement.getLong(columnIndex9));
    }

    public final /* synthetic */ List w(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(u(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List x(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List y(List list, SQLiteConnection sQLiteConnection) {
        return this.c.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List z(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(u(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }
}
