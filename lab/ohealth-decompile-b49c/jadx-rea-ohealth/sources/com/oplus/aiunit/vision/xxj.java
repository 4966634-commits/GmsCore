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
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class xxj implements mxj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSpo2Warning> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSpo2Warning> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSpo2Warning> d = new c();

    public class a extends EntityInsertAdapter<DBSpo2Warning> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSpo2Warning dBSpo2Warning) {
            if (dBSpo2Warning.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSpo2Warning.getSsoid());
            }
            if (dBSpo2Warning.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSpo2Warning.getDeviceUniqueId());
            }
            if (dBSpo2Warning.getLowestValue() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4745bindLong(3, dBSpo2Warning.getLowestValue().intValue());
            }
            if (dBSpo2Warning.getHighestValue() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBSpo2Warning.getHighestValue().intValue());
            }
            sQLiteStatement.mo4745bindLong(5, dBSpo2Warning.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSpo2Warning.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSpo2Warning.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBSpo2Warning.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBSpo2Warning.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSpo2Warning` (`ssoid`,`device_unique_id`,`lowest_value`,`highest_value`,`start_timestamp`,`end_timestamp`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSpo2Warning> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSpo2Warning dBSpo2Warning) {
            if (dBSpo2Warning.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSpo2Warning.getSsoid());
            }
            if (dBSpo2Warning.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSpo2Warning.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSpo2Warning.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSpo2Warning` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSpo2Warning> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSpo2Warning dBSpo2Warning) {
            if (dBSpo2Warning.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSpo2Warning.getSsoid());
            }
            if (dBSpo2Warning.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSpo2Warning.getDeviceUniqueId());
            }
            if (dBSpo2Warning.getLowestValue() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4745bindLong(3, dBSpo2Warning.getLowestValue().intValue());
            }
            if (dBSpo2Warning.getHighestValue() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBSpo2Warning.getHighestValue().intValue());
            }
            sQLiteStatement.mo4745bindLong(5, dBSpo2Warning.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSpo2Warning.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSpo2Warning.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBSpo2Warning.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBSpo2Warning.getUpdated());
            if (dBSpo2Warning.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSpo2Warning.getSsoid());
            }
            if (dBSpo2Warning.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBSpo2Warning.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(12, dBSpo2Warning.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSpo2Warning` SET `ssoid` = ?,`device_unique_id` = ?,`lowest_value` = ?,`highest_value` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_timestamp` = ?";
        }
    }

    public xxj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer k(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSpo2Warning where ssoid = ?");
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

    public static /* synthetic */ List m(String str, long j, long j2, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSpo2Warning where ssoid = ? and start_timestamp between ? and ? order by ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.LOWEST_VALUE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.HIGHEST_VALUE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSpo2Warning dBSpo2Warning = new DBSpo2Warning();
                Integer numValueOf = null;
                dBSpo2Warning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSpo2Warning.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSpo2Warning.setLowestValue(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                }
                dBSpo2Warning.setHighestValue(numValueOf);
                dBSpo2Warning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSpo2Warning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSpo2Warning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSpo2Warning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSpo2Warning.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSpo2Warning);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer n(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSpo2Warning where ssoid = ?");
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

    public static /* synthetic */ List o(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSpo2Warning where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.LOWEST_VALUE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.HIGHEST_VALUE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSpo2Warning dBSpo2Warning = new DBSpo2Warning();
                Integer numValueOf = null;
                dBSpo2Warning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSpo2Warning.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSpo2Warning.setLowestValue(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                }
                dBSpo2Warning.setHighestValue(numValueOf);
                dBSpo2Warning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSpo2Warning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSpo2Warning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSpo2Warning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSpo2Warning.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSpo2Warning);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSpo2Warning where ssoid = ? and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.LOWEST_VALUE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.HIGHEST_VALUE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSpo2Warning dBSpo2Warning = new DBSpo2Warning();
                Integer numValueOf = null;
                dBSpo2Warning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSpo2Warning.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSpo2Warning.setLowestValue(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                }
                dBSpo2Warning.setHighestValue(numValueOf);
                dBSpo2Warning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSpo2Warning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSpo2Warning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSpo2Warning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSpo2Warning.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSpo2Warning);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSpo2Warning where ssoid = ?");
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

    public static /* synthetic */ Long s(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select count(start_timestamp) from DBSpo2Warning where ssoid = ? and start_timestamp between ? and ?");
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

    public static /* synthetic */ List t(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSpo2Warning where ssoid = ? and (sync_status = 0 or updated = 1) and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.LOWEST_VALUE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.Spo2WarningTable.HIGHEST_VALUE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSpo2Warning dBSpo2Warning = new DBSpo2Warning();
                Integer numValueOf = null;
                dBSpo2Warning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSpo2Warning.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSpo2Warning.setLowestValue(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3)));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                }
                dBSpo2Warning.setHighestValue(numValueOf);
                dBSpo2Warning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSpo2Warning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSpo2Warning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSpo2Warning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSpo2Warning.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSpo2Warning);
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

    @Override // com.oplus.aiunit.vision.mxj
    public List<Long> a(final List<DBSpo2Warning> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.nxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.mxj
    public int b(final List<DBSpo2Warning> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.wxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.mxj
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.r(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.mxj
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.txj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.k(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.mxj
    public List<DBSpo2Warning> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.t(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.mxj
    public List<DBSpo2Warning> f(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.p(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.mxj
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.oxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.n(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.mxj
    public List<DBSpo2Warning> h(final String str, final long j, final long j2, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.m(str, j, j2, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.mxj
    public List<DBSpo2Warning> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.o(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.mxj
    public long j(final long j, final long j2, final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xxj.s(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    public final /* synthetic */ List v(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer w(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
