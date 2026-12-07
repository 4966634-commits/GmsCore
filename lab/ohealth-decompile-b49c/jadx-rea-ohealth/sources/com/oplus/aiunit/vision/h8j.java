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
import com.heytap.databaseengineservice.db.table.sleepdaystat.SleepPiece;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class h8j implements d8j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<SleepPiece> b = new a();
    public final EntityDeleteOrUpdateAdapter<SleepPiece> c = new b();
    public final EntityDeleteOrUpdateAdapter<SleepPiece> d = new c();

    public class a extends EntityInsertAdapter<SleepPiece> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull SleepPiece sleepPiece) {
            if (sleepPiece.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, sleepPiece.getSsoid());
            }
            if (sleepPiece.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, sleepPiece.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, sleepPiece.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, sleepPiece.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(5, sleepPiece.getSleepType());
            sQLiteStatement.mo4745bindLong(6, sleepPiece.getStageSleepEnd() ? 1L : 0L);
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepPiece` (`ssoid`,`device_unique_id`,`start_timestamp`,`end_timestamp`,`type`,`stage_sleep_end`) VALUES (?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<SleepPiece> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull SleepPiece sleepPiece) {
            if (sleepPiece.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, sleepPiece.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, sleepPiece.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(3, sleepPiece.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(4, sleepPiece.getSleepType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepPiece` WHERE `ssoid` = ? AND `start_timestamp` = ? AND `end_timestamp` = ? AND `type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<SleepPiece> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull SleepPiece sleepPiece) {
            if (sleepPiece.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, sleepPiece.getSsoid());
            }
            if (sleepPiece.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, sleepPiece.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, sleepPiece.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, sleepPiece.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(5, sleepPiece.getSleepType());
            sQLiteStatement.mo4745bindLong(6, sleepPiece.getStageSleepEnd() ? 1L : 0L);
            if (sleepPiece.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, sleepPiece.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(8, sleepPiece.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(9, sleepPiece.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(10, sleepPiece.getSleepType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepPiece` SET `ssoid` = ?,`device_unique_id` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`type` = ?,`stage_sleep_end` = ? WHERE `ssoid` = ? AND `start_timestamp` = ? AND `end_timestamp` = ? AND `type` = ?";
        }
    }

    public h8j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List c(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepPiece where ssoid = ? and start_timestamp between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.STAGE_SLEEP_END);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new SleepPiece(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer e(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepPiece where ssoid = ?");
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
    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.d8j
    public List<Long> a(final List<SleepPiece> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.f8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.g(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.d8j
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.g8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h8j.e(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ List g(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    @Override // com.oplus.aiunit.vision.d8j
    public List<SleepPiece> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h8j.c(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }
}
