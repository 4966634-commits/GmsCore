package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.accountsdk.open.core.storage.table.AcOpenDeviceInfo;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class je implements ie {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<AcOpenDeviceInfo> b;
    public final SharedSQLiteStatement c;

    public class a extends EntityInsertionAdapter<AcOpenDeviceInfo> {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement supportSQLiteStatement, AcOpenDeviceInfo acOpenDeviceInfo) {
            if (acOpenDeviceInfo.getPackageName() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, acOpenDeviceInfo.getPackageName());
            }
            if (acOpenDeviceInfo.getOpenId() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, acOpenDeviceInfo.getOpenId());
            }
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ac_open_device_info_tb` (`packageName`,`openId`) VALUES (?,?)";
        }
    }

    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM ac_open_device_info_tb";
        }
    }

    public je(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ie
    public void a(AcOpenDeviceInfo acOpenDeviceInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((EntityInsertionAdapter<AcOpenDeviceInfo>) acOpenDeviceInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ie
    public AcOpenDeviceInfo b(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ac_open_device_info_tb WHERE packageName = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        AcOpenDeviceInfo acOpenDeviceInfo = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packageName");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "openId");
            if (cursorQuery.moveToFirst()) {
                AcOpenDeviceInfo acOpenDeviceInfo2 = new AcOpenDeviceInfo();
                acOpenDeviceInfo2.setPackageName(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                acOpenDeviceInfo2.setOpenId(string);
                acOpenDeviceInfo = acOpenDeviceInfo2;
            }
            return acOpenDeviceInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}
