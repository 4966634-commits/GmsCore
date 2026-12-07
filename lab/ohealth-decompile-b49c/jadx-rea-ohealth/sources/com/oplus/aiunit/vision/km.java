package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengineservice.db.table.DBAccountInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class km implements em {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBAccountInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBAccountInfo> c = new b();

    public class a extends EntityInsertAdapter<DBAccountInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBAccountInfo dBAccountInfo) {
            sQLiteStatement.mo4745bindLong(1, dBAccountInfo.getAccountInfoId());
            if (dBAccountInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAccountInfo.getSsoid());
            }
            if (dBAccountInfo.getToken() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAccountInfo.getToken());
            }
            sQLiteStatement.mo4745bindLong(4, dBAccountInfo.getCreateTime());
            sQLiteStatement.mo4745bindLong(5, dBAccountInfo.getLogin() ? 1L : 0L);
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBAccountInfo` (`_id`,`ssoid`,`token`,`create_time`,`isLogin`) VALUES (nullif(?, 0),?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBAccountInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBAccountInfo dBAccountInfo) {
            sQLiteStatement.mo4745bindLong(1, dBAccountInfo.getAccountInfoId());
            if (dBAccountInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAccountInfo.getSsoid());
            }
            if (dBAccountInfo.getToken() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAccountInfo.getToken());
            }
            sQLiteStatement.mo4745bindLong(4, dBAccountInfo.getCreateTime());
            sQLiteStatement.mo4745bindLong(5, dBAccountInfo.getLogin() ? 1L : 0L);
            sQLiteStatement.mo4745bindLong(6, dBAccountInfo.getAccountInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBAccountInfo` SET `_id` = ?,`ssoid` = ?,`token` = ?,`create_time` = ?,`isLogin` = ? WHERE `_id` = ?";
        }
    }

    public km(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(boolean z, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAccountInfo where isLogin = ?");
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, z ? 1L : 0L);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, zzfjs.zzad);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLogin");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAccountInfo dBAccountInfo = new DBAccountInfo();
                dBAccountInfo.setAccountInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBAccountInfo.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                }
                dBAccountInfo.setToken(text);
                dBAccountInfo.setCreateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAccountInfo.setLogin(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)) != 0);
                arrayList.add(dBAccountInfo);
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ DBAccountInfo h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAccountInfo where ssoid = ?");
        boolean z = true;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, zzfjs.zzad);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLogin");
            DBAccountInfo dBAccountInfo = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBAccountInfo dBAccountInfo2 = new DBAccountInfo();
                dBAccountInfo2.setAccountInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBAccountInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                }
                dBAccountInfo2.setToken(text);
                dBAccountInfo2.setCreateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                if (((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)) == 0) {
                    z = false;
                }
                dBAccountInfo2.setLogin(z);
                dBAccountInfo = dBAccountInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBAccountInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.em
    public int b(final List<DBAccountInfo> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.em
    public Long c(final DBAccountInfo dBAccountInfo) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.gm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.j(dBAccountInfo, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.em
    public int d(final DBAccountInfo dBAccountInfo) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(dBAccountInfo, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ Long j(DBAccountInfo dBAccountInfo, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBAccountInfo));
    }

    public final /* synthetic */ Integer k(DBAccountInfo dBAccountInfo, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBAccountInfo));
    }

    public final /* synthetic */ Integer l(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.em
    public DBAccountInfo query(final String str) {
        return (DBAccountInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.im
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return km.h(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.em
    public List<DBAccountInfo> query(final boolean z) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return km.g(z, (SQLiteConnection) obj);
            }
        });
    }
}
