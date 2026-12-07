package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class cid implements dhd {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBOneTimeSport> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBOneTimeSport> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBOneTimeSport> d = new c();

    public class a extends EntityInsertAdapter<DBOneTimeSport> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOneTimeSport dBOneTimeSport) {
            sQLiteStatement.mo4745bindLong(1, dBOneTimeSport.getOneTimeSportId());
            if (dBOneTimeSport.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBOneTimeSport.getClientDataId());
            }
            if (dBOneTimeSport.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOneTimeSport.getSsoid());
            }
            if (dBOneTimeSport.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBOneTimeSport.getDeviceUniqueId());
            }
            if (dBOneTimeSport.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBOneTimeSport.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBOneTimeSport.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBOneTimeSport.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBOneTimeSport.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBOneTimeSport.getSource());
            if (dBOneTimeSport.getData() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBOneTimeSport.getData());
            }
            sQLiteStatement.mo4745bindLong(11, dBOneTimeSport.getVersion());
            if (dBOneTimeSport.getMetaData() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBOneTimeSport.getMetaData());
            }
            sQLiteStatement.mo4745bindLong(13, dBOneTimeSport.getDisplay());
            sQLiteStatement.mo4745bindLong(14, dBOneTimeSport.getSyncStatus());
            if (dBOneTimeSport.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBOneTimeSport.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(16, dBOneTimeSport.getModifiedTime());
            sQLiteStatement.mo4745bindLong(17, dBOneTimeSport.getUpdated());
            sQLiteStatement.mo4745bindLong(18, dBOneTimeSport.getIncludedRHR());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBOneTimeSport` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`device_category`,`start_time`,`end_time`,`sport_mode`,`app_source`,`data`,`data_version`,`meta_data`,`display`,`sync_status`,`timezone`,`modified_time`,`updated`,`included_rhr`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBOneTimeSport> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOneTimeSport dBOneTimeSport) {
            sQLiteStatement.mo4745bindLong(1, dBOneTimeSport.getOneTimeSportId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBOneTimeSport` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBOneTimeSport> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOneTimeSport dBOneTimeSport) {
            sQLiteStatement.mo4745bindLong(1, dBOneTimeSport.getOneTimeSportId());
            if (dBOneTimeSport.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBOneTimeSport.getClientDataId());
            }
            if (dBOneTimeSport.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOneTimeSport.getSsoid());
            }
            if (dBOneTimeSport.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBOneTimeSport.getDeviceUniqueId());
            }
            if (dBOneTimeSport.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBOneTimeSport.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBOneTimeSport.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBOneTimeSport.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBOneTimeSport.getSportMode());
            sQLiteStatement.mo4745bindLong(9, dBOneTimeSport.getSource());
            if (dBOneTimeSport.getData() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBOneTimeSport.getData());
            }
            sQLiteStatement.mo4745bindLong(11, dBOneTimeSport.getVersion());
            if (dBOneTimeSport.getMetaData() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBOneTimeSport.getMetaData());
            }
            sQLiteStatement.mo4745bindLong(13, dBOneTimeSport.getDisplay());
            sQLiteStatement.mo4745bindLong(14, dBOneTimeSport.getSyncStatus());
            if (dBOneTimeSport.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBOneTimeSport.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(16, dBOneTimeSport.getModifiedTime());
            sQLiteStatement.mo4745bindLong(17, dBOneTimeSport.getUpdated());
            sQLiteStatement.mo4745bindLong(18, dBOneTimeSport.getIncludedRHR());
            sQLiteStatement.mo4745bindLong(19, dBOneTimeSport.getOneTimeSportId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBOneTimeSport` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`device_category` = ?,`start_time` = ?,`end_time` = ?,`sport_mode` = ?,`app_source` = ?,`data` = ?,`data_version` = ?,`meta_data` = ?,`display` = ?,`sync_status` = ?,`timezone` = ?,`modified_time` = ?,`updated` = ?,`included_rhr` = ? WHERE `_id` = ?";
        }
    }

    public cid(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, String str2, long j, long j2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int i = 4;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                columnIndexOrThrow14 = i3;
                int i6 = columnIndexOrThrow4;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i7;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i8;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow4 = i6;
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

    public static /* synthetic */ List C(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and start_time between ? and ? order by start_time desc limit ?");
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
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                columnIndexOrThrow14 = i3;
                int i6 = columnIndexOrThrow4;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List D(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and start_time between ? and ? and display != 2 order by start_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i6 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i6) ? null : sQLiteStatementPrepare.getText(i6));
                int i7 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i6;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i7));
                int i8 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i7;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow18;
                int i10 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow18 = i9;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow4 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List E(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and start_time between ? and ? and display != 2 order by case when ? = 1 then start_time end desc,case when ? = 0 then start_time end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i3));
                columnIndexOrThrow14 = i4;
                int i7 = columnIndexOrThrow4;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i8 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i8;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i9;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow18;
                int i12 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow18 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBOneTimeSport F(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and client_data_id = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            DBOneTimeSport dBOneTimeSport = null;
            if (sQLiteStatementPrepare.step()) {
                DBOneTimeSport dBOneTimeSport2 = new DBOneTimeSport();
                dBOneTimeSport2.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport2.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBOneTimeSport2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport2.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport2.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport2.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBOneTimeSport2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBOneTimeSport2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                dBOneTimeSport2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBOneTimeSport2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBOneTimeSport2.setIncludedRHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBOneTimeSport = dBOneTimeSport2;
            }
            sQLiteStatementPrepare.close();
            return dBOneTimeSport;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List G(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, ssoid, device_unique_id, start_time, end_time, sport_mode, app_source, meta_data, data_version, display, sync_status, timezone, modified_time, updated, included_rhr from DBOneTimeSport where ssoid = ? and start_time between ? and ? and display = 1 and sport_mode = ? order by start_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(5));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(6));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(7) ? null : sQLiteStatementPrepare.getText(7));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(8));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(9));
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(10));
                if (!sQLiteStatementPrepare.isNull(11)) {
                    text = sQLiteStatementPrepare.getText(11);
                }
                dBOneTimeSport.setTimezone(text);
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(12));
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(13));
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(14));
                arrayList.add(dBOneTimeSport);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List H(String str, String str2, String str3, long j, long j2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str3);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            int i = 5;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow;
                int i5 = columnIndexOrThrow2;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i6) ? null : sQLiteStatementPrepare.getText(i6));
                int i7 = columnIndexOrThrow16;
                int i8 = columnIndexOrThrow3;
                int i9 = columnIndexOrThrow4;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i7));
                int i10 = columnIndexOrThrow17;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i10;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow3 = i8;
                columnIndexOrThrow4 = i9;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow = i4;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBOneTimeSport I(String str, String str2, List list, int i, List list2, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                int i4 = 2;
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i4);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i4, r4.intValue());
                    }
                    i4++;
                }
            }
            int i5 = i + 2;
            if (list2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(i5);
            } else {
                Iterator it2 = list2.iterator();
                int i6 = i5;
                while (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    if (str3 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i6);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i6, str3);
                    }
                    i6++;
                }
            }
            sQLiteStatementPrepare.mo4745bindLong(i5 + i2, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            DBOneTimeSport dBOneTimeSport = null;
            if (sQLiteStatementPrepare.step()) {
                DBOneTimeSport dBOneTimeSport2 = new DBOneTimeSport();
                dBOneTimeSport2.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport2.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBOneTimeSport2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport2.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport2.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport2.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBOneTimeSport2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBOneTimeSport2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                dBOneTimeSport2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBOneTimeSport2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBOneTimeSport2.setIncludedRHR((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBOneTimeSport = dBOneTimeSport2;
            }
            sQLiteStatementPrepare.close();
            return dBOneTimeSport;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List J(String str, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        int i = 1;
        try {
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    if (l == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, l.longValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                int i6 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i3;
                int i7 = columnIndexOrThrow5;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i8 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow6;
                int i11 = columnIndexOrThrow7;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i9));
                int i12 = columnIndexOrThrow17;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i12));
                columnIndexOrThrow17 = i12;
                int i13 = columnIndexOrThrow18;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i13));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow6 = i10;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow7 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow5 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List L(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, ssoid, device_unique_id, device_category, start_time, end_time, sport_mode, app_source, data_version, meta_data, display, sync_status, timezone, modified_time, updated, included_rhr from DBOneTimeSport where ssoid = ? and start_time between ? and ? and display != 2 order by start_time desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(4) ? null : sQLiteStatementPrepare.getText(4));
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(5));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(6));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(7));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(8));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(9));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(10) ? null : sQLiteStatementPrepare.getText(10));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(11));
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(12));
                if (!sQLiteStatementPrepare.isNull(13)) {
                    text = sQLiteStatementPrepare.getText(13);
                }
                dBOneTimeSport.setTimezone(text);
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(14));
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(15));
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(16));
                arrayList.add(dBOneTimeSport);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List N(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, device_unique_id, device_category, start_time, end_time, sport_mode, app_source, data, meta_data, data_version, display, sync_status, updated, included_rhr, modified_time from DBOneTimeSport where ssoid = ? and end_time > 0 and (sync_status = 0 or updated > 0) and start_time between ? and ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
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
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(6));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(7));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(8) ? null : sQLiteStatementPrepare.getText(8));
                if (!sQLiteStatementPrepare.isNull(9)) {
                    text = sQLiteStatementPrepare.getText(9);
                }
                dBOneTimeSport.setMetaData(text);
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(10));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(11));
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(12));
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(13));
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(14));
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(15));
                arrayList.add(dBOneTimeSport);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List O(String str, String str2, long j, long j2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int i = 4;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                columnIndexOrThrow14 = i3;
                int i6 = columnIndexOrThrow4;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i7;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i8;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow4 = i6;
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

    public static /* synthetic */ Long P(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time) from DBOneTimeSport where ssoid = ? and device_category != 'THIRD'");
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

    public static /* synthetic */ Integer Q(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBOneTimeSport where ssoid = ?");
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

    public static /* synthetic */ List R(String str, String str2, long j, long j2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j2);
            int i = 6;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r2.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow;
                int i5 = columnIndexOrThrow2;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                columnIndexOrThrow14 = i3;
                int i6 = columnIndexOrThrow3;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i7;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i8;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow4;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow4 = i11;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow3 = i6;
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

    public static /* synthetic */ List T(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and start_time >= ? and end_time <= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i6 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i6) ? null : sQLiteStatementPrepare.getText(i6));
                int i7 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i6;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i7));
                int i8 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i7;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow18;
                int i10 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow18 = i9;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow4 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List U(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where client_data_id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i));
                int i5 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i2;
                int i6 = columnIndexOrThrow5;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow6;
                int i10 = columnIndexOrThrow7;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i11 = columnIndexOrThrow17;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i12));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow13 = i;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow7 = i10;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow4 = i5;
                arrayList = arrayList2;
                columnIndexOrThrow5 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> X() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List a(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and start_time = ? and end_time = ? and sport_mode = ?");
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
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                columnIndexOrThrow14 = i3;
                int i6 = columnIndexOrThrow4;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List f(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOneTimeSport where ssoid = ? and start_time = ? and end_time = ? and sport_mode = ? and display != 2");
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
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_source");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "included_rhr");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBOneTimeSport.setOneTimeSportId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBOneTimeSport.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBOneTimeSport.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOneTimeSport.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBOneTimeSport.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBOneTimeSport.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOneTimeSport.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOneTimeSport.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOneTimeSport.setSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOneTimeSport.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBOneTimeSport.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOneTimeSport.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOneTimeSport.setDisplay((int) sQLiteStatementPrepare.getLong(i2));
                columnIndexOrThrow14 = i3;
                int i6 = columnIndexOrThrow4;
                dBOneTimeSport.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i7 = columnIndexOrThrow15;
                dBOneTimeSport.setTimezone(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                dBOneTimeSport.setModifiedTime(sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                dBOneTimeSport.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow5;
                dBOneTimeSport.setIncludedRHR((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBOneTimeSport);
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow18 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBOneTimeSport W(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_category");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_time");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_time");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sport_mode");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "app_source");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_version");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "meta_data");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_time");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "included_rhr");
        DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
        if (columnIndex != -1) {
            dBOneTimeSport.setOneTimeSportId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBOneTimeSport.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBOneTimeSport.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBOneTimeSport.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBOneTimeSport.setDeviceType(sQLiteStatement.isNull(columnIndex5) ? null : sQLiteStatement.getText(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBOneTimeSport.setStartTimestamp(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBOneTimeSport.setEndTimestamp(sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBOneTimeSport.setSportMode((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBOneTimeSport.setSource((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBOneTimeSport.setData(sQLiteStatement.isNull(columnIndex10) ? null : sQLiteStatement.getText(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBOneTimeSport.setVersion((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBOneTimeSport.setMetaData(sQLiteStatement.isNull(columnIndex12) ? null : sQLiteStatement.getText(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBOneTimeSport.setDisplay((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBOneTimeSport.setSyncStatus((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBOneTimeSport.setTimezone(sQLiteStatement.isNull(columnIndex15) ? null : sQLiteStatement.getText(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBOneTimeSport.setModifiedTime(sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBOneTimeSport.setUpdated((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBOneTimeSport.setIncludedRHR((int) sQLiteStatement.getLong(columnIndex18));
        }
        return dBOneTimeSport;
    }

    public final /* synthetic */ Long Y(DBOneTimeSport dBOneTimeSport, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBOneTimeSport));
    }

    public final /* synthetic */ List Z(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(W(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List a0(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(W(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.oplus.aiunit.vision.dhd
    public int b(final List<DBOneTimeSport> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ghd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.c0(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ Integer b0(DBOneTimeSport dBOneTimeSport, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBOneTimeSport));
    }

    @Override // com.oplus.aiunit.vision.dhd
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.thd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.P(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    public final /* synthetic */ Integer c0(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.dhd
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.Q(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.N(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public DBOneTimeSport g(final String str, final String str2) {
        return (DBOneTimeSport) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.whd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.F(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> h(final String str, final long j, final long j2, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSport where ssoid = ");
        sb.append("?");
        sb.append(" and ((start_time between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(") and (end_time between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(")) and display != 2 and sport_mode in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.R(string, str, j, j2, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.L(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> j(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ihd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.C(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.phd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.D(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> l(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.f(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> m(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.E(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> n(final List<Long> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSport where _id in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.J(string, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> o(final String str, final long j, final long j2, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSport where ssoid = ");
        sb.append("?");
        sb.append(" and ((start_time <= ");
        sb.append("?");
        sb.append(") and (end_time >= ");
        sb.append("?");
        sb.append(")) and display != 2 and sport_mode in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ohd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.A(string, str, j, j2, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> p(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.shd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.Z(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> q(final String str, final String str2, final long j, final long j2, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSport where ssoid = ");
        sb.append("?");
        sb.append(" and device_unique_id = ");
        sb.append("?");
        sb.append(" and start_time = ");
        sb.append("?");
        sb.append(" and end_time = ");
        sb.append("?");
        sb.append(" and sport_mode in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.H(string, str, str2, j, j2, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public int r(final DBOneTimeSport dBOneTimeSport) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.khd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.b0(dBOneTimeSport, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> s(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.T(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> t(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.G(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> u(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.aid
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.a(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> v(final String str, final long j, final long j2, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSport where ssoid = ");
        sb.append("?");
        sb.append(" and start_time between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and sport_mode in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and display != 2 order by start_time asc");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.O(string, str, j, j2, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> w(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ehd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.a0(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public DBOneTimeSport x(final String str, final List<Integer> list, final List<String> list2, final int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOneTimeSport where ssoid = ");
        sb.append("?");
        sb.append(" and sport_mode in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") and device_category in (");
        final int size2 = list2 == null ? 1 : list2.size();
        StringUtil.appendPlaceholders(sb, size2);
        sb.append(") order by start_time desc limit ");
        sb.append("?");
        final String string = sb.toString();
        return (DBOneTimeSport) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.I(string, str, list, size, list2, size2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public List<DBOneTimeSport> y(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return cid.U(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhd
    public Long z(final DBOneTimeSport dBOneTimeSport) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jhd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.Y(dBOneTimeSport, (SQLiteConnection) obj);
            }
        });
    }
}
