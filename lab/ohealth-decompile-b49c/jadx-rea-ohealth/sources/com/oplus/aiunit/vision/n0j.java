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
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayFrgData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class n0j implements j0j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleepDayFrgData> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSleepDayFrgData> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSleepDayFrgData> d = new c();

    public class a extends EntityInsertAdapter<DBSleepDayFrgData> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepDayFrgData dBSleepDayFrgData) {
            if (dBSleepDayFrgData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDayFrgData.getSsoid());
            }
            if (dBSleepDayFrgData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDayFrgData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepDayFrgData.getDate());
            sQLiteStatement.mo4745bindLong(4, dBSleepDayFrgData.getSleepInTime());
            sQLiteStatement.mo4745bindLong(5, dBSleepDayFrgData.getSleepOutTime());
            sQLiteStatement.mo4745bindLong(6, dBSleepDayFrgData.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(7, dBSleepDayFrgData.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(8, dBSleepDayFrgData.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(9, dBSleepDayFrgData.getTotalREMSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDayFrgData.getTotalWakeTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDayFrgData.getWakeCount());
            if (dBSleepDayFrgData.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4745bindLong(12, dBSleepDayFrgData.getDeviceType().intValue());
            }
            if (dBSleepDayFrgData.getSleepUnitDataList() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSleepDayFrgData.getSleepUnitDataList());
            }
            sQLiteStatement.mo4745bindLong(14, dBSleepDayFrgData.getSource());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepDayFrgStat` (`ssoid`,`device_unique_id`,`date`,`sleep_in_timestamp`,`sleep_out_timestamp`,`total_sleep_time`,`total_deep_sleep_time`,`total_lightly_sleep_time`,`total_rem_time`,`total_wake_up_time`,`wake_count`,`device_type`,`sleep_unit_data`,`source`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSleepDayFrgData> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepDayFrgData dBSleepDayFrgData) {
            if (dBSleepDayFrgData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDayFrgData.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSleepDayFrgData.getDate());
            sQLiteStatement.mo4745bindLong(3, dBSleepDayFrgData.getSleepInTime());
            sQLiteStatement.mo4745bindLong(4, dBSleepDayFrgData.getSleepOutTime());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepDayFrgStat` WHERE `ssoid` = ? AND `date` = ? AND `sleep_in_timestamp` = ? AND `sleep_out_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSleepDayFrgData> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepDayFrgData dBSleepDayFrgData) {
            if (dBSleepDayFrgData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDayFrgData.getSsoid());
            }
            if (dBSleepDayFrgData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDayFrgData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepDayFrgData.getDate());
            sQLiteStatement.mo4745bindLong(4, dBSleepDayFrgData.getSleepInTime());
            sQLiteStatement.mo4745bindLong(5, dBSleepDayFrgData.getSleepOutTime());
            sQLiteStatement.mo4745bindLong(6, dBSleepDayFrgData.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(7, dBSleepDayFrgData.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(8, dBSleepDayFrgData.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(9, dBSleepDayFrgData.getTotalREMSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDayFrgData.getTotalWakeTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDayFrgData.getWakeCount());
            if (dBSleepDayFrgData.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4745bindLong(12, dBSleepDayFrgData.getDeviceType().intValue());
            }
            if (dBSleepDayFrgData.getSleepUnitDataList() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSleepDayFrgData.getSleepUnitDataList());
            }
            sQLiteStatement.mo4745bindLong(14, dBSleepDayFrgData.getSource());
            if (dBSleepDayFrgData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSleepDayFrgData.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(16, dBSleepDayFrgData.getDate());
            sQLiteStatement.mo4745bindLong(17, dBSleepDayFrgData.getSleepInTime());
            sQLiteStatement.mo4745bindLong(18, dBSleepDayFrgData.getSleepOutTime());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepDayFrgStat` SET `ssoid` = ?,`device_unique_id` = ?,`date` = ?,`sleep_in_timestamp` = ?,`sleep_out_timestamp` = ?,`total_sleep_time` = ?,`total_deep_sleep_time` = ?,`total_lightly_sleep_time` = ?,`total_rem_time` = ?,`total_wake_up_time` = ?,`wake_count` = ?,`device_type` = ?,`sleep_unit_data` = ?,`source` = ? WHERE `ssoid` = ? AND `date` = ? AND `sleep_in_timestamp` = ? AND `sleep_out_timestamp` = ?";
        }
    }

    public n0j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List b(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDayFrgStat where ssoid = ? and date between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.WAKE_COUNT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i4 = columnIndexOrThrow14;
                ArrayList arrayList2 = arrayList;
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow12)) {
                    i3 = i13;
                    numValueOf = null;
                } else {
                    i3 = i13;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                }
                int i14 = columnIndexOrThrow4;
                arrayList2.add(new DBSleepDayFrgData(text, text2, i5, j, j2, i8, i9, i10, i11, i12, i3, numValueOf, sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i4)));
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow14 = i4;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i14;
                columnIndexOrThrow2 = i6;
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
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepDayFrgStat where ssoid = ?");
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

    @Override // com.oplus.aiunit.vision.j0j
    public List<Long> a(final List<DBSleepDayFrgData> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.m0j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.h(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.j0j
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.l0j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n0j.f(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.j0j
    public List<DBSleepDayFrgData> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.k0j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n0j.b(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List h(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
