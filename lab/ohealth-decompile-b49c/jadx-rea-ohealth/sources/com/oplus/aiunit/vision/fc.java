package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class fc implements ec {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<AcOpenAccountInfo> b;
    public final SharedSQLiteStatement c;

    public class a extends EntityInsertionAdapter<AcOpenAccountInfo> {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, AcOpenAccountInfo acOpenAccountInfo) {
            if (acOpenAccountInfo.getAvatarUrl() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, acOpenAccountInfo.getAvatarUrl());
            }
            if (acOpenAccountInfo.getUserName() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, acOpenAccountInfo.getUserName());
            }
            if (acOpenAccountInfo.getAccountName() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, acOpenAccountInfo.getAccountName());
            }
            if (acOpenAccountInfo.getSsoid() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, acOpenAccountInfo.getSsoid());
            }
            if (acOpenAccountInfo.getSex() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, acOpenAccountInfo.getSex());
            }
            if (acOpenAccountInfo.getClassifyByAge() == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, acOpenAccountInfo.getClassifyByAge());
            }
            if (acOpenAccountInfo.getStatus() == null) {
                supportSQLiteStatement.bindNull(7);
            } else {
                supportSQLiteStatement.bindString(7, acOpenAccountInfo.getStatus());
            }
            if (acOpenAccountInfo.getMaskedMobile() == null) {
                supportSQLiteStatement.bindNull(8);
            } else {
                supportSQLiteStatement.bindString(8, acOpenAccountInfo.getMaskedMobile());
            }
            if (acOpenAccountInfo.getMaskedEmail() == null) {
                supportSQLiteStatement.bindNull(9);
            } else {
                supportSQLiteStatement.bindString(9, acOpenAccountInfo.getMaskedEmail());
            }
            if (acOpenAccountInfo.getCountry() == null) {
                supportSQLiteStatement.bindNull(10);
            } else {
                supportSQLiteStatement.bindString(10, acOpenAccountInfo.getCountry());
            }
            supportSQLiteStatement.bindLong(11, acOpenAccountInfo.getNameHasModified());
            if (acOpenAccountInfo.getRegisterTime() == null) {
                supportSQLiteStatement.bindNull(12);
            } else {
                supportSQLiteStatement.bindString(12, acOpenAccountInfo.getRegisterTime());
            }
            supportSQLiteStatement.bindLong(13, acOpenAccountInfo.getLastRequestTimestamp());
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ac_open_account_info_tb` (`avatarUrl`,`userName`,`accountName`,`ssoid`,`sex`,`classifyByAge`,`status`,`maskedMobile`,`maskedEmail`,`country`,`nameHasModified`,`registerTime`,`lastRequestTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM ac_open_account_info_tb";
        }
    }

    public fc(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    public static List<Class<?>> d() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ec
    public void a(AcOpenAccountInfo acOpenAccountInfo) {
        this.a.beginTransaction();
        try {
            super.a(acOpenAccountInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ec
    public void b(AcOpenAccountInfo acOpenAccountInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((EntityInsertionAdapter<AcOpenAccountInfo>) acOpenAccountInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ec
    public List<AcOpenAccountInfo> c() throws Throwable {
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
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ac_open_account_info_tb", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avatarUrl");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userName");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY);
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ssoid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DBTableConstants.DBFamilyMemberInfoTable.SEX);
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classifyByAge");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "maskedMobile");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "maskedEmail");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AcOpenGetTokenExecutor.COUNTRY_KEY);
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nameHasModified");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "registerTime");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastRequestTimestamp");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new AcOpenAccountInfo(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10), cursorQuery.getInt(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12), cursorQuery.getLong(columnIndexOrThrow13)));
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.ec
    public void delete() {
        this.a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.c.acquire();
        this.a.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.release(supportSQLiteStatementAcquire);
        }
    }
}
