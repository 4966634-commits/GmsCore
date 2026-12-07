package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class l19 implements b19 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHearingHealthStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHearingHealthStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHearingHealthStat> d = new c();

    public class a extends EntityInsertAdapter<DBHearingHealthStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHearingHealthStat dBHearingHealthStat) {
            if (dBHearingHealthStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHearingHealthStat.getSsoid());
            }
            if (dBHearingHealthStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHearingHealthStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBHearingHealthStat.getDate());
            if (dBHearingHealthStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHearingHealthStat.getTimezone());
            }
            sQLiteStatement.mo4744bindDouble(5, dBHearingHealthStat.getMaxValue());
            sQLiteStatement.mo4744bindDouble(6, dBHearingHealthStat.getMinValue());
            sQLiteStatement.mo4744bindDouble(7, dBHearingHealthStat.getAverageValue());
            sQLiteStatement.mo4744bindDouble(8, dBHearingHealthStat.getExposure());
            sQLiteStatement.mo4745bindLong(9, dBHearingHealthStat.getTotalDuration());
            if (dBHearingHealthStat.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHearingHealthStat.getExtension());
            }
            sQLiteStatement.mo4745bindLong(11, dBHearingHealthStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(12, dBHearingHealthStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBHearingHealthStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHearingHealthStatTable` (`ssoid`,`device_unique_id`,`date`,`timezone`,`max_value`,`min_value`,`average_value`,`exposure`,`total_duration`,`extension`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHearingHealthStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHearingHealthStat dBHearingHealthStat) {
            if (dBHearingHealthStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHearingHealthStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBHearingHealthStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHearingHealthStatTable` WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHearingHealthStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHearingHealthStat dBHearingHealthStat) {
            if (dBHearingHealthStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHearingHealthStat.getSsoid());
            }
            if (dBHearingHealthStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHearingHealthStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBHearingHealthStat.getDate());
            if (dBHearingHealthStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHearingHealthStat.getTimezone());
            }
            sQLiteStatement.mo4744bindDouble(5, dBHearingHealthStat.getMaxValue());
            sQLiteStatement.mo4744bindDouble(6, dBHearingHealthStat.getMinValue());
            sQLiteStatement.mo4744bindDouble(7, dBHearingHealthStat.getAverageValue());
            sQLiteStatement.mo4744bindDouble(8, dBHearingHealthStat.getExposure());
            sQLiteStatement.mo4745bindLong(9, dBHearingHealthStat.getTotalDuration());
            if (dBHearingHealthStat.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHearingHealthStat.getExtension());
            }
            sQLiteStatement.mo4745bindLong(11, dBHearingHealthStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(12, dBHearingHealthStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBHearingHealthStat.getUpdated());
            if (dBHearingHealthStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBHearingHealthStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(15, dBHearingHealthStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR REPLACE `DBHearingHealthStatTable` SET `ssoid` = ?,`device_unique_id` = ?,`date` = ?,`timezone` = ?,`max_value` = ?,`min_value` = ?,`average_value` = ?,`exposure` = ?,`total_duration` = ?,`extension` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public l19(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List i(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, '' as device_unique_id, date, timezone, total_duration, max_value, min_value, average_value, exposure, extension, sync_status, modified_timestamp, updated from DBHearingHealthStatTable where ssoid = ? and (sync_status = 0 or updated = 1) and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHearingHealthStat dBHearingHealthStat = new DBHearingHealthStat();
                String text = null;
                dBHearingHealthStat.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBHearingHealthStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHearingHealthStat.setDate((int) sQLiteStatementPrepare.getLong(2));
                dBHearingHealthStat.setTimezone(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBHearingHealthStat.setTotalDuration(sQLiteStatementPrepare.getLong(4));
                dBHearingHealthStat.setMaxValue(sQLiteStatementPrepare.getDouble(5));
                dBHearingHealthStat.setMinValue(sQLiteStatementPrepare.getDouble(6));
                dBHearingHealthStat.setAverageValue(sQLiteStatementPrepare.getDouble(7));
                dBHearingHealthStat.setExposure(sQLiteStatementPrepare.getDouble(8));
                if (!sQLiteStatementPrepare.isNull(9)) {
                    text = sQLiteStatementPrepare.getText(9);
                }
                dBHearingHealthStat.setExtension(text);
                dBHearingHealthStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(10));
                dBHearingHealthStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(11));
                dBHearingHealthStat.setUpdated((int) sQLiteStatementPrepare.getLong(12));
                arrayList.add(dBHearingHealthStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHearingHealthStatTable where ssoid = ?");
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

    public static /* synthetic */ DBHearingHealthStat k(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHearingHealthStatTable where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthStatTable.EXPOSURE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBHearingHealthStat dBHearingHealthStat = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBHearingHealthStat dBHearingHealthStat2 = new DBHearingHealthStat();
                dBHearingHealthStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHearingHealthStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHearingHealthStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBHearingHealthStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHearingHealthStat2.setMaxValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow5));
                dBHearingHealthStat2.setMinValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBHearingHealthStat2.setAverageValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBHearingHealthStat2.setExposure(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBHearingHealthStat2.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                dBHearingHealthStat2.setExtension(text);
                dBHearingHealthStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHearingHealthStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHearingHealthStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBHearingHealthStat = dBHearingHealthStat2;
            }
            sQLiteStatementPrepare.close();
            return dBHearingHealthStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List l(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i2 = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i2);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i2, r3.intValue());
                    }
                    i2++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthStatTable.EXPOSURE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHearingHealthStat dBHearingHealthStat = new DBHearingHealthStat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBHearingHealthStat.setSsoid(text);
                dBHearingHealthStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i3 = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBHearingHealthStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBHearingHealthStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHearingHealthStat.setMaxValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow5));
                dBHearingHealthStat.setMinValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBHearingHealthStat.setAverageValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBHearingHealthStat.setExposure(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBHearingHealthStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHearingHealthStat.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBHearingHealthStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHearingHealthStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHearingHealthStat.setUpdated((int) sQLiteStatementPrepare.getLong(i3));
                arrayList2.add(dBHearingHealthStat);
                arrayList = arrayList2;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List r(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHearingHealthStatTable where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_value");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_value");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHearingHealthStatTable.EXPOSURE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHearingHealthStat dBHearingHealthStat = new DBHearingHealthStat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBHearingHealthStat.setSsoid(text);
                dBHearingHealthStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i4 = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBHearingHealthStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBHearingHealthStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHearingHealthStat.setMaxValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow5));
                dBHearingHealthStat.setMinValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow6));
                dBHearingHealthStat.setAverageValue(sQLiteStatementPrepare.getDouble(columnIndexOrThrow7));
                dBHearingHealthStat.setExposure(sQLiteStatementPrepare.getDouble(columnIndexOrThrow8));
                dBHearingHealthStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHearingHealthStat.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBHearingHealthStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHearingHealthStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHearingHealthStat.setUpdated((int) sQLiteStatementPrepare.getLong(i4));
                arrayList2.add(dBHearingHealthStat);
                arrayList = arrayList2;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow = i3;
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
    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.b19
    public Long a(final DBHearingHealthStat dBHearingHealthStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.d19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(dBHearingHealthStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b19
    public int b(final List<DBHearingHealthStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.k19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.b19
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.h19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l19.j(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.b19
    public List<DBHearingHealthStat> d(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b19
    public List<DBHearingHealthStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l19.r(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b19
    public List<DBHearingHealthStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l19.i(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b19
    public List<DBHearingHealthStat> g(final String str, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBHearingHealthStatTable where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.j19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l19.l(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b19
    public int h(final DBHearingHealthStat dBHearingHealthStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.e19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(dBHearingHealthStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.b19
    public DBHearingHealthStat m(final String str, final int i) {
        return (DBHearingHealthStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l19.k(str, i, (SQLiteConnection) obj);
            }
        });
    }

    public final DBHearingHealthStat s(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_value");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_value");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHearingHealthStatTable.AVERAGE_VALUE);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHearingHealthStatTable.EXPOSURE);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBHearingHealthStat dBHearingHealthStat = new DBHearingHealthStat();
        if (columnIndex != -1) {
            dBHearingHealthStat.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBHearingHealthStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBHearingHealthStat.setDate((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBHearingHealthStat.setTimezone(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBHearingHealthStat.setMaxValue(sQLiteStatement.getDouble(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBHearingHealthStat.setMinValue(sQLiteStatement.getDouble(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBHearingHealthStat.setAverageValue(sQLiteStatement.getDouble(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBHearingHealthStat.setExposure(sQLiteStatement.getDouble(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBHearingHealthStat.setTotalDuration(sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBHearingHealthStat.setExtension(sQLiteStatement.isNull(columnIndex10) ? null : sQLiteStatement.getText(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBHearingHealthStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBHearingHealthStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBHearingHealthStat.setUpdated((int) sQLiteStatement.getLong(columnIndex13));
        }
        return dBHearingHealthStat;
    }

    public final /* synthetic */ List u(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(s(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long v(DBHearingHealthStat dBHearingHealthStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBHearingHealthStat));
    }

    public final /* synthetic */ Integer w(DBHearingHealthStat dBHearingHealthStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBHearingHealthStat));
    }

    public final /* synthetic */ Integer x(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
