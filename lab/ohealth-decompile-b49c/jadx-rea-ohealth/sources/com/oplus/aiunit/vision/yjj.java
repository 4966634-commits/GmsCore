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
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class yjj implements ljj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreDbFileInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreDbFileInfo> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSnoreDbFileInfo> d = new c();

    public class a extends EntityInsertAdapter<DBSnoreDbFileInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreDbFileInfo dBSnoreDbFileInfo) {
            if (dBSnoreDbFileInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreDbFileInfo.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreDbFileInfo.getDate());
            if (dBSnoreDbFileInfo.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreDbFileInfo.getTimezone());
            }
            if (dBSnoreDbFileInfo.getFileName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSnoreDbFileInfo.getFileName());
            }
            if (dBSnoreDbFileInfo.getFilePath() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSnoreDbFileInfo.getFilePath());
            }
            if (dBSnoreDbFileInfo.getClientFileId() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSnoreDbFileInfo.getClientFileId());
            }
            sQLiteStatement.mo4745bindLong(7, dBSnoreDbFileInfo.getSnoreDbStartTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBSnoreDbFileInfo.getSnoreDbEndTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBSnoreDbFileInfo.getFileType());
            sQLiteStatement.mo4745bindLong(10, dBSnoreDbFileInfo.getFileSource());
            sQLiteStatement.mo4745bindLong(11, dBSnoreDbFileInfo.getVersion());
            if (dBSnoreDbFileInfo.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSnoreDbFileInfo.getExtension());
            }
            sQLiteStatement.mo4745bindLong(13, dBSnoreDbFileInfo.getSyncStatus());
            sQLiteStatement.mo4745bindLong(14, dBSnoreDbFileInfo.getDisplay());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreDbFileInfo` (`ssoid`,`date`,`timezone`,`file_name`,`file_path`,`client_file_id`,`start_timestamp`,`end_timestamp`,`type`,`source`,`version`,`extension`,`sync_status`,`display`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreDbFileInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreDbFileInfo dBSnoreDbFileInfo) {
            if (dBSnoreDbFileInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreDbFileInfo.getSsoid());
            }
            if (dBSnoreDbFileInfo.getFilePath() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreDbFileInfo.getFilePath());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreDbFileInfo.getSnoreDbStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSnoreDbFileInfo.getSnoreDbEndTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSnoreDbFileInfo` WHERE `ssoid` = ? AND `file_path` = ? AND `start_timestamp` = ? AND `end_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSnoreDbFileInfo> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSnoreDbFileInfo dBSnoreDbFileInfo) {
            if (dBSnoreDbFileInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreDbFileInfo.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSnoreDbFileInfo.getDate());
            if (dBSnoreDbFileInfo.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSnoreDbFileInfo.getTimezone());
            }
            if (dBSnoreDbFileInfo.getFileName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSnoreDbFileInfo.getFileName());
            }
            if (dBSnoreDbFileInfo.getFilePath() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBSnoreDbFileInfo.getFilePath());
            }
            if (dBSnoreDbFileInfo.getClientFileId() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBSnoreDbFileInfo.getClientFileId());
            }
            sQLiteStatement.mo4745bindLong(7, dBSnoreDbFileInfo.getSnoreDbStartTimestamp());
            sQLiteStatement.mo4745bindLong(8, dBSnoreDbFileInfo.getSnoreDbEndTimestamp());
            sQLiteStatement.mo4745bindLong(9, dBSnoreDbFileInfo.getFileType());
            sQLiteStatement.mo4745bindLong(10, dBSnoreDbFileInfo.getFileSource());
            sQLiteStatement.mo4745bindLong(11, dBSnoreDbFileInfo.getVersion());
            if (dBSnoreDbFileInfo.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSnoreDbFileInfo.getExtension());
            }
            sQLiteStatement.mo4745bindLong(13, dBSnoreDbFileInfo.getSyncStatus());
            sQLiteStatement.mo4745bindLong(14, dBSnoreDbFileInfo.getDisplay());
            if (dBSnoreDbFileInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSnoreDbFileInfo.getSsoid());
            }
            if (dBSnoreDbFileInfo.getFilePath() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBSnoreDbFileInfo.getFilePath());
            }
            sQLiteStatement.mo4745bindLong(17, dBSnoreDbFileInfo.getSnoreDbStartTimestamp());
            sQLiteStatement.mo4745bindLong(18, dBSnoreDbFileInfo.getSnoreDbEndTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreDbFileInfo` SET `ssoid` = ?,`date` = ?,`timezone` = ?,`file_name` = ?,`file_path` = ?,`client_file_id` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`type` = ?,`source` = ?,`version` = ?,`extension` = ?,`sync_status` = ?,`display` = ? WHERE `ssoid` = ? AND `file_path` = ? AND `start_timestamp` = ? AND `end_timestamp` = ?";
        }
    }

    public yjj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBSnoreDbFileInfo m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbFileInfo where client_file_id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_path");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            DBSnoreDbFileInfo dBSnoreDbFileInfo = null;
            if (sQLiteStatementPrepare.step()) {
                DBSnoreDbFileInfo dBSnoreDbFileInfo2 = new DBSnoreDbFileInfo();
                dBSnoreDbFileInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreDbFileInfo2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbFileInfo2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbFileInfo2.setFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreDbFileInfo2.setFilePath(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSnoreDbFileInfo2.setClientFileId(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSnoreDbFileInfo2.setSnoreDbStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbFileInfo2.setSnoreDbEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreDbFileInfo2.setFileType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreDbFileInfo2.setFileSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreDbFileInfo2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreDbFileInfo2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSnoreDbFileInfo2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBSnoreDbFileInfo2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBSnoreDbFileInfo = dBSnoreDbFileInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBSnoreDbFileInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBSnoreDbFileInfo n(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbFileInfo where ssoid = ? and start_timestamp = ? and end_timestamp = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_path");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            DBSnoreDbFileInfo dBSnoreDbFileInfo = null;
            if (sQLiteStatementPrepare.step()) {
                DBSnoreDbFileInfo dBSnoreDbFileInfo2 = new DBSnoreDbFileInfo();
                dBSnoreDbFileInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBSnoreDbFileInfo2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbFileInfo2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbFileInfo2.setFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreDbFileInfo2.setFilePath(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSnoreDbFileInfo2.setClientFileId(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSnoreDbFileInfo2.setSnoreDbStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbFileInfo2.setSnoreDbEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreDbFileInfo2.setFileType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreDbFileInfo2.setFileSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreDbFileInfo2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreDbFileInfo2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSnoreDbFileInfo2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBSnoreDbFileInfo2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBSnoreDbFileInfo = dBSnoreDbFileInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBSnoreDbFileInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbFileInfo where ssoid = ? and sync_status = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_path");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSnoreDbFileInfo dBSnoreDbFileInfo = new DBSnoreDbFileInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSnoreDbFileInfo.setSsoid(text);
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSnoreDbFileInfo.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbFileInfo.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbFileInfo.setFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreDbFileInfo.setFilePath(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSnoreDbFileInfo.setClientFileId(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSnoreDbFileInfo.setSnoreDbStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbFileInfo.setSnoreDbEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreDbFileInfo.setFileType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreDbFileInfo.setFileSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreDbFileInfo.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreDbFileInfo.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                columnIndexOrThrow13 = i3;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSnoreDbFileInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBSnoreDbFileInfo.setDisplay((int) sQLiteStatementPrepare.getLong(i4));
                arrayList2.add(dBSnoreDbFileInfo);
                arrayList = arrayList2;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select client_file_id from DBSnoreDbFileInfo where ssoid = ? and display = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List s(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select client_file_id from DBSnoreDbFileInfo where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List t(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbFileInfo where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_path");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSnoreDbFileInfo dBSnoreDbFileInfo = new DBSnoreDbFileInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSnoreDbFileInfo.setSsoid(text);
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSnoreDbFileInfo.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbFileInfo.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbFileInfo.setFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreDbFileInfo.setFilePath(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSnoreDbFileInfo.setClientFileId(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSnoreDbFileInfo.setSnoreDbStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbFileInfo.setSnoreDbEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreDbFileInfo.setFileType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreDbFileInfo.setFileSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreDbFileInfo.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreDbFileInfo.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSnoreDbFileInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSnoreDbFileInfo.setDisplay((int) sQLiteStatementPrepare.getLong(i5));
                arrayList2.add(dBSnoreDbFileInfo);
                columnIndexOrThrow3 = i7;
                arrayList = arrayList2;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow2 = i6;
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

    public static /* synthetic */ Integer u(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("update DBSnoreDbFileInfo set ssoid = ? where ssoid = ?");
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
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List v(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbFileInfo where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_path");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSnoreDbFileInfo dBSnoreDbFileInfo = new DBSnoreDbFileInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSnoreDbFileInfo.setSsoid(text);
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSnoreDbFileInfo.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbFileInfo.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbFileInfo.setFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreDbFileInfo.setFilePath(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSnoreDbFileInfo.setClientFileId(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSnoreDbFileInfo.setSnoreDbStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbFileInfo.setSnoreDbEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreDbFileInfo.setFileType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreDbFileInfo.setFileSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreDbFileInfo.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreDbFileInfo.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                columnIndexOrThrow13 = i3;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSnoreDbFileInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBSnoreDbFileInfo.setDisplay((int) sQLiteStatementPrepare.getLong(i4));
                arrayList2.add(dBSnoreDbFileInfo);
                arrayList = arrayList2;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreDbFileInfo where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_path");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthArchiveFile.CLIENT_FILE_ID);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSnoreDbFileInfo dBSnoreDbFileInfo = new DBSnoreDbFileInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSnoreDbFileInfo.setSsoid(text);
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSnoreDbFileInfo.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBSnoreDbFileInfo.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSnoreDbFileInfo.setFileName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBSnoreDbFileInfo.setFilePath(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBSnoreDbFileInfo.setClientFileId(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBSnoreDbFileInfo.setSnoreDbStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSnoreDbFileInfo.setSnoreDbEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSnoreDbFileInfo.setFileType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSnoreDbFileInfo.setFileSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBSnoreDbFileInfo.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSnoreDbFileInfo.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSnoreDbFileInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSnoreDbFileInfo.setDisplay((int) sQLiteStatementPrepare.getLong(i4));
                arrayList2.add(dBSnoreDbFileInfo);
                columnIndexOrThrow3 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List x(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select client_file_id from DBSnoreDbFileInfo where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> y() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ List A(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<Long> a(final List<DBSnoreDbFileInfo> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.A(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public DBSnoreDbFileInfo b(final String str) {
        return (DBSnoreDbFileInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.m(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<String> c(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.x(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public int d(final String str, final String str2) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.u(str2, str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<DBSnoreDbFileInfo> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.t(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<DBSnoreDbFileInfo> f(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.v(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<String> g(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.njj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.s(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<String> h(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ojj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.q(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<DBSnoreDbFileInfo> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.w(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public int j(final List<DBSnoreDbFileInfo> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ujj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.z(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ljj
    public DBSnoreDbFileInfo k(final String str, final long j, final long j2) {
        return (DBSnoreDbFileInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.n(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljj
    public List<DBSnoreDbFileInfo> l(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tjj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yjj.p(str, i, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Integer z(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
