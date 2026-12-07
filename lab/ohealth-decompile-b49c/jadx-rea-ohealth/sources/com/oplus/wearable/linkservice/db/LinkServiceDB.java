package com.oplus.wearable.linkservice.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.aw5;
import com.oplus.aiunit.vision.sx5;

@Database(entities = {sx5.class}, exportSchema = false, version = 1)
/* loaded from: classes12.dex */
public abstract class LinkServiceDB extends RoomDatabase {
    public static volatile LinkServiceDB g;

    public static LinkServiceDB d(Context context) {
        if (g == null) {
            synchronized (LinkServiceDB.class) {
                try {
                    if (g == null) {
                        g = (LinkServiceDB) Room.databaseBuilder(context.getApplicationContext(), LinkServiceDB.class, "link_service.db").allowMainThreadQueries().fallbackToDestructiveMigration().build();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public abstract aw5 f();
}
