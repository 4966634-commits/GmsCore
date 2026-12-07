package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class jw4 implements ew4 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DataCollection> b = new a();

    public class a extends EntityInsertAdapter<DataCollection> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DataCollection dataCollection) {
            if (dataCollection.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dataCollection.getSsoid());
            }
            if (dataCollection.getClientId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dataCollection.getClientId());
            }
            sQLiteStatement.mo4745bindLong(3, dataCollection.getDate());
            sQLiteStatement.mo4745bindLong(4, dataCollection.getField());
            sQLiteStatement.mo4745bindLong(5, dataCollection.getBusiness());
            sQLiteStatement.mo4745bindLong(6, dataCollection.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(7, dataCollection.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(8, dataCollection.getCount());
            if (dataCollection.getContent() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dataCollection.getContent());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBDataCollection` (`ssoid`,`client_id`,`date`,`field`,`business`,`start_timestamp`,`end_timestamp`,`count`,`content`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public jw4(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer f(String str, int i, int i2, String str2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select count from DBDataCollection where ssoid = ? and date = ? and field = ? and client_id = ? and business = ?");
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
            sQLiteStatementPrepare.mo4745bindLong(5, i3);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ String g(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select content from DBDataCollection where ssoid = ? and start_timestamp between ? and ? and field = ? order by end_timestamp desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            String text = null;
            if (sQLiteStatementPrepare.step() && !sQLiteStatementPrepare.isNull(0)) {
                text = sQLiteStatementPrepare.getText(0);
            }
            return text;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @NonNull
    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ew4
    public List<Long> a(final List<DataCollection> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.iw4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ew4
    public String b(final long j, final long j2, final int i, final String str) {
        return (String) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gw4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jw4.g(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ew4
    public int c(final int i, final int i2, final int i3, final String str, final String str2) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hw4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jw4.f(str, i, i2, str2, i3, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final DataCollection h(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DataCollection.FIELD);
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DataCollection.BUSINESS);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_timestamp");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_timestamp");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DataCollection.COUNT);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DataCollection.CONTENT);
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text3 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        int i = columnIndex3 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex3);
        int i2 = columnIndex4 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex4);
        int i3 = columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5);
        long j = columnIndex6 == -1 ? 0L : sQLiteStatement.getLong(columnIndex6);
        long j2 = columnIndex7 != -1 ? sQLiteStatement.getLong(columnIndex7) : 0L;
        int i4 = columnIndex8 != -1 ? (int) sQLiteStatement.getLong(columnIndex8) : 0;
        if (columnIndex9 != -1 && !sQLiteStatement.isNull(columnIndex9)) {
            text = sQLiteStatement.getText(columnIndex9);
        }
        return new DataCollection(text2, text3, i, i2, i3, j, j2, i4, text);
    }

    @Override // com.oplus.aiunit.vision.ew4
    public List<DataCollection> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fw4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List k(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(h(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List l(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
