package com.oplus.aiunit.vision;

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
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ew1 implements pv1 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBBloodSugarStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBBloodSugarStat> c = new b();

    public class a extends EntityInsertAdapter<DBBloodSugarStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBBloodSugarStat dBBloodSugarStat) {
            if (dBBloodSugarStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodSugarStat.getSsoid());
            }
            if (dBBloodSugarStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodSugarStat.getDataClient());
            }
            if (dBBloodSugarStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodSugarStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBBloodSugarStat.getDate());
            if (dBBloodSugarStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBBloodSugarStat.getTimezone());
            }
            if (dBBloodSugarStat.getAverage() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4744bindDouble(6, dBBloodSugarStat.getAverage().doubleValue());
            }
            if (dBBloodSugarStat.getMin() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4744bindDouble(7, dBBloodSugarStat.getMin().doubleValue());
            }
            if (dBBloodSugarStat.getMax() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4744bindDouble(8, dBBloodSugarStat.getMax().doubleValue());
            }
            sQLiteStatement.mo4745bindLong(9, dBBloodSugarStat.getWarningCounts());
            sQLiteStatement.mo4745bindLong(10, dBBloodSugarStat.getHighCounts());
            sQLiteStatement.mo4745bindLong(11, dBBloodSugarStat.getNormalCounts());
            sQLiteStatement.mo4745bindLong(12, dBBloodSugarStat.getLowCounts());
            sQLiteStatement.mo4745bindLong(13, dBBloodSugarStat.getNormalPercent());
            sQLiteStatement.mo4744bindDouble(14, dBBloodSugarStat.getLowThreshold());
            sQLiteStatement.mo4744bindDouble(15, dBBloodSugarStat.getHighThreshold());
            sQLiteStatement.mo4745bindLong(16, dBBloodSugarStat.getGoalAchieved());
            sQLiteStatement.mo4745bindLong(17, dBBloodSugarStat.getDeviceActiveTime());
            sQLiteStatement.mo4745bindLong(18, dBBloodSugarStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(19, dBBloodSugarStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBBloodSugarStat` (`ssoid`,`data_client`,`client_model`,`date`,`timezone`,`avg_value`,`min_value`,`max_value`,`warning_counts`,`high_counts`,`normal_counts`,`low_counts`,`normal_percent`,`low_threshold`,`high_threshold`,`goal_achieved`,`device_active_timestamp`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBBloodSugarStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBBloodSugarStat dBBloodSugarStat) {
            if (dBBloodSugarStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodSugarStat.getSsoid());
            }
            if (dBBloodSugarStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodSugarStat.getDataClient());
            }
            if (dBBloodSugarStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodSugarStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBBloodSugarStat.getDate());
            if (dBBloodSugarStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBBloodSugarStat.getTimezone());
            }
            if (dBBloodSugarStat.getAverage() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4744bindDouble(6, dBBloodSugarStat.getAverage().doubleValue());
            }
            if (dBBloodSugarStat.getMin() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4744bindDouble(7, dBBloodSugarStat.getMin().doubleValue());
            }
            if (dBBloodSugarStat.getMax() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4744bindDouble(8, dBBloodSugarStat.getMax().doubleValue());
            }
            sQLiteStatement.mo4745bindLong(9, dBBloodSugarStat.getWarningCounts());
            sQLiteStatement.mo4745bindLong(10, dBBloodSugarStat.getHighCounts());
            sQLiteStatement.mo4745bindLong(11, dBBloodSugarStat.getNormalCounts());
            sQLiteStatement.mo4745bindLong(12, dBBloodSugarStat.getLowCounts());
            sQLiteStatement.mo4745bindLong(13, dBBloodSugarStat.getNormalPercent());
            sQLiteStatement.mo4744bindDouble(14, dBBloodSugarStat.getLowThreshold());
            sQLiteStatement.mo4744bindDouble(15, dBBloodSugarStat.getHighThreshold());
            sQLiteStatement.mo4745bindLong(16, dBBloodSugarStat.getGoalAchieved());
            sQLiteStatement.mo4745bindLong(17, dBBloodSugarStat.getDeviceActiveTime());
            sQLiteStatement.mo4745bindLong(18, dBBloodSugarStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(19, dBBloodSugarStat.getModifiedTimestamp());
            if (dBBloodSugarStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBBloodSugarStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(21, dBBloodSugarStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBBloodSugarStat` SET `ssoid` = ?,`data_client` = ?,`client_model` = ?,`date` = ?,`timezone` = ?,`avg_value` = ?,`min_value` = ?,`max_value` = ?,`warning_counts` = ?,`high_counts` = ?,`normal_counts` = ?,`low_counts` = ?,`normal_percent` = ?,`low_threshold` = ?,`high_threshold` = ?,`goal_achieved` = ?,`device_active_timestamp` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public ew1(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @NonNull
    public static List<Class<?>> D() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBBloodSugarStat where ssoid = ?");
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

    public static /* synthetic */ Long q(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_Timestamp) from DBBloodSugarStat where ssoid = ?");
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

    public static /* synthetic */ List r(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        String text;
        int i3;
        int i4;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodSugarStat where ssoid = ? and date between ? and ? and max_value > 0");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.AVG);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.WARNING_COUNTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_COUNTS);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_COUNTS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_COUNTS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_PERCENT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_THRESHOLD);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_THRESHOLD);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.GOAL_ACHIEVED);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = null;
                    i4 = columnIndexOrThrow2;
                    i3 = columnIndexOrThrow3;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow2;
                }
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow;
                int i7 = columnIndexOrThrow16;
                columnIndexOrThrow16 = i7;
                int i8 = columnIndexOrThrow18;
                int i9 = columnIndexOrThrow19;
                arrayList.add(new DBBloodSugarStat(text2, text3, text, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6)), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7)), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8)), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), sQLiteStatementPrepare.getDouble(columnIndexOrThrow14), sQLiteStatementPrepare.getDouble(i5), (int) sQLiteStatementPrepare.getLong(i7), sQLiteStatementPrepare.getLong(columnIndexOrThrow17), (int) sQLiteStatementPrepare.getLong(i8), sQLiteStatementPrepare.getLong(i9)));
                columnIndexOrThrow18 = i8;
                columnIndexOrThrow19 = i9;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow = i6;
                columnIndexOrThrow15 = i5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List s(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, date, timezone, avg_value, min_value, max_value, warning_counts, high_counts, normal_counts, low_counts, normal_percent, low_threshold, high_threshold, goal_achieved, device_active_timestamp, sync_status, modified_timestamp  from DBBloodSugarStat where ssoid = ? and sync_status = 0 and date between ? and ? and max_value > 0 order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        int i5 = 1;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int i6 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            int i7 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            int i8 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int i9 = 6;
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new DBBloodSugarStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7), sQLiteStatementPrepare.isNull(i8) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i8)), sQLiteStatementPrepare.isNull(i9) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(i9)), sQLiteStatementPrepare.isNull(7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(7)), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), (int) sQLiteStatementPrepare.getLong(12), sQLiteStatementPrepare.getDouble(13), sQLiteStatementPrepare.getDouble(14), (int) sQLiteStatementPrepare.getLong(15), sQLiteStatementPrepare.getLong(16), (int) sQLiteStatementPrepare.getLong(17), sQLiteStatementPrepare.getLong(18)));
                arrayList = arrayList2;
                i5 = 1;
                i6 = 3;
                i7 = 4;
                i8 = 5;
                i9 = 6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer t(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBBloodSugarStat where ssoid = ? and date <= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer v(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBBloodSugarStat where ssoid = ? and date >= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        int i2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i3 = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i3);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i3, r3.intValue());
                }
                i3++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.AVG);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.WARNING_COUNTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_COUNTS);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_COUNTS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_COUNTS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_PERCENT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_THRESHOLD);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_THRESHOLD);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.GOAL_ACHIEVED);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = null;
                    i2 = columnIndexOrThrow2;
                    i = columnIndexOrThrow3;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                    i = columnIndexOrThrow3;
                    i2 = columnIndexOrThrow2;
                }
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow;
                int i6 = columnIndexOrThrow16;
                columnIndexOrThrow16 = i6;
                int i7 = columnIndexOrThrow18;
                int i8 = columnIndexOrThrow19;
                arrayList.add(new DBBloodSugarStat(text2, text3, text, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6)), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7)), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8)), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), sQLiteStatementPrepare.getDouble(columnIndexOrThrow14), sQLiteStatementPrepare.getDouble(i4), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.getLong(columnIndexOrThrow17), (int) sQLiteStatementPrepare.getLong(i7), sQLiteStatementPrepare.getLong(i8)));
                columnIndexOrThrow18 = i7;
                columnIndexOrThrow19 = i8;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i;
                columnIndexOrThrow = i5;
                columnIndexOrThrow15 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBBloodSugarStat x(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodSugarStat where ssoid = ? and date <= ? order by date desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.AVG);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.WARNING_COUNTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_COUNTS);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_COUNTS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_COUNTS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_PERCENT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_THRESHOLD);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_THRESHOLD);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.GOAL_ACHIEVED);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBBloodSugarStat dBBloodSugarStat = null;
            if (sQLiteStatementPrepare.step()) {
                dBBloodSugarStat = new DBBloodSugarStat(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6)), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7)), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8)), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), sQLiteStatementPrepare.getDouble(columnIndexOrThrow14), sQLiteStatementPrepare.getDouble(columnIndexOrThrow15), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16), sQLiteStatementPrepare.getLong(columnIndexOrThrow17), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18), sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
            }
            sQLiteStatementPrepare.close();
            return dBBloodSugarStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBBloodSugarStat y(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodSugarStat where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.AVG);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.WARNING_COUNTS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_COUNTS);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_COUNTS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_COUNTS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.NORMAL_PERCENT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.LOW_THRESHOLD);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.HIGH_THRESHOLD);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.GOAL_ACHIEVED);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBBloodSugarStat dBBloodSugarStat = null;
            if (sQLiteStatementPrepare.step()) {
                dBBloodSugarStat = new DBBloodSugarStat(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6)), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7)), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Double.valueOf(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8)), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), sQLiteStatementPrepare.getDouble(columnIndexOrThrow14), sQLiteStatementPrepare.getDouble(columnIndexOrThrow15), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16), sQLiteStatementPrepare.getLong(columnIndexOrThrow17), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18), sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
            }
            sQLiteStatementPrepare.close();
            return dBBloodSugarStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBBloodSugarStat C(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.AVG);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_value");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_value");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.WARNING_COUNTS);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.HIGH_COUNTS);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.NORMAL_COUNTS);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.LOW_COUNTS);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.NORMAL_PERCENT);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.LOW_THRESHOLD);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.HIGH_THRESHOLD);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.GOAL_ACHIEVED);
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBBloodSugarStat.DEVICE_ACTIVE_TIMESTAMP);
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        Double dValueOf = null;
        String text = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text2 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        String text3 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        int i = columnIndex4 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex4);
        String text4 = (columnIndex5 == -1 || sQLiteStatement.isNull(columnIndex5)) ? null : sQLiteStatement.getText(columnIndex5);
        Double dValueOf2 = (columnIndex6 == -1 || sQLiteStatement.isNull(columnIndex6)) ? null : Double.valueOf(sQLiteStatement.getDouble(columnIndex6));
        Double dValueOf3 = (columnIndex7 == -1 || sQLiteStatement.isNull(columnIndex7)) ? null : Double.valueOf(sQLiteStatement.getDouble(columnIndex7));
        if (columnIndex8 != -1 && !sQLiteStatement.isNull(columnIndex8)) {
            dValueOf = Double.valueOf(sQLiteStatement.getDouble(columnIndex8));
        }
        Double d = dValueOf;
        int i2 = columnIndex9 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex9);
        int i3 = columnIndex10 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex10);
        int i4 = columnIndex11 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex11);
        int i5 = columnIndex12 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex12);
        int i6 = columnIndex13 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex13);
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        double d3 = columnIndex14 == -1 ? 0.0d : sQLiteStatement.getDouble(columnIndex14);
        if (columnIndex15 != -1) {
            d2 = sQLiteStatement.getDouble(columnIndex15);
        }
        return new DBBloodSugarStat(text, text2, text3, i, text4, dValueOf2, dValueOf3, d, i2, i3, i4, i5, i6, d3, d2, columnIndex16 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex16), columnIndex17 == -1 ? 0L : sQLiteStatement.getLong(columnIndex17), columnIndex18 != -1 ? (int) sQLiteStatement.getLong(columnIndex18) : 0, columnIndex19 != -1 ? sQLiteStatement.getLong(columnIndex19) : 0L);
    }

    public final /* synthetic */ List E(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(C(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long F(DBBloodSugarStat dBBloodSugarStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBBloodSugarStat));
    }

    public final /* synthetic */ List G(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer H(DBBloodSugarStat dBBloodSugarStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBBloodSugarStat));
    }

    public final /* synthetic */ Integer I(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.pv1
    public List<Long> a(final List<DBBloodSugarStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.G(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public int b(final List<DBBloodSugarStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cw1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pv1
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.q(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.pv1
    public List<DBBloodSugarStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.aw1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.r(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public List<DBBloodSugarStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.s(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.h(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pv1
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.v(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pv1
    public List<DBBloodSugarStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dw1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.t(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pv1
    public List<DBBloodSugarStat> l(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBBloodSugarStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bw1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.w(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public DBBloodSugarStat m(final String str, final int i) {
        return (DBBloodSugarStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.y(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public int n(final DBBloodSugarStat dBBloodSugarStat) {
        dBBloodSugarStat.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.yv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(dBBloodSugarStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pv1
    public DBBloodSugarStat o(final String str, final int i) {
        return (DBBloodSugarStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ew1.x(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pv1
    public long p(final DBBloodSugarStat dBBloodSugarStat) {
        dBBloodSugarStat.getClass();
        return ((Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rv1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.F(dBBloodSugarStat, (SQLiteConnection) obj);
            }
        })).longValue();
    }
}
