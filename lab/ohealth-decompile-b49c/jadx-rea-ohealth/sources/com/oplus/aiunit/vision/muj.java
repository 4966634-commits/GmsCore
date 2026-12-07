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
import com.heytap.databaseengineservice.db.table.space.DBSpaceInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class muj implements guj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSpaceInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSpaceInfo> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSpaceInfo> d = new c();

    public class a extends EntityInsertAdapter<DBSpaceInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSpaceInfo dBSpaceInfo) {
            sQLiteStatement.mo4745bindLong(1, dBSpaceInfo.getId());
            if (dBSpaceInfo.getStrategyCode() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSpaceInfo.getStrategyCode());
            }
            sQLiteStatement.mo4745bindLong(3, dBSpaceInfo.getContainerType());
            if (dBSpaceInfo.getContainerCode() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSpaceInfo.getContainerCode());
            }
            if (dBSpaceInfo.getPageCode() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSpaceInfo.getPageCode());
            }
            if (dBSpaceInfo.getCardCode() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSpaceInfo.getCardCode());
            }
            if (dBSpaceInfo.getContainerTitle() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBSpaceInfo.getContainerTitle());
            }
            if (dBSpaceInfo.getMoreTitle() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBSpaceInfo.getMoreTitle());
            }
            if (dBSpaceInfo.getMoreJumplUrl() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBSpaceInfo.getMoreJumplUrl());
            }
            sQLiteStatement.mo4745bindLong(10, dBSpaceInfo.getDisplayStatTime());
            sQLiteStatement.mo4745bindLong(11, dBSpaceInfo.getDisplayEndTime());
            sQLiteStatement.mo4745bindLong(12, dBSpaceInfo.getPriority());
            if (dBSpaceInfo.getMaterielList() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSpaceInfo.getMaterielList());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSpaceInfo` (`_id`,`strategy_code`,`container_type`,`container_code`,`page_code`,`card_code`,`container_title`,`more_title`,`more_jumpUrl`,`display_startTime`,`display_endTime`,`priority`,`materielList`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSpaceInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSpaceInfo dBSpaceInfo) {
            sQLiteStatement.mo4745bindLong(1, dBSpaceInfo.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSpaceInfo` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSpaceInfo> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSpaceInfo dBSpaceInfo) {
            sQLiteStatement.mo4745bindLong(1, dBSpaceInfo.getId());
            if (dBSpaceInfo.getStrategyCode() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSpaceInfo.getStrategyCode());
            }
            sQLiteStatement.mo4745bindLong(3, dBSpaceInfo.getContainerType());
            if (dBSpaceInfo.getContainerCode() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSpaceInfo.getContainerCode());
            }
            if (dBSpaceInfo.getPageCode() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSpaceInfo.getPageCode());
            }
            if (dBSpaceInfo.getCardCode() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSpaceInfo.getCardCode());
            }
            if (dBSpaceInfo.getContainerTitle() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBSpaceInfo.getContainerTitle());
            }
            if (dBSpaceInfo.getMoreTitle() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBSpaceInfo.getMoreTitle());
            }
            if (dBSpaceInfo.getMoreJumplUrl() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBSpaceInfo.getMoreJumplUrl());
            }
            sQLiteStatement.mo4745bindLong(10, dBSpaceInfo.getDisplayStatTime());
            sQLiteStatement.mo4745bindLong(11, dBSpaceInfo.getDisplayEndTime());
            sQLiteStatement.mo4745bindLong(12, dBSpaceInfo.getPriority());
            if (dBSpaceInfo.getMaterielList() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSpaceInfo.getMaterielList());
            }
            sQLiteStatement.mo4745bindLong(14, dBSpaceInfo.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSpaceInfo` SET `_id` = ?,`strategy_code` = ?,`container_type` = ?,`container_code` = ?,`page_code` = ?,`card_code` = ?,`container_title` = ?,`more_title` = ?,`more_jumpUrl` = ?,`display_startTime` = ?,`display_endTime` = ?,`priority` = ?,`materielList` = ? WHERE `_id` = ?";
        }
    }

    public muj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer d(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSpaceInfo");
        try {
            sQLiteStatementPrepare.step();
            return Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ List f(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSpaceInfo where page_code = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.STRATEGY_CODE);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CONTAINER_TYPE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CONTAINER_CODE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.PAGE_CODE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CARD_CODE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CONTAINER_TITLE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.MORE_TITLE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.MORE_JUMPURL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.DISPLAY_STARTTIME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.DISPLAY_ENDTIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "priority");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.MATERIELLIST);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSpaceInfo dBSpaceInfo = new DBSpaceInfo();
                int i = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBSpaceInfo.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSpaceInfo.setStrategyCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSpaceInfo.setContainerType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSpaceInfo.setContainerCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSpaceInfo.setPageCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSpaceInfo.setCardCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSpaceInfo.setContainerTitle(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBSpaceInfo.setMoreTitle(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBSpaceInfo.setMoreJumplUrl(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBSpaceInfo.setDisplayStatTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSpaceInfo.setDisplayEndTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSpaceInfo.setPriority((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSpaceInfo.setMaterielList(sQLiteStatementPrepare.isNull(i) ? null : sQLiteStatementPrepare.getText(i));
                arrayList2.add(dBSpaceInfo);
                columnIndexOrThrow13 = i;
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

    public static /* synthetic */ List h(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSpaceInfo where page_code = ? and card_code = ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.STRATEGY_CODE);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CONTAINER_TYPE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CONTAINER_CODE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.PAGE_CODE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CARD_CODE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.CONTAINER_TITLE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.MORE_TITLE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.MORE_JUMPURL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.DISPLAY_STARTTIME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.DISPLAY_ENDTIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "priority");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSpaceInfoTable.MATERIELLIST);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBSpaceInfo dBSpaceInfo = new DBSpaceInfo();
                int i = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBSpaceInfo.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSpaceInfo.setStrategyCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSpaceInfo.setContainerType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBSpaceInfo.setContainerCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSpaceInfo.setPageCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSpaceInfo.setCardCode(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSpaceInfo.setContainerTitle(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBSpaceInfo.setMoreTitle(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBSpaceInfo.setMoreJumplUrl(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBSpaceInfo.setDisplayStatTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSpaceInfo.setDisplayEndTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSpaceInfo.setPriority((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i;
                dBSpaceInfo.setMaterielList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                arrayList = arrayList2;
                arrayList.add(dBSpaceInfo);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.guj
    public int a(final List<DBSpaceInfo> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.juj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.guj
    public List<Long> b(final List<DBSpaceInfo> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.luj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.guj
    public int c() {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.huj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return muj.d((SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.guj
    public List<DBSpaceInfo> e(final String str, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kuj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return muj.h(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer k(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    public final /* synthetic */ List l(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    @Override // com.oplus.aiunit.vision.guj
    public List<DBSpaceInfo> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.iuj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return muj.f(str, (SQLiteConnection) obj);
            }
        });
    }
}
