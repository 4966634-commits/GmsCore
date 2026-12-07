package com.heytap.accessory.pair.common.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {EncryptedKscInfo.class}, exportSchema = false, version = 1)
/* loaded from: classes8.dex */
public abstract class KscDatabase extends RoomDatabase {
    private static final String DATABASE_NAME = "ksc.db";
    public static final int KSC_DATABASE_VERSION = 1;
    private static volatile KscDatabase sInstance;

    private static KscDatabase buildDatabase(Context context) {
        return (KscDatabase) Room.databaseBuilder(context, KscDatabase.class, DATABASE_NAME).build();
    }

    public static KscDatabase getInstance(Context context) {
        if (sInstance == null) {
            synchronized (KscDatabase.class) {
                try {
                    if (sInstance == null) {
                        sInstance = buildDatabase(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public abstract KscDao getKscDao();
}
