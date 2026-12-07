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
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class hjj implements ajj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreDbBuff> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreDbBuff> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSnoreDbBuff> d = new c();

    public class a extends EntityInsertAdapter<DBSnoreDbBuff> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreDbBuff dBSnoreDbBuff) {
            if (dBSnoreDbBuff.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreDbBuff.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreDbBuff.getDate());
            if (dBSnoreDbBuff.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreDbBuff.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(4, dBSnoreDbBuff.getUtcTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSnoreDbBuff.getMode());
            sQLiteStatement.mo4744bindDouble(6, dBSnoreDbBuff.getSecondDBValue());
            sQLiteStatement.mo4745bindLong(7, dBSnoreDbBuff.getSnoreDbStartUnix());
            sQLiteStatement.mo4744bindDouble(8, dBSnoreDbBuff.getSnoreMaxDb());
            sQLiteStatement.mo4744bindDouble(9, dBSnoreDbBuff.getSnoreMinDb());
            sQLiteStatement.mo4744bindDouble(10, dBSnoreDbBuff.getSnoreMeanDb());
            sQLiteStatement.mo4745bindLong(11, dBSnoreDbBuff.getSnoreNum());
            if (dBSnoreDbBuff.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSnoreDbBuff.getExtension());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreDbBuff` (`ssoid`,`date`,`timezone`,`utc_timestamp`,`mode`,`second_db_value`,`snore_db_start_time`,`snore_max_db`,`snore_min_db`,`snore_mean_db`,`snore_num`,`extension`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreDbBuff> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreDbBuff dBSnoreDbBuff) {
            if (dBSnoreDbBuff.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreDbBuff.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreDbBuff.getUtcTimestamp());
            sQLiteStatement.mo4745bindLong(3, dBSnoreDbBuff.getMode());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSnoreDbBuff` WHERE `ssoid` = ? AND `utc_timestamp` = ? AND `mode` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSnoreDbBuff> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreDbBuff dBSnoreDbBuff) {
            if (dBSnoreDbBuff.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreDbBuff.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreDbBuff.getDate());
            if (dBSnoreDbBuff.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreDbBuff.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(4, dBSnoreDbBuff.getUtcTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSnoreDbBuff.getMode());
            sQLiteStatement.mo4744bindDouble(6, dBSnoreDbBuff.getSecondDBValue());
            sQLiteStatement.mo4745bindLong(7, dBSnoreDbBuff.getSnoreDbStartUnix());
            sQLiteStatement.mo4744bindDouble(8, dBSnoreDbBuff.getSnoreMaxDb());
            sQLiteStatement.mo4744bindDouble(9, dBSnoreDbBuff.getSnoreMinDb());
            sQLiteStatement.mo4744bindDouble(10, dBSnoreDbBuff.getSnoreMeanDb());
            sQLiteStatement.mo4745bindLong(11, dBSnoreDbBuff.getSnoreNum());
            if (dBSnoreDbBuff.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSnoreDbBuff.getExtension());
            }
            if (dBSnoreDbBuff.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSnoreDbBuff.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(14, dBSnoreDbBuff.getUtcTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBSnoreDbBuff.getMode());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreDbBuff` SET `ssoid` = ?,`date` = ?,`timezone` = ?,`utc_timestamp` = ?,`mode` = ?,`second_db_value` = ?,`snore_db_start_time` = ?,`snore_max_db` = ?,`snore_min_db` = ?,`snore_mean_db` = ?,`snore_num` = ?,`extension` = ? WHERE `ssoid` = ? AND `utc_timestamp` = ? AND `mode` = ?";
        }
    }

    public hjj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List c(String str, int i, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbBuff where ssoid = ? and mode = ? and utc_timestamp between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "utc_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "second_db_value");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_start_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_max_db");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_min_db");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_mean_db");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreDbBuff dBSnoreDbBuff = new DBSnoreDbBuff();
                dBSnoreDbBuff.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                int i2 = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                dBSnoreDbBuff.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbBuff.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbBuff.setUtcTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSnoreDbBuff.setMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSnoreDbBuff.setSecondDBValue((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBSnoreDbBuff.setSnoreDbStartUnix((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbBuff.setSnoreMaxDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBSnoreDbBuff.setSnoreMinDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                dBSnoreDbBuff.setSnoreMeanDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                dBSnoreDbBuff.setSnoreNum((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                columnIndexOrThrow12 = i2;
                dBSnoreDbBuff.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                arrayList = arrayList2;
                arrayList.add(dBSnoreDbBuff);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List g(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbBuff where ssoid = ? and mode = ? and date between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "utc_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "second_db_value");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_start_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_max_db");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_min_db");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_mean_db");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreDbBuff dBSnoreDbBuff = new DBSnoreDbBuff();
                dBSnoreDbBuff.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                int i4 = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                dBSnoreDbBuff.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbBuff.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbBuff.setUtcTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSnoreDbBuff.setMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSnoreDbBuff.setSecondDBValue((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBSnoreDbBuff.setSnoreDbStartUnix((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbBuff.setSnoreMaxDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBSnoreDbBuff.setSnoreMinDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                dBSnoreDbBuff.setSnoreMeanDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                dBSnoreDbBuff.setSnoreNum((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                columnIndexOrThrow12 = i4;
                dBSnoreDbBuff.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                arrayList = arrayList2;
                arrayList.add(dBSnoreDbBuff);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List h(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbBuff where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "utc_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mode");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "second_db_value");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_start_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_max_db");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_min_db");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_mean_db");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreDbBuff dBSnoreDbBuff = new DBSnoreDbBuff();
                dBSnoreDbBuff.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                int i3 = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                dBSnoreDbBuff.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbBuff.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbBuff.setUtcTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSnoreDbBuff.setMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSnoreDbBuff.setSecondDBValue((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBSnoreDbBuff.setSnoreDbStartUnix((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbBuff.setSnoreMaxDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBSnoreDbBuff.setSnoreMinDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow9));
                dBSnoreDbBuff.setSnoreMeanDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow10));
                dBSnoreDbBuff.setSnoreNum((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                columnIndexOrThrow12 = i3;
                dBSnoreDbBuff.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                arrayList = arrayList2;
                arrayList.add(dBSnoreDbBuff);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer i(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSnoreDbBuff where ssoid = ?");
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
    public static List<Class<?>> l() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ajj
    public List<Long> a(final List<DBSnoreDbBuff> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.o(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ajj
    public List<DBSnoreDbBuff> b(final String str, final int i, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hjj.c(str, i, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ajj
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.gjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hjj.i(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ajj
    public List<DBSnoreDbBuff> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ejj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hjj.h(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ajj
    public int j(final List<DBSnoreDbBuff> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.djj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.m(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ Integer m(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.ajj
    public List<DBSnoreDbBuff> n(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hjj.g(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List o(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
