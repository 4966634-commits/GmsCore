package com.heytap.health.watch.music.transfer.db;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jmc;
import com.oplus.aiunit.vision.wmc;

@Database(entities = {wmc.class}, exportSchema = false, version = 1)
/* loaded from: classes2.dex */
public abstract class MusicDatabase extends RoomDatabase {
    public static volatile MusicDatabase g;
    public static final Object h = new Object();

    public static MusicDatabase f() {
        MusicDatabase musicDatabase;
        synchronized (h) {
            try {
                if (g == null) {
                    g = (MusicDatabase) Room.databaseBuilder(jf8.a().getApplicationContext(), MusicDatabase.class, "music.db").fallbackToDestructiveMigration().build();
                }
                musicDatabase = g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return musicDatabase;
    }

    public abstract jmc g();
}
