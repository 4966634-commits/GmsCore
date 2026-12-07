package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.accountsdk.open.core.storage.table.AcOpenSQLKeyValue;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class og implements ng {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<AcOpenSQLKeyValue> b;
    public final SharedSQLiteStatement c;
    public final SharedSQLiteStatement d;

    public class a extends EntityInsertionAdapter<AcOpenSQLKeyValue> {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, AcOpenSQLKeyValue acOpenSQLKeyValue) {
            if (acOpenSQLKeyValue.getSqlKey() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, acOpenSQLKeyValue.getSqlKey());
            }
            if (acOpenSQLKeyValue.getSqlValue() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, acOpenSQLKeyValue.getSqlValue());
            }
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ac_open_sql_config_tb` (`sqlKey`,`sqlValue`) VALUES (?,?)";
        }
    }

    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM ac_open_sql_config_tb WHERE sqlKey = ?";
        }
    }

    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM ac_open_sql_config_tb";
        }
    }

    public og(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ng
    public void a(AcOpenSQLKeyValue acOpenSQLKeyValue) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((EntityInsertionAdapter<AcOpenSQLKeyValue>) acOpenSQLKeyValue);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ng
    public AcOpenSQLKeyValue b(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ac_open_sql_config_tb WHERE sqlKey = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        AcOpenSQLKeyValue acOpenSQLKeyValue = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sqlKey");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sqlValue");
            if (cursorQuery.moveToFirst()) {
                AcOpenSQLKeyValue acOpenSQLKeyValue2 = new AcOpenSQLKeyValue();
                acOpenSQLKeyValue2.setSqlKey(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                acOpenSQLKeyValue2.setSqlValue(string);
                acOpenSQLKeyValue = acOpenSQLKeyValue2;
            }
            return acOpenSQLKeyValue;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.ng
    public int delete(String str) {
        this.a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.c.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.a.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.a.endTransaction();
            this.c.release(supportSQLiteStatementAcquire);
        }
    }
}
