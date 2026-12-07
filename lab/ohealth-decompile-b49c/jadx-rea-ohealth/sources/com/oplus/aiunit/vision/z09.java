package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class z09 implements p09 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHearingHealth> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHearingHealth> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHearingHealth> d = new c();

    public class a extends EntityInsertAdapter<DBHearingHealth> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHearingHealth dBHearingHealth) {
            if (dBHearingHealth.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHearingHealth.getSsoid());
            }
            if (dBHearingHealth.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHearingHealth.getDeviceUniqueId());
            }
            if (dBHearingHealth.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHearingHealth.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(4, dBHearingHealth.getDataCreatedTimestamp());
            sQLiteStatement.mo4744bindDouble(5, dBHearingHealth.getDbValue());
            sQLiteStatement.mo4745bindLong(6, dBHearingHealth.getDuration());
            sQLiteStatement.mo4745bindLong(7, dBHearingHealth.getDisplay());
            sQLiteStatement.mo4745bindLong(8, dBHearingHealth.getSyncStatus());
            if (dBHearingHealth.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHearingHealth.getExtension());
            }
            sQLiteStatement.mo4745bindLong(10, dBHearingHealth.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBHearingHealth.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHearingHealthTable` (`ssoid`,`device_unique_id`,`device_name`,`data_created_timestamp`,`db_value`,`duration`,`display`,`sync_status`,`extension`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHearingHealth> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHearingHealth dBHearingHealth) {
            if (dBHearingHealth.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHearingHealth.getSsoid());
            }
            if (dBHearingHealth.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHearingHealth.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBHearingHealth.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHearingHealthTable` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHearingHealth> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHearingHealth dBHearingHealth) {
            if (dBHearingHealth.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHearingHealth.getSsoid());
            }
            if (dBHearingHealth.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHearingHealth.getDeviceUniqueId());
            }
            if (dBHearingHealth.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHearingHealth.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(4, dBHearingHealth.getDataCreatedTimestamp());
            sQLiteStatement.mo4744bindDouble(5, dBHearingHealth.getDbValue());
            sQLiteStatement.mo4745bindLong(6, dBHearingHealth.getDuration());
            sQLiteStatement.mo4745bindLong(7, dBHearingHealth.getDisplay());
            sQLiteStatement.mo4745bindLong(8, dBHearingHealth.getSyncStatus());
            if (dBHearingHealth.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHearingHealth.getExtension());
            }
            sQLiteStatement.mo4745bindLong(10, dBHearingHealth.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBHearingHealth.getUpdated());
            if (dBHearingHealth.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHearingHealth.getSsoid());
            }
            if (dBHearingHealth.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBHearingHealth.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(14, dBHearingHealth.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHearingHealthTable` SET `ssoid` = ?,`device_unique_id` = ?,`device_name` = ?,`data_created_timestamp` = ?,`db_value` = ?,`duration` = ?,`display` = ?,`sync_status` = ?,`extension` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public z09(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List i(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHearingHealthTable where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthTable.DB_VALUE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHearingHealth dBHearingHealth = new DBHearingHealth();
                String text = null;
                dBHearingHealth.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHearingHealth.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHearingHealth.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBHearingHealth.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHearingHealth.setDbValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow5));
                dBHearingHealth.setDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHearingHealth.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHearingHealth.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dBHearingHealth.setExtension(text);
                dBHearingHealth.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHearingHealth.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBHearingHealth);
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, device_unique_id, device_name, db_value, duration, data_created_timestamp, display, modified_timestamp, sync_status, updated from DBHearingHealthTable where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBHearingHealth dBHearingHealth = new DBHearingHealth();
                String text = null;
                dBHearingHealth.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBHearingHealth.setDeviceUniqueId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                if (!sQLiteStatementPrepare.isNull(2)) {
                    text = sQLiteStatementPrepare.getText(2);
                }
                dBHearingHealth.setDeviceName(text);
                dBHearingHealth.setDbValue(sQLiteStatementPrepare.getDouble(3));
                dBHearingHealth.setDuration(sQLiteStatementPrepare.getLong(4));
                dBHearingHealth.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(5));
                dBHearingHealth.setDisplay((int) sQLiteStatementPrepare.getLong(6));
                dBHearingHealth.setModifiedTimestamp(sQLiteStatementPrepare.getLong(7));
                dBHearingHealth.setSyncStatus((int) sQLiteStatementPrepare.getLong(8));
                dBHearingHealth.setUpdated((int) sQLiteStatementPrepare.getLong(9));
                arrayList.add(dBHearingHealth);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long o(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHearingHealthTable where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List r(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(data_created_timestamp) from DBHearingHealthTable where ssoid = ? and display = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(0)));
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

    @Override // com.oplus.aiunit.vision.p09
    public List<Long> a(final List<DBHearingHealth> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.v09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p09
    public int b(final List<DBHearingHealth> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.z(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.p09
    public List<Long> c(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.r09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z09.r(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p09
    public List<DBHearingHealth> d(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.s09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p09
    public List<DBHearingHealth> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z09.k(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p09
    public DBHearingHealthStat f(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (DBHearingHealthStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.q09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p09
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.y09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z09.o(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.p09
    public List<DBHearingHealthStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.t09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.p09
    public List<DBHearingHealth> l(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u09
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z09.i(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final DBHearingHealth s(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_name");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_created_timestamp");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHearingHealthTable.DB_VALUE);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "duration");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBHearingHealth dBHearingHealth = new DBHearingHealth();
        if (columnIndex != -1) {
            dBHearingHealth.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBHearingHealth.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBHearingHealth.setDeviceName(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBHearingHealth.setDataCreatedTimestamp(sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBHearingHealth.setDbValue(sQLiteStatement.getDouble(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBHearingHealth.setDuration(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBHearingHealth.setDisplay((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBHearingHealth.setSyncStatus((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBHearingHealth.setExtension(sQLiteStatement.isNull(columnIndex9) ? null : sQLiteStatement.getText(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBHearingHealth.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBHearingHealth.setUpdated((int) sQLiteStatement.getLong(columnIndex11));
        }
        return dBHearingHealth;
    }

    public final DBHearingHealthStat t(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_value");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_value");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHearingHealthStatTable.EXPOSURE);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBHearingHealthStat dBHearingHealthStat = new DBHearingHealthStat();
        if (columnIndex != -1) {
            dBHearingHealthStat.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBHearingHealthStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBHearingHealthStat.setDate((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBHearingHealthStat.setTimezone(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBHearingHealthStat.setMaxValue(sQLiteStatement.getDouble(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBHearingHealthStat.setMinValue(sQLiteStatement.getDouble(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBHearingHealthStat.setAverageValue(sQLiteStatement.getDouble(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBHearingHealthStat.setExposure(sQLiteStatement.getDouble(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBHearingHealthStat.setTotalDuration(sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBHearingHealthStat.setExtension(sQLiteStatement.isNull(columnIndex10) ? null : sQLiteStatement.getText(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBHearingHealthStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBHearingHealthStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBHearingHealthStat.setUpdated((int) sQLiteStatement.getLong(columnIndex13));
        }
        return dBHearingHealthStat;
    }

    public final /* synthetic */ List v(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List w(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(s(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ DBHearingHealthStat x(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            return sQLiteStatementPrepare.step() ? t(sQLiteStatementPrepare) : null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List y(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(t(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer z(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
