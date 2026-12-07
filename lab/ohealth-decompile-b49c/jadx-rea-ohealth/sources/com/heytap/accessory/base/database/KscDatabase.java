package com.heytap.accessory.base.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {k.class}, exportSchema = false, version = 1)
/* loaded from: classes3.dex */
public abstract class KscDatabase extends RoomDatabase {
    public static volatile KscDatabase a;

    public static KscDatabase a(Context context) {
        return (KscDatabase) Room.databaseBuilder(context, KscDatabase.class, "ksc.db").build();
    }

    public static KscDatabase b(Context context) {
        if (a == null) {
            synchronized (KscDatabase.class) {
                try {
                    if (a == null) {
                        a = a(context);
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public abstract m a();
}
