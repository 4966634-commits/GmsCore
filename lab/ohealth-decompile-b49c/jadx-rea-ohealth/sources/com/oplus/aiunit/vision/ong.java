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
import com.heytap.databaseengineservice.db.table.DBRecoveryHeartRate;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ong implements jng {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBRecoveryHeartRate> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBRecoveryHeartRate> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBRecoveryHeartRate> d = new c();

    public class a extends EntityInsertAdapter<DBRecoveryHeartRate> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRecoveryHeartRate dBRecoveryHeartRate) {
            if (dBRecoveryHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBRecoveryHeartRate.getSsoid());
            }
            if (dBRecoveryHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRecoveryHeartRate.getDeviceUniqueId());
            }
            if (dBRecoveryHeartRate.getDeviceCategory() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBRecoveryHeartRate.getDeviceCategory());
            }
            sQLiteStatement.mo4745bindLong(4, dBRecoveryHeartRate.getSportMode());
            sQLiteStatement.mo4745bindLong(5, dBRecoveryHeartRate.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBRecoveryHeartRate.getEndTimestamp());
            if (dBRecoveryHeartRate.getRecoveryHeartRate() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBRecoveryHeartRate.getRecoveryHeartRate());
            }
            sQLiteStatement.mo4745bindLong(8, dBRecoveryHeartRate.getVersion());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBRecoveryHeartRate` (`ssoid`,`device_unique_id`,`device_category`,`sport_mode`,`start_timestamp`,`end_timestamp`,`recovery_heart_rate`,`version`) VALUES (?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBRecoveryHeartRate> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRecoveryHeartRate dBRecoveryHeartRate) {
            if (dBRecoveryHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBRecoveryHeartRate.getSsoid());
            }
            if (dBRecoveryHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRecoveryHeartRate.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBRecoveryHeartRate.getSportMode());
            sQLiteStatement.mo4745bindLong(4, dBRecoveryHeartRate.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBRecoveryHeartRate` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `sport_mode` = ? AND `start_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBRecoveryHeartRate> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRecoveryHeartRate dBRecoveryHeartRate) {
            if (dBRecoveryHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBRecoveryHeartRate.getSsoid());
            }
            if (dBRecoveryHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRecoveryHeartRate.getDeviceUniqueId());
            }
            if (dBRecoveryHeartRate.getDeviceCategory() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBRecoveryHeartRate.getDeviceCategory());
            }
            sQLiteStatement.mo4745bindLong(4, dBRecoveryHeartRate.getSportMode());
            sQLiteStatement.mo4745bindLong(5, dBRecoveryHeartRate.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBRecoveryHeartRate.getEndTimestamp());
            if (dBRecoveryHeartRate.getRecoveryHeartRate() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBRecoveryHeartRate.getRecoveryHeartRate());
            }
            sQLiteStatement.mo4745bindLong(8, dBRecoveryHeartRate.getVersion());
            if (dBRecoveryHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBRecoveryHeartRate.getSsoid());
            }
            if (dBRecoveryHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBRecoveryHeartRate.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(11, dBRecoveryHeartRate.getSportMode());
            sQLiteStatement.mo4745bindLong(12, dBRecoveryHeartRate.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBRecoveryHeartRate` SET `ssoid` = ?,`device_unique_id` = ?,`device_category` = ?,`sport_mode` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`recovery_heart_rate` = ?,`version` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `sport_mode` = ? AND `start_timestamp` = ?";
        }
    }

    public ong(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer e(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("update DBRecoveryHeartRate set ssoid = ? where ssoid = ?");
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
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBRecoveryHeartRate h(String str, String str2, long j, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRecoveryHeartRate where ssoid = ? and device_unique_id = ? and start_timestamp = ? and sport_mode = ?");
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
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_category");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.RecoveryHeartRate.RECOVERY_HEART_RATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            DBRecoveryHeartRate dBRecoveryHeartRate = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBRecoveryHeartRate dBRecoveryHeartRate2 = new DBRecoveryHeartRate();
                dBRecoveryHeartRate2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBRecoveryHeartRate2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRecoveryHeartRate2.setDeviceCategory(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBRecoveryHeartRate2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBRecoveryHeartRate2.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRecoveryHeartRate2.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                dBRecoveryHeartRate2.setRecoveryHeartRate(text);
                dBRecoveryHeartRate2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBRecoveryHeartRate = dBRecoveryHeartRate2;
            }
            sQLiteStatementPrepare.close();
            return dBRecoveryHeartRate;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.jng
    public List<Long> a(final List<DBRecoveryHeartRate> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.lng
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jng
    public int b(final DBRecoveryHeartRate dBRecoveryHeartRate) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.kng
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.j(dBRecoveryHeartRate, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.jng
    public DBRecoveryHeartRate c(final String str, final String str2, final long j, final int i) {
        return (DBRecoveryHeartRate) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nng
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ong.h(str, str2, j, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jng
    public int d(final String str, final String str2) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mng
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ong.e(str2, str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ Integer j(DBRecoveryHeartRate dBRecoveryHeartRate, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBRecoveryHeartRate));
    }

    public final /* synthetic */ List k(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
