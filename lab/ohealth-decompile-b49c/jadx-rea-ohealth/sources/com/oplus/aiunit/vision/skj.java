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
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class skj implements ikj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreEnvNoise> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreEnvNoise> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSnoreEnvNoise> d = new c();

    public class a extends EntityInsertAdapter<DBSnoreEnvNoise> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreEnvNoise dBSnoreEnvNoise) {
            if (dBSnoreEnvNoise.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreEnvNoise.getSsoid());
            }
            if (dBSnoreEnvNoise.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreEnvNoise.getDeviceUniqueId());
            }
            if (dBSnoreEnvNoise.getClientId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreEnvNoise.getClientId());
            }
            if (dBSnoreEnvNoise.getRecordStartTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBSnoreEnvNoise.getRecordStartTimestamp().longValue());
            }
            if (dBSnoreEnvNoise.getRecordEndTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBSnoreEnvNoise.getRecordEndTimestamp().longValue());
            }
            sQLiteStatement.mo4745bindLong(6, dBSnoreEnvNoise.getDataTimestamp());
            if (dBSnoreEnvNoise.getValue() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4745bindLong(7, dBSnoreEnvNoise.getValue().intValue());
            }
            sQLiteStatement.mo4745bindLong(8, dBSnoreEnvNoise.getDisplay());
            sQLiteStatement.mo4745bindLong(9, dBSnoreEnvNoise.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBSnoreEnvNoise.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBSnoreEnvNoise.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreEnvNoise` (`ssoid`,`device_unique_id`,`device_id`,`record_start_timestamp`,`record_end_timestamp`,`data_created_timestamp`,`value`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreEnvNoise> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreEnvNoise dBSnoreEnvNoise) {
            if (dBSnoreEnvNoise.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreEnvNoise.getSsoid());
            }
            if (dBSnoreEnvNoise.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreEnvNoise.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreEnvNoise.getDataTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSnoreEnvNoise` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSnoreEnvNoise> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreEnvNoise dBSnoreEnvNoise) {
            if (dBSnoreEnvNoise.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreEnvNoise.getSsoid());
            }
            if (dBSnoreEnvNoise.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreEnvNoise.getDeviceUniqueId());
            }
            if (dBSnoreEnvNoise.getClientId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreEnvNoise.getClientId());
            }
            if (dBSnoreEnvNoise.getRecordStartTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBSnoreEnvNoise.getRecordStartTimestamp().longValue());
            }
            if (dBSnoreEnvNoise.getRecordEndTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBSnoreEnvNoise.getRecordEndTimestamp().longValue());
            }
            sQLiteStatement.mo4745bindLong(6, dBSnoreEnvNoise.getDataTimestamp());
            if (dBSnoreEnvNoise.getValue() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4745bindLong(7, dBSnoreEnvNoise.getValue().intValue());
            }
            sQLiteStatement.mo4745bindLong(8, dBSnoreEnvNoise.getDisplay());
            sQLiteStatement.mo4745bindLong(9, dBSnoreEnvNoise.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBSnoreEnvNoise.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBSnoreEnvNoise.getUpdated());
            if (dBSnoreEnvNoise.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSnoreEnvNoise.getSsoid());
            }
            if (dBSnoreEnvNoise.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSnoreEnvNoise.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(14, dBSnoreEnvNoise.getDataTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreEnvNoise` SET `ssoid` = ?,`device_unique_id` = ?,`device_id` = ?,`record_start_timestamp` = ?,`record_end_timestamp` = ?,`data_created_timestamp` = ?,`value` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public skj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer f(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSnoreEnvNoise where ssoid = ?");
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

    public static /* synthetic */ Integer l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSnoreEnvNoise where ssoid = ?");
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

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreEnvNoise where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by data_created_timestamp asc limit ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreEnvNoise dBSnoreEnvNoise = new DBSnoreEnvNoise();
                Integer numValueOf = null;
                dBSnoreEnvNoise.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreEnvNoise.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreEnvNoise.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreEnvNoise.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreEnvNoise.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSnoreEnvNoise.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                }
                dBSnoreEnvNoise.setValue(numValueOf);
                dBSnoreEnvNoise.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreEnvNoise.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreEnvNoise.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreEnvNoise.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBSnoreEnvNoise);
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

    public static /* synthetic */ List n(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreEnvNoise where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc limit ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreEnvNoise dBSnoreEnvNoise = new DBSnoreEnvNoise();
                Integer numValueOf = null;
                dBSnoreEnvNoise.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreEnvNoise.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreEnvNoise.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreEnvNoise.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreEnvNoise.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBSnoreEnvNoise.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                }
                dBSnoreEnvNoise.setValue(numValueOf);
                dBSnoreEnvNoise.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreEnvNoise.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreEnvNoise.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreEnvNoise.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBSnoreEnvNoise);
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List o(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreEnvNoise where ssoid = ? and data_created_timestamp between ? and ? and display = ? group by data_created_timestamp order by data_created_timestamp asc");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreEnvNoise dBSnoreEnvNoise = new DBSnoreEnvNoise();
                Integer numValueOf = null;
                dBSnoreEnvNoise.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreEnvNoise.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreEnvNoise.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreEnvNoise.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreEnvNoise.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBSnoreEnvNoise.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                }
                dBSnoreEnvNoise.setValue(numValueOf);
                dBSnoreEnvNoise.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreEnvNoise.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreEnvNoise.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreEnvNoise.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBSnoreEnvNoise);
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreEnvNoise where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreEnvNoise dBSnoreEnvNoise = new DBSnoreEnvNoise();
                Integer numValueOf = null;
                dBSnoreEnvNoise.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreEnvNoise.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreEnvNoise.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreEnvNoise.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreEnvNoise.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSnoreEnvNoise.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                }
                dBSnoreEnvNoise.setValue(numValueOf);
                dBSnoreEnvNoise.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreEnvNoise.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreEnvNoise.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreEnvNoise.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBSnoreEnvNoise);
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

    public static /* synthetic */ Long r(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSnoreEnvNoise where ssoid = ? and modified_timestamp between ? and ?");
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

    @NonNull
    public static List<Class<?>> s() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ikj
    public List<Long> a(final List<DBSnoreEnvNoise> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.t(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ikj
    public int b(final List<DBSnoreEnvNoise> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.okj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ikj
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.f(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ikj
    public List<DBSnoreEnvNoise> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.p(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ikj
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.kkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.l(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ikj
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.r(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ikj
    public List<DBSnoreEnvNoise> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.n(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ikj
    public List<DBSnoreEnvNoise> j(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.o(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ikj
    public List<DBSnoreEnvNoise> k(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lkj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return skj.m(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List t(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer u(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
