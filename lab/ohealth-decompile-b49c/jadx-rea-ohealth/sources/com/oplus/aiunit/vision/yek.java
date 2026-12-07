package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class yek implements pek {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSportMetadata> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSportMetadata> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSportMetadata> d = new c();

    public class a extends EntityInsertAdapter<DBSportMetadata> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSportMetadata dBSportMetadata) {
            if (dBSportMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSportMetadata.getClientDataId());
            }
            if (dBSportMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportMetadata.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBSportMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSportMetadata.getEndTimestamp());
            if (dBSportMetadata.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSportMetadata.getDataClient());
            }
            if (dBSportMetadata.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSportMetadata.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(7, dBSportMetadata.getSportMode());
            sQLiteStatement.mo4745bindLong(8, dBSportMetadata.getType());
            sQLiteStatement.mo4744bindDouble(9, dBSportMetadata.getValue());
            if (dBSportMetadata.getSportName() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSportMetadata.getSportName());
            }
            sQLiteStatement.mo4745bindLong(11, dBSportMetadata.getAbnormalTrack());
            if (dBSportMetadata.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSportMetadata.getExtension());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSportMetadata` (`client_data_id`,`ssoid`,`start_timestamp`,`end_timestamp`,`data_client`,`client_model`,`sport_mode`,`type`,`value`,`sport_name`,`abnormal_track`,`extension`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSportMetadata> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSportMetadata dBSportMetadata) {
            if (dBSportMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSportMetadata.getSsoid());
            }
            if (dBSportMetadata.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportMetadata.getDataClient());
            }
            if (dBSportMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSportMetadata.getClientDataId());
            }
            sQLiteStatement.mo4745bindLong(4, dBSportMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSportMetadata.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSportMetadata.getSportMode());
            sQLiteStatement.mo4745bindLong(7, dBSportMetadata.getType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSportMetadata` WHERE `ssoid` = ? AND `data_client` = ? AND `client_data_id` = ? AND `start_timestamp` = ? AND `end_timestamp` = ? AND `sport_mode` = ? AND `type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSportMetadata> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSportMetadata dBSportMetadata) {
            if (dBSportMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSportMetadata.getClientDataId());
            }
            if (dBSportMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSportMetadata.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBSportMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSportMetadata.getEndTimestamp());
            if (dBSportMetadata.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSportMetadata.getDataClient());
            }
            if (dBSportMetadata.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSportMetadata.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(7, dBSportMetadata.getSportMode());
            sQLiteStatement.mo4745bindLong(8, dBSportMetadata.getType());
            sQLiteStatement.mo4744bindDouble(9, dBSportMetadata.getValue());
            if (dBSportMetadata.getSportName() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSportMetadata.getSportName());
            }
            sQLiteStatement.mo4745bindLong(11, dBSportMetadata.getAbnormalTrack());
            if (dBSportMetadata.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSportMetadata.getExtension());
            }
            if (dBSportMetadata.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSportMetadata.getSsoid());
            }
            if (dBSportMetadata.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSportMetadata.getDataClient());
            }
            if (dBSportMetadata.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSportMetadata.getClientDataId());
            }
            sQLiteStatement.mo4745bindLong(16, dBSportMetadata.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(17, dBSportMetadata.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(18, dBSportMetadata.getSportMode());
            sQLiteStatement.mo4745bindLong(19, dBSportMetadata.getType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSportMetadata` SET `client_data_id` = ?,`ssoid` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`data_client` = ?,`client_model` = ?,`sport_mode` = ?,`type` = ?,`value` = ?,`sport_name` = ?,`abnormal_track` = ?,`extension` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `client_data_id` = ? AND `start_timestamp` = ? AND `end_timestamp` = ? AND `sport_mode` = ? AND `type` = ?";
        }
    }

    public yek(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List h(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportMetadata where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                arrayList.add(new DBSportMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getDouble(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12)));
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

    public static /* synthetic */ List k(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportMetadata where ssoid = ? and start_timestamp >= ? and end_timestamp <= ? order by start_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                arrayList.add(new DBSportMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getDouble(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12)));
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSportMetadata where ssoid = ?");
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

    public static /* synthetic */ List o(String str, int i, long j, String str2, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSportMetadata where ssoid = ? and type = ? and (start_timestamp > ? or (start_timestamp = ? and data_client > ?)) order by start_timestamp asc, data_client asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.SPORT_NAME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSportMetadata.ABNORMAL_TRACK);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i3 = columnIndexOrThrow;
                int i4 = columnIndexOrThrow2;
                arrayList.add(new DBSportMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.getDouble(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12)));
                columnIndexOrThrow = i3;
                columnIndexOrThrow2 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Object q(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSportMetadata where ssoid = ? and start_timestamp = ? and end_timestamp = ? and sport_mode = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> s() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.pek
    public List<Long> a(final List<DBSportMetadata> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pek
    public List<DBSportMetadata> b(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pek
    public void c(final String str, final long j, final long j2, final int i) {
        DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.sek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yek.q(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pek
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.wek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yek.l(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pek
    public List<DBSportMetadata> e(final String str, final int i, final long j, final String str2, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yek.o(str, i, j, str2, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pek
    public List<DBSportMetadata> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yek.k(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pek
    public Cursor g(SupportSQLiteQuery supportSQLiteQuery) {
        return this.a.query(supportSQLiteQuery);
    }

    @Override // com.oplus.aiunit.vision.pek
    public List<DBSportMetadata> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yek.h(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pek
    public int j(final List<DBSportMetadata> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.t(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final DBSportMetadata r(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_timestamp");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_timestamp");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sport_mode");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "type");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "value");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSportMetadata.SPORT_NAME);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSportMetadata.ABNORMAL_TRACK);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text3 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        long j = columnIndex3 == -1 ? 0L : sQLiteStatement.getLong(columnIndex3);
        long j2 = columnIndex4 != -1 ? sQLiteStatement.getLong(columnIndex4) : 0L;
        String text4 = (columnIndex5 == -1 || sQLiteStatement.isNull(columnIndex5)) ? null : sQLiteStatement.getText(columnIndex5);
        String text5 = (columnIndex6 == -1 || sQLiteStatement.isNull(columnIndex6)) ? null : sQLiteStatement.getText(columnIndex6);
        int i = columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7);
        int i2 = columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8);
        double d = columnIndex9 == -1 ? AudioStats.AUDIO_AMPLITUDE_NONE : sQLiteStatement.getDouble(columnIndex9);
        String text6 = (columnIndex10 == -1 || sQLiteStatement.isNull(columnIndex10)) ? null : sQLiteStatement.getText(columnIndex10);
        int i3 = columnIndex11 != -1 ? (int) sQLiteStatement.getLong(columnIndex11) : 0;
        if (columnIndex12 != -1 && !sQLiteStatement.isNull(columnIndex12)) {
            text = sQLiteStatement.getText(columnIndex12);
        }
        return new DBSportMetadata(text2, text3, j, j2, text4, text5, i, i2, d, text6, i3, text);
    }

    public final /* synthetic */ Integer t(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    public final /* synthetic */ List u(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List v(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(r(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }
}
