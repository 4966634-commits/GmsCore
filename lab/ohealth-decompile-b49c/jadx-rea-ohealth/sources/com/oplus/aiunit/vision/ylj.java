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
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ylj implements plj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreFeature> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreFeature> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSnoreFeature> d = new c();

    public class a extends EntityInsertAdapter<DBSnoreFeature> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreFeature dBSnoreFeature) {
            if (dBSnoreFeature.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreFeature.getSsoid());
            }
            if (dBSnoreFeature.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreFeature.getDeviceUniqueId());
            }
            if (dBSnoreFeature.getClientId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreFeature.getClientId());
            }
            if (dBSnoreFeature.getRecordStartTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBSnoreFeature.getRecordStartTimestamp().longValue());
            }
            if (dBSnoreFeature.getRecordEndTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBSnoreFeature.getRecordEndTimestamp().longValue());
            }
            sQLiteStatement.mo4745bindLong(6, dBSnoreFeature.getSnoreStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSnoreFeature.getSnoreEndTimestamp());
            if (dBSnoreFeature.getFeatures() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBSnoreFeature.getFeatures());
            }
            sQLiteStatement.mo4745bindLong(9, dBSnoreFeature.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBSnoreFeature.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBSnoreFeature.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBSnoreFeature.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreFeature` (`ssoid`,`device_unique_id`,`device_id`,`record_start_timestamp`,`record_end_timestamp`,`snore_start_timestamp`,`snore_end_timestamp`,`features`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreFeature> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreFeature dBSnoreFeature) {
            if (dBSnoreFeature.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreFeature.getSsoid());
            }
            if (dBSnoreFeature.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreFeature.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreFeature.getSnoreStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSnoreFeature` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `snore_start_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSnoreFeature> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreFeature dBSnoreFeature) {
            if (dBSnoreFeature.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreFeature.getSsoid());
            }
            if (dBSnoreFeature.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreFeature.getDeviceUniqueId());
            }
            if (dBSnoreFeature.getClientId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreFeature.getClientId());
            }
            if (dBSnoreFeature.getRecordStartTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBSnoreFeature.getRecordStartTimestamp().longValue());
            }
            if (dBSnoreFeature.getRecordEndTimestamp() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBSnoreFeature.getRecordEndTimestamp().longValue());
            }
            sQLiteStatement.mo4745bindLong(6, dBSnoreFeature.getSnoreStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSnoreFeature.getSnoreEndTimestamp());
            if (dBSnoreFeature.getFeatures() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBSnoreFeature.getFeatures());
            }
            sQLiteStatement.mo4745bindLong(9, dBSnoreFeature.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBSnoreFeature.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBSnoreFeature.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBSnoreFeature.getUpdated());
            if (dBSnoreFeature.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSnoreFeature.getSsoid());
            }
            if (dBSnoreFeature.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSnoreFeature.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(15, dBSnoreFeature.getSnoreStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreFeature` SET `ssoid` = ?,`device_unique_id` = ?,`device_id` = ?,`record_start_timestamp` = ?,`record_end_timestamp` = ?,`snore_start_timestamp` = ?,`snore_end_timestamp` = ?,`features` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `snore_start_timestamp` = ?";
        }
    }

    public ylj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List c(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreFeature where ssoid = ? and snore_start_timestamp between ? and ? and display = ? group by snore_start_timestamp order by snore_start_timestamp asc");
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
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "features");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreFeature dBSnoreFeature = new DBSnoreFeature();
                dBSnoreFeature.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreFeature.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreFeature.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreFeature.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreFeature.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBSnoreFeature.setSnoreStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSnoreFeature.setSnoreEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreFeature.setFeatures(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBSnoreFeature.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreFeature.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreFeature.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreFeature.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBSnoreFeature);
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

    public static /* synthetic */ List f(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreFeature where ssoid = ? and snore_start_timestamp between ? and ? order by snore_start_timestamp desc limit ?");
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
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "features");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreFeature dBSnoreFeature = new DBSnoreFeature();
                dBSnoreFeature.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreFeature.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreFeature.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreFeature.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreFeature.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBSnoreFeature.setSnoreStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSnoreFeature.setSnoreEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreFeature.setFeatures(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBSnoreFeature.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreFeature.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreFeature.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreFeature.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBSnoreFeature);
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

    public static /* synthetic */ Integer g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSnoreFeature where ssoid = ?");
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

    public static /* synthetic */ Long l(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSnoreFeature where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreFeature where ssoid = ? and snore_start_timestamp between ? and ? and display = ? order by snore_start_timestamp asc limit ?");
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
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "features");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSnoreFeature dBSnoreFeature = new DBSnoreFeature();
                dBSnoreFeature.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreFeature.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSnoreFeature.setClientId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreFeature.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow4)));
                dBSnoreFeature.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBSnoreFeature.setSnoreStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSnoreFeature.setSnoreEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreFeature.setFeatures(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBSnoreFeature.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreFeature.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreFeature.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreFeature.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBSnoreFeature);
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

    public static /* synthetic */ List o(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, device_unique_id, record_start_timestamp, record_end_timestamp, snore_start_timestamp, snore_end_timestamp, features, display, sync_status, updated, modified_timestamp from DBSnoreFeature where ssoid = ? and (sync_status = 0 or updated = 1) and snore_start_timestamp between ? and ? order by case when ? = 1 then snore_start_timestamp end desc, case when ? = 0 then snore_start_timestamp end asc limit ?");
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
                DBSnoreFeature dBSnoreFeature = new DBSnoreFeature();
                String text = null;
                dBSnoreFeature.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBSnoreFeature.setDeviceUniqueId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSnoreFeature.setRecordStartTimestamp(sQLiteStatementPrepare.isNull(2) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(2)));
                dBSnoreFeature.setRecordEndTimestamp(sQLiteStatementPrepare.isNull(3) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(3)));
                dBSnoreFeature.setSnoreStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSnoreFeature.setSnoreEndTimestamp(sQLiteStatementPrepare.getLong(5));
                if (!sQLiteStatementPrepare.isNull(6)) {
                    text = sQLiteStatementPrepare.getText(6);
                }
                dBSnoreFeature.setFeatures(text);
                dBSnoreFeature.setDisplay((int) sQLiteStatementPrepare.getLong(7));
                dBSnoreFeature.setSyncStatus((int) sQLiteStatementPrepare.getLong(8));
                dBSnoreFeature.setUpdated((int) sQLiteStatementPrepare.getLong(9));
                dBSnoreFeature.setModifiedTimestamp(sQLiteStatementPrepare.getLong(10));
                arrayList.add(dBSnoreFeature);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> q() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.plj
    public List<Long> a(final List<DBSnoreFeature> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.slj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.plj
    public int b(final List<DBSnoreFeature> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xlj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.s(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.plj
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ulj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ylj.g(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.plj
    public List<DBSnoreFeature> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vlj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ylj.o(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.plj
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wlj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ylj.l(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.plj
    public List<DBSnoreFeature> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tlj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ylj.f(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.plj
    public List<DBSnoreFeature> j(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qlj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ylj.c(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.plj
    public List<DBSnoreFeature> k(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rlj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ylj.m(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List r(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer s(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
