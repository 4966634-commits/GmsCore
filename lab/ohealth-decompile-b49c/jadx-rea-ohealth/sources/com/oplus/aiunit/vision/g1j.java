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
import com.heytap.databaseengineservice.db.table.sleepdaystat.SleepMainData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class g1j implements c1j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<SleepMainData> b = new a();
    public final EntityDeleteOrUpdateAdapter<SleepMainData> c = new b();
    public final EntityDeleteOrUpdateAdapter<SleepMainData> d = new c();

    public class a extends EntityInsertAdapter<SleepMainData> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull SleepMainData sleepMainData) {
            if (sleepMainData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, sleepMainData.getSsoid());
            }
            if (sleepMainData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, sleepMainData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, sleepMainData.getDate());
            sQLiteStatement.mo4745bindLong(4, sleepMainData.getSleep3HoursBeforeTime());
            sQLiteStatement.mo4745bindLong(5, sleepMainData.getSleepInTime());
            sQLiteStatement.mo4745bindLong(6, sleepMainData.getSleepOutTime());
            sQLiteStatement.mo4745bindLong(7, sleepMainData.getSleepInTimeMinutesOffset());
            sQLiteStatement.mo4745bindLong(8, sleepMainData.getSleepOutTimeMinutesOffset());
            sQLiteStatement.mo4745bindLong(9, sleepMainData.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(10, sleepMainData.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(11, sleepMainData.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(12, sleepMainData.getTotalREMSleepTime());
            sQLiteStatement.mo4745bindLong(13, sleepMainData.getTotalWakeTime());
            sQLiteStatement.mo4745bindLong(14, sleepMainData.getWakeCount());
            if (sleepMainData.getSleepUnitDataList() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, sleepMainData.getSleepUnitDataList());
            }
            sQLiteStatement.mo4745bindLong(16, sleepMainData.getSource());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepMainStat` (`ssoid`,`device_unique_id`,`date`,`sleep_3_hours_befor`,`sleep_in_timestamp`,`sleep_out_timestamp`,`sleep_in_minute`,`sleep_out_minute`,`total_sleep_time`,`total_deep_sleep_time`,`total_lightly_sleep_time`,`total_rem_time`,`total_wake_up_time`,`wake_count`,`sleep_unit_data`,`source`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<SleepMainData> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull SleepMainData sleepMainData) {
            if (sleepMainData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, sleepMainData.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, sleepMainData.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepMainStat` WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<SleepMainData> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull SleepMainData sleepMainData) {
            if (sleepMainData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, sleepMainData.getSsoid());
            }
            if (sleepMainData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, sleepMainData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, sleepMainData.getDate());
            sQLiteStatement.mo4745bindLong(4, sleepMainData.getSleep3HoursBeforeTime());
            sQLiteStatement.mo4745bindLong(5, sleepMainData.getSleepInTime());
            sQLiteStatement.mo4745bindLong(6, sleepMainData.getSleepOutTime());
            sQLiteStatement.mo4745bindLong(7, sleepMainData.getSleepInTimeMinutesOffset());
            sQLiteStatement.mo4745bindLong(8, sleepMainData.getSleepOutTimeMinutesOffset());
            sQLiteStatement.mo4745bindLong(9, sleepMainData.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(10, sleepMainData.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(11, sleepMainData.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(12, sleepMainData.getTotalREMSleepTime());
            sQLiteStatement.mo4745bindLong(13, sleepMainData.getTotalWakeTime());
            sQLiteStatement.mo4745bindLong(14, sleepMainData.getWakeCount());
            if (sleepMainData.getSleepUnitDataList() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, sleepMainData.getSleepUnitDataList());
            }
            sQLiteStatement.mo4745bindLong(16, sleepMainData.getSource());
            if (sleepMainData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, sleepMainData.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(18, sleepMainData.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepMainStat` SET `ssoid` = ?,`device_unique_id` = ?,`date` = ?,`sleep_3_hours_befor` = ?,`sleep_in_timestamp` = ?,`sleep_out_timestamp` = ?,`sleep_in_minute` = ?,`sleep_out_minute` = ?,`total_sleep_time` = ?,`total_deep_sleep_time` = ?,`total_lightly_sleep_time` = ?,`total_rem_time` = ?,`total_wake_up_time` = ?,`wake_count` = ?,`sleep_unit_data` = ?,`source` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public g1j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List b(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepMainStat where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_3_HOURS_BEFOR);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_MINUTE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_MINUTE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.WAKE_COUNT);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_UNIT_DATA);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i3 = columnIndexOrThrow14;
                ArrayList arrayList2 = arrayList;
                int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                int i7 = columnIndexOrThrow4;
                int i8 = columnIndexOrThrow5;
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow;
                int i11 = columnIndexOrThrow16;
                arrayList2.add(new SleepMainData(text, text2, i4, j, j2, sQLiteStatementPrepare.getLong(columnIndexOrThrow6), sQLiteStatementPrepare.getLong(columnIndexOrThrow7), sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i3), sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9), (int) sQLiteStatementPrepare.getLong(i11)));
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow = i10;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow5 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer c(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepMainStat where ssoid = ?");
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

    @Override // com.oplus.aiunit.vision.c1j
    public List<Long> a(final List<SleepMainData> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.e1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.h(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.c1j
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.f1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g1j.c(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.c1j
    public List<SleepMainData> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g1j.b(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List h(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
