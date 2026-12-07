package com.oplus.accountsdk.open.core.storage.db;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.table.AcOpenSQLKeyValue;
import com.oplus.aiunit.vision.ng;
import com.oplus.aiunit.vision.pc;

@Database(entities = {AcOpenSQLKeyValue.class}, version = 1)
/* loaded from: classes11.dex */
public abstract class AcUserCenterDataBase extends RoomDatabase {
    public static volatile AcUserCenterDataBase g;

    public class a extends RoomDatabase.Callback {
        @Override // androidx.room.RoomDatabase.Callback
        public void onCreate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            AcLogUtil.i("AcUserCenterDataBase", "onCreate");
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onDestructiveMigration(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            AcLogUtil.i("AcUserCenterDataBase", "onDestructiveMigration");
        }
    }

    public static AcUserCenterDataBase g(Context context) {
        if (g == null) {
            synchronized (AcUserCenterDataBase.class) {
                try {
                    if (g == null) {
                        g = (AcUserCenterDataBase) Room.databaseBuilder(context.getApplicationContext(), AcUserCenterDataBase.class, "acopen_no_cipher_data.db").allowMainThreadQueries().setQueryExecutor(pc.b().a()).fallbackToDestructiveMigrationOnDowngrade().fallbackToDestructiveMigration().setJournalMode(RoomDatabase.JournalMode.TRUNCATE).enableMultiInstanceInvalidation().addCallback(new a()).build();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public abstract ng f();
}
