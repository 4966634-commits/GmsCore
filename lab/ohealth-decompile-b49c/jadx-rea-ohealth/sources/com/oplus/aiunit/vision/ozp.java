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
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ozp implements wyp {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBWristTemperatureStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBWristTemperatureStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBWristTemperatureStat> d = new c();

    public class a extends EntityInsertAdapter<DBWristTemperatureStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBWristTemperatureStat dBWristTemperatureStat) {
            if (dBWristTemperatureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBWristTemperatureStat.getSsoid());
            }
            if (dBWristTemperatureStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBWristTemperatureStat.getDataClient());
            }
            if (dBWristTemperatureStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBWristTemperatureStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBWristTemperatureStat.getDate());
            if (dBWristTemperatureStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBWristTemperatureStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(6, dBWristTemperatureStat.getDayBaseLineWristTemperature());
            sQLiteStatement.mo4745bindLong(7, dBWristTemperatureStat.getConfidence());
            sQLiteStatement.mo4745bindLong(8, dBWristTemperatureStat.getWristTemperature());
            sQLiteStatement.mo4745bindLong(9, dBWristTemperatureStat.getMin());
            sQLiteStatement.mo4745bindLong(10, dBWristTemperatureStat.getMax());
            sQLiteStatement.mo4745bindLong(11, dBWristTemperatureStat.getSymptoms());
            sQLiteStatement.mo4745bindLong(12, dBWristTemperatureStat.getActions());
            sQLiteStatement.mo4745bindLong(13, dBWristTemperatureStat.getUpdateTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBWristTemperatureStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBWristTemperatureStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBWristTemperatureStat` (`ssoid`,`data_client`,`client_model`,`date`,`timezone`,`day_baseline_value`,`confidence`,`value`,`min_value`,`max_value`,`symptoms`,`actions`,`update_timestamp`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBWristTemperatureStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBWristTemperatureStat dBWristTemperatureStat) {
            if (dBWristTemperatureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBWristTemperatureStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBWristTemperatureStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBWristTemperatureStat` WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBWristTemperatureStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBWristTemperatureStat dBWristTemperatureStat) {
            if (dBWristTemperatureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBWristTemperatureStat.getSsoid());
            }
            if (dBWristTemperatureStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBWristTemperatureStat.getDataClient());
            }
            if (dBWristTemperatureStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBWristTemperatureStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBWristTemperatureStat.getDate());
            if (dBWristTemperatureStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBWristTemperatureStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(6, dBWristTemperatureStat.getDayBaseLineWristTemperature());
            sQLiteStatement.mo4745bindLong(7, dBWristTemperatureStat.getConfidence());
            sQLiteStatement.mo4745bindLong(8, dBWristTemperatureStat.getWristTemperature());
            sQLiteStatement.mo4745bindLong(9, dBWristTemperatureStat.getMin());
            sQLiteStatement.mo4745bindLong(10, dBWristTemperatureStat.getMax());
            sQLiteStatement.mo4745bindLong(11, dBWristTemperatureStat.getSymptoms());
            sQLiteStatement.mo4745bindLong(12, dBWristTemperatureStat.getActions());
            sQLiteStatement.mo4745bindLong(13, dBWristTemperatureStat.getUpdateTimestamp());
            sQLiteStatement.mo4745bindLong(14, dBWristTemperatureStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBWristTemperatureStat.getModifiedTimestamp());
            if (dBWristTemperatureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBWristTemperatureStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(17, dBWristTemperatureStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBWristTemperatureStat` SET `ssoid` = ?,`data_client` = ?,`client_model` = ?,`date` = ?,`timezone` = ?,`day_baseline_value` = ?,`confidence` = ?,`value` = ?,`min_value` = ?,`max_value` = ?,`symptoms` = ?,`actions` = ?,`update_timestamp` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public ozp(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWristTemperatureStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.DAY_BASELINE_VALUE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "confidence");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.ACTIONS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                int i7 = columnIndexOrThrow15;
                arrayList.add(new DBWristTemperatureStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i7)));
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow3 = i6;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer B(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBWristTemperatureStat where ssoid = ?");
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

    public static /* synthetic */ Integer D(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBWristTemperatureStat where ssoid = ?");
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

    public static /* synthetic */ Long E(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBWristTemperatureStat where ssoid = ?");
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

    public static /* synthetic */ Integer F(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBWristTemperatureStat where ssoid = ? and date >= ?");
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

    public static /* synthetic */ List G(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                }
                i++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.DAY_BASELINE_VALUE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "confidence");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.ACTIONS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                int i4 = columnIndexOrThrow15;
                arrayList.add(new DBWristTemperatureStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i4)));
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> J() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer r(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBWristTemperatureStat where ssoid = ? and date <= ?");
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

    public static /* synthetic */ List t(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, date, timezone, day_baseline_value, value, confidence, min_value, max_value, symptoms, actions, update_timestamp, sync_status, modified_timestamp from DBWristTemperatureStat where ssoid = ? and sync_status = 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                arrayList2.add(new DBWristTemperatureStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(13), sQLiteStatementPrepare.getLong(14)));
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

    public static /* synthetic */ DBWristTemperatureStat u(int i, String str, String str2, long j, long j2, String str3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select ssoid, ? as date, ? as timezone, data_client, client_model, min(value - base_line) as min_value, max(value - base_line) as max_value, confidence, 0 as day_baseline_value, 0 as value, 0 as symptoms, 0 as actions, 0 as update_timestamp, sync_status, 0 as modified_timestamp from DBWristTemperature where ssoid = ? and start_timestamp between ? and ? and confidence = 1 group by ? order by start_timestamp asc limit 1");
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j2);
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str3);
            }
            DBWristTemperatureStat dBWristTemperatureStat = null;
            if (sQLiteStatementPrepare.step()) {
                dBWristTemperatureStat = new DBWristTemperatureStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3), sQLiteStatementPrepare.isNull(4) ? null : sQLiteStatementPrepare.getText(4), (int) sQLiteStatementPrepare.getLong(1), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(5), (int) sQLiteStatementPrepare.getLong(6), (int) sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(13), sQLiteStatementPrepare.getLong(14));
            }
            sQLiteStatementPrepare.close();
            return dBWristTemperatureStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List x(String str, int i, int i2, String str2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWristTemperatureStat where ssoid = ? and date between ? and ? and data_client = ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str2);
            }
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.DAY_BASELINE_VALUE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "confidence");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.ACTIONS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                int i4 = columnIndexOrThrow;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow15;
                arrayList.add(new DBWristTemperatureStat(text, text2, sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i6)));
                columnIndexOrThrow = i4;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow2 = i5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List y(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWristTemperatureStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.DAY_BASELINE_VALUE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "confidence");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.ACTIONS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                int i6 = columnIndexOrThrow15;
                arrayList.add(new DBWristTemperatureStat(text, text2, text3, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(i6)));
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow3 = i5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBWristTemperatureStat z(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWristTemperatureStat where ssoid = ? and date = ?");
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
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.DAY_BASELINE_VALUE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "confidence");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "symptoms");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBWristTemperatureStat.ACTIONS);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBWristTemperatureStat dBWristTemperatureStat = null;
            if (sQLiteStatementPrepare.step()) {
                dBWristTemperatureStat = new DBWristTemperatureStat(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14), sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
            }
            sQLiteStatementPrepare.close();
            return dBWristTemperatureStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBWristTemperatureStat I(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBWristTemperatureStat.DAY_BASELINE_VALUE);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "confidence");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "value");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_value");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_value");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "symptoms");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBWristTemperatureStat.ACTIONS);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "update_timestamp");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text3 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        String text4 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        int i = columnIndex4 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex4);
        if (columnIndex5 != -1 && !sQLiteStatement.isNull(columnIndex5)) {
            text = sQLiteStatement.getText(columnIndex5);
        }
        return new DBWristTemperatureStat(text2, text3, text4, i, text, columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6), columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7), columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8), columnIndex9 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex9), columnIndex10 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex10), columnIndex11 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex11), columnIndex12 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex12), columnIndex13 == -1 ? 0L : sQLiteStatement.getLong(columnIndex13), columnIndex14 != -1 ? (int) sQLiteStatement.getLong(columnIndex14) : 0, columnIndex15 != -1 ? sQLiteStatement.getLong(columnIndex15) : 0L);
    }

    public final /* synthetic */ List K(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(I(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long L(DBWristTemperatureStat dBWristTemperatureStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBWristTemperatureStat));
    }

    public final /* synthetic */ List M(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer N(DBWristTemperatureStat dBWristTemperatureStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBWristTemperatureStat));
    }

    public final /* synthetic */ Integer O(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<Long> a(final List<DBWristTemperatureStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ezp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.M(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public int b(final List<DBWristTemperatureStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.zyp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.O(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.E(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.bzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.B(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public DBWristTemperatureStat e(final String str, final int i, final String str2, final long j, final long j2, final String str3) {
        return (DBWristTemperatureStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.czp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.u(i, str2, str, j, j2, str3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<DBWristTemperatureStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.t(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.D(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<DBWristTemperatureStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBWristTemperatureStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.G(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xyp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.F(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public int j(final DBWristTemperatureStat dBWristTemperatureStat) {
        dBWristTemperatureStat.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.N(dBWristTemperatureStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.r(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<DBWristTemperatureStat> l(final String str, final int i, final int i2, final int i3, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.x(str, i, i2, str2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public DBWristTemperatureStat m(final String str, final int i) {
        return (DBWristTemperatureStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.z(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<DBWristTemperatureStat> n(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yyp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.y(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<DBWristTemperatureStat> o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.K(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public List<DBWristTemperatureStat> p(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.azp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ozp.A(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wyp
    public long q(final DBWristTemperatureStat dBWristTemperatureStat) {
        dBWristTemperatureStat.getClass();
        return ((Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.izp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.L(dBWristTemperatureStat, (SQLiteConnection) obj);
            }
        })).longValue();
    }
}
