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
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class iug implements ytg {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBRelaxStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBRelaxStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBRelaxStat> d = new c();

    public class a extends EntityInsertAdapter<DBRelaxStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRelaxStat dBRelaxStat) {
            sQLiteStatement.mo4745bindLong(1, dBRelaxStat.getRelaxStatDataId());
            if (dBRelaxStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRelaxStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBRelaxStat.getDate());
            if (dBRelaxStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBRelaxStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(5, dBRelaxStat.getType());
            sQLiteStatement.mo4745bindLong(6, dBRelaxStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(7, dBRelaxStat.getTotalCounts());
            if (dBRelaxStat.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBRelaxStat.getExtension());
            }
            sQLiteStatement.mo4745bindLong(9, dBRelaxStat.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBRelaxStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBRelaxStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBRelaxStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBRelaxStat` (`_id`,`ssoid`,`date`,`timezone`,`type`,`total_duration`,`total_counts`,`extension`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBRelaxStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRelaxStat dBRelaxStat) {
            sQLiteStatement.mo4745bindLong(1, dBRelaxStat.getRelaxStatDataId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBRelaxStat` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBRelaxStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRelaxStat dBRelaxStat) {
            sQLiteStatement.mo4745bindLong(1, dBRelaxStat.getRelaxStatDataId());
            if (dBRelaxStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRelaxStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBRelaxStat.getDate());
            if (dBRelaxStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBRelaxStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(5, dBRelaxStat.getType());
            sQLiteStatement.mo4745bindLong(6, dBRelaxStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(7, dBRelaxStat.getTotalCounts());
            if (dBRelaxStat.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBRelaxStat.getExtension());
            }
            sQLiteStatement.mo4745bindLong(9, dBRelaxStat.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBRelaxStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBRelaxStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBRelaxStat.getUpdated());
            sQLiteStatement.mo4745bindLong(13, dBRelaxStat.getRelaxStatDataId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBRelaxStat` SET `_id` = ?,`ssoid` = ?,`date` = ?,`timezone` = ?,`type` = ?,`total_duration` = ?,`total_counts` = ?,`extension` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public iug(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List h(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRelaxStat where ssoid = ? and date between ? and ? order by date desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBRelaxStat dBRelaxStat = new DBRelaxStat();
                int i3 = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                dBRelaxStat.setRelaxStatDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBRelaxStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRelaxStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBRelaxStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBRelaxStat.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRelaxStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBRelaxStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBRelaxStat.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBRelaxStat.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBRelaxStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBRelaxStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                columnIndexOrThrow12 = i3;
                dBRelaxStat.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList2.add(dBRelaxStat);
                arrayList = arrayList2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBRelaxStat where ssoid = ?");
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

    public static /* synthetic */ List n(String str, String str2, int i, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                Iterator it = list.iterator();
                int i2 = 3;
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i2);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i2, r1.intValue());
                    }
                    i2++;
                }
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBRelaxStat dBRelaxStat = new DBRelaxStat();
                dBRelaxStat.setRelaxStatDataId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBRelaxStat.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBRelaxStat.setType((int) sQLiteStatementPrepare.getLong(2));
                dBRelaxStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(3));
                dBRelaxStat.setTimezone(sQLiteStatementPrepare.isNull(4) ? null : sQLiteStatementPrepare.getText(4));
                dBRelaxStat.setDisplay((int) sQLiteStatementPrepare.getLong(5));
                if (!sQLiteStatementPrepare.isNull(6)) {
                    text = sQLiteStatementPrepare.getText(6);
                }
                dBRelaxStat.setExtension(text);
                dBRelaxStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(7));
                dBRelaxStat.setUpdated((int) sQLiteStatementPrepare.getLong(8));
                dBRelaxStat.setDate((int) sQLiteStatementPrepare.getLong(9));
                dBRelaxStat.setTotalDuration(sQLiteStatementPrepare.getLong(10));
                dBRelaxStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(11));
                arrayList.add(dBRelaxStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBRelaxStat q(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        DBRelaxStat dBRelaxStat;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRelaxStat where ssoid = ? and type = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            if (sQLiteStatementPrepare.step()) {
                DBRelaxStat dBRelaxStat2 = new DBRelaxStat();
                dBRelaxStat2.setRelaxStatDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBRelaxStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRelaxStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBRelaxStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBRelaxStat2.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRelaxStat2.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBRelaxStat2.setTotalCounts((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBRelaxStat2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBRelaxStat2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBRelaxStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBRelaxStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBRelaxStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBRelaxStat = dBRelaxStat2;
            } else {
                dBRelaxStat = null;
            }
            sQLiteStatementPrepare.close();
            return dBRelaxStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List r(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, ssoid, date, timezone, type, total_duration, total_counts, extension, display,sync_status, modified_timestamp, updated from DBRelaxStat where ssoid = ? and date between ? and ? order by date desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBRelaxStat dBRelaxStat = new DBRelaxStat();
                dBRelaxStat.setRelaxStatDataId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBRelaxStat.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBRelaxStat.setDate((int) sQLiteStatementPrepare.getLong(2));
                dBRelaxStat.setTimezone(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBRelaxStat.setType((int) sQLiteStatementPrepare.getLong(4));
                dBRelaxStat.setTotalDuration(sQLiteStatementPrepare.getLong(5));
                dBRelaxStat.setTotalCounts((int) sQLiteStatementPrepare.getLong(6));
                if (!sQLiteStatementPrepare.isNull(7)) {
                    text = sQLiteStatementPrepare.getText(7);
                }
                dBRelaxStat.setExtension(text);
                dBRelaxStat.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBRelaxStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(9));
                dBRelaxStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(10));
                dBRelaxStat.setUpdated((int) sQLiteStatementPrepare.getLong(11));
                arrayList.add(dBRelaxStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ytg
    public List<DBRelaxStat> a(final String str, final int i, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select 0 as _id,  ssoid, type, sync_status, timezone, display, extension, 0 as modified_timestamp, updated, date, sum(total_duration) as total_duration, sum(total_counts) as total_counts from DBRelaxStat where ssoid = ");
        sb.append("?");
        sb.append(" and date = ");
        sb.append("?");
        sb.append(" and type in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and display != 2 group by date order by date desc limit 1");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iug.n(string, str, i, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytg
    public int b(final DBRelaxStat dBRelaxStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(dBRelaxStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ytg
    public int c(final DBRelaxStat dBRelaxStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(dBRelaxStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ytg
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iug.m(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ytg
    public List<DBRelaxStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iug.h(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytg
    public Long f(final DBRelaxStat dBRelaxStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.aug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(dBRelaxStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytg
    public DBRelaxStat j(final String str, final int i, final int i2) {
        return (DBRelaxStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.eug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iug.q(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytg
    public List<DBRelaxStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iug.r(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ytg
    public List<DBRelaxStat> o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ztg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    public final DBRelaxStat s(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "type");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBRelaxStat dBRelaxStat = new DBRelaxStat();
        if (columnIndex != -1) {
            dBRelaxStat.setRelaxStatDataId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBRelaxStat.setSsoid(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBRelaxStat.setDate((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBRelaxStat.setTimezone(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBRelaxStat.setType((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBRelaxStat.setTotalDuration(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBRelaxStat.setTotalCounts((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBRelaxStat.setExtension(sQLiteStatement.isNull(columnIndex8) ? null : sQLiteStatement.getText(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBRelaxStat.setDisplay((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBRelaxStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBRelaxStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBRelaxStat.setUpdated((int) sQLiteStatement.getLong(columnIndex12));
        }
        return dBRelaxStat;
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

    public final /* synthetic */ Integer v(DBRelaxStat dBRelaxStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBRelaxStat));
    }

    public final /* synthetic */ Long w(DBRelaxStat dBRelaxStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBRelaxStat));
    }

    public final /* synthetic */ Integer x(DBRelaxStat dBRelaxStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBRelaxStat));
    }
}
