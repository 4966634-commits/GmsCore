package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class jx8 implements ex8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHealthIndicatorFocus> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHealthIndicatorFocus> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHealthIndicatorFocus> d = new c();

    public class a extends EntityInsertAdapter<DBHealthIndicatorFocus> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthIndicatorFocus dBHealthIndicatorFocus) {
            if (dBHealthIndicatorFocus.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthIndicatorFocus.getSsoid());
            }
            if (dBHealthIndicatorFocus.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthIndicatorFocus.getIndicatorName());
            }
            if (dBHealthIndicatorFocus.getIndicatorDetail() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthIndicatorFocus.getIndicatorDetail());
            }
            if (dBHealthIndicatorFocus.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthIndicatorFocus.getOwner());
            }
            if (dBHealthIndicatorFocus.getSummary() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthIndicatorFocus.getSummary());
            }
            sQLiteStatement.mo4745bindLong(6, dBHealthIndicatorFocus.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBHealthIndicatorFocus.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBHealthIndicatorFocus.getUpdated());
            sQLiteStatement.mo4745bindLong(9, dBHealthIndicatorFocus.getDeleted());
            sQLiteStatement.mo4745bindLong(10, dBHealthIndicatorFocus.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthIndicatorFocus` (`ssoid`,`indicator_name`,`indicator_detail`,`owner`,`indicator_summary`,`data_created_timestamp`,`sync_status`,`updated`,`deleted`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHealthIndicatorFocus> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthIndicatorFocus dBHealthIndicatorFocus) {
            if (dBHealthIndicatorFocus.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthIndicatorFocus.getSsoid());
            }
            if (dBHealthIndicatorFocus.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthIndicatorFocus.getIndicatorName());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthIndicatorFocus` WHERE `ssoid` = ? AND `indicator_name` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHealthIndicatorFocus> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthIndicatorFocus dBHealthIndicatorFocus) {
            if (dBHealthIndicatorFocus.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthIndicatorFocus.getSsoid());
            }
            if (dBHealthIndicatorFocus.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthIndicatorFocus.getIndicatorName());
            }
            if (dBHealthIndicatorFocus.getIndicatorDetail() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthIndicatorFocus.getIndicatorDetail());
            }
            if (dBHealthIndicatorFocus.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthIndicatorFocus.getOwner());
            }
            if (dBHealthIndicatorFocus.getSummary() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthIndicatorFocus.getSummary());
            }
            sQLiteStatement.mo4745bindLong(6, dBHealthIndicatorFocus.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBHealthIndicatorFocus.getSyncStatus());
            sQLiteStatement.mo4745bindLong(8, dBHealthIndicatorFocus.getUpdated());
            sQLiteStatement.mo4745bindLong(9, dBHealthIndicatorFocus.getDeleted());
            sQLiteStatement.mo4745bindLong(10, dBHealthIndicatorFocus.getModifiedTimestamp());
            if (dBHealthIndicatorFocus.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthIndicatorFocus.getSsoid());
            }
            if (dBHealthIndicatorFocus.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHealthIndicatorFocus.getIndicatorName());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthIndicatorFocus` SET `ssoid` = ?,`indicator_name` = ?,`indicator_detail` = ?,`owner` = ?,`indicator_summary` = ?,`data_created_timestamp` = ?,`sync_status` = ?,`updated` = ?,`deleted` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `indicator_name` = ?";
        }
    }

    public jx8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List e(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM DBHealthIndicatorFocus WHERE ssoid= ? AND (updated=1 OR sync_status=0) limit ? OFFSET ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "indicator_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorFocus.INDICATOR_DETAIL);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorFocus.INDICATOR_SUMMARY);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                arrayList.add(new DBHealthIndicatorFocus(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List f(String str, String str2, String str3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n    SELECT * FROM DBHealthIndicatorFocus\n    WHERE ssoid = ? \n    AND (? IS NULL OR indicator_name = ?) \n    AND (? IS NULL OR owner = ?) \n    AND deleted=0\n    ORDER BY data_created_timestamp DESC,modified_timestamp DESC\n    ");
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
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str3);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str3);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "indicator_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorFocus.INDICATOR_DETAIL);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorFocus.INDICATOR_SUMMARY);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                arrayList.add(new DBHealthIndicatorFocus(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                columnIndexOrThrow = i;
                columnIndexOrThrow2 = i2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHealthIndicatorFocus where ssoid = ? ");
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

    @NonNull
    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ex8
    public List<Long> a(final List<DBHealthIndicatorFocus> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.gx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.j(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ex8
    public List<DBHealthIndicatorFocus> b(final String str, final String str2, final String str3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jx8.f(str, str2, str3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ex8
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jx8.g(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ex8
    public List<DBHealthIndicatorFocus> d(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ix8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jx8.e(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List j(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
