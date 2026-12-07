package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class o6o implements g6o {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBUserGoalInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBUserGoalInfo> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBUserGoalInfo> d = new c();

    public class a extends EntityInsertAdapter<DBUserGoalInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserGoalInfo dBUserGoalInfo) {
            sQLiteStatement.mo4745bindLong(1, dBUserGoalInfo.getGoalInfoId());
            if (dBUserGoalInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserGoalInfo.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBUserGoalInfo.getType());
            if (dBUserGoalInfo.getValue() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserGoalInfo.getValue());
            }
            sQLiteStatement.mo4745bindLong(5, dBUserGoalInfo.getDeadLine());
            sQLiteStatement.mo4745bindLong(6, dBUserGoalInfo.getSyncStatus());
            sQLiteStatement.mo4745bindLong(7, dBUserGoalInfo.getModifiedTime());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBUserGoalInfo` (`_id`,`ssoid`,`type`,`value`,`dead_line`,`sync_status`,`modified_time`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBUserGoalInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserGoalInfo dBUserGoalInfo) {
            sQLiteStatement.mo4745bindLong(1, dBUserGoalInfo.getGoalInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBUserGoalInfo` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBUserGoalInfo> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserGoalInfo dBUserGoalInfo) {
            sQLiteStatement.mo4745bindLong(1, dBUserGoalInfo.getGoalInfoId());
            if (dBUserGoalInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserGoalInfo.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(3, dBUserGoalInfo.getType());
            if (dBUserGoalInfo.getValue() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserGoalInfo.getValue());
            }
            sQLiteStatement.mo4745bindLong(5, dBUserGoalInfo.getDeadLine());
            sQLiteStatement.mo4745bindLong(6, dBUserGoalInfo.getSyncStatus());
            sQLiteStatement.mo4745bindLong(7, dBUserGoalInfo.getModifiedTime());
            sQLiteStatement.mo4745bindLong(8, dBUserGoalInfo.getGoalInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBUserGoalInfo` SET `_id` = ?,`ssoid` = ?,`type` = ?,`value` = ?,`dead_line` = ?,`sync_status` = ?,`modified_time` = ? WHERE `_id` = ?";
        }
    }

    public o6o(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List c(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r13.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dead_line");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBUserGoalInfo dBUserGoalInfo = new DBUserGoalInfo();
                dBUserGoalInfo.setGoalInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBUserGoalInfo.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserGoalInfo.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBUserGoalInfo.setValue(text);
                dBUserGoalInfo.setDeadLine((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBUserGoalInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBUserGoalInfo.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                arrayList.add(dBUserGoalInfo);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBUserGoalInfo h(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBUserGoalInfo where ssoid = ? and type = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dead_line");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            DBUserGoalInfo dBUserGoalInfo = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBUserGoalInfo dBUserGoalInfo2 = new DBUserGoalInfo();
                dBUserGoalInfo2.setGoalInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBUserGoalInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserGoalInfo2.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBUserGoalInfo2.setValue(text);
                dBUserGoalInfo2.setDeadLine((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBUserGoalInfo2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBUserGoalInfo2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBUserGoalInfo = dBUserGoalInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBUserGoalInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List i(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBUserGoalInfo where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "dead_line");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBUserGoalInfo dBUserGoalInfo = new DBUserGoalInfo();
                dBUserGoalInfo.setGoalInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBUserGoalInfo.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserGoalInfo.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBUserGoalInfo.setValue(text);
                dBUserGoalInfo.setDeadLine((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBUserGoalInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBUserGoalInfo.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                arrayList.add(dBUserGoalInfo);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> n() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.g6o
    public List<Long> a(final List<DBUserGoalInfo> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.h6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.g6o
    public int b(final List<DBUserGoalInfo> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.n6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.g6o
    public List<DBUserGoalInfo> d(final String str, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBUserGoalInfo where ssoid = ");
        sb.append("?");
        sb.append(" and type in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o6o.c(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.g6o
    public DBUserGoalInfo e(final String str, final int i) {
        return (DBUserGoalInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.l6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o6o.h(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.g6o
    public int f(final DBUserGoalInfo dBUserGoalInfo) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.j6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(dBUserGoalInfo, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.g6o
    public Long g(final DBUserGoalInfo dBUserGoalInfo) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.k6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.o(dBUserGoalInfo, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long o(DBUserGoalInfo dBUserGoalInfo, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBUserGoalInfo));
    }

    public final /* synthetic */ List p(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer q(DBUserGoalInfo dBUserGoalInfo, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBUserGoalInfo));
    }

    @Override // com.oplus.aiunit.vision.g6o
    public List<DBUserGoalInfo> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.m6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o6o.i(str, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer r(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
