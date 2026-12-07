package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBUserPreference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class z7o implements s7o {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBUserPreference> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBUserPreference> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBUserPreference> d = new c();

    public class a extends EntityInsertAdapter<DBUserPreference> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserPreference dBUserPreference) {
            sQLiteStatement.mo4745bindLong(1, dBUserPreference.getUserPreferenceId());
            if (dBUserPreference.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserPreference.getSsoid());
            }
            if (dBUserPreference.getKey() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBUserPreference.getKey());
            }
            if (dBUserPreference.getValue() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserPreference.getValue());
            }
            if (dBUserPreference.getModule() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBUserPreference.getModule());
            }
            sQLiteStatement.mo4745bindLong(6, dBUserPreference.getSyncStatus());
            sQLiteStatement.mo4745bindLong(7, dBUserPreference.getCreateTime());
            sQLiteStatement.mo4745bindLong(8, dBUserPreference.getModifiedTime());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBUserPreference` (`_id`,`ssoid`,`preference_key`,`preference_value`,`module`,`sync_status`,`create_time`,`modified_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBUserPreference> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserPreference dBUserPreference) {
            sQLiteStatement.mo4745bindLong(1, dBUserPreference.getUserPreferenceId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBUserPreference` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBUserPreference> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserPreference dBUserPreference) {
            sQLiteStatement.mo4745bindLong(1, dBUserPreference.getUserPreferenceId());
            if (dBUserPreference.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserPreference.getSsoid());
            }
            if (dBUserPreference.getKey() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBUserPreference.getKey());
            }
            if (dBUserPreference.getValue() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserPreference.getValue());
            }
            if (dBUserPreference.getModule() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBUserPreference.getModule());
            }
            sQLiteStatement.mo4745bindLong(6, dBUserPreference.getSyncStatus());
            sQLiteStatement.mo4745bindLong(7, dBUserPreference.getCreateTime());
            sQLiteStatement.mo4745bindLong(8, dBUserPreference.getModifiedTime());
            sQLiteStatement.mo4745bindLong(9, dBUserPreference.getUserPreferenceId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBUserPreference` SET `_id` = ?,`ssoid` = ?,`preference_key` = ?,`preference_value` = ?,`module` = ?,`sync_status` = ?,`create_time` = ?,`modified_time` = ? WHERE `_id` = ?";
        }
    }

    public z7o(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBUserPreference g(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBUserPreference where ssoid = ? and preference_key = ? order by modified_time desc limit 1");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preference_key");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preference_value");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "module");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            DBUserPreference dBUserPreference = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBUserPreference dBUserPreference2 = new DBUserPreference();
                dBUserPreference2.setUserPreferenceId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBUserPreference2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserPreference2.setKey(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBUserPreference2.setValue(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                dBUserPreference2.setModule(text);
                dBUserPreference2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBUserPreference2.setCreateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBUserPreference2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBUserPreference = dBUserPreference2;
            }
            sQLiteStatementPrepare.close();
            return dBUserPreference;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBUserPreference where ssoid = ? and module = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preference_key");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preference_value");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "module");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBUserPreference dBUserPreference = new DBUserPreference();
                dBUserPreference.setUserPreferenceId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBUserPreference.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserPreference.setKey(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBUserPreference.setValue(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                dBUserPreference.setModule(text);
                dBUserPreference.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBUserPreference.setCreateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBUserPreference.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                arrayList.add(dBUserPreference);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> m() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.s7o
    public List<Long> a(final List<DBUserPreference> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.y7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.o(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s7o
    public int b(final List<DBUserPreference> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.s7o
    public int c(final DBUserPreference dBUserPreference) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.t7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(dBUserPreference, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.s7o
    public Long d(final DBUserPreference dBUserPreference) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.u7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.n(dBUserPreference, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s7o
    public List<DBUserPreference> e(final String str, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z7o.k(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s7o
    public DBUserPreference f(final String str, final String str2) {
        return (DBUserPreference) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.v7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z7o.g(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long n(DBUserPreference dBUserPreference, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBUserPreference));
    }

    public final /* synthetic */ List o(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer p(DBUserPreference dBUserPreference, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBUserPreference));
    }

    public final /* synthetic */ Integer q(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
