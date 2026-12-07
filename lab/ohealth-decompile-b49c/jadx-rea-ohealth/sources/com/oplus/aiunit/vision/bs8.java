package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import com.oplus.aiunit.vision.wr8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class bs8 implements wr8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHealthArchiveFile> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHealthArchiveFile> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHealthArchiveFile> d = new c();

    public class a extends EntityInsertAdapter<DBHealthArchiveFile> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthArchiveFile dBHealthArchiveFile) {
            if (dBHealthArchiveFile.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthArchiveFile.getSsoid());
            }
            if (dBHealthArchiveFile.getFileClintID() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthArchiveFile.getFileClintID());
            }
            if (dBHealthArchiveFile.getFileName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthArchiveFile.getFileName());
            }
            if (dBHealthArchiveFile.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthArchiveFile.getDocId());
            }
            sQLiteStatement.mo4745bindLong(5, dBHealthArchiveFile.getIndex());
            if (dBHealthArchiveFile.getOriginalUrl() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHealthArchiveFile.getOriginalUrl());
            }
            if (dBHealthArchiveFile.getLocalPath() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthArchiveFile.getLocalPath());
            }
            if (dBHealthArchiveFile.getCropUrl() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHealthArchiveFile.getCropUrl());
            }
            if (dBHealthArchiveFile.getEnhanceUrl() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthArchiveFile.getEnhanceUrl());
            }
            if (dBHealthArchiveFile.getImageUrl() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthArchiveFile.getImageUrl());
            }
            sQLiteStatement.mo4745bindLong(11, dBHealthArchiveFile.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthArchiveFile` (`ssoid`,`client_file_id`,`file_name`,`doc_id`,`file_index`,`original_uri`,`local_path`,`crop_uri`,`enhance_uri`,`image_uri`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHealthArchiveFile> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthArchiveFile dBHealthArchiveFile) {
            if (dBHealthArchiveFile.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthArchiveFile.getSsoid());
            }
            if (dBHealthArchiveFile.getFileClintID() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthArchiveFile.getFileClintID());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthArchiveFile` WHERE `ssoid` = ? AND `client_file_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHealthArchiveFile> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthArchiveFile dBHealthArchiveFile) {
            if (dBHealthArchiveFile.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthArchiveFile.getSsoid());
            }
            if (dBHealthArchiveFile.getFileClintID() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthArchiveFile.getFileClintID());
            }
            if (dBHealthArchiveFile.getFileName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthArchiveFile.getFileName());
            }
            if (dBHealthArchiveFile.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthArchiveFile.getDocId());
            }
            sQLiteStatement.mo4745bindLong(5, dBHealthArchiveFile.getIndex());
            if (dBHealthArchiveFile.getOriginalUrl() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHealthArchiveFile.getOriginalUrl());
            }
            if (dBHealthArchiveFile.getLocalPath() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthArchiveFile.getLocalPath());
            }
            if (dBHealthArchiveFile.getCropUrl() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHealthArchiveFile.getCropUrl());
            }
            if (dBHealthArchiveFile.getEnhanceUrl() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthArchiveFile.getEnhanceUrl());
            }
            if (dBHealthArchiveFile.getImageUrl() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBHealthArchiveFile.getImageUrl());
            }
            sQLiteStatement.mo4745bindLong(11, dBHealthArchiveFile.getModifiedTimestamp());
            if (dBHealthArchiveFile.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHealthArchiveFile.getSsoid());
            }
            if (dBHealthArchiveFile.getFileClintID() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBHealthArchiveFile.getFileClintID());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthArchiveFile` SET `ssoid` = ?,`client_file_id` = ?,`file_name` = ?,`doc_id` = ?,`file_index` = ?,`original_uri` = ?,`local_path` = ?,`crop_uri` = ?,`enhance_uri` = ?,`image_uri` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `client_file_id` = ?";
        }
    }

    public bs8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List a(String str, String str2, String str3, String str4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM DBHealthArchiveFile WHERE ssoid = ? AND ( ? IS NULL OR doc_id= ?) AND ( ? IS NULL OR client_file_id= ?) AND ( ? IS NULL OR file_name= ?) ORDER BY file_index ASC");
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
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str4);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(7);
            } else {
                sQLiteStatementPrepare.mo4747bindText(7, str4);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "doc_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_index");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.ORIGINAL_URI);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.LOCAL_PATH);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CROP_URI);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.ENHANCE_URI);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.IMAGE_URI);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBHealthArchiveFile(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.wr8
    public List<DBHealthArchiveFile> d(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yr8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wr8
    public List<Long> e(final List<DBHealthArchiveFile> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.as8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wr8
    public List<DBHealthArchiveFile> g(String str, String str2, String str3, String str4, List<String> list) {
        return wr8.a.a(this, str, str2, str3, str4, list);
    }

    @Override // com.oplus.aiunit.vision.wr8
    public int h(final List<DBHealthArchiveFile> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xr8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wr8
    public List<DBHealthArchiveFile> i(final String str, final String str2, final String str3, final String str4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zr8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bs8.a(str, str2, str3, str4, (SQLiteConnection) obj);
            }
        });
    }

    public final DBHealthArchiveFile n(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveFile.CLIENT_FILE_ID);
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "file_name");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "doc_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "file_index");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveFile.ORIGINAL_URI);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveFile.LOCAL_PATH);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveFile.CROP_URI);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveFile.ENHANCE_URI);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthArchiveFile.IMAGE_URI);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text3 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        String text4 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        String text5 = (columnIndex4 == -1 || sQLiteStatement.isNull(columnIndex4)) ? null : sQLiteStatement.getText(columnIndex4);
        int i = columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5);
        String text6 = (columnIndex6 == -1 || sQLiteStatement.isNull(columnIndex6)) ? null : sQLiteStatement.getText(columnIndex6);
        String text7 = (columnIndex7 == -1 || sQLiteStatement.isNull(columnIndex7)) ? null : sQLiteStatement.getText(columnIndex7);
        String text8 = (columnIndex8 == -1 || sQLiteStatement.isNull(columnIndex8)) ? null : sQLiteStatement.getText(columnIndex8);
        String text9 = (columnIndex9 == -1 || sQLiteStatement.isNull(columnIndex9)) ? null : sQLiteStatement.getText(columnIndex9);
        if (columnIndex10 != -1 && !sQLiteStatement.isNull(columnIndex10)) {
            text = sQLiteStatement.getText(columnIndex10);
        }
        return new DBHealthArchiveFile(text2, text3, text4, text5, i, text6, text7, text8, text9, text, columnIndex11 == -1 ? 0L : sQLiteStatement.getLong(columnIndex11));
    }

    public final /* synthetic */ Integer p(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    public final /* synthetic */ List q(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List r(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(n(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }
}
