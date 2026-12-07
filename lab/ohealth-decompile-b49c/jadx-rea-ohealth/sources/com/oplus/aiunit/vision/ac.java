package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.accountsdk.open.core.storage.table.AcOldAccountInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class ac implements zb {
    public final RoomDatabase a;
    public final SharedSQLiteStatement b;

    public class a extends SharedSQLiteStatement {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM user_tb WHERE ssoid = ?";
        }
    }

    public ac(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.zb
    public AcOldAccountInfo a(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        AcOldAccountInfo acOldAccountInfo;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM user_tb WHERE alive = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ssoid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "primaryToken");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "refreshTicket");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userName");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AcOpenGetTokenExecutor.COUNTRY_KEY);
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isNeed2Bind");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isNameModified");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "autoTokenExpirationTime");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DBTableConstants.DBFamilyMemberInfoTable.AVATAR);
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "deviceId");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "alive");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "loginStatus");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userTime");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "json");
            if (cursorQuery.moveToFirst()) {
                acOldAccountInfo = new AcOldAccountInfo(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10), cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12), cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13), cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14), cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15));
            } else {
                acOldAccountInfo = null;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return acOldAccountInfo;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.zb
    public void b(String str) {
        this.a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.b.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.a.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.b.release(supportSQLiteStatementAcquire);
        }
    }
}
