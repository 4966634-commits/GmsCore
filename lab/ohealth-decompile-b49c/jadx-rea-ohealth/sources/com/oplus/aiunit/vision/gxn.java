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
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import com.heytap.databaseengineservice.db.table.snore.DBTypicalFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class gxn implements bxn {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBTypicalFragment> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBTypicalFragment> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBTypicalFragment> d = new c();

    public class a extends EntityInsertAdapter<DBTypicalFragment> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTypicalFragment dBTypicalFragment) {
            if (dBTypicalFragment.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTypicalFragment.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBTypicalFragment.getDate());
            if (dBTypicalFragment.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBTypicalFragment.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(4, dBTypicalFragment.getSnoreBeginUnix());
            sQLiteStatement.mo4745bindLong(5, dBTypicalFragment.getSnoreEndUnix());
            sQLiteStatement.mo4745bindLong(6, dBTypicalFragment.getSpo2BeginUnix());
            sQLiteStatement.mo4745bindLong(7, dBTypicalFragment.getSpo2EndUnix());
            sQLiteStatement.mo4745bindLong(8, dBTypicalFragment.getMode());
            sQLiteStatement.mo4745bindLong(9, dBTypicalFragment.getWeighted());
            sQLiteStatement.mo4745bindLong(10, dBTypicalFragment.getSnoreNum());
            if (dBTypicalFragment.getSnoreMaxDb() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4744bindDouble(11, dBTypicalFragment.getSnoreMaxDb().floatValue());
            }
            if (dBTypicalFragment.getSnoreMinDb() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4744bindDouble(12, dBTypicalFragment.getSnoreMinDb().floatValue());
            }
            sQLiteStatement.mo4745bindLong(13, dBTypicalFragment.getSource());
            if (dBTypicalFragment.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBTypicalFragment.getExtension());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBTypicalFragment` (`ssoid`,`date`,`timezone`,`snore_start_timestamp`,`snore_end_timestamp`,`spo2_start_time`,`spo2_end_time`,`mode`,`weighted`,`snore_num`,`snore_max_db`,`snore_min_db`,`source`,`extension`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBTypicalFragment> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTypicalFragment dBTypicalFragment) {
            if (dBTypicalFragment.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTypicalFragment.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBTypicalFragment.getMode());
            sQLiteStatement.mo4745bindLong(3, dBTypicalFragment.getSnoreBeginUnix());
            sQLiteStatement.mo4745bindLong(4, dBTypicalFragment.getSpo2BeginUnix());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBTypicalFragment` WHERE `ssoid` = ? AND `mode` = ? AND `snore_start_timestamp` = ? AND `spo2_start_time` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBTypicalFragment> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBTypicalFragment dBTypicalFragment) {
            if (dBTypicalFragment.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBTypicalFragment.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBTypicalFragment.getDate());
            if (dBTypicalFragment.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBTypicalFragment.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(4, dBTypicalFragment.getSnoreBeginUnix());
            sQLiteStatement.mo4745bindLong(5, dBTypicalFragment.getSnoreEndUnix());
            sQLiteStatement.mo4745bindLong(6, dBTypicalFragment.getSpo2BeginUnix());
            sQLiteStatement.mo4745bindLong(7, dBTypicalFragment.getSpo2EndUnix());
            sQLiteStatement.mo4745bindLong(8, dBTypicalFragment.getMode());
            sQLiteStatement.mo4745bindLong(9, dBTypicalFragment.getWeighted());
            sQLiteStatement.mo4745bindLong(10, dBTypicalFragment.getSnoreNum());
            if (dBTypicalFragment.getSnoreMaxDb() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4744bindDouble(11, dBTypicalFragment.getSnoreMaxDb().floatValue());
            }
            if (dBTypicalFragment.getSnoreMinDb() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4744bindDouble(12, dBTypicalFragment.getSnoreMinDb().floatValue());
            }
            sQLiteStatement.mo4745bindLong(13, dBTypicalFragment.getSource());
            if (dBTypicalFragment.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBTypicalFragment.getExtension());
            }
            if (dBTypicalFragment.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBTypicalFragment.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(16, dBTypicalFragment.getMode());
            sQLiteStatement.mo4745bindLong(17, dBTypicalFragment.getSnoreBeginUnix());
            sQLiteStatement.mo4745bindLong(18, dBTypicalFragment.getSpo2BeginUnix());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBTypicalFragment` SET `ssoid` = ?,`date` = ?,`timezone` = ?,`snore_start_timestamp` = ?,`snore_end_timestamp` = ?,`spo2_start_time` = ?,`spo2_end_time` = ?,`mode` = ?,`weighted` = ?,`snore_num` = ?,`snore_max_db` = ?,`snore_min_db` = ?,`source` = ?,`extension` = ? WHERE `ssoid` = ? AND `mode` = ? AND `snore_start_timestamp` = ? AND `spo2_start_time` = ?";
        }
    }

    public gxn(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List f(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBTypicalFragment where ssoid = ? and date between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_START_TIMESTAMP);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SnoreFeatureTable.SNORE_END_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "spo2_start_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "spo2_end_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "mode");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weighted");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SNORE_NUM);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_max_db");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_min_db");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBTypicalFragment dBTypicalFragment = new DBTypicalFragment();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBTypicalFragment.setSsoid(text);
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBTypicalFragment.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBTypicalFragment.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBTypicalFragment.setSnoreBeginUnix(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBTypicalFragment.setSnoreEndUnix(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBTypicalFragment.setSpo2BeginUnix((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBTypicalFragment.setSpo2EndUnix((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBTypicalFragment.setMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBTypicalFragment.setWeighted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBTypicalFragment.setSnoreNum((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBTypicalFragment.setSnoreMaxDb(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow11)));
                dBTypicalFragment.setSnoreMinDb(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow12)));
                dBTypicalFragment.setSource((int) sQLiteStatementPrepare.getLong(i4));
                dBTypicalFragment.setExtension(sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5));
                arrayList2.add(dBTypicalFragment);
                arrayList = arrayList2;
                columnIndexOrThrow14 = i5;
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

    public static /* synthetic */ Integer g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBTypicalFragment where ssoid = ?");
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
    public static List<Class<?>> h() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.bxn
    public List<Long> a(final List<DBTypicalFragment> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dxn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bxn
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fxn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gxn.g(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.bxn
    public List<DBTypicalFragment> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cxn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gxn.f(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer i(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.bxn
    public int j(final List<DBTypicalFragment> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.exn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.i(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ List k(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
