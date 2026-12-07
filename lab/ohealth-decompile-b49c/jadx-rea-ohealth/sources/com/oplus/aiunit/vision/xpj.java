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
import com.heytap.databaseengineservice.db.table.snore.DBSnoreResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class xpj implements rpj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreResult> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreResult> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSnoreResult> d = new c();

    public class a extends EntityInsertAdapter<DBSnoreResult> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreResult dBSnoreResult) {
            if (dBSnoreResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreResult.getDate());
            if (dBSnoreResult.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreResult.getTimezone());
            }
            if (dBSnoreResult.getSnoreDbBuff() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSnoreResult.getSnoreDbBuff());
            }
            sQLiteStatement.mo4745bindLong(5, dBSnoreResult.getSnoreDbBuffLen());
            sQLiteStatement.mo4744bindDouble(6, dBSnoreResult.getSnoreMeanDb());
            sQLiteStatement.mo4744bindDouble(7, dBSnoreResult.getSnoreMaxDb());
            sQLiteStatement.mo4745bindLong(8, dBSnoreResult.getSnoreSumTimeMs());
            sQLiteStatement.mo4745bindLong(9, dBSnoreResult.getSnoreSumNum());
            if (dBSnoreResult.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSnoreResult.getExtension());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreResult` (`ssoid`,`date`,`timezone`,`snore_db_buff`,`snore_db_buff_len`,`snore_mean_db`,`snore_max_db`,`snore_sum_time`,`snore_sum_num`,`extension`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreResult> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreResult dBSnoreResult) {
            if (dBSnoreResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreResult.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSnoreResult` WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSnoreResult> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreResult dBSnoreResult) {
            if (dBSnoreResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreResult.getDate());
            if (dBSnoreResult.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreResult.getTimezone());
            }
            if (dBSnoreResult.getSnoreDbBuff() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSnoreResult.getSnoreDbBuff());
            }
            sQLiteStatement.mo4745bindLong(5, dBSnoreResult.getSnoreDbBuffLen());
            sQLiteStatement.mo4744bindDouble(6, dBSnoreResult.getSnoreMeanDb());
            sQLiteStatement.mo4744bindDouble(7, dBSnoreResult.getSnoreMaxDb());
            sQLiteStatement.mo4745bindLong(8, dBSnoreResult.getSnoreSumTimeMs());
            sQLiteStatement.mo4745bindLong(9, dBSnoreResult.getSnoreSumNum());
            if (dBSnoreResult.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSnoreResult.getExtension());
            }
            if (dBSnoreResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBSnoreResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(12, dBSnoreResult.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreResult` SET `ssoid` = ?,`date` = ?,`timezone` = ?,`snore_db_buff` = ?,`snore_db_buff_len` = ?,`snore_mean_db` = ?,`snore_max_db` = ?,`snore_sum_time` = ?,`snore_sum_num` = ?,`extension` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public xpj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBSnoreResult c(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreResult where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_buff");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_buff_len");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_mean_db");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_max_db");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_sum_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_sum_num");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            DBSnoreResult dBSnoreResult = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBSnoreResult dBSnoreResult2 = new DBSnoreResult();
                dBSnoreResult2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreResult2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreResult2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreResult2.setSnoreDbBuff(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreResult2.setSnoreDbBuffLen((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSnoreResult2.setSnoreMeanDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBSnoreResult2.setSnoreMaxDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBSnoreResult2.setSnoreSumTimeMs((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreResult2.setSnoreSumNum((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                dBSnoreResult2.setExtension(text);
                dBSnoreResult = dBSnoreResult2;
            }
            sQLiteStatementPrepare.close();
            return dBSnoreResult;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List i(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreResult where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_buff");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_db_buff_len");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_mean_db");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_max_db");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_sum_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_sum_num");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreResult dBSnoreResult = new DBSnoreResult();
                dBSnoreResult.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreResult.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreResult.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreResult.setSnoreDbBuff(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreResult.setSnoreDbBuffLen((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSnoreResult.setSnoreMeanDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBSnoreResult.setSnoreMaxDb((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBSnoreResult.setSnoreSumTimeMs((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreResult.setSnoreSumNum((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreResult.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                arrayList.add(dBSnoreResult);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSnoreResult where ssoid = ?");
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
    public static List<Class<?>> k() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.rpj
    public List<Long> a(final List<DBSnoreResult> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.upj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rpj
    public int b(final DBSnoreResult dBSnoreResult) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.m(dBSnoreResult, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.rpj
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.wpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xpj.j(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.rpj
    public List<DBSnoreResult> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.spj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xpj.i(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.rpj
    public DBSnoreResult f(final String str, final int i) {
        return (DBSnoreResult) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xpj.c(str, i, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List l(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer m(DBSnoreResult dBSnoreResult, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBSnoreResult));
    }
}
