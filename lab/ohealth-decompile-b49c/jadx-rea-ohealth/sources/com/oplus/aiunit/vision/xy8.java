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
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class xy8 implements my8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHealthOriginData> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHealthOriginData> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHealthOriginData> d = new c();

    public class a extends EntityInsertAdapter<DBHealthOriginData> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHealthOriginData dBHealthOriginData) {
            sQLiteStatement.mo4745bindLong(1, dBHealthOriginData.getHealthOriginDataId());
            if (dBHealthOriginData.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthOriginData.getClientDataId());
            }
            if (dBHealthOriginData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthOriginData.getSsoid());
            }
            if (dBHealthOriginData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthOriginData.getDeviceUniqueId());
            }
            if (dBHealthOriginData.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthOriginData.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBHealthOriginData.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBHealthOriginData.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBHealthOriginData.getDataType());
            if (dBHealthOriginData.getData() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthOriginData.getData());
            }
            if (dBHealthOriginData.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthOriginData.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(11, dBHealthOriginData.getVersion());
            sQLiteStatement.mo4745bindLong(12, dBHealthOriginData.getSyncStatus());
            sQLiteStatement.mo4745bindLong(13, dBHealthOriginData.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBHealthOriginData.getDel());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthOriginData` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`device_category`,`start_time`,`end_time`,`data_type`,`data`,`metadata`,`version`,`sync_status`,`modified_timestamp`,`del`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHealthOriginData> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHealthOriginData dBHealthOriginData) {
            sQLiteStatement.mo4745bindLong(1, dBHealthOriginData.getHealthOriginDataId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthOriginData` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHealthOriginData> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHealthOriginData dBHealthOriginData) {
            sQLiteStatement.mo4745bindLong(1, dBHealthOriginData.getHealthOriginDataId());
            if (dBHealthOriginData.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthOriginData.getClientDataId());
            }
            if (dBHealthOriginData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthOriginData.getSsoid());
            }
            if (dBHealthOriginData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthOriginData.getDeviceUniqueId());
            }
            if (dBHealthOriginData.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthOriginData.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBHealthOriginData.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBHealthOriginData.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBHealthOriginData.getDataType());
            if (dBHealthOriginData.getData() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthOriginData.getData());
            }
            if (dBHealthOriginData.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthOriginData.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(11, dBHealthOriginData.getVersion());
            sQLiteStatement.mo4745bindLong(12, dBHealthOriginData.getSyncStatus());
            sQLiteStatement.mo4745bindLong(13, dBHealthOriginData.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBHealthOriginData.getDel());
            sQLiteStatement.mo4745bindLong(15, dBHealthOriginData.getHealthOriginDataId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthOriginData` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`device_category` = ?,`start_time` = ?,`end_time` = ?,`data_type` = ?,`data` = ?,`metadata` = ?,`version` = ?,`sync_status` = ?,`modified_timestamp` = ?,`del` = ? WHERE `_id` = ?";
        }
    }

    public xy8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List k(String str, long j, long j2, String str2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHealthOriginData where ssoid = ? and start_time = ? and end_time = ? and device_unique_id = ? and data_type = ?");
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
            sQLiteStatementPrepare.mo4745bindLong(5, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHealthOriginDataTable.DATA_TYPE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHealthOriginData dBHealthOriginData = new DBHealthOriginData();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHealthOriginData.setHealthOriginDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHealthOriginData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHealthOriginData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHealthOriginData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHealthOriginData.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow;
                int i5 = columnIndexOrThrow2;
                dBHealthOriginData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHealthOriginData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHealthOriginData.setDataType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHealthOriginData.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                dBHealthOriginData.setMetadata(text);
                dBHealthOriginData.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHealthOriginData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHealthOriginData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i2));
                dBHealthOriginData.setDel((int) sQLiteStatementPrepare.getLong(i3));
                arrayList2.add(dBHealthOriginData);
                columnIndexOrThrow14 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List l(String str, long j, long j2, String str2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHealthOriginData where ssoid = ? and ((start_time between ? and ?) or (end_time between ? and ?)) and device_unique_id = ? and data_type = ? order by start_time asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(7, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHealthOriginDataTable.DATA_TYPE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHealthOriginData dBHealthOriginData = new DBHealthOriginData();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHealthOriginData.setHealthOriginDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHealthOriginData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHealthOriginData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHealthOriginData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHealthOriginData.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow;
                int i5 = columnIndexOrThrow2;
                dBHealthOriginData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHealthOriginData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHealthOriginData.setDataType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHealthOriginData.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                dBHealthOriginData.setMetadata(text);
                dBHealthOriginData.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHealthOriginData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHealthOriginData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i2));
                dBHealthOriginData.setDel((int) sQLiteStatementPrepare.getLong(i3));
                arrayList2.add(dBHealthOriginData);
                columnIndexOrThrow14 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHealthOriginData where ssoid = ? and ((start_time between ? and ?) or (end_time between ? and ?)) and data_type = ? order by start_time asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j2);
            sQLiteStatementPrepare.mo4745bindLong(6, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHealthOriginDataTable.DATA_TYPE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHealthOriginData dBHealthOriginData = new DBHealthOriginData();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHealthOriginData.setHealthOriginDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHealthOriginData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHealthOriginData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHealthOriginData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHealthOriginData.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow;
                int i5 = columnIndexOrThrow2;
                dBHealthOriginData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHealthOriginData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHealthOriginData.setDataType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHealthOriginData.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                dBHealthOriginData.setMetadata(text);
                dBHealthOriginData.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHealthOriginData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHealthOriginData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i2));
                dBHealthOriginData.setDel((int) sQLiteStatementPrepare.getLong(i3));
                arrayList2.add(dBHealthOriginData);
                columnIndexOrThrow14 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, device_unique_id, device_category, start_time, end_time, data_type, data, metadata, version, del, sync_status, modified_timestamp from DBHealthOriginData where ssoid = ? and sync_status = 0 and end_time > start_time and start_time between ? and ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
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
                DBHealthOriginData dBHealthOriginData = new DBHealthOriginData();
                dBHealthOriginData.setHealthOriginDataId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBHealthOriginData.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHealthOriginData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBHealthOriginData.setDeviceType(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBHealthOriginData.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBHealthOriginData.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBHealthOriginData.setDataType((int) sQLiteStatementPrepare.getLong(6));
                dBHealthOriginData.setData(sQLiteStatementPrepare.isNull(7) ? null : sQLiteStatementPrepare.getText(7));
                if (!sQLiteStatementPrepare.isNull(8)) {
                    text = sQLiteStatementPrepare.getText(8);
                }
                dBHealthOriginData.setMetadata(text);
                dBHealthOriginData.setVersion((int) sQLiteStatementPrepare.getLong(9));
                dBHealthOriginData.setDel((int) sQLiteStatementPrepare.getLong(10));
                dBHealthOriginData.setSyncStatus((int) sQLiteStatementPrepare.getLong(11));
                dBHealthOriginData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(12));
                arrayList.add(dBHealthOriginData);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long o(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHealthOriginData where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List p(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHealthOriginData where ssoid = ? and start_time between ? and ?  order by start_time desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHealthOriginDataTable.DATA_TYPE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "del");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHealthOriginData dBHealthOriginData = new DBHealthOriginData();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHealthOriginData.setHealthOriginDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHealthOriginData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHealthOriginData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHealthOriginData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHealthOriginData.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBHealthOriginData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHealthOriginData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHealthOriginData.setDataType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHealthOriginData.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                dBHealthOriginData.setMetadata(text);
                dBHealthOriginData.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHealthOriginData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHealthOriginData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i2));
                dBHealthOriginData.setDel((int) sQLiteStatementPrepare.getLong(i3));
                arrayList2.add(dBHealthOriginData);
                columnIndexOrThrow14 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow2 = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer t(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHealthOriginData where ssoid = ?");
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
    public static List<Class<?>> u() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.my8
    public int a(final DBHealthOriginData dBHealthOriginData) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ny8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(dBHealthOriginData, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.my8
    public int b(final List<DBHealthOriginData> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.wy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.my8
    public List<DBHealthOriginData> c(final String str, final long j, final long j2, final String str2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.k(str, j, j2, str2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.my8
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ty8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.t(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.my8
    public List<DBHealthOriginData> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.n(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.my8
    public List<DBHealthOriginData> f(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.py8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.m(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.my8
    public Long g(final DBHealthOriginData dBHealthOriginData) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.oy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(dBHealthOriginData, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.my8
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.o(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.my8
    public List<DBHealthOriginData> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.p(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.my8
    public List<DBHealthOriginData> j(final String str, final long j, final long j2, final String str2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ry8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xy8.l(str, j, j2, str2, i, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long v(DBHealthOriginData dBHealthOriginData, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBHealthOriginData));
    }

    public final /* synthetic */ Integer w(DBHealthOriginData dBHealthOriginData, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBHealthOriginData));
    }

    public final /* synthetic */ Integer x(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
