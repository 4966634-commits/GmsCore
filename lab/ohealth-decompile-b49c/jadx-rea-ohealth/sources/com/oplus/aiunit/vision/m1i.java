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
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class m1i implements a1i {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSensorOsa> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSensorOsa> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSensorOsa> d = new c();

    public class a extends EntityInsertAdapter<DBSensorOsa> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSensorOsa dBSensorOsa) {
            if (dBSensorOsa.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSensorOsa.getSsoid());
            }
            if (dBSensorOsa.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSensorOsa.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSensorOsa.getDataTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSensorOsa.getType());
            sQLiteStatement.mo4745bindLong(5, dBSensorOsa.getValue());
            sQLiteStatement.mo4745bindLong(6, dBSensorOsa.getDisplay());
            sQLiteStatement.mo4745bindLong(7, dBSensorOsa.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBSensorOsa.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBSensorOsa.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSensorOsa` (`ssoid`,`device_unique_id`,`data_created_timestamp`,`type`,`value`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSensorOsa> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSensorOsa dBSensorOsa) {
            if (dBSensorOsa.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSensorOsa.getSsoid());
            }
            if (dBSensorOsa.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSensorOsa.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSensorOsa.getDataTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSensorOsa.getType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSensorOsa` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSensorOsa> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSensorOsa dBSensorOsa) {
            if (dBSensorOsa.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSensorOsa.getSsoid());
            }
            if (dBSensorOsa.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSensorOsa.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSensorOsa.getDataTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSensorOsa.getType());
            sQLiteStatement.mo4745bindLong(5, dBSensorOsa.getValue());
            sQLiteStatement.mo4745bindLong(6, dBSensorOsa.getDisplay());
            sQLiteStatement.mo4745bindLong(7, dBSensorOsa.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBSensorOsa.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBSensorOsa.getUpdated());
            if (dBSensorOsa.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSensorOsa.getSsoid());
            }
            if (dBSensorOsa.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBSensorOsa.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(12, dBSensorOsa.getDataTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBSensorOsa.getType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSensorOsa` SET `ssoid` = ?,`device_unique_id` = ?,`data_created_timestamp` = ?,`type` = ?,`value` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `type` = ?";
        }
    }

    public m1i(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List m(String str, String str2, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and device_unique_id = ? and data_created_timestamp between ? and ? and display = ? group by data_created_timestamp order by data_created_timestamp asc");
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
            sQLiteStatementPrepare.mo4745bindLong(5, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, String str2, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and device_unique_id = ? and data_created_timestamp between ? and ? and display = ? order by data_created_timestamp asc limit ?");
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
            sQLiteStatementPrepare.mo4745bindLong(5, i);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer o(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSensorOsa where ssoid = ?");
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

    public static /* synthetic */ List p(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc limit ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List r(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and data_created_timestamp between ? and ? and display = ? group by data_created_timestamp order by data_created_timestamp asc");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List s(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long t(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSensorOsa where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List u(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSensorOsa where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by data_created_timestamp asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            sQLiteStatementPrepare.mo4745bindLong(5, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                String text = null;
                dBSensorOsa.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                dBSensorOsa.setDeviceUniqueId(text);
                dBSensorOsa.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSensorOsa.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSensorOsa.setValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSensorOsa.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSensorOsa.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSensorOsa.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSensorOsa.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBSensorOsa);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> w() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<Long> a(final List<DBSensorOsa> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.f1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public int b(final List<DBSensorOsa> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.j1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> c(final String str, final String str2, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.n(str, str2, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.l1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.o(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.s(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.p(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> g(final String str, final String str2, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.m(str, str2, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.t(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.k1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.q(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> j(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.r(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a1i
    public List<DBSensorOsa> k(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.h1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m1i.u(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List x(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer y(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
