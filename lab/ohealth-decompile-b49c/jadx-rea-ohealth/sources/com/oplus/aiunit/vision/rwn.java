package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTumbleRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class rwn implements lwn {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBTumbleRecord> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBTumbleRecord> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBTumbleRecord> d = new c();

    public class a extends EntityInsertAdapter<DBTumbleRecord> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTumbleRecord dBTumbleRecord) {
            if (dBTumbleRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTumbleRecord.getSsoid());
            }
            if (dBTumbleRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBTumbleRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBTumbleRecord.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBTumbleRecord.getState());
            if (dBTumbleRecord.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBTumbleRecord.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(6, dBTumbleRecord.getDisplay());
            sQLiteStatement.mo4745bindLong(7, dBTumbleRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBTumbleRecord.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBTumbleRecord.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBTumbleRecord` (`ssoid`,`device_unique_id`,`data_created_timestamp`,`state`,`metadata`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBTumbleRecord> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTumbleRecord dBTumbleRecord) {
            if (dBTumbleRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTumbleRecord.getSsoid());
            }
            if (dBTumbleRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBTumbleRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBTumbleRecord.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBTumbleRecord` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBTumbleRecord> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTumbleRecord dBTumbleRecord) {
            if (dBTumbleRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTumbleRecord.getSsoid());
            }
            if (dBTumbleRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBTumbleRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBTumbleRecord.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBTumbleRecord.getState());
            if (dBTumbleRecord.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBTumbleRecord.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(6, dBTumbleRecord.getDisplay());
            sQLiteStatement.mo4745bindLong(7, dBTumbleRecord.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBTumbleRecord.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBTumbleRecord.getUpdated());
            if (dBTumbleRecord.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBTumbleRecord.getSsoid());
            }
            if (dBTumbleRecord.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBTumbleRecord.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(12, dBTumbleRecord.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBTumbleRecord` SET `ssoid` = ?,`device_unique_id` = ?,`data_created_timestamp` = ?,`state` = ?,`metadata` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public rwn(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTumbleRecord where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "state");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBTumbleRecord dBTumbleRecord = new DBTumbleRecord();
                String text = null;
                dBTumbleRecord.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBTumbleRecord.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBTumbleRecord.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBTumbleRecord.setState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                dBTumbleRecord.setMetadata(text);
                dBTumbleRecord.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTumbleRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTumbleRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTumbleRecord.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBTumbleRecord);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List h(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, device_unique_id, state, data_created_timestamp, display, modified_timestamp, sync_status, updated from DBTumbleRecord where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBTumbleRecord dBTumbleRecord = new DBTumbleRecord();
                String text = null;
                dBTumbleRecord.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                if (!sQLiteStatementPrepare.isNull(1)) {
                    text = sQLiteStatementPrepare.getText(1);
                }
                dBTumbleRecord.setDeviceUniqueId(text);
                dBTumbleRecord.setState((int) sQLiteStatementPrepare.getLong(2));
                dBTumbleRecord.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(3));
                dBTumbleRecord.setDisplay((int) sQLiteStatementPrepare.getLong(4));
                dBTumbleRecord.setModifiedTimestamp(sQLiteStatementPrepare.getLong(5));
                dBTumbleRecord.setSyncStatus((int) sQLiteStatementPrepare.getLong(6));
                dBTumbleRecord.setUpdated((int) sQLiteStatementPrepare.getLong(7));
                arrayList.add(dBTumbleRecord);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(data_created_timestamp) from DBTumbleRecord where ssoid = ? and sync_status = 1");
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
    public static List<Class<?>> k() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.lwn
    public List<Long> a(final List<DBTumbleRecord> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.own
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lwn
    public int b(final List<DBTumbleRecord> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mwn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.m(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.lwn
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qwn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return rwn.j(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.lwn
    public List<DBTumbleRecord> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pwn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return rwn.h(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lwn
    public List<DBTumbleRecord> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nwn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return rwn.g(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List l(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer m(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
