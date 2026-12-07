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
import com.heytap.databaseengineservice.db.table.DBTrackTemp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class urn implements prn {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBTrackTemp> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBTrackTemp> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBTrackTemp> d = new c();

    public class a extends EntityInsertAdapter<DBTrackTemp> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTrackTemp dBTrackTemp) {
            sQLiteStatement.mo4745bindLong(1, dBTrackTemp.getTrackId());
            if (dBTrackTemp.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBTrackTemp.getClientDataId());
            }
            if (dBTrackTemp.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBTrackTemp.getSsoid());
            }
            if (dBTrackTemp.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBTrackTemp.getDeviceUniqueId());
            }
            if (dBTrackTemp.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBTrackTemp.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBTrackTemp.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBTrackTemp.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBTrackTemp.getSportMode());
            if (dBTrackTemp.getData() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBTrackTemp.getData());
            }
            sQLiteStatement.mo4745bindLong(10, dBTrackTemp.getVersion());
            if (dBTrackTemp.getMetaData() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBTrackTemp.getMetaData());
            }
            sQLiteStatement.mo4745bindLong(12, dBTrackTemp.getDisplay());
            sQLiteStatement.mo4745bindLong(13, dBTrackTemp.getSyncStatus());
            if (dBTrackTemp.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBTrackTemp.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(15, dBTrackTemp.getModifiedTime());
            sQLiteStatement.mo4745bindLong(16, dBTrackTemp.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBTrackTemp` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`device_category`,`start_time`,`end_time`,`sport_mode`,`data`,`data_version`,`meta_data`,`display`,`sync_status`,`timezone`,`modified_time`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBTrackTemp> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTrackTemp dBTrackTemp) {
            sQLiteStatement.mo4745bindLong(1, dBTrackTemp.getTrackId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBTrackTemp` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBTrackTemp> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTrackTemp dBTrackTemp) {
            sQLiteStatement.mo4745bindLong(1, dBTrackTemp.getTrackId());
            if (dBTrackTemp.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBTrackTemp.getClientDataId());
            }
            if (dBTrackTemp.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBTrackTemp.getSsoid());
            }
            if (dBTrackTemp.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBTrackTemp.getDeviceUniqueId());
            }
            if (dBTrackTemp.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBTrackTemp.getDeviceType());
            }
            sQLiteStatement.mo4745bindLong(6, dBTrackTemp.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBTrackTemp.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBTrackTemp.getSportMode());
            if (dBTrackTemp.getData() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBTrackTemp.getData());
            }
            sQLiteStatement.mo4745bindLong(10, dBTrackTemp.getVersion());
            if (dBTrackTemp.getMetaData() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBTrackTemp.getMetaData());
            }
            sQLiteStatement.mo4745bindLong(12, dBTrackTemp.getDisplay());
            sQLiteStatement.mo4745bindLong(13, dBTrackTemp.getSyncStatus());
            if (dBTrackTemp.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBTrackTemp.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(15, dBTrackTemp.getModifiedTime());
            sQLiteStatement.mo4745bindLong(16, dBTrackTemp.getUpdated());
            sQLiteStatement.mo4745bindLong(17, dBTrackTemp.getTrackId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBTrackTemp` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`device_category` = ?,`start_time` = ?,`end_time` = ?,`sport_mode` = ?,`data` = ?,`data_version` = ?,`meta_data` = ?,`display` = ?,`sync_status` = ?,`timezone` = ?,`modified_time` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public urn(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List c(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTrackTemp where ssoid = ?");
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "meta_data");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBTrackTemp dBTrackTemp = new DBTrackTemp();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBTrackTemp.setTrackId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBTrackTemp.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBTrackTemp.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBTrackTemp.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBTrackTemp.setDeviceType(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBTrackTemp.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTrackTemp.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTrackTemp.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTrackTemp.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBTrackTemp.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBTrackTemp.setMetaData(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBTrackTemp.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBTrackTemp.setSyncStatus((int) sQLiteStatementPrepare.getLong(i));
                columnIndexOrThrow14 = i2;
                dBTrackTemp.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                int i7 = columnIndexOrThrow5;
                dBTrackTemp.setModifiedTime(sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow6;
                dBTrackTemp.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                arrayList2.add(dBTrackTemp);
                columnIndexOrThrow13 = i;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i5;
                arrayList = arrayList2;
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

    public static /* synthetic */ Integer f(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBTrackTemp where ssoid = ?");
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
    public static List<Class<?>> g() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.prn
    public int a(final DBTrackTemp dBTrackTemp) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.srn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.i(dBTrackTemp, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.prn
    public Long b(final DBTrackTemp dBTrackTemp) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.trn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.h(dBTrackTemp, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.prn
    public int delete(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rrn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return urn.f(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ Long h(DBTrackTemp dBTrackTemp, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBTrackTemp));
    }

    public final /* synthetic */ Integer i(DBTrackTemp dBTrackTemp, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBTrackTemp));
    }

    @Override // com.oplus.aiunit.vision.prn
    public List<DBTrackTemp> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qrn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return urn.c(str, (SQLiteConnection) obj);
            }
        });
    }
}
